package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public enum aw4 implements yp3 {
    CAMERA_KIT_MEDIA_TYPE_UNKNOWN(0),
    CAMERA_KIT_MEDIA_TYPE_IMAGE(1),
    CAMERA_KIT_MEDIA_TYPE_VIDEO(2),
    UNRECOGNIZED(-1);

    public static final int CAMERA_KIT_MEDIA_TYPE_IMAGE_VALUE = 1;
    public static final int CAMERA_KIT_MEDIA_TYPE_UNKNOWN_VALUE = 0;
    public static final int CAMERA_KIT_MEDIA_TYPE_VIDEO_VALUE = 2;
    private static final e04 internalValueMap = new e04() { // from class: com.snap.camerakit.internal.fm4
    };
    private final int value;

    aw4(int i) {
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
