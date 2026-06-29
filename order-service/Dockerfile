# Стадия сборки (использует JDK)
FROM eclipse-temurin:21-jdk-jammy AS build
WORKDIR /workspace

# копируются только Gradle и build-файлы, без исходников
COPY gradlew gradlew
COPY gradle gradle
COPY settings.gradle.kts build.gradle.kts ./
COPY common/build.gradle.kts common/build.gradle.kts
COPY order-service/build.gradle.kts order-service/build.gradle.kts
COPY notification-service/build.gradle.kts notification-service/build.gradle.kts

# даем права контейнеру на исполнение gradlew и скачиваем зависимости
RUN chmod +x gradlew && ./gradlew --no-daemon :order-service:dependencies

# копируем исходный код
COPY common/src common/src
COPY order-service/src order-service/src

# собирает Spring Boot jar
RUN ./gradlew --no-daemon :order-service:bootJar

# Стадия runtime (использует JRE)
FROM eclipse-temurin:21-jre-jammy
WORKDIR /app

# Создаём отдельного системного пользователя spring (приложение не должно запускаться от root. Если в приложении будет уязвимость, процесс внутри контейнера будет иметь меньше прав)
RUN groupadd --system spring && useradd --system --gid spring spring

# Берём готовый jar из первой стадии и копируем его во вторую стадию
# В итоговый образ не попадают: Gradle cache; исходники; build.gradle; JDK; временные build-файлы.
COPY --from=build /workspace/order-service/build/libs/*.jar app.jar

# приложение запускается от пользователя spring
USER spring:spring
EXPOSE 8080
# Команда запуска контейнера. Когда контейнер стартует, Docker выполняет: java -jar /app/app.jar
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
