
# Мое приложение user-service  
REST API для управления пользователями на базе Spring Boot и Spring Data JPA с использованием PostgreSQL и тестированием через JUnit 5 + Testcontainers.

---

## Стек технологий

| Категория    | Технология                       |
|--------------|---------------------------------|
| Backend      | Spring Boot 3 (Web, Data JPA, Validation)                 |
| СУБД         | PostgreSQL (Testcontainers)     |
| Язык         | Java 23                        |
| Сборщик      | Maven                          |
| Логирование  | SLF4J + Logback                |
| Тестирование | JUnit 5, AssertJ, Testcontainers|

---

## Структура проекта

```
user-service/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── org/
│   │   │       └── example/
│   │   │           ├── controller/           # REST-контроллеры
│   │   │           ├── dto/                  # DTO для запросов/ответов
│   │   │           ├── exception/            # Глобальные обработчики и кастомные исключения
│   │   │           ├── model/                # JPA-сущности
│   │   │           ├── repository/           # Spring Data JPA репозитории
│   │   │           ├── service/               # Сервисный слой
│   │   │           ├── validation/            # Кастомные аннотации и валидаторы
│   │   │           └── UserServiceApplication.java  # Класс запуска Spring Boot
│   │   └── resources/
│   │       └── application.properties        # Конфигурация приложения
│   └── test/
│       ├── java/
│       │   └── org/
│       │       └── example/
│       │           ├── controller/           # Тесты контроллеров (MockMvc и т.п.)
│       │           ├── repository/           # Тесты репозиториев
│       │           ├── service/               # Юнит-тесты сервисов
│       │           ├── validation/            # Тесты валидаторов
│       │           └── UserServiceApplicationTests.java  # Общие тесты приложения
│       └── resources/                         # Ресурсы для тестов (если есть)                       
└── 

```

---

