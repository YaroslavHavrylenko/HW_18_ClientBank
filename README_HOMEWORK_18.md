# HW 18 ClientBank

Виконано за завданням:

- додано DTO для сутностей `Customer`, `Account`, `Employer`;
- для кожної сутності створено `Request` та `Response` DTO;
- пароль користувача зберігається в сутності, але не повертається у `CustomerResponse`;
- додано поле телефону для `Customer`;
- додано валідацію DTO:
  - `CustomerRequest`: вік від 18 років, імʼя від 2 символів, email і phone через regex;
  - `AccountRequest`: баланс без заборони на відʼємне значення;
  - `EmployerRequest`: назва і адреса від 3 символів;
- додано шар `Facade` між контролерами та сервісами;
- підключено `ModelMapper`;
- підключено і використано Spring Data JPA repositories;
- додано `createdDate` і `lastModifiedDate` в `AbstractEntity`;
- увімкнено JPA Auditing через `@EnableJpaAuditing`;
- додано пагінацію для `GET /customers`;
- використано Lombok у сутностях для getter/setter/toString/equals/hashCode;
- оновлено `data.sql` під нові поля `password` і `phone`.

## Основні REST endpoints

### Отримати користувачів з пагінацією

```http
GET /customers?page=0&size=10
```

За замовчуванням:

```http
GET /customers
```

повертає перші 10 записів.

### Створити користувача

```http
POST /customers
Content-Type: application/json

{
  "name": "Ivan Petrenko",
  "email": "ivan.petrenko@example.com",
  "age": 30,
  "password": "secret123",
  "phone": "+380671234567"
}
```

У відповіді пароль не повертається.

### Створити рахунок користувачу

```http
POST /customers/1/accounts
Content-Type: application/json

{
  "currency": "EUR",
  "balance": 0
}
```

### Створити роботодавця

```http
POST /employers
Content-Type: application/json

{
  "name": "New Company LLC",
  "address": "Kyiv, Main Street 1"
}
```

## UI

```text
http://localhost:9000/ui/customers
http://localhost:9000/ui/employers
```

## H2 Console

```text
http://localhost:9000/h2-console
```

JDBC URL:

```text
jdbc:h2:mem:clientbankdb
```
