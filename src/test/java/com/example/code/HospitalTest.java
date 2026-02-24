package com.example.code;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class HospitalTest {
	
	

	@Test
	void testGetPatient_id() {
		Hospital h= new Hospital(101,"suma","10-mar-25","10am");
		assertEquals(101,h.getPatient_id());
		}

	@Test
	void testSetPatient_id() {
		Hospital h= new Hospital(101,"suma","10-mar-25","10am");
		assertEquals(101,h.getPatient_id());
	}

	@Test
	void testGetPatient_name() {
		Hospital h= new Hospital(101,"suma","10-mar-25","10am");
		assertEquals("suma",h.getPatient_name());
	}

	@Test
	void testSetPatient_name() {
		Hospital h= new Hospital(101,"suma","10-mar-25","10am");
		assertEquals("suma",h.getPatient_name());
	}

	@Test
	void testGetSlot() {
		Hospital h= new Hospital(101,"suma","10-mar-25","10am");
		assertEquals("10am",h.getSlot());
	}

	@Test
	void testSetSlot() {
		Hospital h= new Hospital(101,"suma","10-mar-25","10am");
		assertEquals("10am",h.getSlot());
	}

	@Test
	void testGetDoj() {
		Hospital h= new Hospital(101,"suma","10-mar-25","10am");
		assertEquals("10-mar-25",h.getDoj());
	}

	@Test
	void testSetDoj() {
		Hospital h= new Hospital(101,"suma","10-mar-25","10am");
		assertEquals("10-mar-25",h.getDoj());
		
	}

}
