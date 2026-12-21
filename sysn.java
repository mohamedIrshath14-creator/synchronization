import java.io.*;


class Folder{
	public synchronized void accessTheNote(String msg){
		
	try{
		for (int i=1;i<=10;i++){
			System.out.println(msg);
			Thread.sleep(1000);
		}
	}
	catch(InterruptedException ex){}
	}
}

class student1 extends Thread{
	public Folder fdr;

	public void run(){
		fdr.accessTheNote("File is in reading process");
	}
}


class student2 extends Thread{
	public Folder fdr;

	public void run(){
		fdr.accessTheNote("file is in editing process");
	}
}

class sync{
	public static void main (String []args){
		Folder obj=new Folder();

		student1 s1=new student1();
		student2 s2=new student2();

		System.out.println("\n ---------------------------- " + "\n File Status:" + "\n  ---------------------------- ");

		s1.fdr=obj;
		s2.fdr=obj;
		
		
		s1.start();	
		s2.start();
	}
	
}
