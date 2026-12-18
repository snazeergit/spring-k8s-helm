## Get Started
This is a simple `Spring Boot` application designed to be deployed using `Helm charts`.


1. Start the Spring Boot application.

    ```bash
    mvn spring-boot:run
    ```

2. Invoke the REST endpoint.

    ```bash
    curl --request GET http://localhost:8080/api/v1/welcome
    ```

3. Clean and build the project.

    ```bash
    mvn clean install
    ```

4. Build the Docker image.

    ```bash
    docker build -t welcome-app:1.0 .
    ```

5. Start Minikube and load the image.

    ```bash
    minikube start --driver=vfkit
    minikube image load welcome-app:1.0
    ```

6. Create a Helm chart.

    ```bash
    helm create spring-k8s-chart
    ```

7. Install the chart. `myapp-chart` is the release name; `spring-k8s-chart` is the chart path.

    ```bash
    helm install myapp-chart spring-k8s-chart
    ```

8. Get the service URL and store it in the `url` variable.

    ```bash
    url=$(minikube service myapp-chart-spring-k8s-chart --url)
    ```

9. Print the URL and call the endpoint.

    ```bash
    echo "${url}/api/v1/welcome"
    curl --request GET "${url}/api/v1/welcome"
    ```

10. Stop Minikube.

    ```bash
    minikube stop
    ```

### Note:    
When the help package generated we have changed few values in `values.yaml` such as
```yaml
replicaCount: 3

image:
  repository: welcome-app
  tag: "1.0"

service:
  type: NodePort
  port: 8080

# livenessProbe:
#   ...

# readinessProbe:
#   ...
```