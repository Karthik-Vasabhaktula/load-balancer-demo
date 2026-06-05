FROM eclipse-temurin:21-jdk-alpine

WORKDIR /app

COPY server.java .

RUN javac server.java

EXPOSE 7070

CMD ["java", "Server"]