package model.entities;

import java.time.LocalDateTime;

public class CarRental {
    private LocalDateTime start;
    private LocalDateTime finish;

    private Veichle veichle;
    private Invoice invoice;

    public CarRental(){
    }
    public CarRental(LocalDateTime start, LocalDateTime finish, Veichle veichle){
        this.start = start;
        this.finish = finish;
        this.veichle = veichle;


    }

    public LocalDateTime getStart() {
        return start;
    }

    public void setStart(LocalDateTime start) {
        this.start = start;
    }

    public LocalDateTime getFinish() {
        return finish;
    }

    public void setFinish(LocalDateTime finish) {
        this.finish = finish;
    }

    public Veichle getVeichle() {
        return veichle;
    }

    public void setVeichle(Veichle veichle) {
        this.veichle = veichle;
    }

    public Invoice getInvoice() {
        return invoice;
    }

    public void setInvoice(Invoice invoice) {
        this.invoice = invoice;
    }
}
