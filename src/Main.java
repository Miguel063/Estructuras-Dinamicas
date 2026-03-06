import java.util.Scanner;

public class Main<E> {

    private Node<E> head;
    private Node<E> tail;
    private int size = 0;

    public void insertAtHead(E value) {
        Node<E> newNode = new Node<E>(value);

        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }

        size++;
    }

    public void insertAtTail(E value) {

        Node<E> newNode = new Node<E>(value);

        if (tail == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }

        size++;
    }

    public void traverseForward() {

        Node<E> temp = head;

        while (temp != null) {
            System.out.print(temp.item + "  ");
            temp = temp.next;
        }
        System.out.println();
    }

    public void traverseBackward() {

        Node<E> temp = tail;

        while (temp != null) {
            System.out.print(temp.item + " ");
            temp = temp.prev;
        }
        System.out.println();
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public Node<E> searchByIndex(int index) {

        if (index < 0 || index >= size) {
            return null;
        }

        Node<E> temp = head;

        for (int i = 0; i < index; i++) {
            temp = temp.next;
        }

        return temp;
    }

    public Node<E> searchByValue(E value) {

        Node<E> temp = head;

        while (temp != null) {

            if (temp.item.equals(value)) {
                return temp;
            }

            temp = temp.next;
        }

        return null;
    }

    public void deleteFromHead() {

        if (head == null) {
            return;
        }

        head = head.next;

        if (head != null) {
            head.prev = null;
        } else {
            tail = null;
        }

        size--;
    }

    public void deleteFromTail() {

        if (tail == null) {
            return;
        }

        tail = tail.prev;

        if (tail != null) {
            tail.next = null;
        } else {
            head = null;
        }

        size--;
    }

    public void deleteFromPosition(int position) {

        if (position < 0 || position >= size) {
            System.out.println("Posicion invalida");
            return;
        }

        if (position == 0) {
            deleteFromHead();
            return;
        }

        if (position == size - 1) {
            deleteFromTail();
            return;
        }

        Node<E> temp = head;

        for (int i = 0; i < position; i++) {
            temp = temp.next;
        }

        temp.prev.next = temp.next;
        temp.next.prev = temp.prev;

        size--;
    }

    public static class Node<T> {

        T item;
        Node<T> next;
        Node<T> prev;

        public Node(T item) {
            this.item = item;
        }

        public String toString() {
            return String.valueOf(item);
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Main<Integer> lista = new Main<>();

        int opcion;

        do {

            System.out.println("\nLista Doblemente Enlazada");
            System.out.println("1. Insertar valor al inicio");
            System.out.println("2. Insertar valor al final");
            System.out.println("3. Recorrer lista hacia adelante");
            System.out.println("4. Recorrer lista hacia atras");
            System.out.println("5. Mostrar el tamaño de la lista");
            System.out.println("6. Mostrar si la lista esta vacia");
            System.out.println("7. Buscar elemento por valor");
            System.out.println("8. Buscar elemento por indice");
            System.out.println("9. Borrar un elemento");
            System.out.println("0. Cerrar Programa");

            System.out.print("Seleccione una opcion: ");
            opcion = sc.nextInt();

            switch (opcion) {

                case 1:
                    System.out.print("Ingrese un valor: ");
                    int v1 = sc.nextInt();
                    lista.insertAtHead(v1);

                    System.out.print("Lista actual: ");
                    lista.traverseForward();
                    break;

                case 2:
                    System.out.print("Ingrese un valor: ");
                    int v2 = sc.nextInt();
                    lista.insertAtTail(v2);

                    System.out.print("Lista actual: ");
                    lista.traverseForward();
                    break;

                case 3:
                    System.out.println("Recorrido de la lista hacia adelante:");
                    lista.traverseForward();
                    break;

                case 4:
                    System.out.println("Recorrido de la lista hacia atras:");
                    lista.traverseBackward();
                    break;

                case 5:
                    System.out.println("Tamaño de la lista: " + lista.size());
                    break;

                case 6:
                    if (lista.isEmpty()) {
                        System.out.println("La lista esta vacia");
                    } else {
                        System.out.println("La lista contiene elementos");
                    }
                    break;

                case 7:
                    System.out.print("Valor a buscar: ");
                    int valor = sc.nextInt();

                    if (lista.searchByValue(valor) != null) {
                        System.out.println("Elemento encontrado");
                    } else {
                        System.out.println("Elemento no encontrado");
                    }
                    break;

                case 8:
                    System.out.print("Indice a buscar: ");
                    int index = sc.nextInt();

                    Node<Integer> nodo = lista.searchByIndex(index);

                    if (nodo != null) {
                        System.out.println("Elemento encontrado: " + nodo);
                    } else {
                        System.out.println("Indice invalido");
                    }
                    break;

                case 9:

                    System.out.println("1. Borrar el inicio de la lista");
                    System.out.println("2. Borrar el final de la lista");
                    System.out.println("3. Borrar por posicion en la lista");

                    int op = sc.nextInt();

                    if (op == 1)
                        lista.deleteFromHead();
                    else if (op == 2)
                        lista.deleteFromTail();
                    else if (op == 3) {

                        System.out.print("Ingrese la posicion: ");
                        int pos = sc.nextInt();
                        lista.deleteFromPosition(pos);
                    }

                    break;

                case 0:
                    System.out.println("Programa finalizado");
                    break;

                default:
                    System.out.println("Opcion invalida");
            }

        } while (opcion != 0);

        sc.close();
    }
}