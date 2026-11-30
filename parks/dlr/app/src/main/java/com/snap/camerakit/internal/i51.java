package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract /* synthetic */ class i51 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[u16.values().length];
        a = iArr;
        try {
            iArr[u16.NUMBER.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[u16.BOOLEAN.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[u16.STRING.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            a[u16.NULL.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            a[u16.BEGIN_ARRAY.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            a[u16.BEGIN_OBJECT.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            a[u16.END_DOCUMENT.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            a[u16.NAME.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            a[u16.END_OBJECT.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            a[u16.END_ARRAY.ordinal()] = 10;
        } catch (NoSuchFieldError unused10) {
        }
    }
}
