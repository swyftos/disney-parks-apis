package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.Iterator;
import java.util.TreeMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class L6 {
    final TreeMap a = new TreeMap();
    final TreeMap b = new TreeMap();

    private static final int c(C1 c1, C0973p c0973p, InterfaceC0980q interfaceC0980q) {
        InterfaceC0980q interfaceC0980qC = c0973p.c(c1, Collections.singletonList(interfaceC0980q));
        if (interfaceC0980qC instanceof C0920i) {
            return C0883d2.b(interfaceC0980qC.b().doubleValue());
        }
        return -1;
    }

    public final void a(String str, int i, C0973p c0973p, String str2) {
        TreeMap treeMap;
        if ("create".equals(str2)) {
            treeMap = this.b;
        } else {
            if (!"edit".equals(str2)) {
                throw new IllegalStateException("Unknown callback type: ".concat(String.valueOf(str2)));
            }
            treeMap = this.a;
        }
        if (treeMap.containsKey(Integer.valueOf(i))) {
            i = ((Integer) treeMap.lastKey()).intValue() + 1;
        }
        treeMap.put(Integer.valueOf(i), c0973p);
    }

    public final void b(C1 c1, C0872c c0872c) {
        C0869b4 c0869b4 = new C0869b4(c0872c);
        for (Integer num : this.a.keySet()) {
            C0864b c0864bClone = c0872c.b().clone();
            int iC = c(c1, (C0973p) this.a.get(num), c0869b4);
            if (iC == 2 || iC == -1) {
                c0872c.f(c0864bClone);
            }
        }
        Iterator it = this.b.keySet().iterator();
        while (it.hasNext()) {
            c(c1, (C0973p) this.b.get((Integer) it.next()), c0869b4);
        }
    }
}
