# PayFlow API

API REST de gestion de paiements et commandes.

## Stack
- Java 25 / Spring Boot 4
- PostgreSQL
- Spring Security + JWT
- Docker

## Endpoints

### Auth
- POST /api/auth/register
- POST /api/auth/login

### Customers
- GET /api/customers
- GET /api/customers/{id}
- POST /api/customers
- PUT /api/customers/{id}
- DELETE /api/customers/{id}

### Products
- GET /api/products
- GET /api/products/{id}
- POST /api/products
- PUT /api/products/{id}
- DELETE /api/products/{id}

### Orders
- GET /api/orders
- GET /api/orders/{id}
- GET /api/orders/{id}/products
- POST /api/orders
- PUT /api/orders/{id}
- DELETE /api/orders/{id}
- POST /api/orders/{id}/pay
- POST /api/orders/{id}/cancel

## Lancer avec Docker

```bash
docker compose up
```

## Variables d'environnement requises
Crée un fichier `.env` à la racine :
```
POSTGRES_PASSWORD=yourpassword
JWT_SECRET=your-secret-key
JWT_EXPIRATION=86400000
DATASOURCE_URL=yourpostgresdblink
```