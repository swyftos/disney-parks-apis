package com.google.android.gms.internal.measurement;

import java.io.Serializable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class Q2 {
    public static M2 a(M2 m2) {
        if ((m2 instanceof O2) || (m2 instanceof N2)) {
            return m2;
        }
        return m2 instanceof Serializable ? new N2(m2) : new O2(m2);
    }

    public static M2 b(Object obj) {
        return new P2(obj);
    }
}
