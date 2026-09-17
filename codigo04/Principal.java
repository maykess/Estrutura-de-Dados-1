public class Principal{
    public static void main(String[] args) {
        Fila<String> fila = new Fila<String>("Alunos");
 
        fila.enfileirar("Mayke");
        fila.enfileirar("Patricia");
        fila.enfileirar("Giovani");

        System.out.println("Dado: " + fila.desenfileirar() + " foi removido");
        
        fila.enfileirar("Rafael");
        fila.enfileirar("Lucas");
 
        fila.imprimeFila();
    }
}