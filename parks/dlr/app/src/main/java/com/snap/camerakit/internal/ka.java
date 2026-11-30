package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public enum ka implements yp3 {
    DEVICE_DEPENDENT_ASSET_UNSET(0),
    ASSET(1),
    UNRECOGNIZED(-1);

    public static final int ASSET_VALUE = 1;
    public static final int DEVICE_DEPENDENT_ASSET_UNSET_VALUE = 0;
    private static final e04 internalValueMap = new e04() { // from class: com.snap.camerakit.internal.t0
    };
    private final int value;

    ka(int i) {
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
