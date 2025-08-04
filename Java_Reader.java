//Programmer: John A. Bevil
//Start Date: 10/27/2024
//End Date: 11/30/2024
//Program: Java-Reader
//Description: Program will allow a user to input a file directory to a java file and return a UML Diagram of the class

import java.util.*;
import java.io.*;
public class Java_Reader {
	
	public static class UMLClass{
		
		//Attributes
		private String parentClass;
		private String title;
		private ArrayList<UMLVariable> variables = new ArrayList<UMLVariable>();
		private ArrayList<UMLMethod> methods = new ArrayList<UMLMethod>(); 
		
		//Constructors
		
		//Default Constructor
		public UMLClass(){
			
		}
		
		//Specified characteristics
		public UMLClass(String pClass, String name, ArrayList<UMLVariable> attributes, ArrayList<UMLMethod> processes){
			parentClass = pClass;
			title = name;
			variables = attributes;
			methods = processes;
		}
		
		//Setters
		public void setPClass(String pClass) {
			parentClass = pClass;
		}
		
		public void setTitle(String name) {
			title = name;
		}
		
		public void setVariables(ArrayList<UMLVariable> attributes) {
			variables = attributes;
		}
		public void setMethods(ArrayList<UMLMethod> processes) {
			methods = processes;
		}
		//Getters
		public String getPClass() {
			return parentClass;
		}
		public String getTitle() {
			return title;
		}
		public ArrayList<UMLVariable> getVariables(){
			return variables;
		}
		public ArrayList<UMLMethod> getMethods(){
			return methods;
		}
		
		//*****
		//MAKE A UML DIAGRAM DISPLAY METHOD
		//*****
		
		public void printclass() {
			System.out.println("---------------------------------------------");
			System.out.println("Parent: " + parentClass);
			System.out.println("Classe name: " + title);
			System.out.println("---------------------------------------------");
			for(int i = 0; i<variables.size();i++) {
				System.out.println(variables.get(i).getScope()+variables.get(i).getName()+ " : " + variables.get(i).getType());
			}
			System.out.println("---------------------------------------------");
			for(int i = 0; i<methods.size();i++) {
				System.out.println(methods.get(i).getScope()+methods.get(i).getName()+ "() : " + methods.get(i).getReturnType());
			}
			System.out.println("---------------------------------------------");
		}
	}
	
	//Elements to define the elements of a variable.
	public static class UMLVariable{
		
		//Attributes
		private String name;
		private String dataType;
		private char scope; // + for public, - for private, # for protected
		
		//Constructor
		
		//default constructor
		public UMLVariable(){
			
		}
		
		//Specified characteristics constructor
		public UMLVariable(String title, String type, char privacy){
			name = title;
			dataType = type;
			scope = privacy;
		}
		
		//Setters
		public void setName(String title) {
			name = title;
		}
		public void setDataType(String type) {
			dataType = type;
		}
		public void setScope(char privacy) {
			scope = privacy;
		}
		
		//Getters
		public String getName() {
			return name;
		}
		public String getType() {
			return dataType;
		}
		public char getScope() {
			return scope;
		}
	}
	
	//Object to define the elements of a method
	public static class UMLMethod{
		
		//Attributes
		private String name;
		private String returnType;
		private ArrayList<String> parameters = new ArrayList<String>();
		private char scope;
		
		//Constructor
		
		//Default constructor
		public UMLMethod() {
			
		}
		//Specified characteristics constructor
		public UMLMethod(String title, String type, ArrayList<String> parameters, char scope) {
			name = title;
			returnType = type;
			this.parameters = parameters;
			this.scope = scope;
		}
		
