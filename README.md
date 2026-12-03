# Jenkins Basics Exercise -- Solutions

The final [`Jenkinsfile`](Jenkinsfile) and [`Dockerfile`](Dockerfile), after exercise 8. The exercises are in the [`main`](https://github.com/DBramC/Jenkins-Basics-DevOps) branch.

**To run it in your fork**, change `dbramc` in the `Jenkinsfile` and the URL in the `LABEL` of the `Dockerfile`.

## Notes

* **Exercise 4:** `CMD` runs `app.jar`, *not* `target/demo-0.0.1-SNAPSHOT.jar`, because `COPY` renames the file inside the image.
* **Exercise 6:** For a Webhook, replace `pollSCM` with:
  ```groovy
  githubPush()
  ```
* **Exercise 7:** The tag before you replace it with the git commit:
  ```groovy
  sh 'docker build -t $IMAGE:$BUILD_NUMBER .'
  ```
* **Exercise 8:** Jenkins creates `GHCR_USR` and `GHCR_PSW` from `GHCR = credentials('ghcr-token')`.
