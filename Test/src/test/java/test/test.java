package test;

public class test {

	public static void main(String[] args) {
		//WebDriver driver=new ChromeDriver();
		//driver.get("https://www.makemytrip.com/");
		
		//driver.findElement(By.id("fromCity")).sendKeys("maa");
		
		//driver.findElement(By.xpath("//p[contains(text(),\"Chennai International Airport\")]")).click();
		
//		String str="Elephant";
//		//Output ="*l**ph***nt"
//		str=str.toLowerCase();
//		for(int i=0;i<str.length();i++) {
//			if(str.charAt(i)== 'a' || str.charAt(i)== 'e' || str.charAt(i)== 'i' || str.charAt(i)== 'o' || str.charAt(i)== 'u' ) {
//				System.out.println("*");
//			}
//			else {
//				System.out.println(str.charAt(i));
//			}
//		}
		
		
		        String input = "Elephant";
		        // Convert the input string to lowercase for easier vowel checking
		        String lowerCaseInput = input.toLowerCase();
		        StringBuilder result = new StringBuilder();

		        for (int i = 0; i < input.length(); i++) {
		            char originalChar = input.charAt(i);
		            char lowerChar = lowerCaseInput.charAt(i);

		            // Check if the character is a vowel
		            if (lowerChar == 'a' || lowerChar == 'e' || lowerChar == 'i' || lowerChar == 'o' || lowerChar == 'u') {
		                result.append('*');
		            } else {
		                result.append(originalChar);
		            }
		        }

		        System.out.println(result.toString());
		    }
		

	
	
	}

