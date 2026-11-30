package cm;

import android.content.Context;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.commons.deeplink.c0;

/* JADX INFO: loaded from: classes33.dex */
public final class u implements jm0.e<c0> {
    private final jm0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final jm0.j<Context> contextProvider;
    private final jm0.j<LiveConfigurations> liveConfigurationsProvider;
    private final l module;

    private u(l lVar, jm0.j<Context> jVar, jm0.j<LiveConfigurations> jVar2, jm0.j<com.disney.wdpro.commons.utils.a> jVar3) {
        this.module = lVar;
        this.contextProvider = jVar;
        this.liveConfigurationsProvider = jVar2;
        this.appVersionUtilsProvider = jVar3;
    }

    public static u a(l lVar, jm0.j<Context> jVar, jm0.j<LiveConfigurations> jVar2, jm0.j<com.disney.wdpro.commons.utils.a> jVar3) {
        return new u(lVar, jVar, jVar2, jVar3);
    }

    public static c0 c(l lVar, Context context, LiveConfigurations liveConfigurations, com.disney.wdpro.commons.utils.a aVar) {
        return (c0) jm0.i.e(lVar.i(context, liveConfigurations, aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c0 get() {
        return c(this.module, (Context) this.contextProvider.get(), (LiveConfigurations) this.liveConfigurationsProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
    }
}
