# Compilador — Linguagens & Paradigmas

Projeto de compilador da disciplina **Linguagens & Paradigmas** (Insper), desenvolvido incrementalmente ao longo do semestre, um roteiro por versão.

- **Linguagem do compilador:** Scala 3
- **Autor:** Lucas Kenji Watanabe

## Versão atual: v0.0 (Roteiro 1)

Calculadora que recebe uma expressão como texto e imprime o resultado.

**Suporta:**
- Números naturais (`0`, `12`, `345`...)
- Soma (`+`) e subtração (`-`)
- Várias operações na mesma entrada (`1+2-3+10`)
- Espaços em qualquer quantidade, que são ignorados (`" 12 + 3 "`)

**Lança exceção (sem tratar) quando:**
- Aparece um caractere que não é dígito, `+`, `-` ou espaço (`"1+a"`)
- Um sinal aparece sem número antes (`"+1"`, `"1++2"`, `"+"`)
- A expressão termina sem número (`"1+"`, `""`)
- Dois números aparecem separados só por espaço (`"1 2"`)

## Como rodar

Pré-requisito: Scala 3 instalado (via [Coursier](https://get-coursier.io/)).

```bash
scala run Main.scala -- "1+2"
```

A expressão vai entre aspas, depois do `--`.

### Exemplos

| Entrada        | Saída     |
|----------------|-----------|
| `"1+1"`        | `2`       |
| `"1+2-3"`      | `0`       |
| `"12+3-4"`     | `11`      |
| `" 12 + 3 "`   | `15`      |
| `"+"`          | exceção   |
| `"1 2"`        | exceção   |

## Como funciona

O programa percorre a expressão caractere por caractere, guardando:

- `resultado`: a soma acumulada até agora
- `numero`: o número sendo montado (cada dígito novo: `numero * 10 + dígito`)
- `sinal`: o último sinal visto (`1` para `+`, `-1` para `-`)
- `temNumero` e `numeroFechado`: controlam se a ordem dos caracteres é válida

Quando aparece um sinal, o número atual entra no resultado com o sinal guardado, e o sinal novo fica guardado para o próximo número. No fim, o último número é somado.

## Entregas

As entregas são feitas por tags no padrão `vX.Y.Z` e corrigidas automaticamente pelo Compiler Tester.

| Roteiro   | Versão | Status       |
|-----------|--------|--------------|
| Roteiro 1 | v0.0   | ✅ lógica pronta |
| Roteiro 2 | v1.0   | —            |