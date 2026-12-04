package com.google.android.gms.common.internal;

/* JADX INFO: renamed from: com.google.android.gms.common.internal.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C0820n {
    private static C0820n b;
    private static final C0821o c = new C0821o(0, false, false, 0, 0);
    private C0821o a;

    private C0820n() {
    }

    public static synchronized C0820n b() {
        try {
            if (b == null) {
                b = new C0820n();
            }
        } catch (Throwable th) {
            throw th;
        }
        return b;
    }

    public C0821o a() {
        return this.a;
    }

    public final synchronized void c(C0821o c0821o) {
        try {
            if (c0821o == null) {
                this.a = c;
                return;
            }
            C0821o c0821o2 = this.a;
            if (c0821o2 == null || c0821o2.a0() < c0821o.a0()) {
                this.a = c0821o;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
