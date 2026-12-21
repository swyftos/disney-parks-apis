package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C2824y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Map f27713a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final L f27714b = new L();

    public C2824y() {
        b(new C2810w());
        b(new C2831z());
        b(new A());
        b(new E());
        b(new J());
        b(new K());
        b(new M());
    }

    public final InterfaceC2769q a(C1 c10, InterfaceC2769q interfaceC2769q) {
        C2672d2.c(c10);
        if (!(interfaceC2769q instanceof r)) {
            return interfaceC2769q;
        }
        r rVar = (r) interfaceC2769q;
        ArrayList arrayListE = rVar.e();
        String strC = rVar.c();
        return (this.f27713a.containsKey(strC) ? (AbstractC2817x) this.f27713a.get(strC) : this.f27714b).a(strC, c10, arrayListE);
    }

    final void b(AbstractC2817x abstractC2817x) {
        Iterator it = abstractC2817x.f27702a.iterator();
        while (it.hasNext()) {
            this.f27713a.put(((N) it.next()).b().toString(), abstractC2817x);
        }
    }
}
