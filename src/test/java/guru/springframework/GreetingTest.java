package guru.springframework;

import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

class GreetingTest {

    private Greeting greeting;
    @BeforeAll
    public static void beforeClass(){
        System.out.println("Before All- called only once");
    }
    @BeforeEach  //generate->setup method
    void setUp() {
        System.out.println("Before Each Method");
        greeting=new Greeting();
    }

    @Test
    void helloWorld() {
        System.out.println(greeting.helloWorld());
    }
    @Test
    void testHelloWorld() {
        System.out.println(greeting.helloWorld("dharsh"));
    }

    @AfterEach
    void tearDown() {
        System.out.println("After Each- Called after every method");
    }
    @AfterAll
    public static void afterClass(){
        System.out.println("After All- called only once");
    }
}