import java.util.Scanner;

public class Menu {
    public int getMenu(Scanner input) {
        System.out.println(
                "1 - Criar consulta\n" +
                "2 - Buscar consulta\n" +
                "3 - Consultas para hoje\n" +
                "4 - Mudar horário de uma consulta\n" +
                "5 - Proximas consultas\n" +
                "6 - Cancelar consulta\n" +
                "7 - Sair");
        String option = input.nextLine();
        return Integer.parseInt(option);
    }



}
