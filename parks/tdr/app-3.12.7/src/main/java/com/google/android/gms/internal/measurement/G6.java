package com.google.android.gms.internal.measurement;

import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class G6 extends AbstractC2717j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Callable f27129c;

    public G6(String str, Callable callable) {
        super("internal.appMetadata");
        this.f27129c = callable;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2717j
    public final InterfaceC2769q c(C1 c10, List list) {
        try {
            return E2.b(this.f27129c.call());
        } catch (Exception unused) {
            return InterfaceC2769q.f27557N;
        }
    }
}
