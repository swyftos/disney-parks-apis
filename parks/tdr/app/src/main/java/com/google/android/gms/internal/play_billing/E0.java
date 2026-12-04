package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class E0 extends D1 implements InterfaceC1211g2 {
    private static final E0 zzb;
    private I1 zzd = D1.v();

    static {
        E0 e0 = new E0();
        zzb = e0;
        D1.A(E0.class, e0);
    }

    private E0() {
    }

    public static D0 E() {
        return (D0) zzb.p();
    }

    static /* synthetic */ void G(E0 e0, Iterable iterable) {
        I1 i1 = e0.zzd;
        if (!i1.c()) {
            int size = i1.size();
            e0.zzd = i1.f(size + size);
        }
        M0.g(iterable, e0.zzd);
    }

    @Override // com.google.android.gms.internal.play_billing.D1
    protected final Object l(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return D1.x(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", C0.class});
        }
        if (i2 == 3) {
            return new E0();
        }
        F0 f0 = null;
        if (i2 == 4) {
            return new D0(f0);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
