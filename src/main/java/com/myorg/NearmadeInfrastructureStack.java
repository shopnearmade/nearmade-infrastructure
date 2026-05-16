package com.myorg;

import java.util.Arrays;

import software.amazon.awscdk.Stack;
import software.amazon.awscdk.StackProps;
import software.amazon.awscdk.services.ec2.SubnetConfiguration;
import software.amazon.awscdk.services.ec2.SubnetSelection;
import software.amazon.awscdk.services.ec2.SubnetType;
import software.amazon.awscdk.services.ec2.Vpc;
import software.amazon.awscdk.services.ec2.VpcEndpointService;
import software.amazon.awscdk.services.elasticloadbalancingv2.NetworkLoadBalancer;
import software.constructs.Construct;

public class NearmadeInfrastructureStack extends Stack {
    public NearmadeInfrastructureStack(final Construct scope, final String id) {
        this(scope, id, null);
    }

    public NearmadeInfrastructureStack(final Construct scope, final String id, final StackProps props) {
        super(scope, id, props);

        // 1. Create isolated virtual network (VPC)
        Vpc nearmadeVpc = Vpc.Builder.create(this, "NearmadeProducerVpc")
                .maxAzs(2) // Span across 2 Availability Zones for high availability
                .natGateways(0) 
                .subnetConfiguration(Arrays.asList(
                        //  
                        SubnetConfiguration.builder()
                                .subnetType(SubnetType.PUBLIC)
                                .name("PublicLobby")
                                .build(),
                        //Completely disconnected from the internet
                        SubnetConfiguration.builder()
                                .subnetType(SubnetType.PRIVATE_ISOLATED)
                                .name("PrivateVault")
                                .build()
                ))
                .build();

        // 2. Create a Network Load Balancer (NLB) in the Private Vault subnets
        NetworkLoadBalancer nlb = NetworkLoadBalancer.Builder.create(this, "NearmadeNLB")
                .vpc(nearmadeVpc)
                .internetFacing(false) // Keep it strictly private!
                .vpcSubnets(SubnetSelection.builder().subnetType(SubnetType.PRIVATE_ISOLATED).build())
                .build();

        // 3. Create the PrivateLink Endpoint Service and attach the NLB to it
        VpcEndpointService endpointService = VpcEndpointService.Builder.create(this, "NearmadeEndpointService")
                .vpcEndpointServiceLoadBalancers(Arrays.asList(nlb))
                .acceptanceRequired(true) // Require manual approval for new connections 
                .build();
    }
}
