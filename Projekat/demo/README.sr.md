# Prodavnica mobilnih telefona – RESTful web servis

Backend REST API za upravljanje prodavnicom mobilnih telefona: proizvodi, kupci, adrese, narudžbine i plaćanja.
Izrađen u **Javi 17**, **Spring Boot 3.0**, **Spring Data JPA**, **MySQL** i **Maven**, sa višeslojnom arhitekturom
(Controller → Service → Repository).

Projekat je rađen u okviru predmeta *Programski jezici*. Kompletan rad (na srpskom) je u
[`docs/Seminarski_rad_REST_servis.pdf`](docs/Seminarski_rad_REST_servis.pdf). Glavni opis (na engleskom) je u [README.md](README.md).

## Pokretanje

1. Instaliraj JDK 17, Maven i MySQL.
2. Napravi praznu bazu: `CREATE DATABASE prodavnica;`
3. Proveri podatke za konekciju u `src/main/resources/application.properties`.
4. Pokreni: `mvn spring-boot:run`
5. API radi na `http://localhost:8080`. Tabele Hibernate pravi automatski.

## Šta projekat pokazuje

- REST endpointi (GET, POST, PATCH, DELETE) za adrese, kupce, proizvode i narudžbine
- Slojevita arhitektura i DTO objekti
- Rad sa MySQL bazom preko JPA/Hibernate (relacije 1:N i N:M)
- Vraćanje količine na stanje pri otkazivanju narudžbine
- Logovanje i nit koja 5 sekundi nakon pokretanja ispisuje statuse narudžbina
- Testiranje u Postman-u
