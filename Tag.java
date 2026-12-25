import java.util.*;
import java.util.regex.*;
import java.io.*;


public class Tag {
	String tagName = null;
	String content = null;
	Vector<Tag> children;
	// Vector <Tag> objects = new Vector<>();

	//contact.chidren(i)

	public Tag() {}

	public Tag(String tagName, String content) {
	    this.tagName = tagName;
	    this.content = content;
	    this.children = new Vector<>();
	}

	public String toString() {

	    return "\nName: " + tagName +
	           "\nContent: " + content;
	}


	public Tag RecursiveExtraction(String data, Tag currentObject) {

		// String fileRegex = "(<[^\\/].*>)(.*)(<.*>)";
		// String fileRegex = "<((?i)\\w+)>(.*?)</(?i)\\1>";
		String fileRegex = "<((?i)\\w+)>(.*?)<((?i)/\\1)>";
		Pattern fileRegexPattern = Pattern.compile(fileRegex);
		Matcher fileRegexMatcher = fileRegexPattern.matcher(data);
		Tag newTag = null;

		while(fileRegexMatcher.find()) {
			tagName = fileRegexMatcher.group(1);
			// System.out.println(tagName);

			String contentRegex = "^<";
			Pattern contentRegexPattern = Pattern.compile(contentRegex);
			Matcher contentRegexMatcher = contentRegexPattern.matcher(fileRegexMatcher.group(2));

			newTag = new Tag(tagName, null);

			if(contentRegexMatcher.find()){
				RecursiveExtraction(fileRegexMatcher.group(2), newTag);
			}
			else{
				content = fileRegexMatcher.group(2);
				newTag.content = content;
			}


			if(currentObject != null) {
				currentObject.children.add(newTag);
			}
		}

		// System.out.println(currentObject.children.get(0));
		// printVector(currentObject.children);
		return newTag;
	}

	// public void printVector(Vector<Tag> v){
	// 	if(v != null) {
	// 		for(Tag t: v) {
	// 			System.out.print(t);
	// 		}
	// 		System.out.println();
	// 	}
	// }

}



	// public void Extract() {

	// 	try {
	// 		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

	// 		File file = new File("Contacts.xml");

	// 		StringBuilder data = new StringBuilder();

	// 		if(file.exists()) {
 
	// 			BufferedReader bfis = new BufferedReader(new FileReader(file));

	// 			String line;

	// 			while((line = bfis.readLine()) != null) {
	// 				data.append(line);
	// 			}


	// 			// // String fileRegex = "(<[^\\/].*>)(.*)(<.*>)";
	// 			// String fileRegex = "<(\\w+)>(.*?)</(\\1)>";
	// 			// Pattern fileRegexPattern = Pattern.compile(fileRegex);
	// 			// Matcher fileRegexMatcher = fileRegexPattern.matcher(data);

	// 			// while(fileRegexMatcher.find()) {
	// 			// 	tagName = fileRegexMatcher.group(1);

	// 			// 	String contentRegex = "^<";
	// 			// 	Pattern contentRegexPattern = Pattern.compile(contentRegex);
	// 			// 	Matcher contentRegexMatcher = contentRegexPattern.matcher(fileRegexMatcher.group(2));

	// 			// 	if(contentRegexMatcher.find()){
	// 			// 		content = null;
	// 			// 	}
	// 			// 	else{
	// 			// 		content = fileRegexMatcher.group(2);
	// 			// 	}
				

	// 			// 	String object = fileRegexMatcher.group(2);

	// 			// 	String objectRegex = "<(\\w+)>(.*?)</(\\1)>";
	// 			// 	Pattern objectRegexPattern = Pattern.compile(objectRegex);
	// 			// 	Matcher objectRegexMatcher = objectRegexPattern.matcher(object);


	// 			// 	while(objectRegexMatcher.find()) {
	// 			// 		// System.out.println(objectRegexMatcher.group(2));

	// 			// 		tagName = objectRegexMatcher.group(1);

	// 			// 		contentRegex = "^<";
	// 			// 		contentRegexPattern = Pattern.compile(contentRegex);
	// 			// 		contentRegexMatcher = contentRegexPattern.matcher(objectRegexMatcher.group(2));

	// 			// 		if(contentRegexMatcher.find()){
	// 			// 			content = null;
	// 			// 		}
	// 			// 		else{
	// 			// 			content = objectRegexMatcher.group(2);
	// 			// 		}

	// 			// 		System.out.println(objectRegexMatcher.group(2));


	// 			// 	}

	// 		}
	// 	}catch(IOException e) {
	// 		e.printStackTrace();
	// 	}
	// } 