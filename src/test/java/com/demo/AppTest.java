package com.demo;
import org.junit.jupiter.api.Assertion.assertEquals;
class AppTest {
	@test
	void testAddtion() {
		App app = new App();

        assertEquals(10, app.add(5, 5));
    }
}
