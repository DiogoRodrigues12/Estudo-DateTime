import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Formatter;
import java.util.Scanner;

public class Service {

    ArrayList<Consultation> consultationList = new ArrayList<>();
    Scanner input;

    public Service(Scanner input) {
        this.input = input;
    }
    
    public void loadTestConsultations() {

        consultationList.add(
                new Consultation(
                        "João Silva",
                        LocalDate.of(2026, 7, 20),
                        LocalTime.of(9, 30)
                )
        );

        consultationList.add(
                new Consultation(
                        "Maria Oliveira",
                        LocalDate.of(2026, 7, 25),
                        LocalTime.of(14, 0)
                )
        );

        consultationList.add(
                new Consultation(
                        "Carlos Santos",
                        LocalDate.of(2026, 7, 18),
                        LocalTime.of(16, 45)
                )
        );

        consultationList.add(
                new Consultation(
                        "Ana Souza",
                        LocalDate.of(2026, 7, 20),
                        LocalTime.of(11, 15)
                )
        );

        consultationList.add(
                new Consultation(
                        "Pedro Costa",
                        LocalDate.of(2026, 7, 19),
                        LocalTime.of(1, 0)
                )
        );

    } //Preenchedor de consultas teste

    public void createConsultation() {
        System.out.println("Nome do paciente:");
        String name = input.nextLine();
        System.out.println("Data da Consulta:");
        String dateString = input.nextLine();
        System.out.println("Hora da Consulta:");
        String timeString = input.nextLine();

        LocalDate date = LocalDate.parse(dateString, DateTimeFormats.dateFormatter);
        LocalTime time = LocalTime.parse(timeString, DateTimeFormats.timeFormatter);


        Consultation newConsultation = new Consultation(name, date, time);
        consultationList.add(newConsultation);

        System.out.println("Nome do paciente: " + name);
        System.out.println("Data da Consulta: " + date.format(DateTimeFormats.dateFormatter));
        System.out.println("Hora da Consulta: " + time.format(DateTimeFormats.timeFormatter));
    } //Cria a consulta

    public void searchConsultation () {
        System.out.println("Nome do paciente:");
        String name = input.nextLine();
        boolean found = false;

        for (Consultation consultation : consultationList) {
            if (consultation.getName().equals(name)) {
                found = true;
                System.out.println("Dia da Consulta: " + consultation.getDate().format(DateTimeFormats.dateFormatter));
                System.out.println("Hora da Consulta: " + consultation.getTime().format(DateTimeFormats.timeFormatter));
            }
        }
        if (!found) {
            System.out.println("Usuário não encontrado");
        }

    } //Procura consulta pelo nome do paciente

    public void consultationsToday() {
        LocalDate today = LocalDate.now();

        for (Consultation consultation : consultationList) {
            if (consultation.getDate().equals(today)) {
                System.out.println("\nPaciente: "+ consultation.getName());
                System.out.println("Horário: "+ consultation.getTime()+" - "+ consultation.getTime().plusHours(1));
            }
        }
    } //Lista todas consultas de hoje

    public void changeConsultation() {
        System.out.println("Nome do paciente:");
        String name = input.nextLine();
        for (Consultation consultation : consultationList) {

            if (consultation.getName().equals(name)) {

                System.out.println("Para qual horário deseja remarcar?");
                LocalTime time = LocalTime.parse(input.nextLine(), DateTimeFormats.timeFormatter);

                consultation.changeTime(time);

                System.out.println("Remarcado para "+consultation.getTime()+" horas");
            }
        }
    } //Mudar LocalTime

    public void nextConsultation() {
        LocalDateTime now = LocalDateTime.now();

        consultationList.sort(
                Comparator.comparing(Consultation::getDateTime)
        );

        for (Consultation consultation : consultationList) {
            if (consultation.getDateTime().isAfter(now)) {
                System.out.println("\nPaciente: "+ consultation.getName());
                System.out.println("Data: "+consultation.getDate().format(DateTimeFormats.dateFormatter));
                System.out.println("Horário: "+consultation.getTime().format(DateTimeFormats.timeFormatter)+" - "+ consultation.getTime().plusHours(1).format(DateTimeFormats.timeFormatter));
            }
        }
    } //Proximas consultas em ordem

    public void deleteConsultation() {
        System.out.println("Nome do paciente:");
        String name = input.nextLine();

        for (Consultation consultation : consultationList) {
            if (consultation.getName().equals(name)) {
                consultationList.remove(consultation);
                System.out.println("Consulta cancelada com sucesso!");
                return;
            }
        }
    }
}
