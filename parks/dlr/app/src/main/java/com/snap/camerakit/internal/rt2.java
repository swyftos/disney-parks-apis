package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public enum rt2 implements yp3 {
    CAMERA_KIT_CAMERA_TYPE_UNKNOWN(0),
    CAMERA_KIT_CAMERA_TYPE_FRONT(1),
    CAMERA_KIT_CAMERA_TYPE_BACK(2),
    UNRECOGNIZED(-1);

    public static final int CAMERA_KIT_CAMERA_TYPE_BACK_VALUE = 2;
    public static final int CAMERA_KIT_CAMERA_TYPE_FRONT_VALUE = 1;
    public static final int CAMERA_KIT_CAMERA_TYPE_UNKNOWN_VALUE = 0;
    private static final e04 internalValueMap = new e04() { // from class: com.snap.camerakit.internal.gj2
    };
    private final int value;

    rt2(int i) {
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
