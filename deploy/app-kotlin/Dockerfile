# Используем Gradle-образ для сборкиARG CI_IMAGE=gradle:8.7-jdk24
ARG RUNTIME_IMAGE=eclipse-temurin:17-jdk-alpine

# Stage 1: сборка
FROM gradle:8.7-jdk21 AS builder
ARG SRC_DIR=.
WORKDIR /app
COPY $SRC_DIR/build.gradle.kts $SRC_DIR/settings.gradle.kts ./
COPY $SRC_DIR/hangman/src ./src
RUN gradle build --no-daemon

# Stage 2: запуск
FROM $RUNTIME_IMAGE AS runner
USER 2000
ARG BUILDER_APP_DIR=/app
ARG APP_HOME=/app
WORKDIR $APP_HOME
COPY --from=builder $BUILDER_APP_DIR/hangman/build/libs/*.jar ./app.jar
ENV LOG_DIR=/var/tmp/app-logs
RUN mkdir -p "$LOG_DIR"
ENTRYPOINT ["java", "-jar", "app.jar"]
