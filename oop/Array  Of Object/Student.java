public class Student
{
    private String name;
    private int id;
    private String dept;

    public Student()
    {

    }
    public Student(String name, int id, String dept)
    {
        this.name = name;
        this.id = id;
        this.dept = dept;
    }

    public void setName(String name)
    {
        this.name = name;
    }
    public String getName()
    {
        return name;
    }
    public void setId(int id)
    {
        this.id = id;
    }
    public int getId()
    {
        return id;
    }
    public void setDept(String dept)
    {
        this.dept = dept;
    }
    public String getDept()
    {
        return dept;
    }
	
	public void details()
	{
		System.out.println(name + "\n" + id + "\n" + dept + "\n");
	}
}