		//Setters
		public void setName(String title) {
			name = title;
		}
		public void setReturnType(String type) {
			returnType = type;
		}
		public void setParameters(ArrayList<String> parameters) {
			this.parameters = parameters;
		}
		public void setScope(char scope) {
			this.scope = scope;
		}
		//Getters
		public String getName() {
			return name;
		}
		public String getReturnType() {
			return returnType;
		}
		public ArrayList<String> getParameters(){
			return parameters;
		}
		public char getScope() {
			return scope;
		}
		
	}
	//Method of finding and separating out classes within the code.
	public static void javaReader(File code, ArrayList<String> dataTypes) {
		try {
			BufferedReader in = new BufferedReader(new FileReader(code));
			String line;
			ArrayList<UMLClass> classes = new ArrayList<UMLClass>();
			//Variables for temporary storage of attributes of a class
			String cTitle = " ";
			char cScope = ' ';
			String pClass = " ";
			ArrayList<UMLVariable> cVariables = new ArrayList<UMLVariable>();
			ArrayList<UMLMethod> cMethods = new ArrayList<UMLMethod>();
			//Variables for temporary storage of attributes of a variable
			String vName = " ";
			String vType;
			char vScope;
			//variables for temporary storage of attributes of a method
			String mName = " ";
			String mReturn = " ";
			char mScope = ' ';
			ArrayList<String> mParameters = new ArrayList<String>();
			//Reading the file line by line.
			int bracket = 0; // Variable used to keep track of opening and closing of brackets to find class method and if statement scopes.
			while((line = in.readLine()) != null) {
				
				//Getting rid of the contents of comments and strings
				if(line.contains("//")) {
					line = line.substring(0, line.indexOf("//"));
				}
				//Make line cycle until it finds "*/" if only /* is found.
				if(line.contains("/*") && !line.contains("*/")) {
					while((line = in.readLine()) != null && !line.contains("*/")) {
						
					}
					
				}
				if(line.contains("/*") && line.contains("*/")) {
					line = line.replace(line.substring(line.indexOf("/*"), line.indexOf("*/")), "");
				}
				if(line.contains("\"") && !line.contains(" \"\"\" ")) {
					line = line.replace(line.substring(line.indexOf("\""), line.indexOf("\"",line.indexOf("\"")+1)+1), "");
				}
				
				//If a class is found, it will be split into individual words, and the title will be found after the declaration of the "class"
				if(line.contains(" class ") && !line.contains("\"")) {
					//identifying class name and parent class
					if(line.contains("public")) {
						cScope = '+';
					}else if(line.contains("private")) {
						cScope = '-';
					}else {
						cScope = '#';
					}
					String[] classLine = line.split(" |\\(|\\)");
					
					for(int i = 0; i<classLine.length;i++) {
						if(classLine[i].contains("class")) { // If the element is class, it will be followed by the class title
							
							cTitle = classLine[i+1].replace("{", " ");
						} else if(classLine[i].contains("extends")) { //If the class has a parent class
							pClass = classLine[i+1].replace("{", " ");
						}
					}
					bracket++;
					
					
				}
				
				
				while(bracket >= 1 && (line = in.readLine()) != null) {
					
					//If primitive data type is detected
					if((line.contains("String") || line.contains("int") || line.contains("boolean") || line.contains("char") || line.contains("byte") || line.contains("short") || line.contains("long") || line.contains("float") || line.contains("double")) && !line.contains("{")) {
						String[] variableLine = Arrays.copyOfRange(line.split(" "), 2, line.split(" ").length);
						//use detection of scope words to find scope, type, and name.
						switch(variableLine[0]) {
						case "public":
							vScope = '+';
							vType = variableLine[1];
							if(variableLine[2].contains("=")) {
								vName = variableLine[2].substring(0,variableLine[2].indexOf("=")+1);
							}else
								vName = variableLine[2];
							break;
						case "private":
							vScope = '-';
							vType = variableLine[1];
							if(variableLine[2].contains("=")) {
								vName = variableLine[2].substring(0,variableLine[2].indexOf("=")+1);
							}else
								vName = variableLine[2];
							
							break;
						default:
							vScope = '#';
							vType = variableLine[0];
							if(variableLine[1].contains("=")) {
								vName = variableLine[1].substring(0,variableLine[1].indexOf("=")+1);
							}else
								vName = variableLine[1];
							break;
						}
						
						cVariables.add(new UMLVariable(vType, vName, vScope));
					}
					
					//Checking for non-primitive datatypes entered in by user.
					for(int i = 0; i<dataTypes.size();i++) {
						if(line.contains(dataTypes.get(i)) && !line.contains("{")) {
							String[] variableLine = Arrays.copyOfRange(line.split(" "), 2, line.split(" ").length);
							
							//use detection of scope words to find scope, type, and name.
							switch(variableLine[2]) {
							case "public":
								vScope = '+';
								vType = variableLine[1];
								if(variableLine[2].contains("=")) {
									vName = variableLine[2].substring(0,variableLine[2].indexOf("=")+1);
								}else
									vName = variableLine[2];
								break;
							case "private":
								vScope = '-';
								vType = variableLine[1];
								if(variableLine[2].contains("=")) {
									vName = variableLine[2].substring(0,variableLine[2].indexOf("=")+1);
								}else
									vName = variableLine[2];
								
								break;
							default:
								vScope = '#';
								vType = variableLine[0];
								if(variableLine[1].contains("=")) {
									vName = variableLine[1].substring(0,variableLine[1].indexOf("=")+1);
								}else
									vName = variableLine[1];
								break;
							}
							cVariables.add(new UMLVariable(vType, vName, vScope));
						}
					}
					
					if((line.contains("String") || line.contains("int") || line.contains("boolean") || line.contains("char") || line.contains("byte") || line.contains("short") || line.contains("long") || line.contains("float") || line.contains("double") || line.contains("void")) && line.contains("{") && !line.contains("++") && !line.contains("--")) {
						String[] methodLine = Arrays.copyOfRange(line.split(" |\\(|\\)"), 2, line.split(" |\\(|\\)").length);
						//use detection of scope words to find scope, type, and name.
						switch(methodLine[0]) {
						case "public":
							mScope = '+';
							mReturn = methodLine[1];
							mName = methodLine[2];
							for(int i = 3;i<methodLine.length;i++) {
								switch(methodLine[i]) {
								case(" String"):
									mParameters.add("String");
									break;
								case(" int"):
									mParameters.add("int");
									break;
								case(" boolean"):
									mParameters.add("boolean");
									break;
								case(" char"):
									mParameters.add("char");
									break;
								case(" byte"):
									mParameters.add("byte");
									break;
								case(" short"):
									mParameters.add("short");
									break;
								case(" long"):
									mParameters.add("long");
									break;
								case(" float"):
									mParameters.add("float");
									break;
								case(" double"):
									mParameters.add("double");
									break;
								}
							}
							break;
						case "private":
							mScope = '-';
							mReturn = methodLine[1];
							mName = methodLine[2];
							for(int i = 3;i<methodLine.length;i++) {
								switch(methodLine[i]) {
								case(" String"):
									mParameters.add("String");
									break;
								case(" int"):
									mParameters.add("int");
									break;
								case(" boolean"):
									mParameters.add("boolean");
									break;
								case(" char"):
									mParameters.add("char");
									break;
								case(" byte"):
									mParameters.add("byte");
									break;
								case(" short"):
									mParameters.add("short");
									break;
								case(" long"):
									mParameters.add("long");
									break;
								case(" float"):
									mParameters.add("float");
									break;
								case(" double"):
									mParameters.add("double");
									break;
								}
							}
							break;
						default:
							mScope = '#';
							mReturn = methodLine[0];
							mName = methodLine[1];
							for(int i = 2;i<methodLine.length;i++) {
								switch(methodLine[i]) {
								case(" String"):
									mParameters.add("String");
									break;
								case(" int"):
									mParameters.add("int");
									break;
								case(" boolean"):
									mParameters.add("boolean");
									break;
								case(" char"):
									mParameters.add("char");
									break;
								case(" byte"):
									mParameters.add("byte");
									break;
								case(" short"):
									mParameters.add("short");
									break;
								case(" long"):
									mParameters.add("long");
									break;
								case(" float"):
									mParameters.add("float");
									break;
								case(" double"):
									mParameters.add("double");
									break;
								}
							}
							break;
						}
						cMethods.add(new UMLMethod(mName, mReturn, mParameters, mScope));
					}
					
					for(int i = 0; i<dataTypes.size();i++) {
						if(line.contains(dataTypes.get(i)) && line.contains("{") && !line.contains("++") && !line.contains("--")) {
							String[] methodLine = Arrays.copyOfRange(line.split(" |\\(|\\)"), 2, line.split(" |\\(|\\)").length);
							//use detection of scope words to find scope, type, and name.
							switch(methodLine[0]) {
							case "public":
								mScope = '+';
								mReturn = methodLine[1];
								mName = methodLine[2];
								for(int k = 3;k<methodLine.length;k++) {
									switch(methodLine[k]) {
									case(" String"):
										mParameters.add("String");
										break;
									case(" int"):
										mParameters.add("int");
										break;
									case(" boolean"):
										mParameters.add("boolean");
										break;
									case(" char"):
										mParameters.add("char");
										break;
									case(" byte"):
										mParameters.add("byte");
										break;
									case(" short"):
										mParameters.add("short");
										break;
									case(" long"):
										mParameters.add("long");
										break;
									case(" float"):
										mParameters.add("float");
										break;
									case(" double"):
										mParameters.add("double");
										break;
									}
								}
								break;
							case "private":
								mScope = '-';
								mReturn = methodLine[1];
								mName = methodLine[2];
								for(int k = 3;k<methodLine.length;k++) {
									switch(methodLine[k]) {
									case(" String"):
										mParameters.add("String");
										break;
									case(" int"):
										mParameters.add("int");
										break;
									case(" boolean"):
										mParameters.add("boolean");
										break;
									case(" char"):
										mParameters.add("char");
										break;
									case(" byte"):
										mParameters.add("byte");
										break;
									case(" short"):
										mParameters.add("short");
										break;
									case(" long"):
										mParameters.add("long");
										break;
									case(" float"):
										mParameters.add("float");
										break;
									case(" double"):
										mParameters.add("double");
										break;
									}
								}
								break;
							default:
								mScope = '#';
								mReturn = methodLine[0];
								mName = methodLine[1];
								for(int k = 2;k<methodLine.length;k++) {
									switch(methodLine[k]) {
									case(" String"):
										mParameters.add("String");
										break;
									case(" int"):
										mParameters.add("int");
										break;
									case(" boolean"):
										mParameters.add("boolean");
										break;
									case(" char"):
										mParameters.add("char");
										break;
									case(" byte"):
										mParameters.add("byte");
										break;
									case(" short"):
										mParameters.add("short");
										break;
									case(" long"):
										mParameters.add("long");
										break;
									case(" float"):
										mParameters.add("float");
										break;
									case(" double"):
										mParameters.add("double");
										break;
									}
								}
								break;
								
							}
							cMethods.add(new UMLMethod(mName, mReturn, mParameters, mScope));
						}
					}
					
					
					if(line.contains("{")) {
						bracket ++;
					}
					if(line.contains("}")) {
						bracket --;
					}
				}
				
				//make class here
				if(bracket == 0) {
					classes.add(new UMLClass(pClass,cTitle, cVariables, cMethods));
				}
				
			}
			
			for(int i = 0; i < classes.size(); i++) {
				classes.get(i).printclass();
			}
		}
		catch(IOException e) {
			System.out.println("IO File Exception occured, please restart program.");
		}
	}
	
	public static void main(String[] args) {
		ArrayList<String> dataTypes = new ArrayList<String>();
		Scanner input = new Scanner(System.in);
		System.out.println("Please enter the names of unique dataTypes in your program that are non-primitive, pressing enter after each entry. When done, enter '0': ");
		String dataType;
		dataType = input.nextLine();
		while(!dataType.equals("0")) {
			dataTypes.add(dataType);
			dataType = input.nextLine();
		}
		System.out.println("Now enter the name or file directory of your .java file: ");
		String name = input.nextLine();
		File javaFile = new File(name + ".java");
		javaReader(javaFile,dataTypes);

	}

}
