package com.disney.wdpro.support.bottombar;

import com.disney.wdpro.park.dashboard.utils.b;
import com.disney.wdpro.park.dashboard.utils.c;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes22.dex */
public final class o1 implements e<b> {
    private final n1 module;
    private final j<c> themeableHeaderNewRelicHelperProvider;

    private o1(n1 n1Var, j<c> jVar) {
        this.module = n1Var;
        this.themeableHeaderNewRelicHelperProvider = jVar;
    }

    public static o1 a(n1 n1Var, j<c> jVar) {
        return new o1(n1Var, jVar);
    }

    public static b c(n1 n1Var, c cVar) {
        return (b) i.e(n1Var.b(cVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        return c(this.module, (c) this.themeableHeaderNewRelicHelperProvider.get());
    }
}
