package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class T3 extends AbstractC1273t0 {
    T3() {
        super(null);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1273t0
    final void a(U3 u3, U3 u9) {
        u3.b = u9;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1273t0
    final void b(U3 u3, Thread thread) {
        u3.a = thread;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1273t0
    final boolean c(W3 w3, C1280u2 c1280u2, C1280u2 c1280u3) {
        synchronized (w3) {
            try {
                if (w3.b != c1280u2) {
                    return false;
                }
                w3.b = c1280u3;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1273t0
    final boolean d(W3 w3, Object obj, Object obj2) {
        synchronized (w3) {
            try {
                if (w3.a != obj) {
                    return false;
                }
                w3.a = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1273t0
    final boolean e(W3 w3, U3 u3, U3 u9) {
        synchronized (w3) {
            try {
                if (w3.c != u3) {
                    return false;
                }
                w3.c = u9;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
