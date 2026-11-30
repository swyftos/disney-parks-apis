package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract /* synthetic */ class s45 {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;
    public static final /* synthetic */ int[] c;

    static {
        int[] iArr = new int[rt2.values().length];
        try {
            iArr[rt2.CAMERA_KIT_CAMERA_TYPE_FRONT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[rt2.CAMERA_KIT_CAMERA_TYPE_BACK.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        a = iArr;
        int[] iArr2 = new int[aw4.values().length];
        try {
            iArr2[aw4.CAMERA_KIT_MEDIA_TYPE_IMAGE.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[aw4.CAMERA_KIT_MEDIA_TYPE_VIDEO.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        b = iArr2;
        int[] iArr3 = new int[e6.values().length];
        try {
            iArr3[e6.CAMERA_KIT_LEGAL_PROMPT_ACCEPTED.ordinal()] = 1;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr3[e6.CAMERA_KIT_LEGAL_PROMPT_DISMISSED.ordinal()] = 2;
        } catch (NoSuchFieldError unused6) {
        }
        c = iArr3;
    }
}
