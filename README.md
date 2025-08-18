Spring Security dependency:
1. It automatically creates a login page for us
2. Default username is user
3. Default password will be printed on the console:
   ex: Using generated security password: fc91e79a-6876-448d-9965-33dd15a4091b
4. CSRF - cross site request forgery
    Using session ID an unauthorized request can be made 
5. To handle it, with every request, we need to submit a token
6. GET is the safest method
7. By default, spring security implements CSRF on put, post and delete but not get
8. Using servlet request we can get the value for attribute _csrf
9. If we need to send a post request we also need to send a header 'X-CSRF-TOKEN'
10. Only then spring will allow the request.
11. We can also achieve this by restricting access to same site
12. We can add a property server.servlet.session.cookie.same-site=strict
13. So far we have used default configuration given by spring
14. We can also create a custom configuration class to override the spring defaults
15. Refer SecurityConfig class which has @Configuration annotation along with
    @EnableWebSecurity annotation, by adding this we can define bean method of 
    return type SecurityFilterChain, this accepts a HttpSecurity instance to
    build
16. To disable CSRF token there are 2 approaches:
    A. using lambda
    B. without using lambda
17. Authentication provider - Database (DAO)

Summary till here:
1. Verify user from database
2. To do this, we need to change the Auth provide to user Dao
3. For this we need a implement UserDetailsService interface and 
   implement loadUserByUsername
4. Add a User Repo for this with JPA to connect to users table
5. Create a User principal which implements UserDetails interface
6. Mainly implement getAuthorities, getPassword and getUsername


Bcrypt:
1. It can be to user to encode passwords for security
2. BCryptPasswordEncoder instance can be used to set the strength


JSON web tokens (JWT) -
1. Let's say we want to send a request to hello
2. To do this we want to supply username and password and login
3. Once the user logs in we want to create a new JWT token
4. Refer login method in UserController and generateToken of JwtService
5. In this example we are using HS256 and expiry of 3 minutes
6. We need a secret key for this which we can generate
7. For convenience and understanding, we are sending the token in the response
8. Now for any subsequent api calls, we need to use this token to access APIs
9. We can pass it as Authorization Bearer token
10. On server side we have to validate the token
11. This can be done by adding a filter before in the SecurityConfig - addFilterBefore
12. In this we can pass the object of our custom JwtFilter
13. This class should extend OncePerRequestFilter
14. Override doFilterInternal method
15. In this method we can write the logic to extract the username and validate the token
16. 