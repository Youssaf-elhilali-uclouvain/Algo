package fundamentals;

import java.util.EmptyStackException;

/**
 * Author: Pierre Schaus
 *
 * You have to implement the interface using
 * - a simple linkedList as internal structure
 * - a growing array as internal structure
 */
public interface Stack<E> {

    /**
     * Checks if the queue is empty.
     *
     * @return true if the queue contains no elements, false otherwise
     */
    public boolean empty();

    /**
     * Returns the first element of the stack, without removing it from the stack
     *
     * @throws EmptyStackException if the stack is empty
     */
    public E peek() throws EmptyStackException;

    /**
     * Remove the first element of the stack and returns it
     *
     * @throws EmptyStackException if the stack is empty
     */
    public E pop() throws EmptyStackException;

    /**
     * Adds an element to the stack
     *
     * @param item the item to add
     */
    public void push(E item);

}

/**
 * Implement the Stack interface above using a simple linked list.
 * You should have at least one constructor withtout argument.
 * You are not allowed to use classes from java.util
 * @param <E>
 */
//pile qui en LIFO et lors d'un ajout alors le nouveau pointe vers le top et il devient top directement. Et le premier pointe vers personne.
class LinkedStack<E> implements Stack<E> {

    private Node<E> top;        // the node on the top of the stack
    private int size;        // size of the stack

    // helper linked list class
    private class Node<E> {
        private E item;
        private Node<E> next;

        public Node(E element, Node<E> next) {
            this.item = element;
            this.next = next;
        }
    }

    public LinkedStack() {
        this.top = null;
        this.size = 0;
    }

    @Override
    public boolean empty() {
        return size == 0;
    }

    @Override
    public E peek() throws EmptyStackException {
        // TODO Implement peek method
        if (empty()) throw new EmptyStackException();
        return top.item;
    }

    @Override
    public E pop() throws EmptyStackException {
        // TODO Implement pop method
        Node<E> toSend = top;
        if (size ==0 ){
            throw new EmptyStackException();
        } else if (size == 1 ){
            top = null;
        } else {
            Node oldTop = top;
            top = top.next;
            oldTop.next = null;

        }
        size--;
        return toSend.item;
    }

    @Override
    public void push(E item) {
        // TODO Implement push method
        if (empty()){
            top = new Node<>(item, null);
        } else {
            Node<E> node = new Node<>(item, top);
            top = node;
        }
        size++;
    }
}


/**
 * Implement the Stack interface above using an array as internal representation
 * The capacity of the array should double when the number of elements exceed its length.
 * Resize the array to half its capacity when size is less than half the length.
 * You should have at least one constructor without argument.
 * You are not allowed to use classes from java.util
 * @param <E>
 */
// tableau tout simplement.
class ArrayStack<E> implements Stack<E> {

    private E[] array;        // array storing the elements on the stack
    private int size;        // size of the stack

    public ArrayStack() {
        array = (E[]) new Object[10];
    }

    @Override
    public boolean empty() {
        // TODO Implement empty method
         return size == 0;
    }

    @Override
    public E peek() throws EmptyStackException {
        // TODO Implement peek method
        if (empty()) throw new EmptyStackException();

        return array[size-1];
    }

    @Override
    public E pop() throws EmptyStackException {
        // TODO Implement pop method
        if (size ==0 ) throw new EmptyStackException();
        E toSend = array[size-1];
        array[size-1] = null;
        size--;
        return toSend;
    }

    @Override
    public void push(E item) {
        // TODO Implement push method
        if (size == array.length){
            E[] newArray = (E[]) new Object[size*2];
            for (int i = 0; i < size; i++) {
                newArray[i] = array[i];
            }
            array = newArray;
        }
        array[size] = item;
        size++;
    }

}

