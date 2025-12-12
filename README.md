# Trabalho Prático: O Desafio da Concorrência na AMATUR

**Disciplina:** Programação Orientada a Objetos
**Prof:** Jean Bertrand
**Tema:** Domando o Caos com Threads e Sincronização

## Print do console mostrando o erro de Overbooking (Parte I).

![print](img/print.png)

## Explicação de como o synchronized resolveu a inconsistência de dados.

O uso do synchronized garante que apenas um thread por vez acesse a parte crítica, que no caso seria a checagem de assentos disponíveis.

## Explicação de como o wait/notify economiza CPU evitando busy-waiting

Quando o ônibus está lotado, as threads entram no `wait()` deixando de consumir CPU, ao invés de ficarem consumindo repetidamente se existe assento disponível, elas ficam completamente bloqueadas até que chame `notify()` para acordá-las.
