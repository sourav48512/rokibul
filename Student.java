class Student 
{
	private String	name;
	private String id;
	private String department ;
	private float cgpa;
  public Student ()
  {
	    
	  System.out.println ("Empty Constructor");
  }
  public Student ( String name, String id, String department, float cgpa)
  {
    System.out.println ("P- constructor");
	Set Name (name);
	set id (Id);
	set department (department);
	setCgpa (cgpa);
  }
	public void setName (String name)
	{
	  this.name=name;
	}
  public String getName ()
  {
    return name:
  }
   public void setid (String id)
   {
    this.id =id;
   }
   public String getid ()
   {
	   return id;
   }
  public void setdepartment (String department)
  {
	  this.department=department;
  }
  public String getdepartment ()
  {
	  return department;
  }
  public void setCgpa ( float cgpa)
  ( 
  if ( Cgpa >=0 && cgpa <=4)
  {
	  this.cgpa=cgpa;
  }
  else
  { 
     System.out.println ("Invaild  CGPA");
	 
  }
}
  public float getCgpa ()
  {
	  return Cgpa;
  }
  public void ShowInfo ()
  {
	  System.out.println ( "-----------");
	  
	   System.out.println ("ID:"+id);
	   
	    System.out.println ("Name:"+ name);
		
		 System.out.println ( "Department :+ department);
		 System.out.println  ("Cgpa :+ Cgpa);
		 	  System.out.println ( "-----------");
	 )
	 
	 )
	 