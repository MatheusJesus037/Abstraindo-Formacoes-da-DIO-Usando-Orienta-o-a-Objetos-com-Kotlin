Este projeto implementa em **Kotlin** uma abstração completa do domínio das **Formações Educacionais da DIO**, conforme o desafio proposto no repositório oficial *aprenda-kotlin-com-exemplos-lab*. A solução aplica conceitos essenciais de **Programação Orientada a Objetos (POO)**, modelando entidades, comportamentos e relacionamentos do domínio educacional da DIO.

## Objetivo

Criar uma modelagem orientada a objetos que represente:

* Formações (nome, nível, conteúdos, alunos)
* Conteúdos educacionais (nome, duração, descrição)
* Alunos (nome e e-mail)
* Níveis (iniciante, intermediário, avançado)
* Regras de matrícula (evitando duplicidade)

## Funcionalidades

* Criar formações com conteúdos educacionais relacionados.
* Definir o nível da formação via enum.
* Matricular um ou vários alunos simultaneamente.
* Impedir matrículas duplicadas.
* Exibir detalhes completos da formação, incluindo alunos e conteúdos.

## Código de Exemplo

```kotlin
enum class Nivel { INICIANTE, INTERMEDIARIO, AVANCADO }

data class Aluno(
    val nome: String,
    val email: String
)

data class ConteudoEducacional(
    val nome: String,
    val duracaoHoras: Int,
    val descricao: String? = null
)

class Formacao(
    val nome: String,
    val nivel: Nivel,
    val conteudos: List<ConteudoEducacional>
) {

    private val inscritos = mutableListOf<Aluno>()

    fun matricular(vararg novosAlunos: Aluno) {
        novosAlunos.forEach { aluno ->
            if (!inscritos.contains(aluno)) {
                inscritos.add(aluno)
                println("Aluno '${aluno.nome}' matriculado na formação '$nome'.")
            } else {
                println("Aluno '${aluno.nome}' já está matriculado.")
            }
        }
    }

    fun listarMatriculados(): List<Aluno> = inscritos.toList()

    fun exibirDetalhes() {
        println("========================================")
        println("Formação: $nome")
        println("Nível: $nivel")
        println("Conteúdos educacionais:")
        conteudos.forEach {
            println(" - ${it.nome} (${it.duracaoHoras}h)")
        }
        println("Alunos matriculados: ${inscritos.size}")
        println("========================================")
    }
}

fun main() {

    val conteudos = listOf(
        ConteudoEducacional("Introdução ao Kotlin", 6, "Fundamentos essenciais da linguagem."),
        ConteudoEducacional("Programação Orientada a Objetos em Kotlin", 10),
        ConteudoEducacional("Desenvolvendo Apps com Kotlin", 14)
    )

    val formacao = Formacao(
        nome = "Formação Kotlin Developer",
        nivel = Nivel.INTERMEDIARIO,
        conteudos = conteudos
    )

    val aluno1 = Aluno("Matheus Costa", "matheus@email.com")
    val aluno2 = Aluno("João Silva", "joao@email.com")

    formacao.matricular(aluno1, aluno2)
    formacao.matricular(aluno1)

    formacao.exibirDetalhes()
}
```

## Como Executar

### Usando Kotlin (sem Gradle)

Compile o arquivo:

```bash
kotlinc desafio.kt -include-runtime -d desafio.jar
```

Execute:

```bash
kotlin desafio.jar
```

Ou:

```bash
kotlinc -d . desafio.kt
kotlin DesafioKt
```

### Usando Gradle

Coloque o arquivo em `src/main/kotlin/desafio.kt` e execute:

```bash
./gradlew run
```

## Estrutura Recomendada do Projeto

```
.
├── desafio.kt
└── README.md
```

## Possíveis Evoluções

* Testes automatizados (JUnit).
* Subclasses de Conteúdo: Curso, Mentoria, Projeto Prático.
* Tracking de progresso do aluno.
* Persistência em JSON ou banco de dados.
* API com Ktor.
* CLI interativa para matricular alunos e criar formações.

## Licença

Distribuído sob a **MIT License**.

