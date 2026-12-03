package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class F6 extends AbstractC0928j {
    private final D6 c;

    public F6(D6 d9) {
        super("internal.logger");
        this.c = d9;
        this.b.put("log", new E6(this, false, true));
        this.b.put("silent", new C0895e6(this, "silent"));
        ((AbstractC0928j) this.b.get("silent")).i("log", new E6(this, true, true));
        this.b.put("unmonitored", new C6(this, "unmonitored"));
        ((AbstractC0928j) this.b.get("unmonitored")).i("log", new E6(this, false, false));
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0928j
    public final InterfaceC0980q c(C1 c1, List list) {
        return InterfaceC0980q.N;
    }
}
