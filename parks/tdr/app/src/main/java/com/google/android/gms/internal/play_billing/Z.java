package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class Z extends X {
    /* synthetic */ Z(C1214h0 c1214h0) {
        super(null);
    }

    @Override // com.google.android.gms.internal.play_billing.X
    final U a(AbstractC1189c0 abstractC1189c0, U u) {
        U u2;
        synchronized (abstractC1189c0) {
            try {
                u2 = abstractC1189c0.b;
                if (u2 != u) {
                    abstractC1189c0.b = u;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return u2;
    }

    @Override // com.google.android.gms.internal.play_billing.X
    final C1184b0 b(AbstractC1189c0 abstractC1189c0, C1184b0 c1184b0) {
        C1184b0 c1184b1;
        synchronized (abstractC1189c0) {
            try {
                c1184b1 = abstractC1189c0.c;
                if (c1184b1 != c1184b0) {
                    abstractC1189c0.c = c1184b0;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c1184b1;
    }

    @Override // com.google.android.gms.internal.play_billing.X
    final void c(C1184b0 c1184b0, C1184b0 c1184b1) {
        c1184b0.b = c1184b1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.play_billing.X
    public final void d(C1184b0 c1184b0, Thread thread) {
        c1184b0.a = thread;
    }

    @Override // com.google.android.gms.internal.play_billing.X
    final boolean e(AbstractC1189c0 abstractC1189c0, U u, U u2) {
        synchronized (abstractC1189c0) {
            try {
                if (abstractC1189c0.b != u) {
                    return false;
                }
                abstractC1189c0.b = u2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.X
    final boolean f(AbstractC1189c0 abstractC1189c0, Object obj, Object obj2) {
        synchronized (abstractC1189c0) {
            try {
                if (abstractC1189c0.a != obj) {
                    return false;
                }
                abstractC1189c0.a = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.X
    final boolean g(AbstractC1189c0 abstractC1189c0, C1184b0 c1184b0, C1184b0 c1184b1) {
        synchronized (abstractC1189c0) {
            try {
                if (abstractC1189c0.c != c1184b0) {
                    return false;
                }
                abstractC1189c0.c = c1184b1;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
