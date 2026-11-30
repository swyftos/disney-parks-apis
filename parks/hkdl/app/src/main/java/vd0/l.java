package vd0;

import com.google.protobuf.Field;
import java.util.Map;
import le0.b0;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class l implements u {

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[vd0.a.values().length];
            a = iArr;
            try {
                iArr[vd0.a.EAN_8.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[vd0.a.UPC_E.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[vd0.a.EAN_13.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[vd0.a.UPC_A.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[vd0.a.QR_CODE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[vd0.a.CODE_39.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[vd0.a.CODE_93.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[vd0.a.CODE_128.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[vd0.a.ITF.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[vd0.a.PDF_417.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[vd0.a.CODABAR.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[vd0.a.DATA_MATRIX.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[vd0.a.AZTEC.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    @Override // vd0.u
    public ce0.b a(String str, vd0.a aVar, int i, int i2, Map<g, ?> map) throws v {
        u lVar;
        switch (a.a[aVar.ordinal()]) {
            case 1:
                lVar = new le0.l();
                break;
            case 2:
                lVar = new b0();
                break;
            case 3:
                lVar = new le0.j();
                break;
            case 4:
                lVar = new le0.u();
                break;
            case 5:
                lVar = new ue0.b();
                break;
            case 6:
                lVar = new le0.f();
                break;
            case 7:
                lVar = new le0.h();
                break;
            case Field.PACKED_FIELD_NUMBER /* 8 */:
                lVar = new le0.d();
                break;
            case Field.OPTIONS_FIELD_NUMBER /* 9 */:
                lVar = new le0.o();
                break;
            case Field.JSON_NAME_FIELD_NUMBER /* 10 */:
                lVar = new pe0.d();
                break;
            case Field.DEFAULT_VALUE_FIELD_NUMBER /* 11 */:
                lVar = new le0.b();
                break;
            case 12:
                lVar = new fe0.b();
                break;
            case 13:
                lVar = new wd0.c();
                break;
            default:
                throw new IllegalArgumentException("No encoder available for format " + aVar);
        }
        return lVar.a(str, aVar, i, i2, map);
    }
}
