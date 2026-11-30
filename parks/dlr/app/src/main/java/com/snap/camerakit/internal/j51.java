package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public enum j51 implements yp3 {
    CAMERA_KIT_CONNECTIVITY_TYPE_UNKNOWN(0),
    CAMERA_KIT_CONNECTIVITY_TYPE_WIFI(1),
    CAMERA_KIT_CONNECTIVITY_TYPE_MOBILE(2),
    CAMERA_KIT_CONNECTIVITY_TYPE_UNREACHABLE(3),
    CAMERA_KIT_CONNECTIVITY_TYPE_BLUETOOTH(4),
    UNRECOGNIZED(-1);

    public static final int CAMERA_KIT_CONNECTIVITY_TYPE_BLUETOOTH_VALUE = 4;
    public static final int CAMERA_KIT_CONNECTIVITY_TYPE_MOBILE_VALUE = 2;
    public static final int CAMERA_KIT_CONNECTIVITY_TYPE_UNKNOWN_VALUE = 0;
    public static final int CAMERA_KIT_CONNECTIVITY_TYPE_UNREACHABLE_VALUE = 3;
    public static final int CAMERA_KIT_CONNECTIVITY_TYPE_WIFI_VALUE = 1;
    private static final e04 internalValueMap = new e04() { // from class: com.snap.camerakit.internal.pv0
    };
    private final int value;

    j51(int i) {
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
