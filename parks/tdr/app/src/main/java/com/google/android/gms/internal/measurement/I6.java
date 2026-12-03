package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class I6 extends AbstractC0928j {
    private final C0900f3 c;
    final Map d;

    public I6(C0900f3 c0900f3) {
        super("require");
        this.d = new HashMap();
        this.c = c0900f3;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0928j
    public final InterfaceC0980q c(C1 c1, List list) {
        InterfaceC0980q interfaceC0980q;
        C0883d2.h("require", 1, list);
        String strA = c1.b((InterfaceC0980q) list.get(0)).a();
        if (this.d.containsKey(strA)) {
            return (InterfaceC0980q) this.d.get(strA);
        }
        C0900f3 c0900f3 = this.c;
        if (c0900f3.a.containsKey(strA)) {
            try {
                interfaceC0980q = (InterfaceC0980q) ((Callable) c0900f3.a.get(strA)).call();
            } catch (Exception unused) {
                throw new IllegalStateException("Failed to create API implementation: ".concat(String.valueOf(strA)));
            }
        } else {
            interfaceC0980q = InterfaceC0980q.N;
        }
        if (interfaceC0980q instanceof AbstractC0928j) {
            this.d.put(strA, (AbstractC0928j) interfaceC0980q);
        }
        return interfaceC0980q;
    }
}
