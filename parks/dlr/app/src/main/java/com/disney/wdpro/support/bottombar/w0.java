package com.disney.wdpro.support.bottombar;

import com.disney.wdpro.park.settings.a0;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class w0 implements e<i0> {
    private final r0 module;
    private final j<a0> tripExploreOmnibusConfigProvider;

    private w0(r0 r0Var, j<a0> jVar) {
        this.module = r0Var;
        this.tripExploreOmnibusConfigProvider = jVar;
    }

    public static w0 a(r0 r0Var, j<a0> jVar) {
        return new w0(r0Var, jVar);
    }

    public static i0 c(r0 r0Var, a0 a0Var) {
        return (i0) i.e(r0Var.e(a0Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public i0 get() {
        return c(this.module, (a0) this.tripExploreOmnibusConfigProvider.get());
    }
}
