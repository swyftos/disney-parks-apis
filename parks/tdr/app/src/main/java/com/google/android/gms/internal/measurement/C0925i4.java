package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.i4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C0925i4 {
    C0925i4() {
    }

    public static final int a(int i, Object obj, Object obj2) {
        C0917h4 c0917h4 = (C0917h4) obj;
        if (c0917h4.isEmpty()) {
            return 0;
        }
        Iterator it = c0917h4.entrySet().iterator();
        if (!it.hasNext()) {
            return 0;
        }
        Map.Entry entry = (Map.Entry) it.next();
        entry.getKey();
        entry.getValue();
        throw null;
    }

    public static final Object b(Object obj, Object obj2) {
        C0917h4 c0917h4D = (C0917h4) obj;
        C0917h4 c0917h4 = (C0917h4) obj2;
        if (!c0917h4.isEmpty()) {
            if (!c0917h4D.g()) {
                c0917h4D = c0917h4D.d();
            }
            c0917h4D.f(c0917h4);
        }
        return c0917h4D;
    }
}
