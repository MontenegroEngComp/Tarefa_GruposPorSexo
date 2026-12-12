# Cadastro por Sexo

Atividade de Java sobre coleções: um programa de terminal que pede o nome e o sexo de cada pessoa, um de cada vez, e no final imprime as pessoas separadas em dois grupos, masculino e feminino.

**Autora:** Clarisse Montenegro

## O que o programa faz

1. Pede o nome de uma pessoa.
2. Pede o sexo dessa pessoa. Aceita `M`, `F`, `Masculino` ou `Feminino`, em maiúsculas ou minúsculas. Qualquer outro valor é recusado e a pergunta é feita de novo.
3. Guarda o nome no grupo correspondente.
4. Repete os passos até o nome ser deixado em branco.
5. Imprime os dois grupos, com a quantidade de pessoas, na ordem em que foram cadastradas.

## A coleção escolhida

A atividade deixa a coleção à escolha. O programa usa um `Map` em que cada grupo tem a sua própria `List`:

```java
Map<String, List<String>> grupos = new LinkedHashMap<>();
grupos.put("Masculino", new ArrayList<>());
grupos.put("Feminino", new ArrayList<>());
```

| Escolha | Motivo |
|---|---|
| `List` (`ArrayList`) para cada grupo | Mantém a ordem de cadastro e aceita nomes repetidos: duas pessoas chamadas Ana continuam sendo duas |
| `Map` ligando o nome do grupo à lista | Cadastrar é uma linha só, `grupos.get(grupo).add(nome)`, e a impressão percorre todos os grupos com o mesmo laço |
| `LinkedHashMap` em vez de `HashMap` | Garante que o grupo masculino seja impresso antes do feminino. O `HashMap` não garante ordem |

Um `Set` não serviria aqui: ele descarta repetições e juntaria pessoas com o mesmo nome.

## Leitura um a um, e não com `split`

A atividade sugere dois caminhos: ler tudo em uma linha e separar com `split`, ou pedir o nome e depois o sexo. Este projeto usa o segundo. Perguntar uma coisa de cada vez permite validar o sexo de cada pessoa na hora e pedir de novo só o que estiver errado, sem descartar a linha inteira.

