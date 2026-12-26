FROM eclipse-temurin:27-jdk AS build
WORKDIR /workspace
COPY gradlew build.gradle settings.gradle ./
COPY gradle/ gradle/
COPY src/ src/
RUN ./gradlew --no-daemon test bootJar

FROM eclipse-temurin:27-jre
WORKDIR /app
RUN useradd --system --no-create-home --uid 10001 app
COPY --from=build /workspace/build/libs/*.jar app.jar
USER 10001
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
