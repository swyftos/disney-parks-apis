package com.launchdarkly.sdk.android;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
abstract class k1 {
    static void a(jf0.k kVar, ff0.c cVar) {
        if (kVar.getValue("LaunchDarkly-migrations", "v4.0.0") != null) {
            return;
        }
        b(kVar, cVar);
        kVar.a("LaunchDarkly-migrations", "v4.0.0", "v4.0.0");
    }

    static void b(jf0.k kVar, ff0.c cVar) {
        ArrayList arrayList = new ArrayList();
        String value = null;
        for (String str : kVar.c()) {
            if (str.startsWith("LaunchDarkly-")) {
                arrayList.add(str);
                if (str.equals("LaunchDarkly-id")) {
                    value = kVar.getValue(str, "instanceId");
                }
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            kVar.b((String) it.next(), true);
        }
        if (value != null) {
            new n1(kVar, cVar).m(com.launchdarkly.sdk.d.b, value);
        }
        if (arrayList.size() != 0) {
            cVar.a("initialized v4.0.0 store schema and removed earlier SDK data");
        }
    }
}
