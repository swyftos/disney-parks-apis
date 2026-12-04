package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class Y3 extends AbstractC1389o {
    final /* synthetic */ Z3 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    Y3(Z3 z3, InterfaceC1402q2 interfaceC1402q2) {
        super(interfaceC1402q2);
        this.e = z3;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC1389o
    public final void c() {
        this.e.m();
        this.e.a.b().v().a("Starting upload from DelayedRunnable");
        this.e.b.C();
    }
}
