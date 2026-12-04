package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class H6 extends AbstractC0928j {
    private final L6 c;

    public H6(L6 l9) {
        super("internal.registerCallback");
        this.c = l9;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0928j
    public final InterfaceC0980q c(C1 c1, List list) {
        C0883d2.h(this.a, 3, list);
        String strA = c1.b((InterfaceC0980q) list.get(0)).a();
        InterfaceC0980q interfaceC0980qB = c1.b((InterfaceC0980q) list.get(1));
        if (!(interfaceC0980qB instanceof C0973p)) {
            throw new IllegalArgumentException("Invalid callback type");
        }
        InterfaceC0980q interfaceC0980qB2 = c1.b((InterfaceC0980q) list.get(2));
        if (!(interfaceC0980qB2 instanceof C0959n)) {
            throw new IllegalArgumentException("Invalid callback params");
        }
        C0959n c0959n = (C0959n) interfaceC0980qB2;
        if (!c0959n.g("type")) {
            throw new IllegalArgumentException("Undefined rule type");
        }
        this.c.a(strA, c0959n.g("priority") ? C0883d2.b(c0959n.k("priority").b().doubleValue()) : 1000, (C0973p) interfaceC0980qB, c0959n.k("type").a());
        return InterfaceC0980q.N;
    }
}
