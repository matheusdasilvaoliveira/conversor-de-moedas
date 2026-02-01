# 💱 Conversor de Moedas

Projeto de um **conversor de moedas**, onde o usuário pode selecionar uma conversão específica e informar um valor para obter o resultado da conversão em tempo real.

A ideia do projeto é praticar conceitos básicos de programação, consumo de APIs e organização de código.



## 🪙 Formato da Conversão

```
<moedaEntrada> => <moedaSaida>
```

---

## 🧠 Funcionalidades

- Selecionar a **moeda de origem**
- Selecionar a **moeda de destino**
- Informar o **valor a ser convertido**
- Exibir o **valor convertido**
- Utilizar taxas de câmbio atualizadas via API

---

## 🌍 Moedas suportadas (exemplo)

- BRL (Real Brasileiro)
- USD (Dólar Americano)
- EUR (Euro)
- GBP (Libra Esterlina)
- JPY (Iene Japonês)

> Novas moedas podem ser adicionadas facilmente.

---

## 🔧 Tecnologias utilizadas

> Ajuste essa lista de acordo com o que você estiver usando 👇

- Linguagem: **JavaScript / TypeScript**
- Ambiente: **Node.js** ou **Frontend Web**
- API de câmbio:  
  - [ExchangeRate API]  
  - ou qualquer outra API pública de taxas de câmbio
- Versionamento: **Git & GitHub**

---

## 🔁 Como funciona a conversão

1. O usuário escolhe a moeda de entrada (ex: `USD`)
2. Escolhe a moeda de saída (ex: `BRL`)
3. Informa um valor (ex: `10`)
4. O sistema:
   - Consulta a API de câmbio
   - Obtém a taxa de conversão
   - Calcula o valor final

📌 Exemplo:

USD => BRL
10 USD → 49.80 BRL