A versão com `split` está no repositório [Tarefa_Colecoes](https://github.com/MontenegroEngComp/Tarefa_Colecoes), parte 2.

## Ambiente

| Item | Versão |
|---|---|
| Java (JDK) | 11 ou superior |
| JDK usado nos testes | 21.0.13, com o código compilado também em modo de compatibilidade com o Java 11 (`--release 11`) |

O programa usa só a biblioteca padrão do Java. Não há dependências para instalar. Em versões anteriores à 19, o console do Windows pode mostrar os acentos das mensagens trocados, sem afetar o resultado.

## Instalação

```powershell
git clone https://github.com/MontenegroEngComp/Tarefa_GruposPorSexo.git
cd Tarefa_GruposPorSexo
```

## Execução

Na raiz do projeto, compile e execute:

```powershell
javac -encoding UTF-8 -d out src/CadastroPorSexo.java
java -cp out CadastroPorSexo
```

O primeiro comando gera o arquivo compilado na pasta `out/`, que fica fora do Git. O segundo inicia o programa. Para encerrar o cadastro, deixe o nome em branco e pressione `Enter`.

## Exemplos de entrada e saída

Cadastro completo:

```text
Cadastro de pessoas. Deixe o nome em branco para encerrar.
Nome: Rodrigo
Sexo (M/F): M
Nome: Luana
Sexo (M/F): F
Nome: João
Sexo (M/F): m
Nome: Ana Clara
Sexo (M/F): feminino
Nome:

Grupo masculino (2):
  Rodrigo
  João
Grupo feminino (2):
  Luana
  Ana Clara
```

Sexo recusado e grupo vazio:

```text
Cadastro de pessoas. Deixe o nome em branco para encerrar.
Nome: Rodrigo
Sexo (M/F): x
Sexo não reconhecido. Digite M para masculino ou F para feminino.
Sexo (M/F): M
Nome:

Grupo masculino (1):
  Rodrigo
Grupo feminino (0):
  nenhuma pessoa
```

## Erros tratados

Em todos os casos o programa mostra uma mensagem compreensível, sem exibir a exceção do Java, e imprime os grupos com quem já foi cadastrado.

| Situação | O que acontece |
|---|---|
| Sexo diferente de M, F, Masculino ou Feminino, ou em branco | `Sexo não reconhecido. Digite M para masculino ou F para feminino.` e a pergunta do sexo é feita de novo |
| Nome em branco ou só com espaços | O cadastro termina e os grupos são impressos |
| Entrada encerrada no lugar de um nome (`Ctrl + Z` no Windows, `Ctrl + D` no Linux ou macOS) | O cadastro termina normalmente |
| Entrada encerrada depois de um nome, antes do sexo | `A entrada foi encerrada antes do sexo da última pessoa. Ela não foi cadastrada.` A pessoa incompleta fica de fora e as demais são impressas |
| Nenhuma pessoa cadastrada | Os dois grupos aparecem com "nenhuma pessoa" |

## Acentos no console do Windows

O console do Windows envia o texto digitado em uma codificação própria (em geral, a página de código 850), diferente do UTF-8 que o Java usa por padrão. Sem tratamento, um nome como `João` chegaria corrompido. O programa lê o teclado com a codificação do próprio console (propriedade `stdout.encoding`, ou `sun.stdout.encoding` antes do Java 19). Quando a entrada vem de um arquivo ou de um pipe, usa UTF-8.

## Testes

O programa pode ser testado sem digitar, enviando as respostas pela entrada padrão, uma por linha. A linha vazia no final encerra o cadastro.

No Git Bash, no Linux ou no macOS:

```bash
printf 'Rodrigo\nM\nLuana\nF\nJoão\nm\n\n' | java -cp out CadastroPorSexo
```

No PowerShell, use nomes sem acento: o Windows PowerShell 5.1 troca os acentos por `?` ao enviar texto por pipe.

```powershell
'Rodrigo', 'M', 'Luana', 'F', '' | java -cp out CadastroPorSexo
```

Cenários verificados:

| Entrada | Resultado esperado |
|---|---|
| Rodrigo `M`, Luana `F`, João `m`, Érica `feminino`, Ana Clara `F` | Masculino: Rodrigo, João. Feminino: Luana, Érica, Ana Clara |
| Rodrigo com `x`, depois vazio, depois `M` | Duas recusas e Rodrigo no grupo masculino; feminino vazio |
| Só Luana `F` | Masculino vazio; feminino com Luana |
| Rodrigo `M` e Luana sem sexo, com a entrada encerrada | Aviso de pessoa não cadastrada; Rodrigo no grupo masculino |
| Rodrigo `M`, com a entrada encerrada em seguida | Cadastro encerrado normalmente |
| Nome em branco logo no início | Os dois grupos com "nenhuma pessoa" |

## Organização do código

Todo o código está em [src/CadastroPorSexo.java](src/CadastroPorSexo.java).

| Responsabilidade | Onde fica |
|---|---|
| Criação dos grupos e laço de cadastro | `main` |
| Leitura e validação do sexo | `lerGrupo` |
| Impressão de cada grupo | `imprimirGrupo` |
| Leitura com a codificação do console | `codificacaoDaEntrada` |

## Melhorias aplicadas

Correção feita depois da primeira versão:

| Melhoria | Antes | Agora |
|---|---|---|
| Versões do Java | Só compilava a partir do Java 17 | Compila a partir do Java 11 |

## Limites do projeto

- Aceita só os sexos masculino e feminino, como pede a atividade.
- Os grupos seguem a ordem de cadastro, sem ordenação alfabética.
- Os nomes são impressos como foram digitados: `luana` não vira `Luana`.
- Os dados ficam só na memória durante a execução. Não há gravação em arquivo.
