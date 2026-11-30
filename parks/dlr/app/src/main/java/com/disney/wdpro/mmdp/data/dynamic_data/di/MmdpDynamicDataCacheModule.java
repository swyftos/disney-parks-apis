package com.disney.wdpro.mmdp.data.dynamic_data.di;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.repositories.themes.MmdpThemeVisibilityConfiguration;
import com.disney.wdpro.mmdp.data.repositories.themes.MmdpThemeVisibilityConfigurationImpl;
import com.disney.wdpro.mmdp.data.repositories.themes.MmdpThemesCache;
import com.disney.wdpro.mmdp.data.utils.AssetUrlHelper;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/mmdp/data/dynamic_data/di/MmdpDynamicDataCacheModule;", "", "<init>", "()V", "Lcom/disney/wdpro/mmdp/data/utils/AssetUrlHelper;", "assetUrlHelper", "Lcom/disney/wdpro/mmdp/data/repositories/themes/MmdpThemeVisibilityConfiguration;", "visibilityConfiguration", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/mmdp/data/repositories/themes/MmdpThemesCache;", "provideThemeCache$mmdp_data_release", "(Lcom/disney/wdpro/mmdp/data/utils/AssetUrlHelper;Lcom/disney/wdpro/mmdp/data/repositories/themes/MmdpThemeVisibilityConfiguration;Lcom/disney/wdpro/analytics/o;)Lcom/disney/wdpro/mmdp/data/repositories/themes/MmdpThemesCache;", "provideThemeCache", "Lcom/disney/wdpro/mmdp/data/repositories/themes/MmdpThemeVisibilityConfigurationImpl;", "impl", "provideVisibilityThemeConfiguration$mmdp_data_release", "(Lcom/disney/wdpro/mmdp/data/repositories/themes/MmdpThemeVisibilityConfigurationImpl;)Lcom/disney/wdpro/mmdp/data/repositories/themes/MmdpThemeVisibilityConfiguration;", "provideVisibilityThemeConfiguration", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class MmdpDynamicDataCacheModule {
    @Singleton
    @NotNull
    public final MmdpThemesCache provideThemeCache$mmdp_data_release(@NotNull AssetUrlHelper assetUrlHelper, @NotNull MmdpThemeVisibilityConfiguration visibilityConfiguration, @NotNull o crashHelper) {
        Intrinsics.checkNotNullParameter(assetUrlHelper, "assetUrlHelper");
        Intrinsics.checkNotNullParameter(visibilityConfiguration, "visibilityConfiguration");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        return new MmdpThemesCache(assetUrlHelper, crashHelper, visibilityConfiguration);
    }

    @Singleton
    @NotNull
    public final MmdpThemeVisibilityConfiguration provideVisibilityThemeConfiguration$mmdp_data_release(@NotNull MmdpThemeVisibilityConfigurationImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }
}
