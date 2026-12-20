package edu.course.lab02;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class DataSampleTest {

    private static DataSample valid() {
        return new DataSample("s-1", "cat", new double[] {1.0, 2.0, 3.0});
    }

    // ---- корректный объект ----

    @Test
    void validObjectIsCreatedWithNewStatus() {
        DataSample s = valid();
        assertEquals("s-1", s.getId());
        assertEquals("cat", s.getLabel());
        assertEquals(SampleStatus.NEW, s.getStatus());
        assertArrayEquals(new double[] {1.0, 2.0, 3.0}, s.getFeatures());
        assertFalse(s.isReady());
    }

    @Test
    void meanIsComputedCorrectly() {
        assertEquals(2.0, valid().meanFeature(), 1e-12);
    }

    @Test
    void fullLifecycleMakesSampleReady() {
        DataSample s = valid();
        s.changeStatus(SampleStatus.VALIDATED);
        s.changeStatus(SampleStatus.READY);
        assertTrue(s.isReady());
    }

    // ---- по одному тесту на каждое ограничение ----

    @Test
    void nullIdIsRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> new DataSample(null, "cat", new double[] {1}));
    }

    @Test
    void blankIdIsRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> new DataSample("   ", "cat", new double[] {1}));
    }

    @Test
    void nullLabelIsRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> new DataSample("s-1", null, new double[] {1}));
    }

    @Test
    void blankLabelIsRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> new DataSample("s-1", "", new double[] {1}));
    }

    @Test
    void nullFeaturesAreRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> new DataSample("s-1", "cat", null));
    }

    @Test
    void emptyFeaturesAreRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> new DataSample("s-1", "cat", new double[0]));
    }

    @Test
    void nanFeatureIsRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> new DataSample("s-1", "cat", new double[] {1, Double.NaN}));
    }

    @Test
    void infiniteFeatureIsRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> new DataSample("s-1", "cat", new double[] {Double.POSITIVE_INFINITY}));
    }

    @Test
    void nullStatusIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> valid().changeStatus(null));
    }

    @Test
    void illegalTransitionIsRejected() {
        DataSample s = valid();
        assertThrows(IllegalStateException.class, () -> s.changeStatus(SampleStatus.READY));
    }

    @Test
    void finalStatusCannotBeChanged() {
        DataSample s = valid();
        s.changeStatus(SampleStatus.REJECTED);
        assertThrows(IllegalStateException.class, () -> s.changeStatus(SampleStatus.VALIDATED));
    }

    // ---- невозможность неконтролируемого изменения состояния ----

    @Test
    void changingOriginalArrayDoesNotAffectSample() {
        double[] source = {1.0, 2.0, 3.0};
        DataSample s = new DataSample("s-1", "cat", source);
        source[0] = 999.0;
        assertArrayEquals(new double[] {1.0, 2.0, 3.0}, s.getFeatures());
    }

    @Test
    void changingReturnedArrayDoesNotAffectSample() {
        DataSample s = valid();
        s.getFeatures()[0] = 999.0;
        assertArrayEquals(new double[] {1.0, 2.0, 3.0}, s.getFeatures());
    }

    @Test
    void failedChangeStatusLeavesStatusUnchanged() {
        DataSample s = valid();
        assertThrows(IllegalStateException.class, () -> s.changeStatus(SampleStatus.READY));
        assertEquals(SampleStatus.NEW, s.getStatus());
    }
}
