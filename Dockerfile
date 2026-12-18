FROM amazoncorretto:17
WORKDIR /app
COPY target/spring-k8s-helm.jar /app
EXPOSE 8080
ENTRYPOINT ["java","-jar", "spring-k8s-helm.jar"]