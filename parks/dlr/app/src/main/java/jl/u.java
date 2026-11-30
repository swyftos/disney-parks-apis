package jl;

import android.content.Context;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.commons.deeplink.a0;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class u implements tk0.e<a0> {
    private final tk0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final tk0.j<Context> contextProvider;
    private final tk0.j<LiveConfigurations> liveConfigurationsProvider;
    private final l module;

    private u(l lVar, tk0.j<Context> jVar, tk0.j<LiveConfigurations> jVar2, tk0.j<com.disney.wdpro.commons.utils.a> jVar3) {
        this.module = lVar;
        this.contextProvider = jVar;
        this.liveConfigurationsProvider = jVar2;
        this.appVersionUtilsProvider = jVar3;
    }

    public static u a(l lVar, tk0.j<Context> jVar, tk0.j<LiveConfigurations> jVar2, tk0.j<com.disney.wdpro.commons.utils.a> jVar3) {
        return new u(lVar, jVar, jVar2, jVar3);
    }

    public static a0 c(l lVar, Context context, LiveConfigurations liveConfigurations, com.disney.wdpro.commons.utils.a aVar) {
        return (a0) tk0.i.e(lVar.i(context, liveConfigurations, aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a0 get() {
        return c(this.module, (Context) this.contextProvider.get(), (LiveConfigurations) this.liveConfigurationsProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
    }
}
