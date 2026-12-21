package com.google.mlkit.vision.common.internal;

import com.google.android.gms.common.internal.C2608m;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f32344a = new HashMap();

    /* JADX INFO: renamed from: com.google.mlkit.vision.common.internal.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
    public static class C0311a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class f32345a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final p007a6.b f32346b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f32347c;

        final int a() {
            return this.f32347c;
        }

        final p007a6.b b() {
            return this.f32346b;
        }

        final Class c() {
            return this.f32345a;
        }
    }

    a(Set set) {
        HashMap map = new HashMap();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            C0311a c0311a = (C0311a) it.next();
            Class clsC = c0311a.c();
            if (!this.f32344a.containsKey(clsC) || c0311a.a() >= ((Integer) C2608m.l((Integer) map.get(clsC))).intValue()) {
                this.f32344a.put(clsC, c0311a.b());
                map.put(clsC, Integer.valueOf(c0311a.a()));
            }
        }
    }
}
