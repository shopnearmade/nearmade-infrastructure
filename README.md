# AWS Enterprise Infrastructure & CI/CD Pipeline

## Overview

This repository contains a professional-grade AWS infrastructure architecture built using the **AWS Cloud Development Kit (CDK)** in **Java**. 

It demonstrates modern Infrastructure as Code (IaC) principles, automated deployments, and secure networking. This infrastructure is designed to host backend services (like APIs or microservices) securely in the cloud.

### Architecture Highlights

1. **Automated CI/CD Pipeline (AWS CodePipeline)**
   * A self-mutating CI/CD pipeline that automatically triggers upon new commits to the `main` branch.
   * Uses AWS CodeBuild and Maven to compile the Java CDK application.
   * Automatically deploys infrastructure changes to a `Beta` stage environment safely.

2. **Highly Available Virtual Private Cloud (VPC)**
   * Spans across 2 Availability Zones for high availability and fault tolerance.
   * Contains a `PublicLobby` subnet tier for internet-facing resources.
   * Contains a `PrivateVault` isolated subnet tier for secure, backend resources disconnected from the public internet.

3. **AWS PrivateLink Integration**
   * Features an internal **Network Load Balancer (NLB)** deployed strictly within the private subnets.
   * Exposes services securely via an **AWS VPC Endpoint Service** (PrivateLink).
   * Configured to require manual acceptance for cross-account or cross-VPC connections to maintain strict security boundaries.

### Technology Stack
* **Language:** Java 17
* **Build Tool:** Apache Maven
* **Cloud Provider:** Amazon Web Services (AWS)
* **Infrastructure as Code:** AWS CDK (Cloud Development Kit)
* **CI/CD:** AWS CodePipeline, AWS CodeBuild

## Installation Instructions

To deploy this infrastructure to your own AWS environment, ensure you have the following installed:
1. **Java 17** and **Apache Maven**
2. **Node.js** (required for the AWS CDK CLI)
3. The **AWS CLI** configured with administrator credentials for your target AWS account.
4. The **AWS CDK CLI** installed globally (`npm install -g aws-cdk`).

Clone the repository and install dependencies:
```bash
git clone https://github.com/yourusername/nearmade-infrastructure.git
cd nearmade-infrastructure
mvn clean install
```

## Usage Instructions

Before deploying, you must bootstrap your AWS environment and provide a GitHub token for the CodePipeline to access your source code.

1. **Bootstrap the environment:**
   ```bash
   cdk bootstrap
   ```
2. **Add GitHub Secret:** Create a plaintext secret in AWS Secrets Manager named `github-token` containing a Personal Access Token with repository permissions.
3. **Deploy the Pipeline:**
   ```bash
   cdk deploy NearmadePipelineStack
   ```
Once the pipeline is deployed, it will automatically synthesize the `NearmadeInfrastructureStack` and deploy the VPC, Subnets, and PrivateLink infrastructure into a "Beta" stage. Future updates to the infrastructure simply require pushing Java code to the `main` branch of this repository.
