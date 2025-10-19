package org.max;

public class Main {
    public static void main(String[] args) {
        Container container1 = new Container();
        container1.addElement(new Element(5));
        container1.addElement(new Element(8));
        container1.addElement(new Element(14));
        System.out.println("container 1 = " + container1.getCount());

        Container container2 = new Container();
        container2.addElement(new Element(6));
        container2.addElement(new Element(9));
        container2.addElement(new Element(15));
        System.out.println("container 2 = " + container2.getCount());

        Container container3 = new Container();
        container3.addElement(new Element(7));
        container3.addElement(new Element(10));
        container3.addElement(new Element(16));
        System.out.println("container 3 = " + container3.getCount());

        Container container4 = new Container();
        container4.addElement(container1);
        container4.addElement(container2);
        container4.addElement(container3);
        System.out.println("container 4 = " + container4.getCount());
        container4.removeElement(1);
        System.out.println("container 4 - container 2 = " + container4.getCount());
    }
}