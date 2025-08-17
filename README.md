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