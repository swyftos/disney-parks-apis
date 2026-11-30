package com.snap.camerakit.internal;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ds3 {
    public final ec2 a;
    public final li3 b = new li3(this);
    public final ConcurrentHashMap c = new ConcurrentHashMap();

    /* JADX WARN: Multi-variable type inference failed */
    public ds3(hc hcVar) {
        this.a = (ec2) hcVar;
    }

    public final void a(hx hxVar) {
        z85 z85Var = (z85) this.b.get();
        vc0.d(z85Var);
        while (!a0.d1.a(z85Var.b, z85Var.a, (Object) null)) {
        }
        Object obj = z85Var.a;
        try {
            hxVar.a(obj);
            if (!vc0.f(obj, z85Var.a)) {
                throw new IllegalStateException("attempt to release different instance");
            }
            a0.d1.a(z85Var.b, (Object) null, z85Var.a);
        } catch (Throwable th) {
            if (!vc0.f(obj, z85Var.a)) {
                throw new IllegalStateException("attempt to release different instance");
            }
            a0.d1.a(z85Var.b, (Object) null, z85Var.a);
            throw th;
        }
    }
}
