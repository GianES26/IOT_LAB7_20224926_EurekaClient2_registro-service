FROM openjdk:17
EXPOSE 8080
COPY "target/registro-service-0.0.1-SNAPSHOT.jar" /tmp
WORKDIR /tmp
ENTRYPOINT ["java","-jar","registro-service-0.0.1-SNAPSHOT.jar", "--eureka.client.service-url.defaultZone=http://eureka-server:8761/eureka"]
