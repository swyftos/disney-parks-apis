package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.c5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C2667c5 extends AbstractC2717j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final D5 f27391c;

    public C2667c5(String str, D5 d10) {
        super("internal.remoteConfig");
        this.f27391c = d10;
        this.f27480b.put("getValue", new C4(this, "getValue", d10));
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2717j
    public final InterfaceC2769q c(C1 c10, List list) {
        return InterfaceC2769q.f27557N;
    }
}
