import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Menu menu = new Menu();
        Service  service = new Service(input);
        service.loadTestConsultations();
        boolean running = true;

        while (running) {
            int option = menu.getMenu(input);

            switch (option) {

                case 1:{
                    service.createConsultation();
                    break;
                }
                case 2:{
                    service.searchConsultation();
                    break;
                }
                case 3:{
                    service.consultationsToday();
                    break;
                }
                case 4:{
                    service.changeConsultation();
                    break;
                }
                case 5:{
                    service.nextConsultation();
                    break;
                }
                case 6:{
                    service.deleteConsultation();
                    break;
                }
                case 7:{
                    running = false;
                    break;
                }
            }
        }
    }
}