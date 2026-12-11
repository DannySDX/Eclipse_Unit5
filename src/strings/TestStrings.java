package strings;

public class TestStrings {
	
	public static int numSpaces(String str) {
		
		int nSp=0;
		char c;
		for(int i =0; i<str.length();i++) {
			 c = str.charAt(i);
			 if(c==' '||c=='\n'||c=='\t')
				 nSp++;
				 
			
			
		}
		return nSp;
	}
	
	public static String removeNonAlpha(String str) {
		String str2=new String();
		
		for(int i=0;i<str.length();i++) {
			if((str.charAt(i)>='A' && str.charAt(i)<= 'Z')||(str.charAt(i)>='a' && str.charAt(i)<= 'z'))
				str2+=str.charAt(i);
		}
		return str2;
	}
	public static String reverse(String str) {
		String str2=new String();
		for(int i = str.length()-1;i>=0;i--) {
			str2+=str.charAt(i);
		}
		return str2;
	}
	public static String reverse2(String str) {
		String str2=new String();
		for(int i = 0;i<str.length();i++) {
			str2=str.charAt(i)+str2;
		}
		return str2;
	}
	public static String askNames() {
		String strAll="";
		String strName;
		
		strName = Console.readString();
		while(!strName.equals("QUIT")) {
			strAll+= strName + " ";
			System.out.println("Enter a name | (Quit) to exit");
			strName= Console.readString();
		}
		return strAll;
	}
	
	public static void main(String[] args) {
		String str1 = "good morning";
		String str2 = "Good morning";
		
		System.out.println(str1.toUpperCase());
		System.out.println(str1.length()+" Characters");
		
		str1 = str1.trim();
		System.out.println(str1.length()+" Characters");
		System.out.println(str1.toUpperCase());
		System.out.println("Last Character: "+str2.charAt(str2.length()-1));
		
		if(str1.equalsIgnoreCase(str2))
			System.out.println("Exactly the same");
		System.out.println(TestStrings.numSpaces(str2));
		
		System.out.println(TestStrings.removeNonAlpha("esoihfse092309n ewui 230t 2b3ñisqiofq UVEFSD"));
		System.out.println(TestStrings.reverse2("Hello my name is!"));
		System.out.println(TestStrings.askNames());
	}
}
