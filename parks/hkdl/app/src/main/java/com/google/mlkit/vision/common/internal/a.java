package com.google.mlkit.vision.common.internal;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
@KeepForSdk
public class a {
    private final Map a = new HashMap();

    /* JADX INFO: renamed from: com.google.mlkit.vision.common.internal.a$a, reason: collision with other inner class name */
    @KeepForSdk
    public static class C0035a {
        private final Class a;
        private final sc0.b b;
        private final int c;

        final int a() {
            return this.c;
        }

        final sc0.b b() {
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
            C0035a c0035a = (C0035a) it.next();
            Class clsC = c0035a.c();
            if (!this.a.containsKey(clsC) || c0035a.a() >= ((Integer) Preconditions.checkNotNull((Integer) map.get(clsC))).intValue()) {
                this.a.put(clsC, c0035a.b());
                map.put(clsC, Integer.valueOf(c0035a.a()));
            }
        }
    }
}
