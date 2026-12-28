# User stories to add to the board

The two bug issues are created automatically by the first push. Do not add them by hand.

## Required
**1. Browse categories**
As a shopper, I want to view categories and their products so that I can find games.
- [ ] GET /categories, GET /categories/{id}, GET /categories/{id}/products work
- [ ] A missing category returns 404

**2. Manage categories**
As an admin, I want to add, edit and delete categories so that the store stays current.
- [ ] POST returns 201, PUT returns 200, DELETE returns 204
- [ ] Only ADMIN can do these

**3. README and demo**
As a reviewer, I want a clear README and demo so that I can understand the project.
- [ ] Description, screenshots, one interesting piece of code
- [ ] Website ordering walkthrough and Insomnia requests ready (10 minutes)
- [ ] Ranked list of future features

## Optional
**4. Shopping cart**
As a logged-in user, I want my cart saved so that it is there next time I log in.
- [ ] GET /cart, POST /cart/products/{id}, DELETE /cart
- [ ] Adding the same product again raises the quantity by 1
- [ ] Bonus: PUT /cart/products/{id} changes the quantity of an item already in the cart

**5. User profile**
As a logged-in user, I want to view and update my profile.
- [ ] GET /profile and PUT /profile act only on the current user

**6. Checkout**
As a logged-in user, I want to turn my cart into an order.
- [ ] POST /orders saves the order and one line item per product
- [ ] The cart is empty afterwards
