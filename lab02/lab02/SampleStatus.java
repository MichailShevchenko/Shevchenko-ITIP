package edu.course.lab02;


public enum SampleStatus {
    NEW,
    VALIDATED,
    READY,
    REJECTED;

    public boolean canTransitionTo(SampleStatus target) {
        return switch (this) {
            case NEW -> target == VALIDATED || target == REJECTED;
            case VALIDATED -> target == READY || target == REJECTED;
            case READY, REJECTED -> false;
        };
    }
}
