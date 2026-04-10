FROM clojure:temurin-21-tools-deps-bookworm-slim
WORKDIR /app
RUN apt-get update && apt-get install -y entr && rm -rf /var/lib/apt/lists/*
COPY deps.edn .
RUN clojure -P
COPY src ./src
EXPOSE 3000
CMD ["sh", "-c", "find src -name '*.clj' | entr -rn clojure -M:run"]
