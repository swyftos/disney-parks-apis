package com.google.android.gms.common.internal;

/* JADX INFO: renamed from: com.google.android.gms.common.internal.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C2609n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static C2609n f26753b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final C2610o f26754c = new C2610o(0, false, false, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private C2610o f26755a;

    private C2609n() {
    }

    public static synchronized C2609n b() {
        try {
            if (f26753b == null) {
                f26753b = new C2609n();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f26753b;
    }

    public C2610o a() {
        return this.f26755a;
    }

    public final synchronized void c(C2610o c2610o) {
        try {
            if (c2610o == null) {
                this.f26755a = f26754c;
                return;
            }
            C2610o c2610o2 = this.f26755a;
            if (c2610o2 == null || c2610o2.a0() < c2610o.a0()) {
                this.f26755a = c2610o;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
