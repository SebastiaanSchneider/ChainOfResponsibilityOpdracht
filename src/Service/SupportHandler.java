package Service;

public abstract class SupportHandler implements Handler {
    protected Handler handler;

    public void setNext(Handler handler){
        this.handler = handler;
    }
}
