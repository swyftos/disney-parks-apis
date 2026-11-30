package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public enum qp5 implements yp3 {
    UNSET(0),
    VERBOSE(1),
    DEBUG(2),
    INFO(3),
    WARN(4),
    ERROR(5),
    UNRECOGNIZED(-1);

    public static final int DEBUG_VALUE = 2;
    public static final int ERROR_VALUE = 5;
    public static final int INFO_VALUE = 3;
    public static final int UNSET_VALUE = 0;
    public static final int VERBOSE_VALUE = 1;
    public static final int WARN_VALUE = 4;
    private static final e04 internalValueMap = new e04() { // from class: com.snap.camerakit.internal.tf5
    };
    private final int value;

    qp5(int i) {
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
