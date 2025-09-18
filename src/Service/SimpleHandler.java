package Service;

public class SimpleHandler extends SupportHandler{
    @Override
    public void handleRequest(String issue){
        if(issue.equalsIgnoreCase("password aanpassen")){
            System.out.println("BasisSupport: Ik heb je password aangepast!");
        }else if(nextHandler != null){
            nextHandler.handleRequest(issue);
        }
    }
}
