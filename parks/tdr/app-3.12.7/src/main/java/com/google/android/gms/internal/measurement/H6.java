package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class H6 extends AbstractC2717j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final L6 f27132c;

    public H6(L6 l10) {
        super("internal.registerCallback");
        this.f27132c = l10;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2717j
    public final InterfaceC2769q c(C1 c10, List list) {
        C2672d2.h(this.f27479a, 3, list);
        String strA = c10.b((InterfaceC2769q) list.get(0)).a();
        InterfaceC2769q interfaceC2769qB = c10.b((InterfaceC2769q) list.get(1));
        if (!(interfaceC2769qB instanceof C2762p)) {
            throw new IllegalArgumentException("Invalid callback type");
        }
        InterfaceC2769q interfaceC2769qB2 = c10.b((InterfaceC2769q) list.get(2));
        if (!(interfaceC2769qB2 instanceof C2748n)) {
            throw new IllegalArgumentException("Invalid callback params");
        }
        C2748n c2748n = (C2748n) interfaceC2769qB2;
        if (!c2748n.g("type")) {
            throw new IllegalArgumentException("Undefined rule type");
        }
        this.f27132c.a(strA, c2748n.g("priority") ? C2672d2.b(c2748n.k("priority").b().doubleValue()) : 1000, (C2762p) interfaceC2769qB, c2748n.k("type").a());
        return InterfaceC2769q.f27557N;
    }
}
