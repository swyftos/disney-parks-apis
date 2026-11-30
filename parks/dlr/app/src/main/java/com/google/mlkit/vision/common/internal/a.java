package com.google.mlkit.vision.common.internal;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@KeepForSdk
public class a {
    private final Map a = new HashMap();

    /* JADX INFO: renamed from: com.google.mlkit.vision.common.internal.a$a, reason: collision with other inner class name */
    @KeepForSdk
    public static class C0005a {
        private final Class a;
        private final rb0.b b;
        private final int c;

        final int a() {
            return this.c;
        }

        final rb0.b b() {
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
            C0005a c0005a = (C0005a) it.next();
            Class clsC = c0005a.c();
            if (!this.a.containsKey(clsC) || c0005a.a() >= ((Integer) Preconditions.checkNotNull((Integer) map.get(clsC))).intValue()) {
                this.a.put(clsC, c0005a.b());
                map.put(clsC, Integer.valueOf(c0005a.a()));
            }
        }
    }
}
