package com.disney.wdpro.dash.couchbase;

import android.content.Context;
import com.disney.wdpro.commons.utils.l;
import jm0.e;
import jm0.j;
import oo.g;

/* JADX INFO: loaded from: classes22.dex */
public final class p implements e<o> {
    private final j<Context> contextProvider;
    private final j<g> dashboardRepositoryProvider;
    private final j<l> glueTextUtilProvider;

    private p(j<Context> jVar, j<g> jVar2, j<l> jVar3) {
        this.contextProvider = jVar;
        this.dashboardRepositoryProvider = jVar2;
        this.glueTextUtilProvider = jVar3;
    }

    public static p a(j<Context> jVar, j<g> jVar2, j<l> jVar3) {
        return new p(jVar, jVar2, jVar3);
    }

    public static o c(Context context, g gVar, l lVar) {
        return new o(context, gVar, lVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public o get() {
        return c((Context) this.contextProvider.get(), (g) this.dashboardRepositoryProvider.get(), (l) this.glueTextUtilProvider.get());
    }
}
