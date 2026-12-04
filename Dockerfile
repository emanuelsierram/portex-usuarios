FROM eclipse-temurin:17-jdk-alpine AS build
WORKDIR /app

COPY . .
RUN sed -i 's/\r$//' gradlew \
    && chmod +x ./gradlew \
    && ./gradlew bootJar -x test \
    && jar_path="$(find build/libs -maxdepth 1 -type f -name '*.jar' ! -name '*-plain.jar' -print -quit)" \
    && test -n "$jar_path" \
    && cp "$jar_path" /app/app.jar

FROM eclipse-temurin:17-jre-alpine
WORKDIR /app

COPY --from=build /app/app.jar app.jar

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
