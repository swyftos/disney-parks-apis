package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public enum ds1 implements yp3 {
    UNKNOWN_KIT_TYPE(0),
    BITMOJI_KIT(1),
    CREATIVE_KIT(2),
    LOGIN_KIT(3),
    STORY_KIT(4),
    CAMERA_KIT(5),
    SHOP_KIT(6),
    EULA_KIT(7),
    PAYMENTS_KIT(8),
    INVITE_KIT(9),
    CAMERA_KIT_WEB(10),
    UNRECOGNIZED(-1);

    public static final int BITMOJI_KIT_VALUE = 1;
    public static final int CAMERA_KIT_VALUE = 5;
    public static final int CAMERA_KIT_WEB_VALUE = 10;
    public static final int CREATIVE_KIT_VALUE = 2;
    public static final int EULA_KIT_VALUE = 7;
    public static final int INVITE_KIT_VALUE = 9;
    public static final int LOGIN_KIT_VALUE = 3;
    public static final int PAYMENTS_KIT_VALUE = 8;
    public static final int SHOP_KIT_VALUE = 6;
    public static final int STORY_KIT_VALUE = 4;
    public static final int UNKNOWN_KIT_TYPE_VALUE = 0;
    private static final e04 internalValueMap = new e04() { // from class: com.snap.camerakit.internal.ci1
    };
    private final int value;

    ds1(int i) {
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
