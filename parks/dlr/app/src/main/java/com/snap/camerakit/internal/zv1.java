package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public enum zv1 implements yp3 {
    NO_SESSION_BUCKET(0),
    ONE_SESSION(1),
    TWO_SESSION(2),
    THREE_SESSION(3),
    FOUR_SESSION(4),
    FIVE_SESSION(5),
    SIX_SESSION(6),
    SEVEN_SESSION(7),
    EIGHT_SESSION(8),
    NINE_SESSION(9),
    TEN_OR_MORE_SESSION(10),
    UNRECOGNIZED(-1);

    public static final int EIGHT_SESSION_VALUE = 8;
    public static final int FIVE_SESSION_VALUE = 5;
    public static final int FOUR_SESSION_VALUE = 4;
    public static final int NINE_SESSION_VALUE = 9;
    public static final int NO_SESSION_BUCKET_VALUE = 0;
    public static final int ONE_SESSION_VALUE = 1;
    public static final int SEVEN_SESSION_VALUE = 7;
    public static final int SIX_SESSION_VALUE = 6;
    public static final int TEN_OR_MORE_SESSION_VALUE = 10;
    public static final int THREE_SESSION_VALUE = 3;
    public static final int TWO_SESSION_VALUE = 2;
    private static final e04 internalValueMap = new e04() { // from class: com.snap.camerakit.internal.bm1
    };
    private final int value;

    zv1(int i) {
        this.value = i;
    }

    @Override // com.snap.camerakit.internal.yp3
    public final int a() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
