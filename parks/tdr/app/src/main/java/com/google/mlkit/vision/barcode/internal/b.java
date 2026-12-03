package com.google.mlkit.vision.barcode.internal;

import H6.C0189i;
import M4.C0227a0;
import M4.C0337j7;
import M4.C0394o9;
import M4.C0416q9;
import M4.EnumC0282e7;
import M4.EnumC0293f7;
import M4.EnumC0383n9;
import M4.G9;
import M4.H9;
import M4.InterfaceC0481w9;
import M4.K9;
import M4.R6;
import M4.S6;
import M4.T6;
import M4.U6;
import android.annotation.SuppressLint;
import android.util.SparseArray;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class b {
    private static final SparseArray a;
    private static final SparseArray b;
    static final AtomicReference c;

    @SuppressLint({"UseSparseArrays"})
    private static final Map d;

    static {
        SparseArray sparseArray = new SparseArray();
        a = sparseArray;
        SparseArray sparseArray2 = new SparseArray();
        b = sparseArray2;
        c = new AtomicReference();
        sparseArray.put(-1, EnumC0282e7.FORMAT_UNKNOWN);
        sparseArray.put(1, EnumC0282e7.FORMAT_CODE_128);
        sparseArray.put(2, EnumC0282e7.FORMAT_CODE_39);
        sparseArray.put(4, EnumC0282e7.FORMAT_CODE_93);
        sparseArray.put(8, EnumC0282e7.FORMAT_CODABAR);
        sparseArray.put(16, EnumC0282e7.FORMAT_DATA_MATRIX);
        sparseArray.put(32, EnumC0282e7.FORMAT_EAN_13);
        sparseArray.put(64, EnumC0282e7.FORMAT_EAN_8);
        sparseArray.put(128, EnumC0282e7.FORMAT_ITF);
        sparseArray.put(256, EnumC0282e7.FORMAT_QR_CODE);
        sparseArray.put(512, EnumC0282e7.FORMAT_UPC_A);
        sparseArray.put(1024, EnumC0282e7.FORMAT_UPC_E);
        sparseArray.put(2048, EnumC0282e7.FORMAT_PDF417);
        sparseArray.put(4096, EnumC0282e7.FORMAT_AZTEC);
        sparseArray2.put(0, EnumC0293f7.TYPE_UNKNOWN);
        sparseArray2.put(1, EnumC0293f7.TYPE_CONTACT_INFO);
        sparseArray2.put(2, EnumC0293f7.TYPE_EMAIL);
        sparseArray2.put(3, EnumC0293f7.TYPE_ISBN);
        sparseArray2.put(4, EnumC0293f7.TYPE_PHONE);
        sparseArray2.put(5, EnumC0293f7.TYPE_PRODUCT);
        sparseArray2.put(6, EnumC0293f7.TYPE_SMS);
        sparseArray2.put(7, EnumC0293f7.TYPE_TEXT);
        sparseArray2.put(8, EnumC0293f7.TYPE_URL);
        sparseArray2.put(9, EnumC0293f7.TYPE_WIFI);
        sparseArray2.put(10, EnumC0293f7.TYPE_GEO);
        sparseArray2.put(11, EnumC0293f7.TYPE_CALENDAR_EVENT);
        sparseArray2.put(12, EnumC0293f7.TYPE_DRIVER_LICENSE);
        HashMap map = new HashMap();
        d = map;
        map.put(1, EnumC0383n9.CODE_128);
        map.put(2, EnumC0383n9.CODE_39);
        map.put(4, EnumC0383n9.CODE_93);
        map.put(8, EnumC0383n9.CODABAR);
        map.put(16, EnumC0383n9.DATA_MATRIX);
        map.put(32, EnumC0383n9.EAN_13);
        map.put(64, EnumC0383n9.EAN_8);
        map.put(128, EnumC0383n9.ITF);
        map.put(256, EnumC0383n9.QR_CODE);
        map.put(512, EnumC0383n9.UPC_A);
        map.put(1024, EnumC0383n9.UPC_E);
        map.put(2048, EnumC0383n9.PDF417);
        map.put(4096, EnumC0383n9.AZTEC);
    }

    public static EnumC0282e7 a(int i) {
        EnumC0282e7 enumC0282e7 = (EnumC0282e7) a.get(i);
        return enumC0282e7 == null ? EnumC0282e7.FORMAT_UNKNOWN : enumC0282e7;
    }

    public static EnumC0293f7 b(int i) {
        EnumC0293f7 enumC0293f7 = (EnumC0293f7) b.get(i);
        return enumC0293f7 == null ? EnumC0293f7.TYPE_UNKNOWN : enumC0293f7;
    }

    public static C0416q9 c(J6.b bVar) {
        int iA = bVar.a();
        C0227a0 c0227a0 = new C0227a0();
        if (iA == 0) {
            c0227a0.f(d.values());
        } else {
            for (Map.Entry entry : d.entrySet()) {
                if ((((Integer) entry.getKey()).intValue() & iA) != 0) {
                    c0227a0.e((EnumC0383n9) entry.getValue());
                }
            }
        }
        C0394o9 c0394o9 = new C0394o9();
        c0394o9.b(c0227a0.g());
        return c0394o9.c();
    }

    public static String d() {
        return true != f() ? "play-services-mlkit-barcode-scanning" : "barcode-scanning";
    }

    static void e(H9 h9, final S6 s9) {
        h9.f(new G9() { // from class: com.google.mlkit.vision.barcode.internal.a
            @Override // M4.G9
            public final InterfaceC0481w9 zza() {
                U6 u9 = new U6();
                R6 r9 = b.f() ? R6.TYPE_THICK : R6.TYPE_THIN;
                S6 s10 = s9;
                u9.e(r9);
                C0337j7 c0337j7 = new C0337j7();
                c0337j7.b(s10);
                u9.h(c0337j7.c());
                return K9.a(u9);
            }
        }, T6.ON_DEVICE_BARCODE_LOAD);
    }

    static boolean f() {
        AtomicReference atomicReference = c;
        if (atomicReference.get() != null) {
            return ((Boolean) atomicReference.get()).booleanValue();
        }
        boolean zB = k.b(C0189i.c().b());
        atomicReference.set(Boolean.valueOf(zB));
        return zB;
    }
}
