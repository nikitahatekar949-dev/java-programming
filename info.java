 public class info
 {
  public static void main(String args[])
  {
   int m1=85;
   int m2=69;
   int m3=73;
   int total = m1 + m2 + m3;
   double per=(total / 300.0) * 100;
   System.out.println("Marks 1=" + m1);
   System.out.println("Marks 2=" + m2);
   System.out.println("Marks 3=" + m3);
   
   System.out.println("Total Marks =" + total);
   System.out.println("Percentage =" + per);
   
   if(per>=90)
     {
     System.out.println("Grade A+");
     }
    else if(per>=80)
     {
       System.out.println("Grade A");
     }
    else if(per>=70)
     {
      System.out.println("Grade B");
     }
    else if(per>=60)
     {
      System.out.println("Grade C");
     }
    else if(per>=50)
     {
      System.out.println("Grade D");
     }
   else
     {
       System.out.println("Fail");
     }
  }
}  
  
