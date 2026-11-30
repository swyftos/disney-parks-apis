package com.google.mlkit.vision.common.internal;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes36.dex */
@KeepForSdk
public class a {
    private final Map a = new HashMap();

    /* JADX INFO: renamed from: com.google.mlkit.vision.common.internal.a$a, reason: collision with other inner class name */
    @KeepForSdk
    public static class C0003a {
        private final Class a;
        private final zc0.b b;
        private final int c;

        final int a() {
            return this.c;
        }

        final zc0.b b() {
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
            C0003a c0003a = (C0003a) it.next();
            Class clsC = c0003a.c();
            if (!this.a.containsKey(clsC) || c0003a.a() >= ((Integer) Preconditions.checkNotNull((Integer) map.get(clsC))).intValue()) {
                this.a.put(clsC, c0003a.b());
                map.put(clsC, Integer.valueOf(c0003a.a()));
            }
        }
    }
}
