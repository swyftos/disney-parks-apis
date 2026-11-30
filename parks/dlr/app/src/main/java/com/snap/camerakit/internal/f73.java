package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public enum f73 implements yp3 {
    CAMERA_FACING_UNSET(0),
    CAMERA_FACING_FRONT(1),
    CAMERA_FACING_BACK(2),
    UNRECOGNIZED(-1);

    public static final int CAMERA_FACING_BACK_VALUE = 2;
    public static final int CAMERA_FACING_FRONT_VALUE = 1;
    public static final int CAMERA_FACING_UNSET_VALUE = 0;
    private static final e04 internalValueMap = new e04() { // from class: com.snap.camerakit.internal.mx2
    };
    private final int value;

    f73(int i) {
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
