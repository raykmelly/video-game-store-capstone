# Capstone 3 Plan: Video Game Store API

Due: Thursday, December 31, 2026. Required work comes first.

## Status on December 28
| Area | State in the code |
|---|---|
| CategoriesController and CategoryService | Stubs, return null |
| Product search bug and update bug | Open (not yet reproduced) |
| Shopping cart | Stubs |
| Profile controller, checkout | Not created |
| Tests | One starter repository test |

## Schedule
| Day | Goal |
|---|---|
| Mon 28 | Repo, board, Insomnia collection (version 2), both bugs with tests |
| Tue 29 | Phase 1: categories, all six endpoints |
| Wed 30 | Shopping cart (optional), README screenshots |
| Thu 31 | Test from the website, finish README, rehearse demo |

Profile and checkout start only if everything above is done.

## Layers
```mermaid
flowchart LR
  W[Website] --> C
  I[Insomnia] --> C
  C[Controller<br/>routes, status codes, security] --> S[Service<br/>business logic] --> R[Repository<br/>Spring Data JPA] --> D[(MySQL videogamestore)]
```

## Database
```mermaid
erDiagram
  users ||--|| profiles : has
  users ||--o{ orders : places
  users ||--o{ shopping_cart : fills
  orders ||--|{ order_line_items : contains
  products ||--o{ order_line_items : "sold as"
  products ||--o{ shopping_cart : "added as"
  categories ||--o{ products : groups
```

## A secured request (example: create a category)
```mermaid
sequenceDiagram
  participant I as Insomnia
  participant A as API security
  participant C as CategoriesController
  participant S as CategoryService
  participant D as Database
  I->>A: POST /login
  A-->>I: JWT token
  I->>A: POST /categories with token
  A->>C: allowed only for ADMIN
  C->>S: create(category)
  S->>D: save
  D-->>C: saved category
  C-->>I: 201 Created
```

## Class examples to follow
| Need | Where to look |
|---|---|
| Constructor injection, controller to service to repository | northwind-traders-springboot: CategoryController, CategoryService |
| 404 when not found | northwind-traders-springboot: getCategoryById |
| 201 Created, 204 No Content | demo-backend: CandidateController, InternshipController |
| Service test with mocks | demo-backend: InternshipServiceTest |
| Repository test | demo-backend: InternshipRepositoryTest, and ProductRepositoryTest here |
| Controller test | demo-backend: InternshipControllerTest |
| Admin-only endpoints | ProductsController in this project |

## Workflow
One branch per story. Commit each meaningful piece of work. Put `Closes #<issue number>` in the commit or pull request that finishes a story.
