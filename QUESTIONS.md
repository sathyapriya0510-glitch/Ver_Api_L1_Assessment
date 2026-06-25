# Questions

Answer each question in your own words. Aim for three to eight sentences per answer —
enough to show that you understand the concept, not so much that you are restating a
textbook entry. We are looking for clarity of thinking, not exhaustive coverage.

---

## Java & Object-Oriented Design

**1.** The `Auditable` abstract class in this codebase uses `@MappedSuperclass`. Explain
what this annotation tells JPA, and describe what would happen to the database schema if
you removed it. Why is it better to put `createdAt` and `updatedAt` in a shared abstract
class rather than adding those fields directly to `Transaction` and `Account` separately?

<<<<<<< HEAD
    @MappedSuperclass tells JPA that the fields in the parent class should be included in the child entity tables. If we remove it, those fields will not be mapped properly to the database. Using a shared Auditable class avoids code duplication and keeps audit-related fields in one place.
=======
>>>>>>> 5e00c1d10cfc540618f38a799c694eca111b2bd1


**2.** `TransactionService` is defined as a Java interface, with `TransactionServiceImpl`
as its only implementation. A new engineer on the team asks: "Why bother with the interface
if there's only one implementation? Isn't it just extra boilerplate?" How do you respond?
Give at least one concrete scenario where the interface pays off.

<<<<<<< HEAD
    Even if there is only one implementation now, the interface makes the code more flexible and easier to maintain. It also helps with testing because we can mock the interface. If another implementation is needed in the future, we can add it without changing the code that uses the service.
=======
>>>>>>> 5e00c1d10cfc540618f38a799c694eca111b2bd1


**3.** `Category` is modelled as an enum rather than a plain `String` field on
`Transaction`. What does storing it as `@Enumerated(EnumType.STRING)` in the database
actually produce in the table? What would go wrong if a future developer added a new
category value to the enum but forgot to handle database migration?

<<<<<<< HEAD
    With EnumType.STRING, values like FOOD or TRANSPORT are stored as text in the database. This makes the data easier to read. If a new category is added but not handled properly in the application, some reports or calculations may not work as expected.

=======
>>>>>>> 5e00c1d10cfc540618f38a799c694eca111b2bd1


**4.** `BudgetCalculator` is a `final` class with a private constructor and a single
static method. What pattern is this, and why is it appropriate for this specific utility?
In your implementation, what data structure did you use as an intermediate step before
building the final sorted map, and why?

<<<<<<< HEAD
    This is a utility class pattern. Since BudgetCalculator only contains helper logic and does not need an object instance, making it final with a private constructor is appropriate. I used a Map to group category totals and then stored the sorted result in a LinkedHashMap.
=======

>>>>>>> 5e00c1d10cfc540618f38a799c694eca111b2bd1

---

## Spring Boot & REST API Design

**5.** The original `POST /api/transactions` endpoint returned a `ResponseEntity<Transaction>`
rather than a `ResponseEntity<TransactionResponse>`. Explain specifically what was wrong
with this. What does a DTO (data transfer object) protect against, and what risks does
returning an entity directly introduce?

<<<<<<< HEAD
    Returning the entity directly exposes the database model to API consumers. A DTO allows us to control exactly what data is returned. This makes the API safer and prevents future entity changes from affecting clients.
=======

>>>>>>> 5e00c1d10cfc540618f38a799c694eca111b2bd1

**6.** When a `POST` request arrives at `TransactionController`, describe the complete
journey from HTTP request to database insert. Name each layer the request passes through,
what each layer is responsible for, and what would happen if the `@Valid` annotation were
removed from the method parameter.

<<<<<<< HEAD
    The request first reaches the Controller, then goes to the Service layer, and finally to the Repository which saves the data in the database. The controller handles validation, the service contains business logic, and the repository interacts with the database. Without @Valid, invalid request data could be accepted.
=======

>>>>>>> 5e00c1d10cfc540618f38a799c694eca111b2bd1

**7.** Spring Boot uses `@RestController`, `@Service`, and `@Repository` as stereotype
annotations. They all ultimately do the same thing (register a bean). Why does Spring
provide three different annotations instead of one? What does the distinction communicate
to a developer reading the code?

<<<<<<< HEAD
    All three create Spring beans, but they represent different responsibilities. @RestController is for handling API requests, @Service is for business logic, and @Repository is for database operations. This makes the code easier to understand and organize.
=======

>>>>>>> 5e00c1d10cfc540618f38a799c694eca111b2bd1

