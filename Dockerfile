FROM maven:3.8.8-eclipse-temurin-11
WORKDIR /opt/lab
COPY . .
RUN mvn -q -DskipTests package
EXPOSE 8080
ENV APP_PROFILE=legacy-insecure
CMD ["mvn", "tomcat7:run"]
