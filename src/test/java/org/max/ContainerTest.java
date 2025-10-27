package org.max;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class ContainerTest {
    @Test
    void ContainerCountTest() {
        //given
        Container container = new Container();
        container.addElement(new Element(2));
        container.addElement(new Element(5));
        container.addElement(new Element(9));
        //when
        int res = container.getCount();
        //then
        Assertions.assertEquals(16, res);
    }

    @Test
    void allContainerCountTest() {
        //given
        Container container1 = new Container();
        Container container2 = new Container();
        Container container3 = new Container();

        container1.addElement(new Element(3));
        container1.addElement(new Element(7));      //10

        container2.addElement(new Element(20));
        container2.addElement(container1);                //30

        container3.addElement(container1);
        container3.addElement(container2);
        container3.addElement(new Element(27));     //67
        //when
        int res = container3.getCount();
        //then
        Assertions.assertEquals(67, res);
    }

    @Test
    void allContainerCountRemoveTest() {
        //given
        Container container1 = new Container();
        Container container2 = new Container();
        Container container3 = new Container();

        container1.addElement(new Element(2));
        container1.addElement(new Element(3));      //5

        container2.addElement(new Element(5));
        container2.addElement(new Element(20));
        container2.addElement(container1);                //30

        container3.addElement(container1);
        container3.addElement(container2);

        container2.removeElement(1);                    //10

        //when
        int res = container2.getCount();
        //then
        Assertions.assertEquals(10,res);
    }
}