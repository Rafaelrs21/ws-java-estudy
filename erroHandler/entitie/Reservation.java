package erroHandler.entitie;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.TimeUnit;

import erroHandler.exception.DomainException;

public class Reservation{
    private Integer roomNumber;
    private Date checkIn;
    private Date checkOut;

    private static SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

    public Reservation(Integer roomNumber, Date checkIn, Date checkOut) throws DomainException {
        if (!checkOut.after(checkIn)) {
			throw new DomainException("Check-out date must be after check-in date");
		}
        this.roomNumber = roomNumber;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
    }


    public long duration(){
        long diff = checkOut.getTime() - checkIn.getTime();
        return TimeUnit.DAYS.convert(diff,TimeUnit.MILLISECONDS);
    }

    public String updateDates(Date checkin, Date checkout) throws DomainException{
        Date now = new Date();
        if(checkin.before(now) || checkout.before(now)){
          throw new DomainException("Reservation must be updated");  
        }
        if(!checkout.after(checkin)){
           throw new DomainException("Reservation checkOut can't be the same as checkIn");  
        } 

        this.checkIn = checkin;
        this.checkOut = checkout;
        return null;
    }

    @Override
    public String toString(){
        return "Room: " + roomNumber + ", "
        + "checkIn: " + sdf.format(checkIn) + ", "
        + "checkOut: " + sdf.format(checkOut) + ", "
        + "duration: " + duration() + " nights";
    }


    public Integer getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(Integer roomNumber) {
        this.roomNumber = roomNumber;
    }

    public Date getCheckIn() {
        return checkIn;
    }

    public Date getCheckOut() {
        return checkOut;
    }

  
    
}