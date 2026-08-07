# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project overview

`gedemvc` is a Spring Boot 4.1.0 (Java 17) REST API learning/scaffold project. It exposes a `HomeController` with a mix of hardcoded demo endpoints (Home/People) and a real CRUD slice backed by PostgreSQL (Product). API docs are generated via springdoc-openapi.

## Common commands

Run these from the repo root (Windows: use `mvnw.cmd`; Bash/Git Bash: use `./mvnw`).

```
mvnw.cmd clean compile              # compile
mvnw.cmd test                       # run all tests (uses H2 in-memory DB, see below)
mvnw.cmd test -Dtest=HomeControllerTest                       # run a single test class
mvnw.cmd test -Dtest=HomeControllerTest#getHome_returnsHardcodedHomeWithOnePerson  # run a single test method
mvnw.cmd spring-boot:run             # run the app locally (needs Postgres, see below)
mvnw.cmd clean package               # build the jar (target/*.jar)
```

Swagger/OpenAPI UI is available at `/swagger-ui.html` when the app is running (springdoc-openapi-starter-webmvc-ui).

## Running locally

The app's default datasource (`src/main/resources/application.yaml`) points at Postgres on `localhost:5432` (db `app_db`, user `spring_user`). Use `docker-compose.yaml` to start a matching Postgres container plus the app itself:

```
docker compose up --build
```

Datasource settings are overridable via env vars: `SPRING_DATASOURCE_URL`, `SPRING_DATASOURCE_USERNAME`, `SPRING_DATASOURCE_PASSWORD`, `SPRING_JPA_HIBERNATE_DDL_AUTO`.

Tests do **not** need Postgres running — `src/test/resources/application.yaml` overrides the datasource to an in-memory H2 instance in PostgreSQL compatibility mode (`MODE=PostgreSQL`) with `ddl-auto: create-drop`.

## Architecture

Standard layered Spring MVC structure under `com.gedespace.gedemvc`:

- `controllers/` — `@RestController`s. Currently a single `HomeController` mounted at `/home`, documented with springdoc `@Operation`/`@ApiResponse` annotations for Swagger.
- `services/` + `services/impl/` — interface (`ProductService`) and implementation (`ProductServiceImpl`) split. Controllers depend on the interface; implementations are `@Service` beans wired via field `@Autowired`.
- `repository/` — Spring Data JPA repositories (`ProductRepository extends JpaRepository`).
- `entity/` — JPA `@Entity` classes (`Product`), built with Lombok (`@Data`, `@Builder`, `@NoArgsConstructor`, `@AllArgsConstructor`).
- `dto/` — request/response wrapper objects returned by controllers (`HomeDto`, `PeopleDto`, `ProductDto`). `ProductDto` uses Lombok `@Data`/`@Builder`; `HomeDto`/`PeopleDto` use hand-written getters/setters.
- `models/` — plain domain objects not backed by JPA (`Home`, `People`), annotated with springdoc `@Schema` for API doc examples. These are distinct from `entity/`, which are the persisted JPA types.

Note the naming split: `models/` = non-persisted demo domain objects; `entity/` = JPA-persisted types; `dto/` = the objects actually serialized over the wire by controllers (a DTO typically wraps a model or entity).

Endpoints currently on `HomeController` (`/home`):
- `GET /home` and `GET /home/people` — return hardcoded/derived `Home`/`People` data, not backed by a database.
- `POST /home/people/insert` — echoes submitted `People` back wrapped in a `Home`.
- `POST /home/save`, `GET /home/products`, `GET /home/products/delete` — real CRUD against the `Product` table via `ProductService` → `ProductRepository`.

## Testing conventions

- Controller tests use `@WebMvcTest(HomeController.class)` with `MockMvc` and `@MockitoBean` to stub `ProductService` (see `HomeControllerTest`).
- Service tests use plain Mockito (`@ExtendWith(MockitoExtension.class)`, `@Mock`/`@InjectMocks`) rather than a Spring context (see `ProductServiceImplTest`).
- `GedemvcApplicationTests` is a full `@SpringBootTest` context-load smoke test — this one does hit the H2 datasource.
