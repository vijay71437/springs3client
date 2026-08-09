# Spring Boot S3 Demo

A basic Spring Boot application that integrates with Amazon S3 using the AWS SDK for Java 2.x.

This project demonstrates:

* Connecting a Spring Boot application to Amazon S3
* Configuring AWS credentials using environment variables
* Uploading files to S3
* Downloading files from S3
* Using AWS `S3Client`
* Using IAM credentials for local development

## Tech Stack

* Java 21
* Spring Boot
* Maven
* AWS SDK for Java 2.x
* Amazon S3

## Project Structure

```text
src/main/java/com/example/springs3
├── config
│   └── S3config.java
├── controller
│   └── S3Controller.java
├── services
│   └── S3Service.java
└── Springs3Application.java
```

## AWS S3 Setup

### 1. Create an S3 Bucket

Create an S3 bucket in AWS.

Example:

```text
vijay-springboot-s3-demo
```

The bucket region used by this project is:

```text
ap-south-2
```

If you use another region, update:

```properties
aws.region=YOUR_AWS_REGION
```

### 2. Create AWS Credentials

Create an IAM user or use appropriate AWS credentials with permissions to access your S3 bucket.

The application requires permissions for operations such as:

```text
s3:PutObject
s3:GetObject
```

Do not commit AWS credentials to Git.

## Environment Variables

The application expects the following environment variables:

```text
AWS_ACCESS_KEY
AWS_SECRET_KEY
```

### macOS / Linux

Set them in your terminal:

```bash
export AWS_ACCESS_KEY="your-access-key"
export AWS_SECRET_KEY="your-secret-key"
```

Verify:

```bash
echo $AWS_ACCESS_KEY
echo $AWS_SECRET_KEY
```

### Windows PowerShell

```powershell
$env:AWS_ACCESS_KEY="your-access-key"
$env:AWS_SECRET_KEY="your-secret-key"
```

## Application Configuration

The `application.properties` file should contain references to environment variables rather than actual AWS credentials:

```properties
spring.application.name=springs3
server.port=8080

aws.region=ap-south-2
aws.s3.bucket-name=vijay-springboot-s3-demo

aws.access-key=${AWS_ACCESS_KEY}
aws.secret-key=${AWS_SECRET_KEY}
```

Never put the actual AWS access key or secret key in this file.

## Run the Application

Clone the repository:

```bash
git clone YOUR_REPOSITORY_URL
```

Go to the project directory:

```bash
cd springs3
```

Set your AWS environment variables:

```bash
export AWS_ACCESS_KEY="your-access-key"
export AWS_SECRET_KEY="your-secret-key"
```

Start the application:

```bash
mvn spring-boot:run
```

The application will start on:

```text
http://localhost:8080
```

## Upload File

### Endpoint

```http
POST /s3/upload
```

Example:

```text
POST http://localhost:8080/s3/upload
```

Using Postman:

1. Select `POST`
2. Enter:

```text
http://localhost:8080/s3/upload
```

3. Select **Body → form-data**
4. Add:

```text
Key: file
Type: File
Value: <select-file>
```

Example response:

```text
Uploaded successfully: test.txt
```

The file will be available in the configured S3 bucket.

## Download File

### Endpoint

```http
GET /s3/download/{fileName}
```

Example:

```text
GET http://localhost:8080/s3/download/test.txt
```

The application retrieves the file from S3 and returns it to the client.

## AWS Credentials Flow

```text
Environment Variables
        |
        | AWS_ACCESS_KEY
        | AWS_SECRET_KEY
        ↓
application.properties
        |
        ↓
S3Config
        |
        ↓
AwsBasicCredentials
        |
        ↓
StaticCredentialsProvider
        |
        ↓
S3Client
        |
        ↓
Amazon S3
```

## Security

Never commit:

```text
AWS Access Key
AWS Secret Access Key
```

to Git.

The application uses:

```properties
aws.access-key=${AWS_ACCESS_KEY}
aws.secret-key=${AWS_SECRET_KEY}
```

so credentials remain outside the source code.

If credentials are accidentally committed, revoke/rotate them immediately in AWS.

## Future Improvements

Possible improvements for this project:

* List files from S3
* Delete files from S3
* Generate pre-signed URLs
* Upload large files using multipart upload
* Stream large files instead of loading them into memory
* Add file type validation
* Add file size validation
* Add exception handling
* Add unit and integration tests
* Use IAM roles when deploying to EC2
* Move secrets to AWS Secrets Manager or another secret-management solution
