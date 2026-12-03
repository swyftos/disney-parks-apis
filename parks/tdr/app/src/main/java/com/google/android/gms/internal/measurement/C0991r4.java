package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.r4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C0991r4 implements InterfaceC1040y4 {
    private final InterfaceC0964n4 a;
    private final P4 b;
    private final boolean c;
    private final AbstractC1025w3 d;

    private C0991r4(P4 p4, AbstractC1025w3 abstractC1025w3, InterfaceC0964n4 interfaceC0964n4) {
        this.b = p4;
        this.c = abstractC1025w3.c(interfaceC0964n4);
        this.d = abstractC1025w3;
        this.a = interfaceC0964n4;
    }

    static C0991r4 j(P4 p4, AbstractC1025w3 abstractC1025w3, InterfaceC0964n4 interfaceC0964n4) {
        return new C0991r4(p4, abstractC1025w3, interfaceC0964n4);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1040y4
    public final int a(Object obj) {
        int iHashCode = this.b.c(obj).hashCode();
        if (!this.c) {
            return iHashCode;
        }
        this.d.a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1040y4
    public final void b(Object obj) {
        this.b.g(obj);
        this.d.b(obj);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1040y4
    public final int c(Object obj) {
        P4 p4 = this.b;
        int iB = p4.b(p4.c(obj));
        if (!this.c) {
            return iB;
        }
        this.d.a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1040y4
    public final void d(Object obj, Object obj2) {
        A4.f(this.b, obj, obj2);
        if (this.c) {
            A4.e(this.d, obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1040y4
    public final Object e() {
        return this.a.b().P();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1040y4
    public final boolean f(Object obj, Object obj2) {
        if (!this.b.c(obj).equals(this.b.c(obj2))) {
            return false;
        }
        if (!this.c) {
            return true;
        }
        this.d.a(obj);
        this.d.a(obj2);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1040y4
    public final boolean g(Object obj) {
        this.d.a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1040y4
    public final void h(Object obj, InterfaceC0926i5 interfaceC0926i5) throws IOException {
        this.d.a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1040y4
    public final void i(Object obj, byte[] bArr, int i, int i2, V2 v2) throws IOException {
        J3 j3 = (J3) obj;
        if (j3.zzc == Q4.c()) {
            j3.zzc = Q4.e();
        }
        throw null;
    }
}
