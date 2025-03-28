# Use OpenJDK 21 with a lightweight Alpine Linux as the base image
FROM openjdk:21-jdk-slim

# Label to specify the author of the container image
LABEL "org.opencontainers.image.authors"="prudhviraj729@gmail.com"

# Copy the built JAR file from the target directory into the container
COPY target/loans_svc-0.0.1-SNAPSHOT.jar loans_svc-0.0.1-SNAPSHOT.jar

EXPOSE 8090:8090

# Set the entry point to execute the application using Java
ENTRYPOINT ["java", "-jar", "loans_svc-0.0.1-SNAPSHOT.jar"]