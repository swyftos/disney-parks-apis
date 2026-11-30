package com.disney.wdpro.support.bottombar;

import com.disney.wdpro.park.settings.b0;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes22.dex */
public final class w0 implements e<i0> {
    private final r0 module;
    private final j<b0> tripExploreOmnibusConfigProvider;

    private w0(r0 r0Var, j<b0> jVar) {
        this.module = r0Var;
        this.tripExploreOmnibusConfigProvider = jVar;
    }

    public static w0 a(r0 r0Var, j<b0> jVar) {
        return new w0(r0Var, jVar);
    }

    public static i0 c(r0 r0Var, b0 b0Var) {
        return (i0) i.e(r0Var.e(b0Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public i0 get() {
        return c(this.module, (b0) this.tripExploreOmnibusConfigProvider.get());
    }
}
