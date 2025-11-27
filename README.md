# Projeto: Grafo de Rotas entre Cidades (Java)

### 🎯 Descrição do Projeto
Este projeto implementa um **grafo não direcionado com pesos**, desenvolvido em Java, como parte do Trabalho Individual da disciplina **Estrutura de Dados**.

O grafo representa rotas entre cidades, permitindo visualizar conexões e calcular o **menor caminho** entre dois pontos utilizando o algoritmo de **Dijkstra**.

---

## ✔ Funcionalidades Implementadas

### 🟩 Requisitos Mínimos
- Representação do grafo por **lista de adjacência**
- Adicionar vértice
- Adicionar aresta (não direcionada)
- Remover vértice
- Remover aresta
- Exibir o grafo
- Caso de uso demonstrativo: **Mapa de rotas entre cidades**

### 🟦 Funcionalidade Avançada 
- Algoritmo **Dijkstra** implementado
- Exibe:
  - Caminho mínimo entre duas cidades
  - Distância total percorrida

---

## 📂 Estrutura do Projeto

src/
├── Graph.java
├── DijkstraResult.java
└── Main.java
examples/
└── cidades.txt
video/
└── (opcional: vídeo explicativo)

yaml
Copiar código

---

## 🚀 Como Executar

### Compilar:
javac src/*.java

shell
Copiar código

### Executar:
java -cp src Main

yaml
Copiar código

---

## 📄 Exemplo de Saída

=== GRAFO ===
A -> B(5), C(7)
B -> A(5), D(3)
C -> A(7), D(4)
D -> B(3), C(4), E(6)
E -> D(6)

== Caminho mínimo A → E ==
Distância total: 14
Caminho: [A, C, D, E]

yaml
Copiar código

---

## 🎥 Vídeo Demonstrativo
Link do vídeo: *(adicione aqui o link do YouTube)*  

---

## 👤 Autor
**Rodofo Dheymison Ferreira Silva**

Disciplina: Estrutura de Dados  
Professor: Anderson Soares  
Ano: 2025

---

## 📜 Licença
Este projeto está licenciado sob a licença **MIT**.  
(c) 2025 - **Rodofo Dheymison Ferreira Silva**
