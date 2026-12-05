/*
 * Checks constructor defaults and the independent vessel fields.
 */
package com.bridgelabz;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class VesselTest {

    @Test
    void exposesTheValuesSuppliedAtConstruction() {
        // Check the ID, name, speed, and type supplied together by the caller.
        var vessel = new Vessel("V1", "Sea King", 25.5, "Cargo");
        assertEquals("V1", vessel.getVesselId());
        assertEquals("Sea King", vessel.getVesselName());
        assertEquals(25.5, vessel.getAverageSpeed());
        assertEquals("Cargo", vessel.getVesselType());
    }

    @Test
    void startsWithAnUnpopulatedDefaultVessel() {
        // Check which field values an empty constructor leaves for subsequent input.
        var vessel = new Vessel();
        assertNull(vessel.getVesselId());
        assertNull(vessel.getVesselName());
        assertNull(vessel.getVesselType());
        assertEquals(0.0, vessel.getAverageSpeed());
    }

    @Test
    void changesIdentityWithoutChangingName() {
        // Set a replacement ID and check that the name is still the same.
        var vessel = new Vessel("V1", "Sea King", 25.5, "Cargo");
        vessel.setVesselId("V2");
        assertEquals("V2", vessel.getVesselId());
        assertEquals("Sea King", vessel.getVesselName());
    }

    @Test
    void storesAnUpdatedFractionalSpeed() {
        // Set a non-integer speed to check the value is stored as a double.
        var vessel = new Vessel();
        vessel.setAverageSpeed(18.75);
        assertEquals(18.75, vessel.getAverageSpeed());
    }

    @Test
    void updatesTheNameAndTypeIndependently() {
        // Change the named fields and check the original ID is retained.
        var vessel = new Vessel("V1", "Sea King", 25.5, "Cargo");
        vessel.setVesselName("Ocean Star");
        vessel.setVesselType("Tanker");
        assertEquals("Ocean Star", vessel.getVesselName());
        assertEquals("Tanker", vessel.getVesselType());
        assertEquals("V1", vessel.getVesselId());
    }
}
