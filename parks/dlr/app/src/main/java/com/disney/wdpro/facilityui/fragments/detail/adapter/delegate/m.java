package com.disney.wdpro.facilityui.fragments.detail.adapter.delegate;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class m implements tk0.e<l> {
    private final tk0.j<Context> contextProvider;
    private final tk0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;
    private final tk0.j<com.disney.wdpro.commons.x> timeProvider;

    private m(tk0.j<Context> jVar, tk0.j<com.disney.wdpro.commons.x> jVar2, tk0.j<com.disney.wdpro.commons.utils.l> jVar3) {
        this.contextProvider = jVar;
        this.timeProvider = jVar2;
        this.glueTextUtilProvider = jVar3;
    }

    public static m a(tk0.j<Context> jVar, tk0.j<com.disney.wdpro.commons.x> jVar2, tk0.j<com.disney.wdpro.commons.utils.l> jVar3) {
        return new m(jVar, jVar2, jVar3);
    }

    public static l c(Context context, com.disney.wdpro.commons.x xVar, com.disney.wdpro.commons.utils.l lVar) {
        return new l(context, xVar, lVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public l get() {
        return c((Context) this.contextProvider.get(), (com.disney.wdpro.commons.x) this.timeProvider.get(), (com.disney.wdpro.commons.utils.l) this.glueTextUtilProvider.get());
    }
}
