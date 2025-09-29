## 📌 Descrição Geral

Este programa implementa uma **agenda de contatos simples** em **Kotlin** utilizando um `MutableMap` para armazenar os contatos no formato `Nome -> Telefone`.

Ele permite ao usuário:

* **Adicionar** contatos
* **Listar** todos os contatos
* **Remover** contatos
* **Encerrar** o programa

O funcionamento é feito por meio de um **menu interativo** em loop.

---

## 🏗️ Estrutura Principal

```kotlin
fun main() {
    val phoneBook = mutableMapOf<String, String>()
    var keepRunning = true
```

* `phoneBook`: Estrutura de dados (`MutableMap`) para armazenar os contatos no formato `chave = Nome`, `valor = Telefone`.
* `keepRunning`: Variável booleana que mantém o programa em execução até que o usuário escolha a opção de sair.

---

## 🔄 Loop Principal (Menu)

```kotlin
while(keepRunning) {
    println("\n\n=== Contact List ===")
    println("1 - Add contact")
    println("2 - List contacts")
    println("3 - Remove contact")
    println("4 - Exit")
    print("User input: ")
```

* O menu é exibido repetidamente até o usuário escolher **"4 - Exit"**.
* O programa lê a opção do usuário com `readLine()` e a avalia usando `when`.

---

## ✨ Funcionalidades

### 1️⃣ Adicionar Contato

```kotlin
"1" -> {
    print("Name: ")
    val name = readLine().toString()
    
    print("Phone: ")
    val phone = readLine().toString()
    
    phoneBook[name] = phone
    
    println("Contact added!")
}
```

* Solicita o **nome** e o **telefone** do contato.
* Insere no `phoneBook` usando `phoneBook[name] = phone`.
* Confirma a adição do contato.

---

### 2️⃣ Listar Contatos

```kotlin
"2" -> {
    print("\n--- Contacts ---")
    
    if(phoneBook.isEmpty()) println("Contacts not found!")
    else phoneBook.forEach { (name, phone) -> println("$name -> $phone") }
}
```

* Verifica se a agenda está vazia.
* Caso tenha contatos, exibe no formato:

  ```
  João -> 12345-6789
  Maria -> 98765-4321
  ```

---

### 3️⃣ Remover Contato

```kotlin
"3" -> {
    print("Enter a name to delete: ")
    val name = readLine().toString()
    
    if(phoneBook.remove(name) != null) println("Contact removed!")
    else println("Contact not found!")
}
```

* Solicita o **nome** do contato a ser removido.
* Usa `phoneBook.remove(name)` para excluir.
* Caso o contato exista, confirma a exclusão.
* Caso contrário, informa que o contato não foi encontrado.

---

### 4️⃣ Sair do Programa

```kotlin
"4" -> {
    keepRunning = false
    println("Exiting program...")
}
```

* Atualiza `keepRunning` para `false`, encerrando o loop.
* Exibe mensagem de encerramento.

---

### ❌ Opção Inválida

```kotlin
else -> println("Invalid option!")
```

* Caso o usuário digite um número diferente de `1`, `2`, `3` ou `4`, mostra a mensagem de erro.

---

## 🖥️ Exemplo de Execução

```
=== Contact List ===
1 - Add contact
2 - List contacts
3 - Remove contact
4 - Exit
User input: 1
Name: João
Phone: 12345-6789
Contact added!

=== Contact List ===
1 - Add contact
2 - List contacts
3 - Remove contact
4 - Exit
User input: 2

--- Contacts ---
João -> 12345-6789
```

---
