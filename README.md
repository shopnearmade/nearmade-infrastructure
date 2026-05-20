# AWS Infrastructure & CI/CD Pipeline

## Overview

This repository contains AWS infrastructure architecture built using the **AWS Cloud Development Kit (CDK)** in **Java**. 

It demonstrates modern Infrastructure as Code (IaC) principles, automated deployments, and secure networking. This infrastructure is designed to host backend services (like APIs or microservices) securely in the cloud.

### Architecture Highlights

1. **Automated CI/CD Pipeline (AWS CodePipeline)**
   * CI/CD pipeline that automatically triggers upon new commits to the `main` branch.
   * Uses AWS CodeBuild and Maven to compile the Java CDK application.
   * Automatically deploys infrastructure changes to a `Beta` stage environment safely.

2. **Highly Available Virtual Private Cloud (VPC)**
   * cross 2 Availability Zones for high availability 
   * Contains a `PublicLobby` subnet tier 
   * Contains a `PrivateVault` isolated subnet tier for secure, backend resources disconnected from the public internet.

3. **AWS PrivateLink Integration**
   * AWS VPC Endpoint Service

### Technology Stack
* **Language:** Java 17
* **Build Tool:** Apache Maven
* **Cloud Provider:** Amazon Web Services (AWS)
* **Infrastructure as Code:** AWS CDK (Cloud Development Kit)
* **CI/CD:** AWS CodePipeline, AWS CodeBuild

## Installation Instructions

To deploy this infrastructure to your own AWS environment:
1. **Java 17** and **Apache Maven**
2. **Node.js** (required for the AWS CDK CLI)
3. **AWS CLI**  
4. The **AWS CDK CLI** installed globally (`npm install -g aws-cdk`).

Clone the repository and install dependencies:
```bash
git clone https://github.com/shopnearmade/nearmade-infrastructure.git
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
