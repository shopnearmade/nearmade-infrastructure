package com.myorg;

import java.util.List;

import software.amazon.awscdk.Stack;
import software.amazon.awscdk.StackProps;
import software.amazon.awscdk.pipelines.CodePipeline;
import software.amazon.awscdk.pipelines.CodePipelineSource;
import software.amazon.awscdk.pipelines.ShellStep;
import software.constructs.Construct;

public class NearmadePipelineStack extends Stack {
    
    public NearmadePipelineStack(final Construct scope, final String id, final StackProps props) {
        super(scope, id, props);

        
        CodePipeline pipeline = CodePipeline.Builder.create(this, "NearmadePipeline")
                .pipelineName("NearmadeInfrastructurePipeline")
                
            
                .synth(ShellStep.Builder.create("Synth")
                        .input(CodePipelineSource.gitHub("shopnearmade/nearmade-infrastructure", "main"))
                        
                         
                        .commands(List.of(
                                "mvn package",      // Compile the Java code
                                "npx cdk synth"     // Translate it to AWS infrastructure blueprints
                        ))
                        .build())
                .build();

        // deploy VPC Blueprint into a "Beta" environment
        pipeline.addStage(new NearmadeInfrastructureStage(this, "Beta", null));
    }
}