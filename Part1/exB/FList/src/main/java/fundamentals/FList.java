package fundamentals;


import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.function.Function;
import java.util.function.Predicate;

/**
 * Author: Pierre Schaus
 *
 * Functional Programming is an increasingly important programming paradigm.
 * In this programming paradigm, data structures are immutable.
 * We are interested here in the implementation of an immutable list
 * called FList allowing to be used in a functional framework.
 * Look at the main method for a small example using this functional list
 *
 * Complete the implementation to pass the tests
 *
 * @param <A>
 */
public abstract class FList<A> implements Iterable<A> {

    public static void main(String[] args) {
        FList<Integer> list = FList.nil();

        for (int i = 0; i < 10; i++) {
            list = list.cons(i);
        }


        list = list.map(i -> i+1);
        // will print 10,9,...,1
        for (Integer i: list) {
            System.out.println(i);
        }
        list = list.filter(i -> i%2 == 0);
        // will print 10,...,6,4,2
        for (Integer i: list) {
            System.out.println(i);
        }
    }

    // return true if the list is not empty, false otherwise
    public final boolean isNotEmpty() {
        return this instanceof Cons;
    }

    // return true if the list is empty (Nill), false otherwise
    public final boolean isEmpty() {
        return this instanceof Nil;
    }
    // return the length of the list
    public final int length() {
        if (isEmpty()) return 0;
        return 1 + tail().length();
    }

    // return the head element of the list
    public abstract A head();

    // return the tail of the list
    public abstract FList<A> tail();

    // creates an empty list
    public static <A> FList<A> nil() {
        return (Nil<A>) Nil.INSTANCE;
    }


    public final FList<A> cons(final A a) {
        return new Cons(a, this);
    }

    /*
    public final <B> FList<B> map(Function<A,B> f) {
        // TODO
        if (isEmpty()) return FList.nil();

        return tail().map(f).cons(f.apply(head()));

    }
     */
    // return a list on which each element has been applied function f
    public final <B> FList<B> map(Function<A,B> f) {
        // TODO
        FList<B> list = nil();

        B apply = f.apply(head());
        list = list.cons(apply);
        for (A a : tail()) {
            list = list.cons(f.apply(a));
        }
        FList<B> reversed = FList.nil();
        for (B b : list) {
            reversed = reversed.cons(b);
        }

        return reversed;
    }

    /*
    public final FList<A> filter(Predicate<A> pred) {
        if (isEmpty()) return this;
        FList<A> filteredTail = tail().filter(pred);
        if (pred.test(head())) {
            return filteredTail.cons(head());
        } else {
            return filteredTail;
        }
    }
    */

    // return a list on which only the elements that satisfies predicate are kept
    public final FList<A> filter(Predicate<A> f) {
        // TODO
        FList<A> list = nil();

        boolean apply = f.test(head());
        if (apply) list = list.cons(head());

        for (A a : tail()) {
            boolean apply2 = f.test(a);
            if (apply2) list = list.cons(a);

        }
        FList<A> reversed = FList.nil();
        for (A b : list) {
            reversed = reversed.cons(b);
        }
         return reversed;
    }


    // return an iterator on the element of the list
    public Iterator<A> iterator() {
        return new Iterator<A>() {
            // complete this class

            FList<A> current = FList.this;

            public boolean hasNext() {
                return current.isNotEmpty();
            }

            public A next() {
                // TODO
                A toSend = current.head();
                current = current.tail();
                return toSend;
            }

            public void remove() {
                throw new UnsupportedOperationException();
            }
        };
    }


    private static final class Nil<A> extends FList<A> {
        public static final Nil<Object> INSTANCE = new Nil();

        @Override
        public A head() {
             throw new IllegalArgumentException();
        }

        @Override
        public FList<A> tail() {
            throw new IllegalArgumentException();
        }
    }

    private static final class Cons<A> extends FList<A> {

        // TODO add instance variables
        private A a;
        private FList<A> list;


        Cons(A a, FList<A> tail) {
            this.a = a;
            this.list = tail;
        }

        @Override
        public A head() {
             return a;
        }

        @Override
        public FList<A> tail() {
             return list;
        }
    }


}
