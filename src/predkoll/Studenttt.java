package predkoll;
class Studenttt {
 
	int id;
 String ime;
 int starost;
 
 
 
 Studenttt(int i,String n){
	 id=i;
	 ime=n;
 }
 
 
 Studenttt(int i,String n,int a){ 
	 id=i;
	 ime=n;
	 starost=a;
 }
 
 
 void display() {
	 System.out.println(id +" " + ime+" "+ starost);	 
 }
 
 
 
 public static void main(String args[]) {
	 Studenttt s1=new Studenttt(111,"Petar");
	 Studenttt s2=new Studenttt(222,"Marko",25);
	 s1.display();
	 s2.display();
	 
 }
	 
}
