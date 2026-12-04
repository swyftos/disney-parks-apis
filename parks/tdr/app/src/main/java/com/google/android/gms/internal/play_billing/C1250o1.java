package com.google.android.gms.internal.play_billing;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.o1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1250o1 {
    private static volatile C1250o1 b;
    static final C1250o1 c = new C1250o1(true);
    private final Map a;

    C1250o1() {
        this.a = new HashMap();
    }

    public static C1250o1 a() {
        C1250o1 c1250o1 = b;
        if (c1250o1 != null) {
            return c1250o1;
        }
        synchronized (C1250o1.class) {
            try {
                C1250o1 c1250o2 = b;
                if (c1250o2 != null) {
                    return c1250o2;
                }
                int i = C1241m2.d;
                C1250o1 c1250o1B = AbstractC1294x1.b(C1250o1.class);
                b = c1250o1B;
                return c1250o1B;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final C1 b(InterfaceC1206f2 interfaceC1206f2, int i) {
        return (C1) this.a.get(new C1245n1(interfaceC1206f2, i));
    }

    C1250o1(boolean z) {
        this.a = Collections.EMPTY_MAP;
    }
}
