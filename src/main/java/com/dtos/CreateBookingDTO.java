package com.dtos;

import com.models.Show;
import com.models.ShowSeat;
import lombok.Data;
import lombok.NonNull;

import java.util.List;

@Data
public class CreateBookingDTO {
    @NonNull
    Show show;
    @NonNull
    List<ShowSeat> showSeats;
}