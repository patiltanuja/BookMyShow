package com.models;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
@Entity
@Table(name = "showseats")
public class ShowSeat extends Exposed {
    @ManyToOne
    private HallSeat hallSeat;
    @ManyToOne
    private Show show;
    @ManyToOne
    private Booking booking;
    private boolean occupied;

    @Override
    public String toString() {
        return "ShowSeat{" +
                "hallSeat=" + hallSeat +
                ", show=" + show +
                ", booking=" + booking +
                ", occupied=" + occupied +
                super.toString() +
                '}';
    }
}
