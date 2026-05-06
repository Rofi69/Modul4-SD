public class MajapahitBST {
    static class Node {
        String name;
        Node left, right;

        Node(String name) {
            this.name = name;
            this.left = null;
            this.right = null;
        }
    }

    Node root;

    MajapahitBST() {
        root = null;
    }

    void insert(String name) {
        root = insertRec(root, name);
    }

    private Node insertRec(Node node, String name) {
        if (node == null) {
            return new Node(name);
        }

        int cmp = name.compareTo(node.name);

        if (cmp < 0) {
            node.left = insertRec(node.left, name);
        } else if (cmp > 0) {
            node.right = insertRec(node.right, name);
        }

        return node;
    }

    void inOrder() {
        inOrderRec(root);
    }

    private void inOrderRec(Node node) {
        if (node != null) {
            inOrderRec(node.left);
            System.out.print(node.name + " -> ");
            inOrderRec(node.right);
        }
    }

    void preOrder() {
        preOrderRec(root);
    }

    private void preOrderRec(Node node) {
        if (node != null) {
            System.out.print(node.name + " -> ");
            preOrderRec(node.left);
            preOrderRec(node.right);
        }
    }

    void postOrder() {
        postOrderRec(root);
    }

    private void postOrderRec(Node node) {
        if (node != null) {
            postOrderRec(node.left);
            postOrderRec(node.right);
            System.out.print(node.name + " -> ");
        }
    }

    boolean search(String name) {
        return searchRec(root, name);
    }

    private boolean searchRec(Node node, String name) {
        if (node == null) {
            return false;
        }

        int cmp = name.compareTo(node.name);

        if (cmp == 0) {
            return true;
        } else if (cmp < 0) {
            return searchRec(node.left, name);
        } else {
            return searchRec(node.right, name);
        }
    }

    String findMin() {
        if (root == null) return null;
        Node current = root;
        while (current.left != null) {
            current = current.left;
        }
        return current.name;
    }

    String findMax() {
        if (root == null) return null;
        Node current = root;
        while (current.right != null) {
            current = current.right;
        }
        return current.name;
    }

    void delete() {
        root = deleteRec(root, "Jayanegara");
    }

    private Node deleteRec(Node node, String name) {
        if (node == null) {
            return null;
        }

        int cmp = name.compareTo(node.name);

        if (cmp < 0) {
            node.left = deleteRec(node.left, name);
        } else if (cmp > 0) {
            node.right = deleteRec(node.right, name);
        } else {
            if (node.left == null && node.right == null) {
                return null;
            }
            else if (node.left == null) {
                return node.right;
            } else if (node.right == null) {
                return node.left;
            }
            else {
                Node successor = node.right;
                while (successor.left != null) {
                    successor = successor.left;
                }
                node.name = successor.name;
                node.right = deleteRec(node.right, successor.name);
            }
        }

        return node;
    }

    static void printTheory() {
        System.out.println(">>> KITAB NEGARAKERTAGAMA: MAJAPAHIT DYNASTY <<<");
        System.out.println("[Theory] Root: Founding Father, Leaves: The Legacy...");
    }

    static void printTreeVisualization() {
        System.out.println();
        System.out.println("[Structure Visualization (BST Alphabetical)]");
        System.out.println("          Raden Wijaya (Root)");
        System.out.println("         /          \\");
        System.out.println("    Jayanegara    Tribhuwana");
        System.out.println("    /        \\");
        System.out.println("Gajah Mada  Kertanegara");
        System.out.println("    \\");
        System.out.println("   Hayam Wuruk");
    }


    static void main() {

        printTheory();

        MajapahitBST tree = new MajapahitBST();
        tree.insert("Raden Wijaya");
        tree.insert("Jayanegara");
        tree.insert("Tribhuwana");
        tree.insert("Gajah Mada");
        tree.insert("Kertanegara");
        tree.insert("Hayam Wuruk");

        printTreeVisualization();

        System.out.println();
        System.out.println("1. InOrder (Alphabetical Sort):");
        tree.inOrder();
        System.out.println();

        System.out.println();
        System.out.println("2. PreOrder (Royal Decree Structure):");
        tree.preOrder();
        System.out.println();

        System.out.println();
        System.out.println("3. PostOrder (Historical Archives):");
        tree.postOrder();
        System.out.println();

        System.out.println();
        System.out.println(">>> UPDATING CHRONICLES (SEARCH & DELETE) <<<");

        System.out.println("Is 'Gajah Mada' in the tree? " +
                (tree.search("Gajah Mada") ? "YES" : "NO"));
        System.out.println("Is 'Lembu Sora' in the tree? " +
                (tree.search("Lembu Sora") ? "YES" : "NO"));

        System.out.println("First Alphabetical Name: " + tree.findMin());
        System.out.println("Last Alphabetical Name: " + tree.findMax());

        System.out.println("Removing 'Jayanegara' from history...");
        tree.delete();

        System.out.println();
        System.out.println("1. InOrder (Alphabetical Sort):");
        tree.inOrder();
        System.out.println();
    }
}