/*
 * Miguel Antivero
 * Project = BST builder
 * This class is the main interface of the BST Builder. It prompts the user to enter
 * binary tree in preorder format and determines whether the tree is a BST and if the 
 * tree is balanced. 
 */
package project3;

import java.util.*;

public class Main {
	public static void main(String[] args) {
		
		//Initialize Scanner
		Scanner stdin = new Scanner(System.in);

		//While loop to prompt user for continuation of input
		while (true) {
			//Request binary tree in preorder form
			System.out.print("Enter a binary tree: ");
			//Read preorder form, trim ending or beginning white spaces
			String input = stdin.nextLine().trim();

			try {
				//Create instance of BT
				BinaryTree tree = new BinaryTree(input);
				//Print tree in indented form
				tree.printIndented();
				//If tree is BST and balanced print "BST is balanced"
				if (tree.isBinarySearchTree() && tree.isBalanced()) {
					System.out.println("It is a balanced binary search tree");
				//Else if tree is BST but not balanced, print "BST is not balanced"
				} else if (tree.isBinarySearchTree()) {
					System.out.println("It is a binary search tree but it is not balanced");
					//Create BT instance of current tree and print tree balanced
					BinaryTree treeBalanced = new BinaryTree(tree.getValues());
					treeBalanced.printIndented();
					//Print original and balanced tree height
					System.out.println("Original tree has height " + tree.getHeight());
					System.out.println("Balanced tree has height " + treeBalanced.getHeight());
				} else {
					//Else tree is not BST
					System.out.println("It is not a binary search tree");
					//Construct and print balanced tree
					BinaryTree treeBalanced = new BinaryTree(tree.getValues());
					treeBalanced.printIndented();
					//Print original and balanced tree height
					System.out.println("Original tree has height " + tree.getHeight());
					System.out.println("Balanced tree has height " + treeBalanced.getHeight());
				}
			//Print proper input error
			} catch (InvalidSyntaxException e) {
				System.out.println("Error: " + e.getMessage());
			}
			
			//Request user for more trees
			System.out.print("More trees? Y or N: ");
			String more = stdin.nextLine().trim();
			//If input != Y, break
			if (!more.equalsIgnoreCase("Y")) {
				break;
			}
		}
		
		//Close scanner
		stdin.close();
	}
}