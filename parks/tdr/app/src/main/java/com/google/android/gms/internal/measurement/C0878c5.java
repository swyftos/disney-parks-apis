package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.c5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C0878c5 extends AbstractC0928j {
    private final D5 c;

    public C0878c5(String str, D5 d9) {
        super("internal.remoteConfig");
        this.c = d9;
        this.b.put("getValue", new C4(this, "getValue", d9));
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0928j
    public final InterfaceC0980q c(C1 c1, List list) {
        return InterfaceC0980q.N;
    }
}
