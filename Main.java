import java.util.List;

public class Main {
    public static void main(String[] args) {
        run();
    }

    public static void run(){

        Questao q1 = new Questao(
                1, "Qual das alternativas é um Framework de GUI do java?",
                new String[]{"React Native", "JavaScript", "JavaFX", "HTML", "CSS"},
                "C"
        );

        Questao q2 = new Questao(
                1, "O que significa a sigla JVM?",
                new String[]{"Java Virtual Machine", "Java Vide Macdonalds", "Java Var Method", "Java Variant Method", "Java Var Main"},
                "A"
        );

        Questao q3 = new Questao(
                1, "Qual o nome da empresa dona do java atualmente?",
                new String[]{"Microsoft", "Oracle", "Sum", "BYD", "Gov"},
                "B"
        );

        Questao q4 = new Questao(
                1, "Em qual paradigma de programação o java se baseia?",
                new String[]{"Funcional", "Lógico", "Estatístico", "Distribuido", "Orientado a Objetos"},
                "E"
        );

        Questao q5 = new Questao(
                1, "Qual extesão de arquivo o JDK utiliza para salvar o código java compilado?",
                new String[]{".bin", ".asm", ".txt", ".class", ".csv"},
                "D"
        );

        List<Questao> questionList = List.of(q1, q2, q3, q4, q5);
        System.out.println("Bem vindo ao java quiz!");

        for(Questao q:questionList){
            q.escrevaQuestao();
            q.isCorreta(q.leiaResposta());
        }

        System.out.println("Obrigado pela participação!");
    }

}
