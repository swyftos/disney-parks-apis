package com.google.android.gms.internal.play_billing;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.j2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C1226j2 implements InterfaceC1256p2 {
    private final InterfaceC1206f2 a;
    private final B2 b;
    private final boolean c;
    private final AbstractC1255p1 d;

    private C1226j2(B2 b2, AbstractC1255p1 abstractC1255p1, InterfaceC1206f2 interfaceC1206f2) {
        this.b = b2;
        this.c = interfaceC1206f2 instanceof A1;
        this.d = abstractC1255p1;
        this.a = interfaceC1206f2;
    }

    static C1226j2 j(B2 b2, AbstractC1255p1 abstractC1255p1, InterfaceC1206f2 interfaceC1206f2) {
        return new C1226j2(b2, abstractC1255p1, interfaceC1206f2);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1256p2
    public final int a(Object obj) {
        int iHashCode = ((D1) obj).zzc.hashCode();
        return this.c ? (iHashCode * 53) + ((A1) obj).zzb.a.hashCode() : iHashCode;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1256p2
    public final void b(Object obj) {
        this.b.b(obj);
        this.d.a(obj);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1256p2
    public final int c(Object obj) {
        int iB = ((D1) obj).zzc.b();
        return this.c ? iB + ((A1) obj).zzb.d() : iB;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1256p2
    public final void d(Object obj, Object obj2) {
        C1265r2.u(this.b, obj, obj2);
        if (this.c) {
            C1265r2.t(this.d, obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1256p2
    public final Object e() {
        InterfaceC1206f2 interfaceC1206f2 = this.a;
        return interfaceC1206f2 instanceof D1 ? ((D1) interfaceC1206f2).s() : interfaceC1206f2.d().h();
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1256p2
    public final boolean f(Object obj, Object obj2) {
        if (!((D1) obj).zzc.equals(((D1) obj2).zzc)) {
            return false;
        }
        if (this.c) {
            return ((A1) obj).zzb.equals(((A1) obj2).zzb);
        }
        return true;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1256p2
    public final boolean g(Object obj) {
        return ((A1) obj).zzb.i();
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1256p2
    public final void h(Object obj, O2 o2) throws IOException {
        Iterator itF = ((A1) obj).zzb.f();
        while (itF.hasNext()) {
            Map.Entry entry = (Map.Entry) itF.next();
            InterfaceC1269s1 interfaceC1269s1 = (InterfaceC1269s1) entry.getKey();
            if (interfaceC1269s1.c() != N2.MESSAGE || interfaceC1269s1.e() || interfaceC1269s1.d()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            if (entry instanceof L1) {
                o2.E(interfaceC1269s1.zza(), ((L1) entry).a().b());
            } else {
                o2.E(interfaceC1269s1.zza(), entry.getValue());
            }
        }
        ((D1) obj).zzc.k(o2);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1256p2
    public final void i(Object obj, byte[] bArr, int i, int i2, Q0 q0) throws IOException {
        D1 d1 = (D1) obj;
        if (d1.zzc == C2.c()) {
            d1.zzc = C2.f();
        }
        throw null;
    }
}
