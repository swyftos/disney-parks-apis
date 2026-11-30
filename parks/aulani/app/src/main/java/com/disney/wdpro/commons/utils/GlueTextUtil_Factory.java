package com.disney.wdpro.commons.utils;

import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.config.LiveConfigurations;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class GlueTextUtil_Factory implements Factory<GlueTextUtil> {
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<LiveConfigurations> liveConfigurationsProvider;

    public GlueTextUtil_Factory(Provider<LiveConfigurations> provider, Provider<CrashHelper> provider2) {
        this.liveConfigurationsProvider = provider;
        this.crashHelperProvider = provider2;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GlueTextUtil m465get() {
        return provideInstance(this.liveConfigurationsProvider, this.crashHelperProvider);
    }

    public static GlueTextUtil provideInstance(Provider<LiveConfigurations> provider, Provider<CrashHelper> provider2) {
        return new GlueTextUtil((LiveConfigurations) provider.get(), (CrashHelper) provider2.get());
    }

    public static GlueTextUtil_Factory create(Provider<LiveConfigurations> provider, Provider<CrashHelper> provider2) {
        return new GlueTextUtil_Factory(provider, provider2);
    }

    public static GlueTextUtil newGlueTextUtil(LiveConfigurations liveConfigurations, CrashHelper crashHelper) {
        return new GlueTextUtil(liveConfigurations, crashHelper);
    }
}
