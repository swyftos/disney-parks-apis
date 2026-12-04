package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1035y {
    final Map a = new HashMap();
    final L b = new L();

    public C1035y() {
        b(new C1021w());
        b(new C1042z());
        b(new A());
        b(new E());
        b(new J());
        b(new K());
        b(new M());
    }

    public final InterfaceC0980q a(C1 c1, InterfaceC0980q interfaceC0980q) {
        C0883d2.c(c1);
        if (!(interfaceC0980q instanceof r)) {
            return interfaceC0980q;
        }
        r rVar = (r) interfaceC0980q;
        ArrayList arrayListE = rVar.e();
        String strC = rVar.c();
        return (this.a.containsKey(strC) ? (AbstractC1028x) this.a.get(strC) : this.b).a(strC, c1, arrayListE);
    }

    final void b(AbstractC1028x abstractC1028x) {
        Iterator it = abstractC1028x.a.iterator();
        while (it.hasNext()) {
            this.a.put(((N) it.next()).b().toString(), abstractC1028x);
        }
    }
}
