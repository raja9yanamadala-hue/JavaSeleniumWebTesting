import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.Reader;

public class RestAPIResponseServerFile {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		
		Response response = given()
				.headers("Authentication","bearer token")
			//	.multiPart("FileLocation")
				.when()
				.post("https://json.response/create")
				.then()
				.log().all()
				
			
				//Read File
				
				
				
				FileInputStream file = new FileInputStream("fileLocation");
		        BufferedReader reader = new BufferedReader(file);
		        
		        String line = reader.readLine();
		        
		        while(line!=null)
		        {
		        	
		        	String fileData = 
		        	
		        }
				
		  
				
			String responseExtract = response.jsonPath().getSting("name");
		
		     Assert.assertEquals("Actuall", "Expected");
		       
		       // reading a file from Resonse object 
		       
		       
		       
		       
		       
		       

	}

}
