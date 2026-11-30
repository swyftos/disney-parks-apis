package com.google.zxing;

import java.util.Map;
import rd0.b0;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class l implements v {

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[com.google.zxing.a.values().length];
            a = iArr;
            try {
                iArr[com.google.zxing.a.EAN_8.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[com.google.zxing.a.UPC_E.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[com.google.zxing.a.EAN_13.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[com.google.zxing.a.UPC_A.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[com.google.zxing.a.QR_CODE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[com.google.zxing.a.CODE_39.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[com.google.zxing.a.CODE_93.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[com.google.zxing.a.CODE_128.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[com.google.zxing.a.ITF.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[com.google.zxing.a.PDF_417.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[com.google.zxing.a.CODABAR.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[com.google.zxing.a.DATA_MATRIX.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[com.google.zxing.a.AZTEC.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    @Override // com.google.zxing.v
    public id0.b a(String str, com.google.zxing.a aVar, int i, int i2, Map<g, ?> map) throws w {
        v lVar;
        switch (a.a[aVar.ordinal()]) {
            case 1:
                lVar = new rd0.l();
                break;
            case 2:
                lVar = new b0();
                break;
            case 3:
                lVar = new rd0.j();
                break;
            case 4:
                lVar = new rd0.u();
                break;
            case 5:
                lVar = new ae0.b();
                break;
            case 6:
                lVar = new rd0.f();
                break;
            case 7:
                lVar = new rd0.h();
                break;
            case 8:
                lVar = new rd0.d();
                break;
            case 9:
                lVar = new rd0.o();
                break;
            case 10:
                lVar = new vd0.d();
                break;
            case TYPE_MESSAGE_VALUE:
                lVar = new rd0.b();
                break;
            case TYPE_BYTES_VALUE:
                lVar = new ld0.b();
                break;
            case TYPE_UINT32_VALUE:
                lVar = new bd0.c();
                break;
            default:
                throw new IllegalArgumentException("No encoder available for format " + aVar);
        }
        return lVar.a(str, aVar, i, i2, map);
    }

    public id0.b b(String str, com.google.zxing.a aVar, int i, int i2) throws w {
        return a(str, aVar, i, i2, null);
    }
}
