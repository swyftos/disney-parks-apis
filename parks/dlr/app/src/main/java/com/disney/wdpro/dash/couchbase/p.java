package com.disney.wdpro.dash.couchbase;

import android.content.Context;
import com.disney.wdpro.commons.utils.l;
import tk0.e;
import tk0.j;
import yn.f;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class p implements e<o> {
    private final j<Context> contextProvider;
    private final j<f> dashboardRepositoryProvider;
    private final j<l> glueTextUtilProvider;

    private p(j<Context> jVar, j<f> jVar2, j<l> jVar3) {
        this.contextProvider = jVar;
        this.dashboardRepositoryProvider = jVar2;
        this.glueTextUtilProvider = jVar3;
    }

    public static p a(j<Context> jVar, j<f> jVar2, j<l> jVar3) {
        return new p(jVar, jVar2, jVar3);
    }

    public static o c(Context context, f fVar, l lVar) {
        return new o(context, fVar, lVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public o get() {
        return c((Context) this.contextProvider.get(), (f) this.dashboardRepositoryProvider.get(), (l) this.glueTextUtilProvider.get());
    }
}
