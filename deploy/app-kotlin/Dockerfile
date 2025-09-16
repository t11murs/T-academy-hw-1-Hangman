# Используем Gradle-образ для сборкиARG CI_IMAGE=gradle:8.7-jdk21
ARG RUNTIME_IMAGE=eclipse-temurin:24-jdk-alpine

# Stage 1: сборка
FROM gradle:9.0-jdk24 AS builder
ARG SRC_DIR=.
WORKDIR /app
COPY $SRC_DIR/settings.gradle.kts ./
COPY $SRC_DIR/hangman/build.gradle.kts ./hangman/build.gradle.kts
COPY $SRC_DIR/hangman/src ./hangman/src/
WORKDIR /app/hangman
RUN gradle build --no-daemon

RUN echo "Listing /app/"
RUN ls -la /app/hangman/build/classes/kotlin/
RUN ls -la /app/hangman/build/libs/

# Stage 2: запуск
FROM $RUNTIME_IMAGE AS runner
USER 2000
ARG BUILDER_APP_DIR=/app/hangman
ARG APP_HOME=/app
WORKDIR $APP_HOME

COPY --from=builder /app/hangman/build/libs/*.jar ./hangman.jar
ENV LOG_DIR=/var/tmp/app-logs
RUN mkdir -p "$LOG_DIR"

# Диагностика
RUN echo "Current structure"
RUN ls -la
RUN ls -la ./*.jar
RUN ls -la ./
RUN unzip -l hangman.jar | grep -i "MainKt"

# Запуск
ENTRYPOINT ["java", "-jar", "hangman.jar"]
