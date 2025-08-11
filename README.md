
# Мое приложение user-service  
Реализация CRUD через Hibernate, PostgreSQL и тестирование с помощью JUnit 5 + Testcontainers.

---

## Стек технологий

| Категория       | Технология                       |
|-----------------|---------------------------------|
| ORM             | Hibernate ORM 6                 |
| СУБД            | PostgreSQL (Testcontainers)     |
| Язык            | Java 23                        |
| Сборщик         | Maven                          |
| Логирование     | SLF4J + Logback                |
| Тестирование    | JUnit 5, AssertJ, Testcontainers|

---

## Структура проекта

```
src/
├── main/
│   ├── java/org/example/model/        # Класс User
│   └── java/org/example/dao/          # UserDao и реализация
└── test/
    ├── java/org/example/dao/          # Интеграционные тесты DAO
    └── java/org/example/testutil/     # HibernateTestUtil (SessionFactory для тестов)
```

---

## Установка

Установите Docker Desktop и убедитесь, что он запущен (`docker ps`).

Клонируйте репозиторий:

```bash
git clone https://github.com/anton-username/user-dao-example.git
cd user-dao-example
```

Запустите тесты:

```bash
mvn test
```

---

## ✅ Функциональность

- `save(User)` — сохранение сущности  
- `findById(id)` — поиск по ID  
- `findAll()` — получение всех записей  
- `update(User)` — обновление пользователя  
- `delete(id)` — удаление по ID  

Все методы покрыты интеграционными тестами.

---

## 🧪 Тестирование

- PostgreSQL поднимается в изолированном контейнере  
- Hibernate автоматически создает/удаляет схему  
- Каждый тест работает с реальной БД  
- После завершения — контейнер останавливается и очищается  

---

## 📌 Примечания

- Для работы тестов требуется Docker  
- Логирование реализовано через SLF4J и Logback  
- Поля `createdAt` заполняются автоматически (`@CreationTimestamp`)
