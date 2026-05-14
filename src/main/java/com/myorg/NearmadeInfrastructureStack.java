package com.myorg;

import java.util.Arrays;

import software.amazon.awscdk.Stack;
import software.amazon.awscdk.StackProps;
import software.amazon.awscdk.services.ec2.SubnetConfiguration;
import software.amazon.awscdk.services.ec2.SubnetType;
import software.amazon.awscdk.services.ec2.Vpc;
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
    }
}
