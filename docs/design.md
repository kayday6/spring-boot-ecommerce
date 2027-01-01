Customer Management - Functional Requirements

What actions should a customer be able to perform?
1. Create an account using their email and a password.
2. Two customers cannot register with the same email.
3. Login with the email and password
4. Browse and view products
5. Add products to a cart
6. Remove items from the cart
7. Change the number of items in a cart
8. Purchase items

How should the system interact with the customer?
1. The system should allow a customer to create an account, 
and then store the customer's information, along with a unique customer id.
2. The system should authenticate the customer's login using the
customer's email and password.
3. The system should allow the customer to view products and add them
to the customer's cart.
4. If the customer logs out, the items should stay in the cart
5. The system should allow the customer to purchase products, and modify
the product database when the purchase is complete.
6. The system will update the quantity of the item in stock. 
7. They system should create a record of the purchase

Customer Management - Data Requirements
1. Customer ID (primary key, system generated) - needed to identify customers
2. Customer First Name
3. Customer Last Name
4. Customer Email
5. Customer Password (user generated, stored as a hashed password) - needed to log in and authenticate customers

Cart Management - Data Requirements
1. Customer cart (primary and foreign key is customer_id) - for persisting cart information, even when customer is logged out

Cart Management - Business Rules
1. If a customer requests a zero quantity of an item, the application deletes that item from the cart.
2. The customer cannot request a negative quantity of items.
3. CartService is responsible for enforcing quantity rules
4. Adding products to a cart does not reduce inventory
5. They system checks inventory when items are added to a cart, and then again when the customer purchases the products.
6. When adding a product already present in cart, the system adds that product to those already in the cart. 
7. The number of products in the cart must not exceed inventory; if inventory is insufficient, the cart remains unchanged
8. If the inventory is insufficient, the purchase is rejected and an exception results
9. Inventory reduces only when a purchase is completed
10. Cart creation - system uses lazy initialization to create cart when a customer adds items for the first time.
11. When a customer adds an item to the cart, the system must validate the request before persisting any changes, including the creation of a cart.
12. If adding the product fails, neither the cart nor its contents be modified.

CartService
1. Finds customer by authenticated ID
2. Retrieves existing cart, or creates one if it doesn't already exist
3. Retrieves product using ProductService


CartItem
1. customer_id and product_id as a composite PK
2. Associates inventory product with a particular cart
3. Records the quantity of each product


Future enhancements
1. Timed inventory reservation of cart items.
2. Purchase - creates a record of the purchase, updates inventory 