package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public enum f10 implements yp3 {
    UNSET(0),
    MOBILE(1),
    WIFI(2),
    UNREACHABLE(3),
    UNRECOGNIZED(-1);

    public static final int MOBILE_VALUE = 1;
    public static final int UNREACHABLE_VALUE = 3;
    public static final int UNSET_VALUE = 0;
    public static final int WIFI_VALUE = 2;
    private static final e04 internalValueMap = new e04() { // from class: com.snap.camerakit.internal.wq
    };
    private final int value;

    f10(int i) {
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
