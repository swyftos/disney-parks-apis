package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class F6 extends AbstractC2717j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final D6 f27118c;

    public F6(D6 d10) {
        super("internal.logger");
        this.f27118c = d10;
        this.f27480b.put("log", new E6(this, false, true));
        this.f27480b.put("silent", new C2684e6(this, "silent"));
        ((AbstractC2717j) this.f27480b.get("silent")).i("log", new E6(this, true, true));
        this.f27480b.put("unmonitored", new C6(this, "unmonitored"));
        ((AbstractC2717j) this.f27480b.get("unmonitored")).i("log", new E6(this, false, false));
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2717j
    public final InterfaceC2769q c(C1 c10, List list) {
        return InterfaceC2769q.f27557N;
    }
}
