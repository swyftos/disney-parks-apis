package com.snap.camerakit.internal;

import com.snap.camerakit.Session;
import com.snap.camerakit.extension.Extension;
import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class t62 implements yd1 {
    public final pm0 a;
    public final pm0 b;
    public final yd1 c;

    public t62(pm0 pm0Var, pm0 pm0Var2, yd1 yd1Var) {
        this.a = pm0Var;
        this.b = pm0Var2;
        this.c = yd1Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        Extension.ScopedRegistry scopedRegistryWith;
        Extension.Registry registry = (Extension.Registry) this.a.a;
        wh0 wh0Var = (wh0) this.b.a;
        nj1 nj1Var = (nj1) this.c.get();
        vc0.j(wh0Var, "session");
        vc0.j(nj1Var, "disposeOnClose");
        if (registry == null || (scopedRegistryWith = Extension.Registry.Companion.with(registry, rn.h(rn.h(ez1.c(Session.class).toString(), " (Kotlin reflection is not available)", Utils.Str.EMPTY_STRING), "$", "."), wh0Var)) == null) {
            return null;
        }
        nj1Var.a(ki1.b(scopedRegistryWith));
        return scopedRegistryWith;
    }
}
