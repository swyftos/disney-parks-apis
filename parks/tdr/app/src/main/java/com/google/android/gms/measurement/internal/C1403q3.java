package com.google.android.gms.measurement.internal;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.q3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C1403q3 extends AbstractC1389o {
    final /* synthetic */ G3 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C1403q3(G3 g3, InterfaceC1402q2 interfaceC1402q2) {
        super(interfaceC1402q2);
        this.e = g3;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC1389o
    public final void c() {
        G3 g3 = this.e;
        g3.h();
        if (g3.z()) {
            g3.a.b().v().a("Inactivity, disconnecting from the service");
            g3.Q();
        }
    }
}
