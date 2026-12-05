/*
 * Checks vessel storage, lookup, and the top-speed operations introduced by the use case.
 */
package com.bridgelabz;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class VesselUtilTest {

    private static Vessel vessel(String id, double speed) {
        // Use the ID as the display name so each sample is easy to distinguish.
        return new Vessel(id, id, speed, "Cargo");
    }

    @Test
    void startsEmpty() {
        // Check that a new catalogue contains no vessel records.
        assertTrue(new VesselUtil().getVesselList().isEmpty());
    }

    @Test
    void storesTheSuppliedVessel() {
        // Use identity to ensure the actual vessel is retained.
        var util = new VesselUtil();
        var one = vessel("A", 18);
        util.addVesselPerformance(one);
        assertSame(one, util.getVesselList().get(0));
    }

    @Test
    void keepsInsertionOrder() {
        // Add different records and verify their order in the list.
        var util = new VesselUtil();
        var one = vessel("A", 18);
        var two = vessel("B", 25);
        util.addVesselPerformance(one);
        util.addVesselPerformance(two);
        assertEquals(java.util.List.of(one, two), util.getVesselList());
    }

    @Test
    void canReplaceTheCurrentList() {
        // Replace a populated list and check the previous record is no longer listed.
        var util = new VesselUtil();
        util.addVesselPerformance(vessel("A", 18));
        var replacement = vessel("B", 25);
        util.setVesselList(new java.util.ArrayList<>(java.util.List.of(replacement)));
        assertEquals(java.util.List.of(replacement), util.getVesselList());
    }

    @Test
    void storesDifferentRecordsWithTheSameSpeed() {
        // Add a tied speed and verify both original records remain in the catalogue.
        var util = new VesselUtil();
        util.addVesselPerformance(vessel("A", 25));
        util.addVesselPerformance(vessel("B", 25));
        assertEquals(2, util.getVesselList().size());
    }

    @Test
    void retrievesTheRequestedVessel() {
        // Search for a later record to check lookup uses IDs rather than order.
        var util = new VesselUtil();
        util.addVesselPerformance(vessel("A", 18));
        var second = vessel("B", 22);
        util.addVesselPerformance(second);
        assertSame(second, util.getVesselById("B"));
    }

    @Test
    void returnsNullForAnUnknownId() {
        // Check the lookup result for an ID absent from a populated catalogue.
        var util = new VesselUtil();
        util.addVesselPerformance(vessel("A", 18));
        assertNull(util.getVesselById("C"));
    }

    @Test
    void returnsAllVesselsTiedAtTheMaximum() {
        // Include a slowdown between equal maxima and verify both winners appear in order.
        var util = new VesselUtil();
        var one = vessel("A", 25);
        var two = vessel("C", 25);
        util.addVesselPerformance(one);
        util.addVesselPerformance(vessel("B", 18));
        util.addVesselPerformance(two);
        assertEquals(java.util.List.of(one, two), util.getHighPerformanceVessels());
    }

    @Test
    void skipsAFormerLeaderWhenAFasterVesselAppears() {
        // Replace an earlier maximum with a later higher speed.
        var util = new VesselUtil();
        util.addVesselPerformance(vessel("A", 18));
        var faster = vessel("B", 25);
        util.addVesselPerformance(faster);
        assertEquals(java.util.List.of(faster), util.getHighPerformanceVessels());
    }

    @Test
    void returnsAnEmptyResultForAnEmptyCatalogue() {
        // Check the speed query before any vessels have been added.
        assertTrue(new VesselUtil().getHighPerformanceVessels().isEmpty());
    }
}
