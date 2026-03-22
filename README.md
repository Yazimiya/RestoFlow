# RestoFlow — Система автоматизации ресторана

Курсовой проект по дисциплине «Архитектура программных систем».

---

## Описание

**RestoFlow** — микросервисная система для управления заказами, меню и складом ресторана.

---

## Архитектура

| Сервис | Порт | База данных |
|--------|------|-------------|
| Order Service | 8081 | PostgreSQL |
| Menu Service | 8082 | MongoDB |
| Inventory Service | 8083 | PostgreSQL |
| Notification Service | 8084 | Redis |
| Analytics Service | 8085 | PostgreSQL |

---

## Технологический стек

- **Язык:** Java 17
- **Фреймворк:** Spring Boot 3.5.12
- **Базы данных:** PostgreSQL, MongoDB, Redis
- **Сборка:** Maven
- **Контейнеризация:** Docker, Docker Compose

---

## Как запустить

### Требования:
- Java 17+
- Maven 3.8+
- Docker и Docker Compose

### Запуск:

```bash
# Клонировать репозиторий
git clone https://github.com/Yazimiya/RestoFlow.git
cd resto-flow

# Запустить все сервисы
docker-compose up --build