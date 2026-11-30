package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public enum fs5 implements yp3 {
    NONE(0),
    EXPERIMENTAL(1),
    UNRECOGNIZED(-1);

    public static final int EXPERIMENTAL_VALUE = 1;
    public static final int NONE_VALUE = 0;
    private static final e04 internalValueMap = new e04() { // from class: com.snap.camerakit.internal.li5
    };
    private final int value;

    fs5(int i) {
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
