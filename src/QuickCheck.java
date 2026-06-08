/**
 * A utility class for performing operations on a binary tree of Strings.
 */
public class QuickCheck {

  /**
   * Prints all strings longer than 7 characters in a tree.
   * The strings should be printed in pre-order.
   * Each qualifying string should appear on its own line.
   * 
   * If the node itself is null, the method should print nothing.
   * 
   * You can assume that there are no null Strings stored in the tree nodes.
   *
   * @param node the root node of the binary tree
   */
  public static void printLongerThan7(TreeNode<String> node) {
    if (node == null) return;
    if (node.value.length() > 7) {
      System.out.println(node.value);
    }
    printLongerThan7(node.left);
    printLongerThan7(node.right);
  }

  // if node == null, return 0
  // if node length is > than 7 -> i add val to sum
  // else i dont add val to sum
  // then i call method on left and right node and add those to sum as well

  /**
   * Returns the sum of all nodes holding odd numbers.
   * 
   * If the node itself is null, return 0.
   * 
   * You can assume there are no null Integers held in the values.
   *
   * @param node the root node of the binary tree
   * @return the sum of all odd-valued nodes
   */
  public static int oddSum(TreeNode<Integer> node) {
    if (node == null) return 0;
    int sum = 0;
    if (node.value % 2 != 0) {
      sum += node.value;
    }
    sum += oddSum(node.left);
    sum += oddSum(node.right);
    return sum;
  }
}

// if node == null, return 0
// have sum as 0
// if node isnt divisble by 2, add val to sum
// then call method on left and right node and add those to sum as well

// node == null --> return 0
// sum = 0
// int current = node.value % 2 != 0 or node.value % 2 == 0
//return current + oddSum(node.left) + oddSum(node.right)