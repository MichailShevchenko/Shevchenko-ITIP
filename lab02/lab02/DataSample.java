package edu.course.lab02;

import java.util.Arrays;
public final class DataSample {

    private final String id;
    private final String label;
    private SampleStatus status;
    private final double[] features;

    public DataSample(String id, String label, double[] features) {
        this.id = requireText(id, "id");
        this.label = requireText(label, "label");
        this.features = validateAndCopy(features);
        this.status = SampleStatus.NEW;
    }

    // ---------- поведение ----------


    public void changeStatus(SampleStatus newStatus) {
        if (newStatus == null) {
            throw new IllegalArgumentException("newStatus must not be null");
        }
        if (!status.canTransitionTo(newStatus)) {
            throw new IllegalStateException(
                    "Transition " + status + " -> " + newStatus + " is not allowed");
        }
        this.status = newStatus;
    }


    public boolean isReady() {
        return status == SampleStatus.READY;
    }


    public double meanFeature() {
        double sum = 0.0;
        for (double v : features) {
            sum += v;
        }
        return sum / features.length; // length >= 1 гарантировано конструктором
    }

    // ---------- accessors ----------

    public String getId() { return id; }

    public String getLabel() { return label; }

    public SampleStatus getStatus() { return status; }


    public double[] getFeatures() { return features.clone(); }

    public int featureCount() { return features.length; }

    // ---------- вспомогательное ----------

    private static String requireText(String value, String name) {
        if (value == null) {
            throw new IllegalArgumentException(name + " must not be null");
        }
        String trimmed = value.trim();
        if (trimmed.isEmpty()) {
            throw new IllegalArgumentException(name + " must not be blank");
        }
        return trimmed;
    }

    private static double[] validateAndCopy(double[] source) {
        if (source == null) {
            throw new IllegalArgumentException("features must not be null");
        }
        if (source.length == 0) {
            throw new IllegalArgumentException("features must not be empty");
        }
        for (int i = 0; i < source.length; i++) {
            if (!Double.isFinite(source[i])) {
                throw new IllegalArgumentException(
                        "features[" + i + "] must be finite, got " + source[i]);
            }
        }
        return source.clone();
    }

    @Override
    public String toString() {
        return "DataSample{id='" + id + "', label='" + label + "', status=" + status
                + ", features=" + Arrays.toString(features) + "}";
    }
}
