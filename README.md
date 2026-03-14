# 🌦️ API Clima

API Clima é um projeto desenvolvido em **Java** que consome dados da **WeatherAPI** para obter **informações climáticas em tempo real de qualquer cidade**.

O objetivo do projeto é demonstrar como integrar uma aplicação Java com uma **API externa de clima**, permitindo consultar temperatura, condições meteorológicas e outras informações atualizadas.

---

## 🚀 Funcionalidades

* 🌍 Consulta do clima em **qualquer cidade do mundo**
* 🌡️ Temperatura atual
* ☁️ Condição do clima (ex: ensolarado, nublado, chuva)
* 📡 Consumo de dados **em tempo real via API**
* 🔑 Autenticação utilizando **API Key**

A WeatherAPI fornece dados meteorológicos globais com informações como **temperatura, sensação térmica, vento e condições climáticas atuais** através de endpoints REST. ([WeatherAPI][1])

---

## 🛠️ Tecnologias utilizadas

* ☕ Java
* 🌐 HTTP Client
* 📦 JSON parsing
* ☁️ WeatherAPI

---

## 📦 Como executar o projeto

### 1️⃣ Clonar o repositório

```bash
git clone https://github.com/deividandrade/api-clima.git
cd api-clima
```

---

### 2️⃣ Criar uma API Key

1. Acesse:
   [https://www.weatherapi.com/](https://www.weatherapi.com/)

2. Crie uma conta gratuita.

3. Copie sua **API Key**.

A API utiliza a chave como parâmetro nas requisições para autenticação. ([WeatherAPI][1])

---

### 3️⃣ Configurar a API Key

No código do projeto, adicione sua chave:

```java
String API_KEY = "SUA_API_KEY";
```

---

### 4️⃣ Executar o projeto

Compile e execute:

```bash
javac Main.java
java Main
```

---

## 📡 Exemplo de requisição da API

Endpoint utilizado para obter o clima atual:

```
https://api.weatherapi.com/v1/current.json?key=API_KEY&q=CIDADE
```

Exemplo:

```
https://api.weatherapi.com/v1/current.json?key=API_KEY&q=London
```

Exemplo de resposta simplificada:

```
{
  "location": {
    "name": "London",
    "country": "UK"
  },
  "current": {
    "temp_c": 18,
    "condition": {
      "text": "Partly cloudy"
    }
  }
}
```

## 👨‍💻 Autor

Desenvolvido por **Deivid Andrade**

