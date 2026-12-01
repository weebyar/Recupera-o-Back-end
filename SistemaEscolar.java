import java.util.ArrayList;
import java.util.HashMap;

public class SistemaEscolar {

    public static void main(String[] args) {
        // ==========================================
        // PARTE 1 - Fila de Atendimento com ArrayList
        // ==========================================
        System.out.println("=== PARTE 1: FILA DE ATENDIMENTO ===");

        // 1. Criando e populando a lista com 5 alunos
        ArrayList<String> fila = new ArrayList<>();
        fila.add("Ana");
        fila.add("Bruno");
        fila.add("Carla");
        fila.add("Diego");
        fila.add("Eduarda");

        // 2. Consultando posicoes
        System.out.println("Fila completa: " + fila);
        System.out.println("Primeiro aluno: " + fila.get(0));
        System.out.println("Ultimo aluno: " + fila.get(fila.size() - 1));
        System.out.println("Total aguardando: " + fila.size());

        // 3. Atualizando a fila
        // Remove o primeiro aluno (indice 0)
        fila.remove(0);

        // Remove um aluno especifico pelo nome
        fila.remove("Carla");

        System.out.println("Fila atualizada: " + fila);
        System.out.println("Novo total aguardando: " + fila.size());

        System.out.println(); // Linha em branco para separar as partes

        // ==========================================
        // PARTE 2 - Catalogo de Cursos por Codigo com HashMap
        // ==========================================
        System.out.println("=== PARTE 2: CATALOGO DE CURSOS ===");

        // 1. Criando o mapa (Chave: Integer, Valor: String)
        HashMap<Integer, String> cursos = new HashMap<>();

        // 2. Cadastrando 5 cursos
        cursos.put(10, "Desenvolvimento Back-End");
        cursos.put(20, "Banco de Dados");
        cursos.put(30, "Redes de Computadores");
        cursos.put(40, "Seguranca da Informacao");
        cursos.put(50, "Engenharia de Software");

        // 3. Consultas e validacoes
        System.out.println("Todos os cursos cadastrados: " + cursos);

        System.out.println("Curso codigo 10: " + cursos.get(10));
        System.out.println("Curso codigo 40: " + cursos.get(40));

        // Verificacao do codigo 99
        int codigoBusca = 99;
        if (cursos.containsKey(codigoBusca)) {
            System.out.println("Curso codigo " + codigoBusca + ": " + cursos.get(codigoBusca));
        } else {
            System.out.println("Codigo de curso invalido!");
        }

        // 4. Remocao de curso encerrado (ex: codigo 30)
        cursos.remove(30);
        System.out.println("Mapa atualizado apos remocao: " + cursos);
    }
}