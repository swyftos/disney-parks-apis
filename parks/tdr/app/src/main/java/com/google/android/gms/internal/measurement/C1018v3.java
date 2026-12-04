package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.v3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1018v3 {
    private static volatile C1018v3 b;
    private static volatile C1018v3 c;
    static final C1018v3 d = new C1018v3(true);
    private final Map a;

    C1018v3() {
        this.a = new HashMap();
    }

    public static C1018v3 a() {
        C1018v3 c1018v3;
        C1018v3 c1018v4 = b;
        if (c1018v4 != null) {
            return c1018v4;
        }
        synchronized (C1018v3.class) {
            try {
                c1018v3 = b;
                if (c1018v3 == null) {
                    c1018v3 = d;
                    b = c1018v3;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c1018v3;
    }

    public static C1018v3 b() {
        C1018v3 c1018v3 = c;
        if (c1018v3 != null) {
            return c1018v3;
        }
        synchronized (C1018v3.class) {
            try {
                C1018v3 c1018v4 = c;
                if (c1018v4 != null) {
                    return c1018v4;
                }
                C1018v3 c1018v3B = D3.b(C1018v3.class);
                c = c1018v3B;
                return c1018v3B;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final I3 c(InterfaceC0964n4 interfaceC0964n4, int i) {
        return (I3) this.a.get(new C1011u3(interfaceC0964n4, i));
    }

    C1018v3(boolean z) {
        this.a = Collections.EMPTY_MAP;
    }
}
