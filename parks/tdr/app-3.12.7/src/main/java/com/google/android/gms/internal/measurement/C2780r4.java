package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.r4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C2780r4 implements InterfaceC2829y4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC2753n4 f27599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final P4 f27600b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f27601c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AbstractC2814w3 f27602d;

    private C2780r4(P4 p10, AbstractC2814w3 abstractC2814w3, InterfaceC2753n4 interfaceC2753n4) {
        this.f27600b = p10;
        this.f27601c = abstractC2814w3.c(interfaceC2753n4);
        this.f27602d = abstractC2814w3;
        this.f27599a = interfaceC2753n4;
    }

    static C2780r4 j(P4 p10, AbstractC2814w3 abstractC2814w3, InterfaceC2753n4 interfaceC2753n4) {
        return new C2780r4(p10, abstractC2814w3, interfaceC2753n4);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2829y4
    public final int a(Object obj) {
        int iHashCode = this.f27600b.c(obj).hashCode();
        if (!this.f27601c) {
            return iHashCode;
        }
        this.f27602d.a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2829y4
    public final void b(Object obj) {
        this.f27600b.g(obj);
        this.f27602d.b(obj);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2829y4
    public final int c(Object obj) {
        P4 p10 = this.f27600b;
        int iB = p10.b(p10.c(obj));
        if (!this.f27601c) {
            return iB;
        }
        this.f27602d.a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2829y4
    public final void d(Object obj, Object obj2) {
        A4.f(this.f27600b, obj, obj2);
        if (this.f27601c) {
            A4.e(this.f27602d, obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2829y4
    public final Object e() {
        return this.f27599a.b().K();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2829y4
    public final boolean f(Object obj, Object obj2) {
        if (!this.f27600b.c(obj).equals(this.f27600b.c(obj2))) {
            return false;
        }
        if (!this.f27601c) {
            return true;
        }
        this.f27602d.a(obj);
        this.f27602d.a(obj2);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2829y4
    public final boolean g(Object obj) {
        this.f27602d.a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2829y4
    public final void h(Object obj, InterfaceC2715i5 interfaceC2715i5) throws IOException {
        this.f27602d.a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2829y4
    public final void i(Object obj, byte[] bArr, int i10, int i11, V2 v10) throws IOException {
        J3 j10 = (J3) obj;
        if (j10.zzc == Q4.c()) {
            j10.zzc = Q4.e();
        }
        throw null;
    }
}
