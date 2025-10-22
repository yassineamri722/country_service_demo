package testapp;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class calculTest {
	calcul c;

	@BeforeAll
	static void setUpBeforeClass() throws Exception {
	}

	@AfterAll
	static void tearDownAfterClass() throws Exception {
	}

	@BeforeEach
	void setUp() throws Exception {
		c= new calcul();
	}

	@AfterEach
	void tearDown() throws Exception {
	}

	@Test
	void testSomme() {
		
		assertEquals(8,c.somme(5, 3));
	}

	@Test
	void testDivision() {
		assertEquals(1,c.division(5, 3));	}

}
