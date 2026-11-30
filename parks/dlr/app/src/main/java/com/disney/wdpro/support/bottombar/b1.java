package com.disney.wdpro.support.bottombar;

import androidx.lifecycle.r1;
import com.disney.wdpro.park.settings.u;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class b1 implements e<r1> {
    private final y0 module;
    private final j<u> parkLibSecretConfigProvider;

    private b1(y0 y0Var, j<u> jVar) {
        this.module = y0Var;
        this.parkLibSecretConfigProvider = jVar;
    }

    public static b1 a(y0 y0Var, j<u> jVar) {
        return new b1(y0Var, jVar);
    }

    public static r1 c(y0 y0Var, u uVar) {
        return (r1) i.e(y0Var.c(uVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public r1 get() {
        return c(this.module, (u) this.parkLibSecretConfigProvider.get());
    }
}
