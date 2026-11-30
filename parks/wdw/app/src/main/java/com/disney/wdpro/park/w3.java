package com.disney.wdpro.park;

import android.content.Context;
import com.disney.wdpro.commons.config.LiveConfigurations;

/* JADX INFO: loaded from: classes22.dex */
public final class w3 implements jm0.e<com.disney.wdpro.park.splash.d> {
    private final jm0.j<Context> contextProvider;
    private final jm0.j<com.disney.wdpro.dash.couchbase.h> ddAnimationUtilsProvider;
    private final jm0.j<LiveConfigurations> liveConfigsProvider;
    private final n1 module;

    private w3(n1 n1Var, jm0.j<Context> jVar, jm0.j<com.disney.wdpro.dash.couchbase.h> jVar2, jm0.j<LiveConfigurations> jVar3) {
        this.module = n1Var;
        this.contextProvider = jVar;
        this.ddAnimationUtilsProvider = jVar2;
        this.liveConfigsProvider = jVar3;
    }

    public static w3 a(n1 n1Var, jm0.j<Context> jVar, jm0.j<com.disney.wdpro.dash.couchbase.h> jVar2, jm0.j<LiveConfigurations> jVar3) {
        return new w3(n1Var, jVar, jVar2, jVar3);
    }

    public static com.disney.wdpro.park.splash.d c(n1 n1Var, Context context, com.disney.wdpro.dash.couchbase.h hVar, LiveConfigurations liveConfigurations) {
        return n1Var.H0(context, hVar, liveConfigurations);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.splash.d get() {
        return c(this.module, (Context) this.contextProvider.get(), (com.disney.wdpro.dash.couchbase.h) this.ddAnimationUtilsProvider.get(), (LiveConfigurations) this.liveConfigsProvider.get());
    }
}
