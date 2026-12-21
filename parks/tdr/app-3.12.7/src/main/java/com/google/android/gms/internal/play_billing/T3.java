package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class T3 extends AbstractC3062t0 {
    T3() {
        super(null);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC3062t0
    final void a(U3 u10, U3 u11) {
        u10.f28898b = u11;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC3062t0
    final void b(U3 u10, Thread thread) {
        u10.f28897a = thread;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC3062t0
    final boolean c(W3 w10, C3069u2 c3069u2, C3069u2 c3069u3) {
        synchronized (w10) {
            try {
                if (w10.f28908b != c3069u2) {
                    return false;
                }
                w10.f28908b = c3069u3;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC3062t0
    final boolean d(W3 w10, Object obj, Object obj2) {
        synchronized (w10) {
            try {
                if (w10.f28907a != obj) {
                    return false;
                }
                w10.f28907a = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC3062t0
    final boolean e(W3 w10, U3 u10, U3 u11) {
        synchronized (w10) {
            try {
                if (w10.f28909c != u10) {
                    return false;
                }
                w10.f28909c = u11;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
