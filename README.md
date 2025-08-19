# 📱 Projeto: Modelagem do iPhone em Java

Este projeto foi desenvolvido como parte do desafio de **POO (Programação Orientada a Objetos)**, proposto na trilha **Java Básico da DIO**.  

O objetivo é modelar o **iPhone**, lançado em 2007, representando suas principais funcionalidades através de **interfaces, UML e implementação em Java**.

---

## 📝 Funcionalidades Modeladas

### 🎵 Reprodutor Musical
- `tocar()`
- `pausar()`
- `selecionarMusica(String musica)`

### 📞 Aparelho Telefônico
- `ligar(String numero)`
- `atender()`
- `iniciarCorreioVoz()`

### 🌐 Navegador na Internet
- `exibirPagina(String url)`
- `adicionarNovaAba()`
- `atualizarPagina()`

---

## 📊 Diagrama UML

![UML do iPhone](UML_iPhone.png)

---

## 💻 Estrutura do Projeto

```
iPhoneJava/
 ├── ReprodutorMusical.java
 ├── AparelhoTelefonico.java
 ├── NavegadorInternet.java
 └── iPhone.java
```

- **Interfaces** (`ReprodutorMusical`, `AparelhoTelefonico`, `NavegadorInternet`):  
  Definem os contratos de funcionalidades.  

- **Classe `iPhone`**:  
  Implementa todas as interfaces, concentrando as funcionalidades de música, telefone e navegador em um único dispositivo.

---


## ✅ Exemplo de Saída

```
▶️ Música selecionada: Imagine - John Lennon
🎵 Tocando música no iPhone...
⏸️ Música pausada.
📞 Ligando para 11987654321...
📲 Atendendo chamada...
💬 Correio de voz iniciado.
🌐 Exibindo página: https://www.apple.com
➕ Nova aba adicionada.
🔄 Página atualizada.
```

---

## 📌 Objetivo do Desafio

- Praticar **modelagem UML**.  
- Utilizar **interfaces** para definir contratos.  
- Criar uma **classe concreta** que implementa múltiplas funcionalidades.  
- Entender como o **iPhone unificou diferentes dispositivos** (iPod, telefone e navegador) em um único produto.  
