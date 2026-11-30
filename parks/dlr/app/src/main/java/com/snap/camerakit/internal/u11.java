package com.snap.camerakit.internal;

import java.util.IdentityHashMap;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class u11 {
    public static final /* synthetic */ boolean c = true;
    public am1 a;
    public IdentityHashMap b;

    public u11(am1 am1Var) {
        if (!c && am1Var == null) {
            throw new AssertionError();
        }
        this.a = am1Var;
    }

    public final u11 a(ub1 ub1Var, Object obj) {
        if (this.b == null) {
            this.b = new IdentityHashMap(1);
        }
        this.b.put(ub1Var, obj);
        return this;
    }

    public final am1 b() {
        if (this.b != null) {
            for (Map.Entry entry : this.a.a.entrySet()) {
                if (!this.b.containsKey(entry.getKey())) {
                    this.b.put((ub1) entry.getKey(), entry.getValue());
                }
            }
            this.a = new am1(this.b);
            this.b = null;
        }
        return this.a;
    }
}
