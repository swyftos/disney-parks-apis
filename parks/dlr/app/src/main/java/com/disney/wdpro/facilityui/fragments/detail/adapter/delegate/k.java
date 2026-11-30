package com.disney.wdpro.facilityui.fragments.detail.adapter.delegate;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class k implements tk0.e<j> {
    private final tk0.j<Context> contextProvider;
    private final tk0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;

    private k(tk0.j<Context> jVar, tk0.j<com.disney.wdpro.commons.utils.l> jVar2) {
        this.contextProvider = jVar;
        this.glueTextUtilProvider = jVar2;
    }

    public static k a(tk0.j<Context> jVar, tk0.j<com.disney.wdpro.commons.utils.l> jVar2) {
        return new k(jVar, jVar2);
    }

    public static j c(Context context, com.disney.wdpro.commons.utils.l lVar) {
        return new j(context, lVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public j get() {
        return c((Context) this.contextProvider.get(), (com.disney.wdpro.commons.utils.l) this.glueTextUtilProvider.get());
    }
}
