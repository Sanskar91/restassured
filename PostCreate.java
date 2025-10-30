package models;
public class PostCreate {
    public String title;
    public String body;
    public int userId;
    public PostCreate() {}
    public PostCreate(String t, String b, int u){ title=t; body=b; userId=u; }
}
