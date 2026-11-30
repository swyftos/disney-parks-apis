package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public enum y23 implements yp3 {
    CONNECTIVITY_TYPE_UNSET(0),
    CONNECTIVITY_TYPE_WIFI(1),
    CONNECTIVITY_TYPE_MOBILE(2),
    CONNECTIVITY_TYPE_UNREACHABLE(3),
    CONNECTIVITY_TYPE_BLUETOOTH(4),
    UNRECOGNIZED(-1);

    public static final int CONNECTIVITY_TYPE_BLUETOOTH_VALUE = 4;
    public static final int CONNECTIVITY_TYPE_MOBILE_VALUE = 2;
    public static final int CONNECTIVITY_TYPE_UNREACHABLE_VALUE = 3;
    public static final int CONNECTIVITY_TYPE_UNSET_VALUE = 0;
    public static final int CONNECTIVITY_TYPE_WIFI_VALUE = 1;
    private static final e04 internalValueMap = new e04() { // from class: com.snap.camerakit.internal.bt2
    };
    private final int value;

    y23(int i) {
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
