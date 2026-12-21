package com.google.android.gms.internal.play_billing;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.o1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3039o1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile C3039o1 f29175b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final C3039o1 f29176c = new C3039o1(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f29177a;

    C3039o1() {
        this.f29177a = new HashMap();
    }

    public static C3039o1 a() {
        C3039o1 c3039o1 = f29175b;
        if (c3039o1 != null) {
            return c3039o1;
        }
        synchronized (C3039o1.class) {
            try {
                C3039o1 c3039o2 = f29175b;
                if (c3039o2 != null) {
                    return c3039o2;
                }
                int i10 = C3030m2.f29161d;
                C3039o1 c3039o1B = AbstractC3083x1.b(C3039o1.class);
                f29175b = c3039o1B;
                return c3039o1B;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final C1 b(InterfaceC2995f2 interfaceC2995f2, int i10) {
        return (C1) this.f29177a.get(new C3034n1(interfaceC2995f2, i10));
    }

    C3039o1(boolean z10) {
        this.f29177a = Collections.EMPTY_MAP;
    }
}
