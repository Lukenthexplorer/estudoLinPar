@main def main(args: String*) =
  var resultado = 0
  var numero = 0
  var sinal = 1
  var temNumero = false
  var numeroFechado = false

  for c <- args(0) do
    if c.isDigit then
      if numeroFechado then
        throw new Exception("dois números sem sinal entre eles")

      numero = numero * 10 + c.asDigit
      temNumero = true

    else if c == '+' || c == '-' then
      if !temNumero then
        throw new Exception("sinal sem número antes")
      resultado = resultado + (sinal * numero)
      numero = 0
      temNumero = false
      sinal = if c == '+' then 1 else -1
      numeroFechado = false

    else if c == ' ' then
      if temNumero then
        numeroFechado = true

    else
      throw new Exception("caracter inválido: " + c)

  if !temNumero then
    throw new Exception("conta terminou sem número")
  resultado = resultado + (sinal * numero)
  println(resultado)