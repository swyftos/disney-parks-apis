package com.disney.wdpro.support.bottombar;

import androidx.lifecycle.r1;
import com.disney.wdpro.park.data.repositories.a;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes22.dex */
public final class a1 implements e<r1> {
    private final j<a> aboutRepositoryProvider;
    private final y0 module;

    private a1(y0 y0Var, j<a> jVar) {
        this.module = y0Var;
        this.aboutRepositoryProvider = jVar;
    }

    public static a1 a(y0 y0Var, j<a> jVar) {
        return new a1(y0Var, jVar);
    }

    public static r1 c(y0 y0Var, a aVar) {
        return (r1) i.e(y0Var.b(aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public r1 get() {
        return c(this.module, (a) this.aboutRepositoryProvider.get());
    }
}
