# 🛡️ Sistema de Controle de Rebeldes

API desenvolvida em Spring Boot para gerenciamento de rebeldes, denúncias, trocas de itens e relatórios estatísticos.

---

## 🚀 Tecnologias utilizadas

- Java 17+
- Spring Boot
- Maven
- JPA / Hibernate
- H2 ou PostgreSQL
- Insomnia (para testes)

---

## ▶️ Como rodar o projeto na sua máquina

### 1️⃣ Clonar o projeto

```bash
git clone URL_DO_REPOSITORIO
```

### 2️⃣ Entrar na pasta

```bash
cd nome-do-projeto
```

### 3️⃣ Rodar com Maven

```bash
mvn spring-boot:run
```

ou rodar pela IDE (IntelliJ).

---

## 🌐 A API roda em:

```
http://localhost:8080
```

---

# 📌 Endpoints

## 👤 Criar rebelde

POST `/rebeldes`

Exemplo de body:

```json
{
  "nome": "Luke",
  "idade": 25,
  "genero": "MASCULINO",
  "localizacao": {
    "latitude": 123.4,
    "longitude": 567.8,
    "nomeGalaxia": "Andromeda"
  },
  "inventario": {
    "arma": 1,
    "municao": 10,
    "agua": 5,
    "comida": 3
  }
}
```

---

## 🚨 Denunciar rebelde

POST `/rebeldes/{denuncianteId}/denunciar/{denunciadoId}`

Após 3 denúncias o rebelde vira traidor.

---

## 🔄 Troca de itens

POST `/rebeldes/troca`

A troca só acontece se os pontos forem equivalentes.

Valores:

- Arma = 4
- Munição = 3
- Água = 2
- Comida = 1

---

## 📊 Relatório

GET `/rebeldes/relatorio`

Retorna:

- Percentual de traidores
- Percentual de rebeldes
- Média de recursos
- Pontos perdidos por traição

---

# 🧠 Regras de Negócio

- Traidores não podem trocar.
- Trocas devem ter valores equivalentes.
- Após 3 denúncias, rebelde vira traidor.
- Recursos de traidores são considerados perdidos.

---

# 👨‍💻 Autor

Adriano Lima