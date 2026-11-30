package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public enum yf1 implements yp3 {
    CAMERA_KIT_VARIANT_UNKNOWN(0),
    CAMERA_KIT_VARIANT_PARTNER(1),
    CAMERA_KIT_VARIANT_PUBLIC(2),
    UNRECOGNIZED(-1);

    public static final int CAMERA_KIT_VARIANT_PARTNER_VALUE = 1;
    public static final int CAMERA_KIT_VARIANT_PUBLIC_VALUE = 2;
    public static final int CAMERA_KIT_VARIANT_UNKNOWN_VALUE = 0;
    private static final e04 internalValueMap = new e04() { // from class: com.snap.camerakit.internal.y51
    };
    private final int value;

    yf1(int i) {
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
