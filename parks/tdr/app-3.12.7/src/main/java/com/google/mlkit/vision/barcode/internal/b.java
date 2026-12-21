package com.google.mlkit.vision.barcode.internal;

import D6.C0769i;
import L4.C1125a0;
import L4.C1235j7;
import L4.C1292o9;
import L4.C1314q9;
import L4.EnumC1180e7;
import L4.EnumC1191f7;
import L4.EnumC1281n9;
import L4.G9;
import L4.H9;
import L4.InterfaceC1379w9;
import L4.K9;
import L4.R6;
import L4.S6;
import L4.T6;
import L4.U6;
import android.annotation.SuppressLint;
import android.util.SparseArray;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final SparseArray f32292a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final SparseArray f32293b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final AtomicReference f32294c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @SuppressLint({"UseSparseArrays"})
    private static final Map f32295d;

    static {
        SparseArray sparseArray = new SparseArray();
        f32292a = sparseArray;
        SparseArray sparseArray2 = new SparseArray();
        f32293b = sparseArray2;
        f32294c = new AtomicReference();
        sparseArray.put(-1, EnumC1180e7.FORMAT_UNKNOWN);
        sparseArray.put(1, EnumC1180e7.FORMAT_CODE_128);
        sparseArray.put(2, EnumC1180e7.FORMAT_CODE_39);
        sparseArray.put(4, EnumC1180e7.FORMAT_CODE_93);
        sparseArray.put(8, EnumC1180e7.FORMAT_CODABAR);
        sparseArray.put(16, EnumC1180e7.FORMAT_DATA_MATRIX);
        sparseArray.put(32, EnumC1180e7.FORMAT_EAN_13);
        sparseArray.put(64, EnumC1180e7.FORMAT_EAN_8);
        sparseArray.put(128, EnumC1180e7.FORMAT_ITF);
        sparseArray.put(256, EnumC1180e7.FORMAT_QR_CODE);
        sparseArray.put(512, EnumC1180e7.FORMAT_UPC_A);
        sparseArray.put(1024, EnumC1180e7.FORMAT_UPC_E);
        sparseArray.put(2048, EnumC1180e7.FORMAT_PDF417);
        sparseArray.put(4096, EnumC1180e7.FORMAT_AZTEC);
        sparseArray2.put(0, EnumC1191f7.TYPE_UNKNOWN);
        sparseArray2.put(1, EnumC1191f7.TYPE_CONTACT_INFO);
        sparseArray2.put(2, EnumC1191f7.TYPE_EMAIL);
        sparseArray2.put(3, EnumC1191f7.TYPE_ISBN);
        sparseArray2.put(4, EnumC1191f7.TYPE_PHONE);
        sparseArray2.put(5, EnumC1191f7.TYPE_PRODUCT);
        sparseArray2.put(6, EnumC1191f7.TYPE_SMS);
        sparseArray2.put(7, EnumC1191f7.TYPE_TEXT);
        sparseArray2.put(8, EnumC1191f7.TYPE_URL);
        sparseArray2.put(9, EnumC1191f7.TYPE_WIFI);
        sparseArray2.put(10, EnumC1191f7.TYPE_GEO);
        sparseArray2.put(11, EnumC1191f7.TYPE_CALENDAR_EVENT);
        sparseArray2.put(12, EnumC1191f7.TYPE_DRIVER_LICENSE);
        HashMap map = new HashMap();
        f32295d = map;
        map.put(1, EnumC1281n9.CODE_128);
        map.put(2, EnumC1281n9.CODE_39);
        map.put(4, EnumC1281n9.CODE_93);
        map.put(8, EnumC1281n9.CODABAR);
        map.put(16, EnumC1281n9.DATA_MATRIX);
        map.put(32, EnumC1281n9.EAN_13);
        map.put(64, EnumC1281n9.EAN_8);
        map.put(128, EnumC1281n9.ITF);
        map.put(256, EnumC1281n9.QR_CODE);
        map.put(512, EnumC1281n9.UPC_A);
        map.put(1024, EnumC1281n9.UPC_E);
        map.put(2048, EnumC1281n9.PDF417);
        map.put(4096, EnumC1281n9.AZTEC);
    }

    public static EnumC1180e7 a(int i10) {
        EnumC1180e7 enumC1180e7 = (EnumC1180e7) f32292a.get(i10);
        return enumC1180e7 == null ? EnumC1180e7.FORMAT_UNKNOWN : enumC1180e7;
    }

    public static EnumC1191f7 b(int i10) {
        EnumC1191f7 enumC1191f7 = (EnumC1191f7) f32293b.get(i10);
        return enumC1191f7 == null ? EnumC1191f7.TYPE_UNKNOWN : enumC1191f7;
    }

    public static C1314q9 c(F6.b bVar) {
        int iA = bVar.a();
        C1125a0 c1125a0 = new C1125a0();
        if (iA == 0) {
            c1125a0.f(f32295d.values());
        } else {
            for (Map.Entry entry : f32295d.entrySet()) {
                if ((((Integer) entry.getKey()).intValue() & iA) != 0) {
                    c1125a0.e((EnumC1281n9) entry.getValue());
                }
            }
        }
        C1292o9 c1292o9 = new C1292o9();
        c1292o9.b(c1125a0.g());
        return c1292o9.c();
    }

    public static String d() {
        return true != f() ? "play-services-mlkit-barcode-scanning" : "barcode-scanning";
    }

    static void e(H9 h10, final S6 s10) {
        h10.f(new G9() { // from class: com.google.mlkit.vision.barcode.internal.a
            @Override // L4.G9
            public final InterfaceC1379w9 zza() {
                U6 u10 = new U6();
                R6 r10 = b.f() ? R6.TYPE_THICK : R6.TYPE_THIN;
                S6 s11 = s10;
                u10.e(r10);
                C1235j7 c1235j7 = new C1235j7();
                c1235j7.b(s11);
                u10.h(c1235j7.c());
                return K9.a(u10);
            }
        }, T6.ON_DEVICE_BARCODE_LOAD);
    }

    static boolean f() {
        AtomicReference atomicReference = f32294c;
        if (atomicReference.get() != null) {
            return ((Boolean) atomicReference.get()).booleanValue();
        }
        boolean zB = k.b(C0769i.c().b());
        atomicReference.set(Boolean.valueOf(zB));
        return zB;
    }
}
