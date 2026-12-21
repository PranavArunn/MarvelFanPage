# Deadpool & Wolverine Fan Page

A themed fan site built with Spring Boot and Thymeleaf. Visitors can register, log in against a database, and see a protected fan page about Deadpool and Wolverine. It is styled in Deadpool red and Wolverine yellow on a dark background.

> Made by Pranav Arun

<img width="568" height="354" alt="image" src="https://github.com/user-attachments/assets/9fbdf1e6-a504-476f-8243-a25b06d5ac41" />
<img width="508" height="179" alt="image" src="https://github.com/user-attachments/assets/a081b762-e625-4efd-829d-323ced61700f" />
<img width="332" height="241" alt="image" src="https://github.com/user-attachments/assets/91189b0f-3a08-4fa6-853c-78d5bc452450" />
<img width="668" height="376" alt="image" src="https://github.com/user-attachments/assets/c64664d9-3141-4ec5-8674-0f28a3174cdf" />


## Features

- Registration with server-side validation (username length, password length, matching passwords, duplicate usernames)
- Passwords hashed with BCrypt, never stored as plain text
- Login checked against an H2 database, with one generic error message so usernames can't be guessed
- Session-based access: `/fan` redirects to the login page unless you are logged in
- Logout as a POST request that invalidates the session
- Fan page content loaded from Java lists and rendered with `th:each`
- Responsive, themed CSS built on CSS variables

## Tech Stack

- Java 17
- Spring Boot (Spring Web MVC, Spring Data JPA, Validation)
- Thymeleaf
- H2 database (file-based)
- Spring Security Crypto (BCrypt only, not full Spring Security)
- Maven
- HTML and CSS

## Pages

| URL | Description |
|-----|-------------|
| `/` | Home page with a link to log in |
| `/register` | Create an account |
| `/login` | Log in with a registered account |
| `/fan` | Fan page, only available when logged in |
| `/h2-console` | H2 database console, for development only |

## How to Run

1. Clone the repository:
   ```
   git clone <your-repo-url>
   cd marvel-fan-page
   ```
2. Open the project in IntelliJ IDEA and let Maven download the dependencies.
3. Run `MarvelfanApplication`.
4. Open [http://localhost:9098](http://localhost:9098).

To run from the command line instead:

```
./mvnw spring-boot:run
```

On Windows, use `mvnw.cmd spring-boot:run`.

You need JDK 17 or newer installed.

### Database

The app uses a file-based H2 database stored in the `data/` folder, so registered users survive restarts. This folder is listed in `.gitignore` and is created automatically on first run.

To inspect it, open `http://localhost:9098/h2-console` and use:

- JDBC URL: `jdbc:h2:file:./data/marvelfan`
- User: `sa`
- Password: (empty)

## Project Structure

```
src/main/java/com/example/marvelfan
├── MarvelfanApplication.java
├── controller   HomeController, RegisterController, FanController
├── entity       User
├── model        LoginForm, RegisterForm
└── repository   UserRepository

src/main/resources
├── templates    home.html, login.html, register.html, fan.html
├── static/css   style.css
└── application.properties
```

## What I Learned

- Binding forms to Java objects with `th:object` and `th:field`, and validating them with `@Valid` and `BindingResult`
- Why passwords must be hashed, and how BCrypt checks a raw password against a stored hash
- Using Spring Data JPA, where a repository method like `findByUsername` is written from its name alone
- Protecting a page with the session, and why logout should be a POST request
- Looping over data in templates with `th:each`
- Using CSS variables to keep a color theme in one place

## Possible Improvements

- Use full Spring Security for authentication and authorization
- Add user roles and a profile page
- Move from H2 to PostgreSQL or MySQL
- Add more characters and a gallery to the fan page

## Credit

Made by Pranav Arun. Deadpool and Wolverine are Marvel characters, and this is an unofficial fan project.
