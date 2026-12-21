package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class Z extends X {
    /* synthetic */ Z(C3003h0 c3003h0) {
        super(null);
    }

    @Override // com.google.android.gms.internal.play_billing.X
    final U a(AbstractC2978c0 abstractC2978c0, U u10) {
        U u11;
        synchronized (abstractC2978c0) {
            try {
                u11 = abstractC2978c0.f29086b;
                if (u11 != u10) {
                    abstractC2978c0.f29086b = u10;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return u11;
    }

    @Override // com.google.android.gms.internal.play_billing.X
    final C2973b0 b(AbstractC2978c0 abstractC2978c0, C2973b0 c2973b0) {
        C2973b0 c2973b1;
        synchronized (abstractC2978c0) {
            try {
                c2973b1 = abstractC2978c0.f29087c;
                if (c2973b1 != c2973b0) {
                    abstractC2978c0.f29087c = c2973b0;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c2973b1;
    }

    @Override // com.google.android.gms.internal.play_billing.X
    final void c(C2973b0 c2973b0, C2973b0 c2973b1) {
        c2973b0.f29076b = c2973b1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.play_billing.X
    public final void d(C2973b0 c2973b0, Thread thread) {
        c2973b0.f29075a = thread;
    }

    @Override // com.google.android.gms.internal.play_billing.X
    final boolean e(AbstractC2978c0 abstractC2978c0, U u10, U u11) {
        synchronized (abstractC2978c0) {
            try {
                if (abstractC2978c0.f29086b != u10) {
                    return false;
                }
                abstractC2978c0.f29086b = u11;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.X
    final boolean f(AbstractC2978c0 abstractC2978c0, Object obj, Object obj2) {
        synchronized (abstractC2978c0) {
            try {
                if (abstractC2978c0.f29085a != obj) {
                    return false;
                }
                abstractC2978c0.f29085a = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.X
    final boolean g(AbstractC2978c0 abstractC2978c0, C2973b0 c2973b0, C2973b0 c2973b1) {
        synchronized (abstractC2978c0) {
            try {
                if (abstractC2978c0.f29087c != c2973b0) {
                    return false;
                }
                abstractC2978c0.f29087c = c2973b1;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
