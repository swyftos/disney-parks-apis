package com.google.android.gms.internal.measurement;

import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class G6 extends AbstractC0928j {
    private final Callable c;

    public G6(String str, Callable callable) {
        super("internal.appMetadata");
        this.c = callable;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0928j
    public final InterfaceC0980q c(C1 c1, List list) {
        try {
            return E2.b(this.c.call());
        } catch (Exception unused) {
            return InterfaceC0980q.N;
        }
    }
}
