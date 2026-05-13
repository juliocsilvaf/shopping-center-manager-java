# 🛍️ Gerenciador de Lojas de um Shopping Center

Projeto acadêmico desenvolvido para a disciplina de **Laboratório I** na **Unisinos – Universidade do Vale do Rio dos Sinos** (2025/1).

Sistema orientado a objetos em Java para gerenciar lojas, produtos e espaços de um Shopping Center, desenvolvido em 4 etapas progressivas.

---

## 📋 Visão Geral

O sistema gerencia os espaços de um Shopping Center, permitindo o cadastro de lojas de diferentes segmentos, controle de produtos em estoque e geração de relatórios.

**Disciplina:** Laboratório I – Desafio  
**Linguagem:** Java  
**Paradigma:** Programação Orientada a Objetos (POO)

---

## 📁 Estrutura de Classes

```
src/
├── Data.java           ← Classe de data com validação e ano bissexto
├── Endereco.java       ← Endereço completo com 7 atributos
├── Produto.java        ← Produto com nome, preço, validade e verificação de vencimento
├── Loja.java           ← Classe base com estoque de produtos (array)
├── Cosmetico.java      ← Loja especializada (taxaComercializacao)
├── Vestuario.java      ← Loja especializada (produtosImportados)
├── Bijuteria.java      ← Loja especializada (metaVendas)
├── Alimentacao.java    ← Loja especializada (dataAlvara)
├── Informatica.java    ← Loja especializada (seguroEletronicos)
├── Shopping.java       ← Gerencia array de lojas com métodos de busca
└── Principal.java      ← Menu interativo via console
```

---

## 🔄 Etapas do Projeto

### Etapa 1 – Criação de Classes
- `Data` — valida datas incluindo anos bissextos, data padrão `1/1/2000` se inválida
- `Endereco` — rua, cidade, estado, país, CEP, número e complemento
- `Loja` — 2 construtores, `gastosComSalario()` e `tamanhoDaLoja()` (P/M/G)
- `Produto` — nome e preço com `toString()`

### Etapa 2 – Associação entre Classes
- `Loja` recebe `Endereco` e `Data` de fundação
- `Produto` recebe `Data` de validade e método `estaVencido(Data)`
- `Principal` com menu interativo: criar loja, criar produto, sair

### Etapa 3 – Herança e Polimorfismo
- 5 subclasses de `Loja`: `Cosmetico`, `Vestuario`, `Bijuteria`, `Alimentacao`, `Informatica`
- Cada subclasse sobrescreve `toString()` com seu atributo específico
- Polimorfismo aplicado na hierarquia de lojas

### Etapa 4 – Arrays
- `Loja` recebe array `estoqueProdutos[]` com capacidade definida no construtor
- Métodos: `insereProduto()`, `removeProduto()`, `imprimeProdutos()`
- Classe `Shopping` com array `lojas[]` e métodos:
  - `insereLoja()` / `removeLoja()`
  - `quantidadeLojasPorTipo(String tipo)` — retorna contagem por categoria
  - `lojaSeguroMaisCaro()` — retorna loja `Informatica` com maior seguro

---

## 💡 Conceitos Aplicados

- **Encapsulamento** — atributos privados com getters e setters
- **Herança** — subclasses especializando `Loja`
- **Polimorfismo** — `toString()` sobrescrito em cada subclasse
- **Construtores sobrecarregados** — múltiplos construtores em `Loja` e `Data`
- **Arrays** — estoque de produtos e lista de lojas
- **Validação de dados** — datas inválidas e salário -1
- **instanceof** — verificação de tipo em `quantidadeLojasPorTipo()`
- **Scanner** — entrada de dados via console

---

## ▶️ Como Executar

```bash
# Compilar todos os arquivos
javac *.java

# Executar
java Principal
```

---

## 🎓 Contexto

Projeto desenvolvido como **Laboratório I – Desafio** (4 etapas) no curso de **Tecnólogo em Análise e Desenvolvimento de Sistemas** na **Unisinos**, semestre 2025/1.

---

*Julio Cesar da Silva Filho | [LinkedIn](https://www.linkedin.com/in/julio-cesar-filho-84241842/)*
