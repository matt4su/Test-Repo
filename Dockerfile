FROM gradle:jdk17-focal as build
ARG REPO_URL
ENV REPO_URL=$REPO_URL
USER root
RUN mkdir -p /app
WORKDIR /app
COPY . /app/
RUN gradle build --no-daemon --console plain

FROM eclipse-temurin:17-jre-ubi9-minimal
WORKDIR /app
COPY --from=build /app/build/libs/users-service-0.0.1-SNAPSHOT.jar /app/app.jar
COPY --from=build /app/start.sh /app/start.sh
RUN sh -c 'touch /app.jar'
VOLUME ["/app"]

ENTRYPOINT ["/app/start.sh"]