package com.cyberfend.cyfsecurity;

import hq0.o;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
/* synthetic */ class d {
    static final /* synthetic */ int[] a;
    static final /* synthetic */ int[] b;

    static {
        o.d.b.EIa = 8151;
        o.d.a.ILN = 3984;
        o.d.a.tBn = 3574;
        int[] iArr = new int[o.d.a.values().length];
        b = iArr;
        try {
            iArr[o.d.a.COMPLETE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            b[o.d.a.ERROR.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            b[o.d.a.TIMEOUT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        int[] iArr2 = new int[o.d.b.values().length];
        a = iArr2;
        try {
            iArr2[o.d.b.BMP.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            a[o.d.b.CPR.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
    }
}
