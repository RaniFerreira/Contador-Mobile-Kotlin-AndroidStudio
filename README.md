# 📱 MyCont — Contador de Números Inteiros

Aplicativo Android nativo desenvolvido em **Kotlin**, com interface construída em **ConstraintLayout**, que implementa um contador de números inteiros com controles de incremento, decremento, reset com confirmação e feedback visual de progresso.


---

## 📖 Sobre o projeto

O **MyCont** é um contador simples, porém completo, pensado para demonstrar boas práticas de desenvolvimento Android: uso de `ConstraintLayout` para uma interface responsiva, gerenciamento de estado dentro da `Activity`, tratamento de eventos de clique, uso de `AlertDialog` para confirmações críticas, e feedback ao usuário através de `Toast` e mudança dinâmica de cores.

A tela principal exibe o valor atual do contador em destaque, junto com três ações disponíveis: **Aumentar**, **Diminuir** e **Resetar**.

---

## ✨ Funcionalidades

### Contador central
`TextView` grande e centralizado exibindo o valor atual, sempre iniciando em `0`.

### ➕ Aumentar
Botão que incrementa o contador em `+1` a cada toque, sem limite superior.

### ➖ Diminuir
Botão que decrementa o contador em `-1` a cada toque. **Fica desativado automaticamente quando o contador chega a `0`**, impedindo que o valor se torne negativo — o botão aparece esmaecido (cinza) nesse estado.

### 🔄 Resetar — *Desafio 1*
Botão que solicita confirmação antes de zerar o contador. Ao ser pressionado, abre um `AlertDialog` com a pergunta *"Tem certeza que deseja zerar o contador?"*, com opções **Sim** (zera o valor) e **Cancelar** (fecha o diálogo sem alterar nada). Isso evita a perda acidental do progresso do usuário.

### 🎨 Feedback visual e de progresso — *Desafio 2* (funcionalidade extra e autoral)
Duas melhorias de experiência combinadas:
- **Cor dinâmica do contador**: o número aparece em **vermelho** quando o valor está em `0` (chamando atenção para o estado "zerado" e para o botão Diminuir desativado) e em **verde** sempre que o valor está acima de `0`, oferecendo um retorno visual instantâneo sem precisar ler o número.
- **Notificações de marco (Toast)**: a cada múltiplo de `5` atingido (5, 10, 15, 20, 25...), um `Toast` exibe uma mensagem de incentivo, como *"Você chegou a 25!"*, dando ao usuário uma sensação de progresso durante o uso.

---

## 🖼️ Capturas de tela

<table>
  <tr>
    <td align="center"><b>Estado inicial (zero)</b><br>Contador em vermelho e botão Diminuir desativado</td>
    <td align="center"><b>Contador incrementado</b><br>Número em verde após vários toques em Aumentar</td>
  </tr>
  <tr>
    <td><img width="350" height="600" alt="Captura de tela 2026-08-06 165555" src="https://github.com/user-attachments/assets/acac8d92-be7d-4666-9aeb-6803d66f24c1" />
</td>
    <td><img  width="350" height="600" alt="Captura de tela 2026-08-06 165620" src="https://github.com/user-attachments/assets/d7c3a661-38a0-4ff8-9cb7-65113ffed6eb" />
</td>
  </tr>
  <tr>
    <td align="center"><b>Notificação de progresso</b><br>Toast exibido ao atingir um múltiplo de 5</td>
    <td align="center"><b>Reset confirmado</b><br>Contador de volta a zero após confirmação no AlertDialog</td>
  </tr>
  <tr>
    <td><img width="350" height="600" alt="image" src="https://github.com/user-attachments/assets/ee29ac9b-b5cc-4410-b025-0643fb500b57" />

</td>
    <td><img width="350" height="600" alt="image" src="https://github.com/user-attachments/assets/0f4b88e7-cfb3-4002-952b-8f97abd07f75" />
</td>
  </tr>
</table>

---

## 🛠️ Tecnologias utilizadas

| Tecnologia | Uso no projeto |
|---|---|
| **Kotlin** | Linguagem principal da aplicação |
| **ConstraintLayout** | Construção da interface responsiva |
| **AndroidX (AppCompat, Core KTX)** | Compatibilidade e extensões modernas |
| **AlertDialog** | Confirmação do reset (Desafio 1) |
| **Toast** | Notificação de marcos atingidos (Desafio 2) |

---

## 💻 Código-fonte dos desafios
 
### Desafio 1 — Reset com confirmação (`AlertDialog`)
 
```kotlin
// Desafio 1: confirmação antes de zerar
private fun mostrarDialogoConfirmacao() {
    AlertDialog.Builder(this)
        .setTitle("Confirmar reset")
        .setMessage("Tem certeza que deseja zerar o contador?")
        .setPositiveButton("Sim") { dialog, _ ->
            contador = 0
            atualizarUI()
            dialog.dismiss()
        }
        .setNegativeButton("Cancelar") { dialog, _ ->
            dialog.dismiss()
        }
        .show()
}
```
 
### Desafio 2 — Feedback visual e de progresso
 
```kotlin
btnAumentar.setOnClickListener {
    contador++
    atualizarUI()
 
    // Desafio 2: aviso simples ao atingir múltiplos de 5
    if (contador % 5 == 0) {
        Toast.makeText(this, "Você chegou a $contador!", Toast.LENGTH_SHORT).show()
    }
}
```
 
```kotlin
// Atualiza texto, cor e habilita/desabilita o botão Diminuir
private fun atualizarUI() {
    textViewContador.text = contador.toString()
    btnDiminuir.isEnabled = contador > 0
 
    // Desafio 2: cor muda conforme o valor
    textViewContador.setTextColor(
        if (contador == 0) Color.RED else Color.parseColor("#2E7D32") // verde escuro
    )
}
```
 
---

## 📂 Estrutura do projeto

```
app/
└── src/
    └── main/
        ├── java/com/example/mycont/
        │   └── MainActivity.kt        # Lógica do contador, listeners e AlertDialog
        ├── res/
        │   ├── layout/
        │   │   └── activity_main.xml  # Interface em ConstraintLayout
        │   └── values/
        │       └── strings.xml
        └── AndroidManifest.xml
screenshots/                            # Capturas de tela usadas neste README
```

---


---

## 👤 Autor

Ranielly Ferreira — ADS, IFTM Campus Patrocínio.
