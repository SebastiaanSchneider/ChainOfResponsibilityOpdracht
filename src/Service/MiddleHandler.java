package Service;

public class MiddleHandler extends SupportHandler{
    @Override
    public void handleRequest(String issue) {
        if (issue.equalsIgnoreCase("software bug")) {
            System.out.println("MiddenSupport: Ik heb je bug opgelost!");
        } else if (nextHandler != null) {
            nextHandler.handleRequest(issue);
        }
    }
}
