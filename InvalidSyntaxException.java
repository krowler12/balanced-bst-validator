/*
 * Miguel Antivero
 * Project = BST builder
 * This class defines a checked exception that is thrown when a tree with invalid
 * syntax is input.
 */
package project3;

public class InvalidSyntaxException extends Exception {
	private static final long serialVersionUID = -346651546075256387L;
	
	//Constructor takes String message to create instance of specific error message
	public InvalidSyntaxException(String e) {
		//super Exception to initialize exception object
		super(e);
	}
}
