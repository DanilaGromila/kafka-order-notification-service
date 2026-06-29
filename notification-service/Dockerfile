FROM eclipse-temurin:21-jdk-jammy AS build
WORKDIR /workspace

COPY gradlew gradlew
COPY gradle gradle
COPY settings.gradle.kts build.gradle.kts ./
COPY common/build.gradle.kts common/build.gradle.kts
COPY order-service/build.gradle.kts order-service/build.gradle.kts
COPY notification-service/build.gradle.kts notification-service/build.gradle.kts

RUN chmod +x gradlew && ./gradlew --no-daemon :notification-service:dependencies

COPY common/src common/src
COPY notification-service/src notification-service/src

RUN ./gradlew --no-daemon :notification-service:bootJar

FROM eclipse-temurin:21-jre-jammy
WORKDIR /app

RUN groupadd --system spring && useradd --system --gid spring spring

COPY --from=build /workspace/notification-service/build/libs/*.jar app.jar

USER spring:spring
EXPOSE 8081
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
