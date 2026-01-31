package weiss.nonstandard;

class BinaryNode<AnyType>
{
    AnyType element;              // The data in the node.
    BinaryNode<AnyType> left;     // Left child.
    BinaryNode<AnyType> right;    // Right child.

    BinaryNode( AnyType theElement )
    {
        element = theElement;
        left = right = null;
    }
}
