package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class E0 extends D1 implements InterfaceC3000g2 {
    private static final E0 zzb;
    private I1 zzd = D1.v();

    static {
        E0 e10 = new E0();
        zzb = e10;
        D1.A(E0.class, e10);
    }

    private E0() {
    }

    public static D0 E() {
        return (D0) zzb.p();
    }

    static /* synthetic */ void G(E0 e10, Iterable iterable) {
        I1 i10 = e10.zzd;
        if (!i10.c()) {
            int size = i10.size();
            e10.zzd = i10.f(size + size);
        }
        M0.g(iterable, e10.zzd);
    }

    @Override // com.google.android.gms.internal.play_billing.D1
    protected final Object l(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return D1.x(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", C0.class});
        }
        if (i11 == 3) {
            return new E0();
        }
        F0 f10 = null;
        if (i11 == 4) {
            return new D0(f10);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
