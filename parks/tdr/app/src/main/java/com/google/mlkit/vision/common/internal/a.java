package com.google.mlkit.vision.common.internal;

import com.google.android.gms.common.internal.C0819m;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class a {
    private final Map a = new HashMap();

    /* JADX INFO: renamed from: com.google.mlkit.vision.common.internal.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
    public static class C0077a {
        private final Class a;
        private final p008d6.b b;
        private final int c;

        final int a() {
            return this.c;
        }

        final p008d6.b b() {
            return this.b;
        }

        final Class c() {
            return this.a;
        }
    }

    a(Set set) {
        HashMap map = new HashMap();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            C0077a c0077a = (C0077a) it.next();
            Class clsC = c0077a.c();
            if (!this.a.containsKey(clsC) || c0077a.a() >= ((Integer) C0819m.l((Integer) map.get(clsC))).intValue()) {
                this.a.put(clsC, c0077a.b());
                map.put(clsC, Integer.valueOf(c0077a.a()));
            }
        }
    }
}
