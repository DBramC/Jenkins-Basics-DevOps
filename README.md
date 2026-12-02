# Jenkins Basics Exercise -- DevOps

Welcome to the **Jenkins Basics Exercise**. Follow the steps below to practice writing a `Jenkinsfile` using a Spring Boot web application.

**Please do not copy paste code, write it so you will learn it**

## Prerequisites & Setup

1. **Docker:** Install [Docker](https://docs.docker.com/get-docker/).

2. **Jenkins:** Have a running [Jenkins](https://www.jenkins.io/doc/book/installing/) server. It can be on a VM, in a Docker container or installed locally.

3. **SSH Key:** Have an [SSH key](https://docs.github.com/en/authentication/connecting-to-github-with-ssh) configured in your GitHub account.

4. **Access Token:** Have a token ready for the registry where you will push your Docker images.
   * **GitHub Container Registry (`ghcr.io`):** This is the registry we use in this exercise. Create a GitHub [personal access token (classic)](https://github.com/settings/tokens) with the `write:packages` scope.
   * **Docker Hub:** If you prefer Docker Hub, create a [Docker Hub access token](https://docs.docker.com/security/access-tokens/) with *Read & Write* permissions instead.
   * Save the token in a file named `.ghcr_token` in the root of the repository. Git and Docker already ignore this file (see `.gitignore` and `.dockerignore`), so **do not** rename it.
   * Log in to the registry using the following command (for Docker Hub, remove `ghcr.io`):
     ```bash
     cat .ghcr_token | docker login ghcr.io -u <your-github-username> --password-stdin
     ```
