service
-------
-> User-Service - registering a user
-> Auth-Service - login part - internally it communicates with user-service to get the user.
                   we have a find by name controller in User-Service
->Order-Service - internally calls Product-Service
->product-Service - have a static data which it returns
->Gateway - entry point - validates the token
-> Eureka-Server

endpoints
---------
/auth/login - login
/users/register - register
/users/getAllUsers - all users - protected
/orders/ - order --> internally calls products /products/getProduct - protected