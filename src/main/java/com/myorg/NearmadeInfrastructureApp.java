package com.myorg;

import software.amazon.awscdk.App;
import software.amazon.awscdk.StackProps;

public class NearmadeInfrastructureApp {
    public static void main(final String[] args) {
        App app = new App();

        // The raw Infrastructure
        new NearmadeInfrastructureStack(app, "NearmadeInfrastructureStack", StackProps.builder()
                .build());

        // The Pipeline Orchestrator
        new NearmadePipelineStack(app, "NearmadePipelineStack", StackProps.builder()
                .build());

        app.synth();
    }
}
