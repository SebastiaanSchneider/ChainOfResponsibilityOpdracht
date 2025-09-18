package Service;

public interface Handler {
    public void setNext(Handler handler);
    public void handle(String issue);
}
