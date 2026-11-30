package com.snap.camerakit.internal;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class gb1 {
    public final LinkedHashMap a = new LinkedHashMap();
    public bd4 b;
    public ec2 c;
    public q70 d;
    public Map e;
    public Long f;
    public wh0 g;

    public final gb1 a(q70 q70Var) {
        this.d = q70Var;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final gb1 b(bd4 bd4Var, fv3 fv3Var) {
        this.b = bd4Var;
        this.c = (ec2) fv3Var;
        return this;
    }

    public final gb1 c(Class cls, String str, ey4 ey4Var, ey0 ey0Var, int i, long j) {
        if (i <= 0) {
            throw new IllegalArgumentException("countToPublish must be greater than 0");
        }
        this.a.put(cls, new d85(str, ey4Var, ey0Var, i, j));
        this.e = i45.d(this.a);
        return this;
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [com.snap.camerakit.internal.ec2, com.snap.camerakit.internal.fv3] */
    public final jv1 d() {
        vi0.b(bd4.class, this.b);
        vi0.b(fv3.class, this.c);
        vi0.b(Map.class, this.e);
        vi0.b(Long.class, this.f);
        vi0.b(wr1.class, this.g);
        jv1 jv1Var = new jv1(this.g, this.b, this.c, this.d, this.e, this.f);
        z40 z40Var = jv1Var.a;
        ep4 ep4Var = (ep4) jv1Var.n.get();
        ep4Var.getClass();
        kr5 kr5Var = new kr5();
        ep4Var.m(kr5Var);
        d04.b(z40Var.a, kr5Var);
        return jv1Var;
    }
}
