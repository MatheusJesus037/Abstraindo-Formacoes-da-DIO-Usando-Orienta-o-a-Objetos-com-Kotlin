// ================================================
// Domínio: Formações Educacionais da DIO
// ================================================

// Define o nível da formação
enum class Nivel {
    INICIANTE,
    INTERMEDIARIO,
    AVANCADO
}

// Representa um aluno matriculado
data class Aluno(
    val nome: String,
    val email: String
)

// Representa um conteúdo educacional (curso, módulo, mentoria, etc.)
data class ConteudoEducacional(
    val nome: String,
    val duracaoHoras: Int,
    val descricao: String? = null
)

// Representa uma formação educacional completa
class Formacao(
    val nome: String,
    val nivel: Nivel,
    val conteudos: List<ConteudoEducacional>
) {

    private val inscritos = mutableListOf<Aluno>()

    // Comportamento essencial do domínio: matricular um ou mais alunos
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

// ================================================
// Execução de exemplo
// ================================================

fun main() {

    val conteudos = listOf(
        ConteudoEducacional(
            nome = "Introdução ao Kotlin",
            duracaoHoras = 6,
            descricao = "Fundamentos essenciais da linguagem."
        ),
        ConteudoEducacional(
            nome = "Programação Orientada a Objetos em Kotlin",
            duracaoHoras = 10
        ),
        ConteudoEducacional(
            nome = "Desenvolvendo Apps com Kotlin",
            duracaoHoras = 14
        )
    )

    val formacao = Formacao(
        nome = "Formação Kotlin Developer",
        nivel = Nivel.INTERMEDIARIO,
        conteudos = conteudos
    )

    val aluno1 = Aluno("Matheus Costa", "matheus@email.com")
    val aluno2 = Aluno("João Silva", "joao@email.com")

    formacao.matricular(aluno1, aluno2)
    formacao.matricular(aluno1) // teste de duplicidade

    formacao.exibirDetalhes()
}
