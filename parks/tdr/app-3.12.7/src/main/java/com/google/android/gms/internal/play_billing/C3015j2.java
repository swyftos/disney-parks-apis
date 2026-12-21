package com.google.android.gms.internal.play_billing;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.j2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C3015j2 implements InterfaceC3045p2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC2995f2 f29149a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final B2 f29150b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f29151c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AbstractC3044p1 f29152d;

    private C3015j2(B2 b10, AbstractC3044p1 abstractC3044p1, InterfaceC2995f2 interfaceC2995f2) {
        this.f29150b = b10;
        this.f29151c = interfaceC2995f2 instanceof A1;
        this.f29152d = abstractC3044p1;
        this.f29149a = interfaceC2995f2;
    }

    static C3015j2 j(B2 b10, AbstractC3044p1 abstractC3044p1, InterfaceC2995f2 interfaceC2995f2) {
        return new C3015j2(b10, abstractC3044p1, interfaceC2995f2);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC3045p2
    public final int a(Object obj) {
        int iHashCode = ((D1) obj).zzc.hashCode();
        return this.f29151c ? (iHashCode * 53) + ((A1) obj).zzb.f29195a.hashCode() : iHashCode;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC3045p2
    public final void b(Object obj) {
        this.f29150b.b(obj);
        this.f29152d.a(obj);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC3045p2
    public final int c(Object obj) {
        int iB = ((D1) obj).zzc.b();
        return this.f29151c ? iB + ((A1) obj).zzb.d() : iB;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC3045p2
    public final void d(Object obj, Object obj2) {
        C3054r2.u(this.f29150b, obj, obj2);
        if (this.f29151c) {
            C3054r2.t(this.f29152d, obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC3045p2
    public final Object e() {
        InterfaceC2995f2 interfaceC2995f2 = this.f29149a;
        return interfaceC2995f2 instanceof D1 ? ((D1) interfaceC2995f2).s() : interfaceC2995f2.d().h();
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC3045p2
    public final boolean f(Object obj, Object obj2) {
        if (!((D1) obj).zzc.equals(((D1) obj2).zzc)) {
            return false;
        }
        if (this.f29151c) {
            return ((A1) obj).zzb.equals(((A1) obj2).zzb);
        }
        return true;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC3045p2
    public final boolean g(Object obj) {
        return ((A1) obj).zzb.i();
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC3045p2
    public final void h(Object obj, O2 o10) throws IOException {
        Iterator itF = ((A1) obj).zzb.f();
        while (itF.hasNext()) {
            Map.Entry entry = (Map.Entry) itF.next();
            InterfaceC3058s1 interfaceC3058s1 = (InterfaceC3058s1) entry.getKey();
            if (interfaceC3058s1.c() != N2.MESSAGE || interfaceC3058s1.e() || interfaceC3058s1.d()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            if (entry instanceof L1) {
                o10.E(interfaceC3058s1.zza(), ((L1) entry).a().b());
            } else {
                o10.E(interfaceC3058s1.zza(), entry.getValue());
            }
        }
        ((D1) obj).zzc.k(o10);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC3045p2
    public final void i(Object obj, byte[] bArr, int i10, int i11, Q0 q10) throws IOException {
        D1 d10 = (D1) obj;
        if (d10.zzc == C2.c()) {
            d10.zzc = C2.f();
        }
        throw null;
    }
}
