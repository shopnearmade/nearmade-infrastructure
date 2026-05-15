package com.myorg;

import software.amazon.awscdk.Stage;
import software.amazon.awscdk.StageProps;
import software.constructs.Construct;

public class NearmadeInfrastructureStage extends Stage {

    public NearmadeInfrastructureStage(final Construct scope, final String id, final StageProps props) {
        super(scope, id, props);

        // We place your VPC blueprint inside this stage
        new NearmadeInfrastructureStack(this, "NearmadeInfrastructureStack");
    }
}
