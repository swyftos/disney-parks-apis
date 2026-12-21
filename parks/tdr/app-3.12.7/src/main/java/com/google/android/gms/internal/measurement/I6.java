package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class I6 extends AbstractC2717j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C2689f3 f27142c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Map f27143d;

    public I6(C2689f3 c2689f3) {
        super("require");
        this.f27143d = new HashMap();
        this.f27142c = c2689f3;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2717j
    public final InterfaceC2769q c(C1 c10, List list) {
        InterfaceC2769q interfaceC2769q;
        C2672d2.h("require", 1, list);
        String strA = c10.b((InterfaceC2769q) list.get(0)).a();
        if (this.f27143d.containsKey(strA)) {
            return (InterfaceC2769q) this.f27143d.get(strA);
        }
        C2689f3 c2689f3 = this.f27142c;
        if (c2689f3.f27417a.containsKey(strA)) {
            try {
                interfaceC2769q = (InterfaceC2769q) ((Callable) c2689f3.f27417a.get(strA)).call();
            } catch (Exception unused) {
                throw new IllegalStateException("Failed to create API implementation: ".concat(String.valueOf(strA)));
            }
        } else {
            interfaceC2769q = InterfaceC2769q.f27557N;
        }
        if (interfaceC2769q instanceof AbstractC2717j) {
            this.f27143d.put(strA, (AbstractC2717j) interfaceC2769q);
        }
        return interfaceC2769q;
    }
}
