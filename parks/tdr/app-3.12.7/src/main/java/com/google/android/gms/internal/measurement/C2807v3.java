package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.v3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C2807v3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile C2807v3 f27683b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile C2807v3 f27684c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final C2807v3 f27685d = new C2807v3(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f27686a;

    C2807v3() {
        this.f27686a = new HashMap();
    }

    public static C2807v3 a() {
        C2807v3 c2807v3;
        C2807v3 c2807v4 = f27683b;
        if (c2807v4 != null) {
            return c2807v4;
        }
        synchronized (C2807v3.class) {
            try {
                c2807v3 = f27683b;
                if (c2807v3 == null) {
                    c2807v3 = f27685d;
                    f27683b = c2807v3;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c2807v3;
    }

    public static C2807v3 b() {
        C2807v3 c2807v3 = f27684c;
        if (c2807v3 != null) {
            return c2807v3;
        }
        synchronized (C2807v3.class) {
            try {
                C2807v3 c2807v4 = f27684c;
                if (c2807v4 != null) {
                    return c2807v4;
                }
                C2807v3 c2807v3B = D3.b(C2807v3.class);
                f27684c = c2807v3B;
                return c2807v3B;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final I3 c(InterfaceC2753n4 interfaceC2753n4, int i10) {
        return (I3) this.f27686a.get(new C2800u3(interfaceC2753n4, i10));
    }

    C2807v3(boolean z10) {
        this.f27686a = Collections.EMPTY_MAP;
    }
}
