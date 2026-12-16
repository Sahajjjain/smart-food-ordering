# Smart Food Ordering System

A Spring Boot REST assignment demonstrating Spring Core dependency injection. Food data is held in Java classes for this exercise.

## Run

Install Java 17 or later and Maven 3.6.3 or later. Open this folder in IntelliJ IDEA as a Maven project, or run:

```bash
mvn spring-boot:run
```

Open http://localhost:8080/food/default in your browser. Stop the server with Ctrl+C.

## Endpoints

| GET path | Result |
| --- | --- |
| /food/default | Primary vegetarian service |
| /food/veg | Vegetarian dish |
| /food/nonveg | Non-vegetarian dish |
| /food/recommendation | Available default dish, falling back to non-vegetarian |

Example response

```json
{"foodType":"Vegetarian","foodName":"Paneer Butter Masala","price":220,"availability":"Available"}
```

## Understand the flow

Browser -> FoodController -> FoodRecommendationService -> FoodService implementation -> JSON response.

- @Component registers the two food services.
- @Primary makes the vegetarian implementation the default when Spring injects a FoodService without a qualifier.
- @Qualifier selects the named implementation.
- @Autowired marks constructor injection.
- @Lazy on the non-vegetarian component and injection point defers creation until it is used.
- @ComponentScan identifies the package to scan.
- @RestController and @GetMapping expose the GET endpoints.

## Test

Run `mvn test` to exercise all four endpoints. The first Maven build needs internet access to download dependencies.
