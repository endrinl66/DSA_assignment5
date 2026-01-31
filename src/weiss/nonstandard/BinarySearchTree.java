package weiss.nonstandard;

import java.util.NoSuchElementException;
import java.util.Stack;

/**
 * exercises 19.15: find, findMin, findMax implemented RECURSIVELY.
 * exercises 19.16: findKth implemented NON-RECURSIVELY (in-order with a stack).
 * Fig. 18.6: printTreeWithStars() like Fig. 18.6 but using '*' for depth.
 */
public class BinarySearchTree<AnyType extends Comparable<? super AnyType>>
{
    /** The tree root. */
    protected BinaryNode<AnyType> root;

    /** Construct the tree. */
    public BinarySearchTree() { root = null; }

    /** Public API */
    public void insert( AnyType x )           { root = insert( x, root ); }
    public void remove( AnyType x )           { root = remove( x, root ); }
    public void removeMin( )                  { root = removeMin( root ); }
    public AnyType findMin( )                 { return elementAt( findMin( root ) ); } // recursive 19.15
    public AnyType findMax( )                 { return elementAt( findMax( root ) ); } // recursive 19.15
    public AnyType find( AnyType x )          { return elementAt( find( x, root ) ); } // recursive 19.15
    public void makeEmpty( )                  { root = null; }
    public boolean isEmpty( )                 { return root == null; }

    /** 19.16: non-recursive k-th smallest (1-indexed). */
    public AnyType findKth(int k)
    {
        if (k <= 0) throw new IllegalArgumentException("k must be >= 1");

        Stack<BinaryNode<AnyType>> st = new Stack<>();
        BinaryNode<AnyType> curr = root;
        int count = 0;

        while (curr != null || !st.isEmpty()) {
            while (curr != null) {
                st.push(curr);
                curr = curr.left;
            }
            curr = st.pop();
            count++;
            if (count == k) return curr.element;
            curr = curr.right;
        }
        throw new NoSuchElementException("k exceeds tree size");
    }

    /** Print like Fig. 18.6, using '*' to indicate depth. */
    public void printTreeWithStars()
    {
        if (root == null) {
            System.out.println("(empty)");
        } else {
            printTreeWithStars(root, 0);
        }
    }


    private AnyType elementAt( BinaryNode<AnyType> t )
    {
        return t == null ? null : t.element;
    }

    // insert (recursive)
    protected BinaryNode<AnyType> insert( AnyType x, BinaryNode<AnyType> t )
    {
        if (t == null) return new BinaryNode<>(x);

        int cmp = x.compareTo(t.element);
        if (cmp < 0)       t.left  = insert(x, t.left);
        else if (cmp > 0)  t.right = insert(x, t.right);
        else               throw new DuplicateItemException(x.toString());
        return t;
    }

    // remove (recursive)
    protected BinaryNode<AnyType> remove( AnyType x, BinaryNode<AnyType> t )
    {
        if (t == null) throw new ItemNotFoundException(x.toString());

        int cmp = x.compareTo(t.element);
        if (cmp < 0) {
            t.left = remove(x, t.left);
        } else if (cmp > 0) {
            t.right = remove(x, t.right);
        } else if (t.left != null && t.right != null) { // two children
            t.element = findMin(t.right).element;
            t.right = removeMin(t.right);
        } else {
            t = (t.left != null) ? t.left : t.right;
        }
        return t;
    }

    // removeMin (recursive)
    protected BinaryNode<AnyType> removeMin( BinaryNode<AnyType> t )
    {
        if (t == null) throw new ItemNotFoundException();
        if (t.left != null) {
            t.left = removeMin(t.left);
            return t;
        }
        return t.right;
    }

    // 19.15 — RECURSIVE findMin.
    protected BinaryNode<AnyType> findMin( BinaryNode<AnyType> t )
    {
        if (t == null) return null;
        if (t.left == null) return t;
        return findMin(t.left);
    }

    // 19.15 — RECURSIVE findMax
    protected BinaryNode<AnyType> findMax( BinaryNode<AnyType> t )
    {
        if (t == null) return null;
        if (t.right == null) return t;
        return findMax(t.right);
    }

    // 19.15 — RECURSIVE find
    private BinaryNode<AnyType> find( AnyType x, BinaryNode<AnyType> t )
    {
        if (t == null) return null;
        int cmp = x.compareTo(t.element);
        if (cmp < 0) return find(x, t.left);
        if (cmp > 0) return find(x, t.right);
        return t; // match
    }

    private void printTreeWithStars(BinaryNode<AnyType> t, int depth)
    {
        if (t == null) return;
        for (int i = 0; i < depth; i++) System.out.print('*');
        System.out.println(t.element);
        printTreeWithStars(t.left, depth + 1);
        printTreeWithStars(t.right, depth + 1);
    }
}
