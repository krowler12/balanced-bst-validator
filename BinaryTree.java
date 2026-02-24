/*
 * Miguel Antivero
 * Project = BST builder
 * This class defines the binary tree. It takes a string in preorder format
 * and builds a BST. This class also analyzes the string for input errors. 
 * Additionally, this class offers methods to get height, values, and balance a BST
 */
package project3;

import java.util.*;

class BinaryTree {
	private Node root;
	
	//Constructor accepts string in preorder to construct BST 
	public BinaryTree(String preorder) throws InvalidSyntaxException {
		
		//If string is empty throw Invalid Input
		if (preorder == null || preorder.isEmpty()) {
			throw new InvalidSyntaxException("*Invalid Input*");
		}
		
		//Stack to keep track of Nodes
		Stack<Node> stack = new Stack<>();
		//SB to construct numbers
		StringBuilder sb = new StringBuilder();
		//Boolean, flag if number is expected 
		boolean expectingNumber = true;
		
		//For-loop iterates through each character in string
		for (int i = 0; i < preorder.length(); i++) {
			char ch = preorder.charAt(i);
			//Check if current character is (, ) or *
			if (ch == '(' || ch == ')' || ch == '*') {
				//If sb contains characters, parse number
				if (sb.length() > 0) {
					try {
						//Parse string to integer value
						int value = Integer.parseInt(sb.toString());
						//Create new node
						Node node = new Node(value);
						//If stack is empty, create node as root
						if (stack.isEmpty()) {
							root = node;
						} else {
							//Else link node as child of top node in stack
							Node parent = stack.peek();
							if (parent.left == null) {
								parent.left = node;
							} else {
								parent.right = node;
							}
						}
						//Push node to stack
						stack.push(node);
						//Reset sb
						sb.setLength(0);
						//Flag number processed
						expectingNumber = false;
					//If character cannot be parsed as integer, throw "Data is not an integer"
					} catch (NumberFormatException e) {
						throw new InvalidSyntaxException("Data is Not an Integer");
					}
				}
				//If current character is ) and stack is empty, throw "missing left parenthesis"
				if (ch == ')') {
					if (stack.isEmpty()) {
						throw new InvalidSyntaxException("Missing Left Parenthesis");
					}
					//Otherwise pop node from stack
					stack.pop();
				}
			//If current character is an integer
			} else if (Character.isDigit(ch)) {
				//add digit to sb and flag expecting number to true
				sb.append(ch);
				expectingNumber = true;
			//Check if current character is not a whitespace throw "Data is Not an Integer"
			} else if (!Character.isWhitespace(ch)) {
				throw new InvalidSyntaxException("Data is Not an Integer");
			}
		}
		//If stack is not empty, throw "missing right parenthesis"
		if (!stack.isEmpty()) {
			throw new InvalidSyntaxException("Missing Right Parenthesis");
		}
		//If expectingNumber is set to true after processing all character throw "Incomplete Tree"
		if (expectingNumber) {
			throw new InvalidSyntaxException("Incomplete Tree");
		}
	}

	//Constructor accepts array list and constructs BST
	public BinaryTree(ArrayList<Integer> values) {
		//sort array list of integers and construct BST 
		root = sortedArrayToBST(values, 0, values.size() - 1);
	}

	//Convert sorted array values to BST. Take start and ending index
	private Node sortedArrayToBST(ArrayList<Integer> values, int start, int end) {
		//If start is greater than ending, array is empty
		if (start > end) {
			return null;
		}
		//Calculate middle index
		int mid = (start + end) / 2;
		//Create new node with value at middle index
		Node node = new Node(values.get(mid));
		//Construct left subtree then right by dividing array into halves
		//Left subtree use mid - 1
		node.left = sortedArrayToBST(values, start, mid - 1);
		//Right subtree use mid + 1
		node.right = sortedArrayToBST(values, mid + 1, end);
		//Return node after building left and right subtrees
		return node;
	}

	//Method output BST in indented form
	public void printIndented() {
		//Call overload method with root node of BT with initial depth of 0
		printIndented(root, 0);
	}

	//Recursive method to print BST indented
	private void printIndented(Node node, int depth) {
		//If current node is null, return nothing
		if (node == null) {
			return;
		}
		//Indent first node
		System.out.print("   ");
		//Create indentation based on depth of node
		for (int i = 0; i < depth; i++) {
			System.out.print("   ");
		}
		//Print node after proper indentation
		System.out.println(node.data);
		//Increment depth by 1 for child nodes
		printIndented(node.left, depth + 1);
		printIndented(node.right, depth + 1);
	}

	//Method that returns whether the tree is a BST
	public boolean isBinarySearchTree() {
		//Call private method using root with both min and max null
		return isBinarySearchTree(root, null, null);
	}

	//Overload method to check whether the subtree rooted at node is BST
	private boolean isBinarySearchTree(Node node, Integer min, Integer max) {
		//If current node is null, end of branch is reached.
		if (node == null) {
			//Return true, indicate subtree is BST
			return true;
		}
		//If data violates BST property return false (Subtree is not a BST)
		if ((min != null && node.data <= min) || (max != null && node.data >= max)) {
			return false;
		}
		//Ensure left subtree is less than current node and right subtree is greater than current node
		return isBinarySearchTree(node.left, min, node.data) && isBinarySearchTree(node.right, node.data, max);
	}

	//Method that returns whether the tree is balanced
	public boolean isBalanced() {
		//Call overload method using root
		return isBalanced(root) != -1;
	}

	//Overload method to check if subtree rooted at node is balanced
	private int isBalanced(Node node) {
		//If current node is null return 0 (height of subtree = 0)
		if (node == null) {
			return 0;
		}
		//If left subtree is not balanced, return -1 (subtree not balanced)
		int leftHeight = isBalanced(node.left);
		if (leftHeight == -1) {
			return -1;
		}
		//If right subtree is not balanced or absolute difference in height between
		//left and right subtree is greater than 1, return -1 (subtree not balanced)
		int rightHeight = isBalanced(node.right);
		if (rightHeight == -1 || Math.abs(leftHeight - rightHeight) > 1) {
			return -1;
		}
		//If both subtrees are balanced, return height of the current higher subtree + 1
		return Math.max(leftHeight, rightHeight) + 1;
	}

	//Method that returns height of the tree
	public int getHeight() {
		//Call overload method using root
		return getHeight(root) - 1;
	}

	//Overload method to compute height of subtree rooted at node
	private int getHeight(Node node) {
		//If node is null, return height 0
		if (node == null) {
			return 0;
		}
		//Recursively call method to compute height of children, returning max height
		return Math.max(getHeight(node.left), getHeight(node.right)) + 1;
	}

	//Method that returns an array list of the values in the tree
	public ArrayList<Integer> getValues() {
		//Initialize array list of values
		ArrayList<Integer> values = new ArrayList<>();
		//Call inTraversal to populate array list sorted
		inTraversal(root, values);
		//Return array list
		return values;
	}

	//Method to collect values of BT 
	private void inTraversal(Node node, ArrayList<Integer> values) {
		//If current node is null, no actions are needed.
		if (node == null) {
			return;
		}
		//Traverse left subtree
		inTraversal(node.left, values);
		//Add data of current node to array list
		values.add(node.data);
		//Traverse right subtree 
		inTraversal(node.right, values);
	}
	
	//Method to represent node in BST. 
	private class Node {
		//Initialize node data and children
		int data;
		Node left, right;
		//Construct node, set left and right child nodes to null
		public Node(int data) {
			this.data = data;
			this.left = this.right = null;
		}
	}
}
