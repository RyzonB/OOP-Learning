Modularity: I applied the Dependency Inversion Principle in `ProductService.java`, whose only storage dependency is the `ProductRepository` interface (its `repository` field and constructor parameter), so storage now lives behind the four methods in `repository/ProductRepository.java` and the service holds no collection of its own.

Testability: because `ProductService` and `ProductController` now receive their collaborators through constructors instead of creating an `ArrayList` internally or having a private `@Autowired` field set by reflection, a test can write `new ProductService(fakeRepository)` and control exactly which products the service sees, with no Spring context started.

Swap test: moving to a database would mean adding one new class such as `JdbcProductRepository implements ProductRepository` and removing `InMemoryProductRepository.java`, while `ProductService.java`, `ProductController.java` and every HTTP endpoint would change by zero lines.
