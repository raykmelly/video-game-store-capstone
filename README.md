# Video Game Store API

Spring Boot and MySQL REST API behind a video game web store. Year Up Capstone 3.

## Features
- Search products by category, price and subcategory
- Browse categories and their products
- Admin can add, edit and delete categories
- Bug fix: search no longer shows only featured products
- Bug fix: updating a product now saves the stock

## Run it
1. Run `database/create_database_videogamestore.sql` in MySQL Workbench.
2. Set `DB_USERNAME` and `DB_PASSWORD` if yours differ from the defaults.
3. Start `ECommerceApplication`, then open the website.

## Screenshots
![Website](docs/website.png)
![Create category, 201](docs/create-category.png)
![Unit tests passing](docs/tests-passing.png)

## Interesting code
Updating a category returns an `Optional`, so a missing ID becomes a 404.

```java
public Optional<Category> updateCategory(int id, Category category)
{
    if (!categoryRepository.existsById(id))
    {
        return Optional.empty();
    }
    category.setCategoryId(id);
    return Optional.of(categoryRepository.save(category));
}
```

## Future features
1. Shopping cart
2. Checkout
3. User profile

## Planning
See [docs/PLAN.md](docs/PLAN.md).
