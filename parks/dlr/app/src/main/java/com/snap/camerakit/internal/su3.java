package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract /* synthetic */ class su3 {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;
    public static final /* synthetic */ int[] c;
    public static final /* synthetic */ int[] d;
    public static final /* synthetic */ int[] e;
    public static final /* synthetic */ int[] f;

    static {
        int[] iArr = new int[f73.values().length];
        try {
            iArr[f73.CAMERA_FACING_BACK.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[f73.CAMERA_FACING_FRONT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[f73.CAMERA_FACING_UNSET.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[f73.UNRECOGNIZED.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        a = iArr;
        int[] iArr2 = new int[ka.values().length];
        try {
            iArr2[ka.DEVICE_DEPENDENT_ASSET_UNSET.ordinal()] = 1;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[ka.ASSET.ordinal()] = 2;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[ka.UNRECOGNIZED.ordinal()] = 3;
        } catch (NoSuchFieldError unused7) {
        }
        b = iArr2;
        int[] iArr3 = new int[y36.values().length];
        try {
            iArr3[y36.PRELOAD_UNSET.ordinal()] = 1;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr3[y36.ON_DEMAND.ordinal()] = 2;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr3[y36.REQUIRED.ordinal()] = 3;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr3[y36.UNRECOGNIZED.ordinal()] = 4;
        } catch (NoSuchFieldError unused11) {
        }
        c = iArr3;
        int[] iArr4 = new int[hz0.values().length];
        try {
            iArr4[hz0.REAR.ordinal()] = 1;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            iArr4[hz0.FRONT.ordinal()] = 2;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            iArr4[hz0.NONE.ordinal()] = 3;
        } catch (NoSuchFieldError unused14) {
        }
        d = iArr4;
        int[] iArr5 = new int[uz4.values().length];
        try {
            iArr5[uz4.PUBLIC.ordinal()] = 1;
        } catch (NoSuchFieldError unused15) {
        }
        try {
            iArr5[uz4.PRIVATE.ordinal()] = 2;
        } catch (NoSuchFieldError unused16) {
        }
        try {
            iArr5[uz4.DEV.ordinal()] = 3;
        } catch (NoSuchFieldError unused17) {
        }
        e = iArr5;
        int[] iArr6 = new int[h52.values().length];
        try {
            iArr6[h52.UNRESTRICTED.ordinal()] = 1;
        } catch (NoSuchFieldError unused18) {
        }
        try {
            iArr6[h52.RESTRICTED.ordinal()] = 2;
        } catch (NoSuchFieldError unused19) {
        }
        f = iArr6;
    }
}
