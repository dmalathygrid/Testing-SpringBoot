package guru.springframework;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GreetingTest {
//JUnit HelloWorld Test
//    @Test
//    void helloWorld() {
//        Greeting g=new Greeting();
//        assertEquals("Hello World",g.helloWorld());
//        assertNotEquals("Helloworld",g.helloWorld());
//    }
//
//    @Test
//    void testHelloWorld() {
//        Greeting g=new Greeting();
//        assertEquals("Hello dharsh",g.helloWorld("dharsh"));
//        assertNotEquals("Hello",g.helloWorld("b"));
//    }

    //Initialising properties with JUnit 5 @BeforeEach
    private Greeting greeting;
    @BeforeEach  //generate->setup method
    void setUp() {
        greeting=new Greeting();
    }

    @Test
    void helloWorld() {
        assertEquals("Hello World",greeting.helloWorld());
        assertNotEquals("Helloworld",greeting.helloWorld());
    }

    @Test
    void testHelloWorld() {
        assertEquals("Hello dharsh",greeting.helloWorld("dharsh"));
        assertNotEquals("Hello",greeting.helloWorld("b"));
    }
}