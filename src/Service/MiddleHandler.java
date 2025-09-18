package Service;

public class MiddleHandler extends SupportHandler{
    @Override
    public void handle(String issue) {
        if (issue.equalsIgnoreCase("software bug")) {
            System.out.println("MiddenSupport: Ik heb je bug opgelost!");
        } else if (handler != null) {
            handler.handle(issue);
        }
    }
}
