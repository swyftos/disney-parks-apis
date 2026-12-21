package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.Iterator;
import java.util.TreeMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class L6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final TreeMap f27155a = new TreeMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final TreeMap f27156b = new TreeMap();

    private static final int c(C1 c10, C2762p c2762p, InterfaceC2769q interfaceC2769q) {
        InterfaceC2769q interfaceC2769qC = c2762p.c(c10, Collections.singletonList(interfaceC2769q));
        if (interfaceC2769qC instanceof C2709i) {
            return C2672d2.b(interfaceC2769qC.b().doubleValue());
        }
        return -1;
    }

    public final void a(String str, int i10, C2762p c2762p, String str2) {
        TreeMap treeMap;
        if ("create".equals(str2)) {
            treeMap = this.f27156b;
        } else {
            if (!"edit".equals(str2)) {
                throw new IllegalStateException("Unknown callback type: ".concat(String.valueOf(str2)));
            }
            treeMap = this.f27155a;
        }
        if (treeMap.containsKey(Integer.valueOf(i10))) {
            i10 = ((Integer) treeMap.lastKey()).intValue() + 1;
        }
        treeMap.put(Integer.valueOf(i10), c2762p);
    }

    public final void b(C1 c10, C2661c c2661c) {
        C2658b4 c2658b4 = new C2658b4(c2661c);
        for (Integer num : this.f27155a.keySet()) {
            C2653b c2653bClone = c2661c.b().clone();
            int iC = c(c10, (C2762p) this.f27155a.get(num), c2658b4);
            if (iC == 2 || iC == -1) {
                c2661c.f(c2653bClone);
            }
        }
        Iterator it = this.f27156b.keySet().iterator();
        while (it.hasNext()) {
            c(c10, (C2762p) this.f27156b.get((Integer) it.next()), c2658b4);
        }
    }
}
