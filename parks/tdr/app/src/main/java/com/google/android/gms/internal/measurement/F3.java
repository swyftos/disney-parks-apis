package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class F3 extends AbstractC0928j {
    private final C0872c c;

    public F3(C0872c c0872c) {
        super("internal.eventLogger");
        this.c = c0872c;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0928j
    public final InterfaceC0980q c(C1 c1, List list) {
        C0883d2.h(this.a, 3, list);
        String strA = c1.b((InterfaceC0980q) list.get(0)).a();
        long jA = (long) C0883d2.a(c1.b((InterfaceC0980q) list.get(1)).b().doubleValue());
        InterfaceC0980q interfaceC0980qB = c1.b((InterfaceC0980q) list.get(2));
        this.c.e(strA, jA, interfaceC0980qB instanceof C0959n ? C0883d2.g((C0959n) interfaceC0980qB) : new HashMap());
        return InterfaceC0980q.N;
    }
}
