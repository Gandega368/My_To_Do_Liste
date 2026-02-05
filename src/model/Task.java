package model;

public class Task {
    private int id;
    private String description;
    private boolean isDone;

    public Task(String description){
        this.description=description;
        this.isDone=false;
    }

    public String GetDescription(){
        return this.description;
    }
    public boolean GetDoneOrNot(){
        return this.isDone;
    }
    public int GetId(){
        return this.id;
    }
    public void SetId(int newId){
        this.id=newId;
    }

    public void  SetDescription(String newDescription){
        this.description=newDescription;
    }
    public void SetIsDone(boolean bool){
        this.isDone=bool;
    }
    /*public static void main(String[] args) {
        Task t= new Task("Il faut programmer un logiciel cette semaine.");
        System.out.println(t.GetDescription());
        System.out.println(t.GetDoneOrNot());
        t.SetDescription("Un logiciel est à faire");
        t.SetIsDone(true);
        System.out.println(t.GetDescription());
        System.out.println(t.GetDoneOrNot());
        
    }*/
}