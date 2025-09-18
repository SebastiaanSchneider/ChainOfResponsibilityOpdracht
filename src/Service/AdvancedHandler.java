package Service;

public class AdvancedHandler extends SupportHandler{
    @Override
    public void handleRequest(String issue) {
        System.out.println("Ik ben de eindhalte en los alle moeilijke problemen op: " + issue);
    }
}
