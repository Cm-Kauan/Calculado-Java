# 🧮 Calculadora Java

Calculadora com interface gráfica desenvolvida em **Java Swing**, com design escuro moderno e suporte completo a teclado.

---

## 📸 Interface

A interface utiliza tema escuro com paleta azul-roxo, botões arredondados e display monoespaçado que exibe a expressão atual e o resultado.

---

## ✨ Funcionalidades

### Operações básicas
- Adição (`+`)
- Subtração (`−`)
- Multiplicação (`×`)
- Divisão (`÷`)

### Funções extras
- **√** — Raiz quadrada
- **%** — Porcentagem
- **±** — Inversão de sinal
- **C** — Limpar tudo

### Memória
| Botão | Função |
|-------|--------|
| `MC`  | Limpa a memória |
| `MR`  | Recupera o valor da memória |
| `M+`  | Soma o valor atual à memória |
| `M−`  | Subtrai o valor atual da memória |

### Teclado
| Tecla | Ação |
|-------|------|
| `0–9` | Digitar números |
| `+ - * /` | Operadores |
| `.` | Ponto decimal |
| `Enter` ou `=` | Calcular resultado |
| `Backspace` | Apagar último dígito |
| `Esc` | Limpar tudo |

---

## 🛠️ Requisitos

- **Java 11** ou superior (JDK)

Verifique sua versão com:
```bash
java -version
```

---

## 🚀 Como executar

### 1. Compilar
```bash
javac Calculadora.java
```

### 2. Executar
```bash
java Calculadora
```

### Ou use o script pronto (Linux/macOS)
```bash
chmod +x executar.sh
./executar.sh
```

---

## 📁 Estrutura do projeto

```
.
├── Calculadora.java   # Código-fonte principal
├── executar.sh        # Script para compilar e executar
└── README.md          # Este arquivo
```

---

## 🎨 Tecnologias

- **Java Swing** — Interface gráfica
- **Java 2D (Graphics2D)** — Botões com bordas arredondadas e anti-aliasing
- **Java AWT** — Gerenciamento de layout e eventos de teclado

---

## 📄 Licença

Projeto livre para uso e modificação.
