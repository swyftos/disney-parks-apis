package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class F3 extends AbstractC2717j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C2661c f27113c;

    public F3(C2661c c2661c) {
        super("internal.eventLogger");
        this.f27113c = c2661c;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2717j
    public final InterfaceC2769q c(C1 c10, List list) {
        C2672d2.h(this.f27479a, 3, list);
        String strA = c10.b((InterfaceC2769q) list.get(0)).a();
        long jA = (long) C2672d2.a(c10.b((InterfaceC2769q) list.get(1)).b().doubleValue());
        InterfaceC2769q interfaceC2769qB = c10.b((InterfaceC2769q) list.get(2));
        this.f27113c.e(strA, jA, interfaceC2769qB instanceof C2748n ? C2672d2.g((C2748n) interfaceC2769qB) : new HashMap());
        return InterfaceC2769q.f27557N;
    }
}
