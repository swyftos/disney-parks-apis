package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public enum y36 implements yp3 {
    PRELOAD_UNSET(0),
    ON_DEMAND(1),
    REQUIRED(2),
    UNRECOGNIZED(-1);

    public static final int ON_DEMAND_VALUE = 1;
    public static final int PRELOAD_UNSET_VALUE = 0;
    public static final int REQUIRED_VALUE = 2;
    private static final e04 internalValueMap = new e04() { // from class: com.snap.camerakit.internal.zt5
    };
    private final int value;

    y36(int i) {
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
