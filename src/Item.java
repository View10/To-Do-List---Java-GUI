import java.sql.Time;
import java.text.DateFormat;
import java.time.Instant;
import java.util.Calendar;
import java.util.Date;

public class Item {
    private String message;
    private String description;
    private final Date creationDate;
    private boolean isDone = false;

    public Item(String message){
        this.message = message;
        this.description = "";
        this.creationDate = Date.from(Instant.now());
    }

    public Item(String message, String description){
        this.message = message;
        this.description = description;
        this.creationDate = Date.from(Instant.now());
    }

    public String getMessage() {
        return message;
    }

    public String getDescription() {
        return description;
    }

    public Date getCreationDate() {
        return creationDate;
    }

    public boolean isDone() {
        return isDone;
    }

    public void setMessage(String message) {
        if (!message.isEmpty()){
            this.message = message;
        }
    }

    public void setDescription(String description) {
        if (description != null){
            this.description = description;
        }
    }

    public void setDone() {
        isDone = !isDone;
    }

    @Override
    public String toString() {
        String info = getMessage() + "\n" + getDescription() + "\n" + getCreationDate();

        if (isDone){
            info += "\nDone\n";
        }else {
            info += "\nUndone\n";
        }

        return info;
    }
}
