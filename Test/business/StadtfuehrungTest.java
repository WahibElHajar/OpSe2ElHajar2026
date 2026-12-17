package business;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class StadtfuehrungTest {
	
	private Stadtfuehrung stadtfuehrung;
	
	@BeforeEach 
	void setUp() throws Exception{
		String[] daten = { "20261224", "20261225" };
		this.stadtfuehrung = new Stadtfuehrung("Kirchen", 44, "Kirchenbesichtigungen", 9, daten);
	}
	
	@AfterEach 
	void tearDown() throws Exception{
		this.stadtfuehrung = null;
	}
	
	@Test
	void testKonstruktor() throws Exception {
		assertTrue(() -> this.stadtfuehrung.getTitel().equals("Kirchen"), 
				"kkirchen wurde nicht eingesetzt");
	}
	
	@Test
	void testKonstruktorMitNull() throws Exception {
		Throwable exc = assertThrows(IllegalArgumentException.class, () -> 
		{
			new Stadtfuehrung("Kirchen", 44, "Kirchenbesichtigungen", 9, null);
		});
	}

}
