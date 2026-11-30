package com.disney.wdpro.android.mdx.application.di;

import android.content.Context;
import com.disney.wdpro.commons.config.Vendomatic;
import com.disney.wdpro.opp.dine.common.OppConfiguration;

/* JADX INFO: loaded from: classes32.dex */
public final class ic implements jm0.e<OppConfiguration> {
    private final jm0.j<Context> contextProvider;
    private final jm0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;
    private final cc module;
    private final jm0.j<c5> secretConfigProvider;
    private final jm0.j<Vendomatic> vendomaticProvider;

    private ic(cc ccVar, jm0.j<Context> jVar, jm0.j<c5> jVar2, jm0.j<Vendomatic> jVar3, jm0.j<com.disney.wdpro.commons.utils.l> jVar4) {
        this.module = ccVar;
        this.contextProvider = jVar;
        this.secretConfigProvider = jVar2;
        this.vendomaticProvider = jVar3;
        this.glueTextUtilProvider = jVar4;
    }

    public static ic a(cc ccVar, jm0.j<Context> jVar, jm0.j<c5> jVar2, jm0.j<Vendomatic> jVar3, jm0.j<com.disney.wdpro.commons.utils.l> jVar4) {
        return new ic(ccVar, jVar, jVar2, jVar3, jVar4);
    }

    public static OppConfiguration c(cc ccVar, Context context, c5 c5Var, Vendomatic vendomatic, com.disney.wdpro.commons.utils.l lVar) {
        return (OppConfiguration) jm0.i.e(ccVar.j(context, c5Var, vendomatic, lVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public OppConfiguration get() {
        return c(this.module, (Context) this.contextProvider.get(), (c5) this.secretConfigProvider.get(), (Vendomatic) this.vendomaticProvider.get(), (com.disney.wdpro.commons.utils.l) this.glueTextUtilProvider.get());
    }
}
