package Service;

public class SimpleHandler extends SupportHandler{
    @Override
    public void handle(String issue){
        if(issue.equalsIgnoreCase("password aanpassen")){
            System.out.println("BasisSupport: Ik heb je password aangepast!");
        }else if(handler != null){
            handler.handle(issue);
        }
    }
}
