package partners;

public abstract class Partner {
    protected int id;
    protected String name;
    protected String contact;

    public Partner(int id, String name, String contact){
        this.id = id;
        this.name = name;
        this.contact = contact;
    }

    public abstract String getRole();
    public int getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public String getContact(){
        return contact;
    }

}
