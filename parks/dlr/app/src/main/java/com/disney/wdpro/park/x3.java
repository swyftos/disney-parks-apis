package com.disney.wdpro.park;

import android.content.Context;
import com.disney.wdpro.commons.config.LiveConfigurations;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class x3 implements tk0.e<com.disney.wdpro.park.splash.d> {
    private final tk0.j<Context> contextProvider;
    private final tk0.j<com.disney.wdpro.dash.couchbase.h> ddAnimationUtilsProvider;
    private final tk0.j<LiveConfigurations> liveConfigsProvider;
    private final n1 module;

    private x3(n1 n1Var, tk0.j<Context> jVar, tk0.j<com.disney.wdpro.dash.couchbase.h> jVar2, tk0.j<LiveConfigurations> jVar3) {
        this.module = n1Var;
        this.contextProvider = jVar;
        this.ddAnimationUtilsProvider = jVar2;
        this.liveConfigsProvider = jVar3;
    }

    public static x3 a(n1 n1Var, tk0.j<Context> jVar, tk0.j<com.disney.wdpro.dash.couchbase.h> jVar2, tk0.j<LiveConfigurations> jVar3) {
        return new x3(n1Var, jVar, jVar2, jVar3);
    }

    public static com.disney.wdpro.park.splash.d c(n1 n1Var, Context context, com.disney.wdpro.dash.couchbase.h hVar, LiveConfigurations liveConfigurations) {
        return n1Var.I0(context, hVar, liveConfigurations);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.splash.d get() {
        return c(this.module, (Context) this.contextProvider.get(), (com.disney.wdpro.dash.couchbase.h) this.ddAnimationUtilsProvider.get(), (LiveConfigurations) this.liveConfigsProvider.get());
    }
}
