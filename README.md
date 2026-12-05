# Spring 6 Web Application

[![Maven Build](https://github.com/dboeckli/spring-6-webapp/actions/workflows/maven-build.yml/badge.svg)](https://github.com/dboeckli/spring-6-webapp/actions/workflows/maven-build.yml)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](LICENSE)
[![Quality Gate Status](https://sonarcloud.io/api/project_badges/measure?project=dboeckli_spring-6-webapp&metric=alert_status)](https://sonarcloud.io/summary/new_code?id=dboeckli_spring-6-webapp)
[![Coverage](https://sonarcloud.io/api/project_badges/measure?project=dboeckli_spring-6-webapp&metric=coverage)](https://sonarcloud.io/summary/new_code?id=dboeckli_spring-6-webapp)
[![Maintainability Rating](https://sonarcloud.io/api/project_badges/measure?project=dboeckli_spring-6-webapp&metric=sqale_rating)](https://sonarcloud.io/summary/new_code?id=dboeckli_spring-6-webapp)
[![Reliability Rating](https://sonarcloud.io/api/project_badges/measure?project=dboeckli_spring-6-webapp&metric=reliability_rating)](https://sonarcloud.io/summary/new_code?id=dboeckli_spring-6-webapp)
[![Security Rating](https://sonarcloud.io/api/project_badges/measure?project=dboeckli_spring-6-webapp&metric=security_rating)](https://sonarcloud.io/summary/new_code?id=dboeckli_spring-6-webapp)

## Overview

This project is a Spring Boot 4 web application. It serves as a template or starting point for building web applications using the Spring Framework

## Architecture Overview

```mermaid
graph LR
    Client(["💻 Browser"])

    subgraph WebApp ["spring-6-webapp (Spring Boot 4)"]
        MVC["Spring MVC + Thymeleaf UI\n:8080 / NodePort 30080"]
        Service["Business Layer"]
        Repository["Spring Data JPA"]
    end

    subgraph Database ["Database"]
        H2[("H2\nIn-Memory")]
    end

    Client <-->|"HTTP"| MVC
    MVC --> Service
    Service --> Repository
    Repository <--> H2
```

## Prerequisites

- Java 25
- Maven Wrapper (included)

## Available Endpoints via browser

The application provides two main endpoints:
- `http://localhost:8080/authors` - Displays information about authors
- `http://localhost:8080/books` - Displays information about books

- `http://localhost:30080/authors` - Displays information about authors
- `http://localhost:30080/books` - Displays information about books
- `http://localhost:8080/h2-console` - h2 console

## Deployment with Helm

Be aware that we are using a different namespace here (not default).

To run maven filtering for destination target/helm

```bash
mvn clean install -DskipTests 
```

Go to the directory where the tgz file has been created after 'mvn install'

```powershell
cd target/helm/repo
```

unpack

```powershell
$file = Get-ChildItem -Filter spring-6-webapp-chart-*.tgz | Select-Object -First 1
tar -xvf $file.Name
```

install

```powershell
$APPLICATION_NAME = Get-ChildItem -Directory | Where-Object { $_.LastWriteTime -ge $file.LastWriteTime } | Select-Object -ExpandProperty Name
helm upgrade --install $APPLICATION_NAME ./$APPLICATION_NAME --namespace spring-6-webapp --create-namespace --wait --timeout 8m --debug --render-subchart-notes
```

show logs

```powershell
kubectl get pods -l app.kubernetes.io/name=$APPLICATION_NAME -n spring-6-webapp
```

replace $POD with pods from the command above

```powershell
kubectl logs $POD -n spring-6-webapp --all-containers
```

test

```powershell
helm test $APPLICATION_NAME --namespace spring-6-webapp --logs
```

uninstall

```powershell
helm uninstall $APPLICATION_NAME --namespace spring-6-webapp
```

delete all

```powershell
kubectl delete all --all -n spring-6-webapp
```

The actuator health endpoint is reachable via the NodePort while the app is deployed:

```powershell
curl http://localhost:30080/actuator/health
```

## Sandbox

Development in an isolated Docker sandbox via [opencode-sandbox-kit](https://codeberg.org/dboeckli/opencode-sandbox-kit).
Prerequisites: `sbx` CLI, secrets (`sbx secret set github` + `sbx secret set github-maven`), IntelliJ-MCP registration
(`sbx mcp add idea --url http://localhost:64342/stream --skip-ssrf-check`).

Allow the kit sources (GitHub / Codeberg, without cloning):

```powershell
sbx settings set kit.allowedSources --% "[\"docker.io/\",\"github.com/dboeckli/\",\"codeberg.org/dboeckli/\"]"
```

```powershell
sbx run docker.io/domboeckli/sbx-opencode:latest `
    --skills=off `
    --static-mcp idea,k8s,docker `
    . `
    "C:\development\maven-repo:ro"
```