**8.** The `GET /api/transactions/monthly-spend` endpoint accepts `year` and `month` as
query parameters. What HTTP status code should this endpoint return if `month=13` is
passed? Who is responsible for validating it — the controller, the service, or Spring
itself — and how would you implement that validation?

<<<<<<< HEAD
    It should return HTTP 400 Bad Request because month 13 is not valid. Validation can be done in the controller using annotations such as @Min(1) and @Max(12) so invalid values are rejected before reaching the service.
=======
>>>>>>> 5e00c1d10cfc540618f38a799c694eca111b2bd1


---

## Data Access & SQL

**9.** `TransactionRepository` extends `JpaRepository<Transaction, Long>`. Spring Data JPA
can generate a query from a method named `findByAccountId`. Explain the mechanism behind
this — what is Spring doing at startup to turn that method name into SQL? When would you
write a `@Query` annotation instead of relying on derived query methods?

<<<<<<< HEAD
    Spring Data JPA reads method names like findByAccountId and automatically creates the query at startup. I would use @Query when the query becomes more complex or requires joins and custom conditions.
=======

>>>>>>> 5e00c1d10cfc540618f38a799c694eca111b2bd1

**10.** `calculateMonthlySpend` had a bug in the date boundary comparison. Describe the
bug in plain language — what was the incorrect behaviour, what caused it at the code level,
and what kind of test input reliably exposes this class of off-by-one error? Why is this
type of bug particularly common in date/time logic?

<<<<<<< HEAD
    The bug was that transactions on the boundary dates were excluded from the monthly calculation. This happened because strict date comparisons were used. Testing with transactions on the first or last day of the month easily reveals this type of issue.
=======

>>>>>>> 5e00c1d10cfc540618f38a799c694eca111b2bd1

**11.** The application uses H2 in-memory for development. Describe exactly what you
would change to point this application at a PostgreSQL database in production. Be specific:
which files, which properties, and which Maven dependency. What is the risk of using
`spring.jpa.hibernate.ddl-auto=create-drop` in production?

<<<<<<< HEAD
    To use PostgreSQL, I would add the PostgreSQL dependency in pom.xml and update the datasource URL, username, and password in application.properties. Using ddl-auto=create-drop in production is risky because it can delete existing tables and data.
=======

>>>>>>> 5e00c1d10cfc540618f38a799c694eca111b2bd1

---

## Testing

**12.** `TransactionServiceTest` uses `@Mock` on `TransactionRepository` and
`@InjectMocks` on `TransactionServiceImpl`. Explain what Mockito is doing here. What is
the repository being replaced with, and what does the test actually verify? What category
of bug can this test suite catch — and what category can it not?

<<<<<<< HEAD
    Mockito replaces the real repository with a mock object. This allows the service to be tested without connecting to a real database. These tests can catch business logic issues but cannot detect database configuration or JPA mapping problems.
=======

>>>>>>> 5e00c1d10cfc540618f38a799c694eca111b2bd1

**13.** A teammate argues that because the service tests cover all the logic, there is no
need to write controller tests. Do you agree? Describe one specific type of bug that a
controller-level test (using `MockMvc`) would catch that the service tests in this project
would miss entirely.

<<<<<<< HEAD
    I do not fully agree. Controller tests can catch issues such as incorrect API mappings, validation failures, or wrong HTTP status codes. These issues would not be found by service-level tests.
=======

>>>>>>> 5e00c1d10cfc540618f38a799c694eca111b2bd1

**14.** Looking at the tests you wrote in `TransactionCandidateTest.java`: what was the
first test you wrote, and why did you choose to start there? What does the order in which
you wrote tests tell you about how you approached the problem?

<<<<<<< HEAD
    The first test I focused on was the monthly spend calculation because the assessment specifically mentioned problems with that feature. I wanted to verify the reported issue first before working on the other incomplete implementations.
=======

>>>>>>> 5e00c1d10cfc540618f38a799c694eca111b2bd1

---

## AI & Modern Engineering

**15.** Describe how you used AI tools during this project. For at least two specific
examples: what did you prompt the tool with, what did it return, and what did you change
or reject? Identify one place where the AI output was immediately trustworthy and one
place where it required meaningful scrutiny before you used it.
<<<<<<< HEAD

    I used ChatGPT to help review the codebase, understand incomplete implementations, and identify useful test scenarios. I verified the suggestions before applying them because AI can sometimes make assumptions that do not match the actual project requirements.
=======
>>>>>>> 5e00c1d10cfc540618f38a799c694eca111b2bd1
