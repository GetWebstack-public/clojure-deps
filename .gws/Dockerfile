FROM clojure:tools-deps-alpine AS build
WORKDIR /app
COPY deps.edn build.clj .
RUN clojure -P
COPY src ./src
RUN clojure -T:build uber

FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
COPY --from=build /app/target/app.jar app.jar
EXPOSE 3000
CMD ["java", "-jar", "app.jar"]
