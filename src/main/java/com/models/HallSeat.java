package com.models;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "hallseats")
public class HallSeat extends Auditable {
    private String seatLocation;
    private String seatType;
    private boolean isUnderMaintenance;
    @ManyToOne
    private Hall hall;

    @OneToMany(mappedBy = "hallSeat")
    private List<ShowSeat> showSeats = new ArrayList<>();

    @Override
    public String toString() {
        return "HallSeat{" +
                "seatLocation='" + seatLocation + '\'' +
                ", seatType='" + seatType + '\'' +
                ", isUnderMaintenance=" + isUnderMaintenance +
                ", hall=" + hall +
                ", showSeats=" + showSeats +
                super.toString() +
                '}';
    }
}
