# ThreadBoost

ThreadBoost is a Spring Boot project that demonstrates concurrency optimization in Java by comparing blocking vs asynchronous processing using a custom `ThreadPoolTaskExecutor`. It features real-time monitoring using Spring Actuator, Micrometer, and can be visualized using Prometheus & Grafana.

---

## Features

- Compare Blocking vs Async request handling  
- Custom ThreadPoolTaskExecutor configuration  
- Metrics exposed via Spring Boot Actuator  
- Latency measurements with Micrometer  
- Easily integrable with Prometheus & Grafana for visualization  
- Fully runnable with Maven and Java 21  

---

##  Why This Project Matters

In high-traffic applications, naive synchronous processing can lead to:

* Thread starvation
* High latency
* Resource underutilization

ThreadBoost shows how a well-configured thread pool and asynchronous processing dramatically improve throughput and responsiveness, and how to measure it systematically.

---

## Architecture
```
Client → Spring Boot App
         ├── /blocking (Synchronous API)
         ├── /non-blocking (Async API using ThreadPool)
         ├── Micrometer Metrics
         └── Actuator Endpoints
                  ⇩
           Prometheus (Scraping)
                  ⇩
           Grafana Dashboard
```

---

## Project Structure
```
threadBoost/
├── src/
│   ├── main/
│   │   ├── java/com/example/demo/
│   │   │   ├── config/
│   │   │   │   └── AsyncConfig.java
│   │   │   ├── service/
│   │   │   │   ├── BlockingService.java
│   │   │   │   ├── AsyncService.java
│   │   │   │   └── FileIOService.java
│   │   │   ├── controller/
│   │   │   │   └── ThreadBoostController.java
│   │   │   └── DemoApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       └── java/com/example/demo/
│           └── DemoApplicationTests.java
├── pom.xml
├── README.md
└── .gitignore
```

---

## Setup & Run

### Requirements

* Java 21
* Maven 3.8+
* Docker + Prometheus + Grafana for monitoring

### Build & Run
```bash
git clone https://github.com/Sahitha-chunduri/ThreadBoost.git
cd ThreadBoost
mvn clean install
mvn spring-boot:run
```

The app will run on:
```
http://localhost:8080
```

---

## Endpoints

| Endpoint | Description |
|----------|-------------|
| `/blocking` | Synchronous execution |
| `/non-blocking` | Async execution using thread pool |
| `/file/blocking` | Blocking file I/O |
| `/file/async` | Async file I/O |
| `/actuator/health` | Health check endpoint |
| `/actuator/metrics` | Metrics endpoint |
| `/actuator/prometheus` | Prometheus metrics |

---

## Metrics & Monitoring

### Actuator Endpoints

Metrics are exposed via:
```
http://localhost:8080/actuator/metrics
```

Prometheus metrics are exposed at:
```
http://localhost:8080/actuator/prometheus
```

### What You Can Monitor

You can scrape this with Prometheus and build dashboards in Grafana to visualize:

✔ **Latency** - Response times for blocking vs async endpoints  
✔ **Thread pool active threads** - Current active threads in executor  
✔ **Queue size** - Tasks waiting in queue  
✔ **Completed tasks** - Total tasks processed  
✔ **Throughput** - Requests per second  

---

## Example Prometheus Queries

Use these in Prometheus or Grafana:

**Average latency for blocking endpoint:**
```promql
rate(threadboost_blocking_latency_seconds_sum[1m]) /
rate(threadboost_blocking_latency_seconds_count[1m])
```

**Active threads in custom executor:**
```promql
executor_active{name="threadBoostExecutor"}
```

**Queue size:**
```promql
executor_queue_remaining{name="threadBoostExecutor"}
```

**Completed tasks:**
```promql
executor_completed{name="threadBoostExecutor"}
```

---

## Docker Setup 

### Prometheus Configuration

Create `prometheus.yml`:
```yaml
global:
  scrape_interval: 15s

scrape_configs:
  - job_name: 'spring-boot-app'
    metrics_path: '/actuator/prometheus'
    static_configs:
      - targets: ['host.docker.internal:8080']
```

### Docker Compose

Create `docker-compose.yml`:
```yaml
version: '3.8'

services:
  prometheus:
    image: prom/prometheus:latest
    ports:
      - "9090:9090"
    volumes:
      - ./prometheus.yml:/etc/prometheus/prometheus.yml
    command:
      - '--config.file=/etc/prometheus/prometheus.yml'

  grafana:
    image: grafana/grafana:latest
    ports:
      - "3000:3000"
    environment:
      - GF_SECURITY_ADMIN_PASSWORD=admin
    depends_on:
      - prometheus
```

Run with:
```bash
docker-compose up -d
```

Access:
- Prometheus: http://localhost:9090
- Grafana: http://localhost:3000 (admin/admin)

---

## Testing

### Load Testing with Apache Bench

Test blocking endpoint:
```bash
ab -n 1000 -c 10 http://localhost:8080/blocking
```

Test async endpoint:
```bash
ab -n 1000 -c 10 http://localhost:8080/non-blocking
```

### Expected Results

- **Blocking**: Higher latency, thread saturation
- **Async**: Lower latency, better resource utilization

---

## Technologies Used

- **Java 21** - Programming language
- **Spring Boot 3.5.10-SNAPSHOT** - Application framework
- **Spring Web** - REST API
- **Spring Actuator** - Metrics & monitoring
- **Micrometer** - Metrics instrumentation
- **Prometheus** - Metrics collection
- **Grafana** - Visualization
- **Maven** - Build tool

---
