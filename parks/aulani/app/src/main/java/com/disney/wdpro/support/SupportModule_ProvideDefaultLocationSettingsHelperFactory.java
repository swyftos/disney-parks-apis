package com.disney.wdpro.support;

import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.support.permissions.LocationSettingsHelper;
import com.disney.wdpro.support.permissions.PermissionsUtil;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class SupportModule_ProvideDefaultLocationSettingsHelperFactory implements Factory<LocationSettingsHelper> {
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final SupportModule module;
    private final Provider<PermissionsUtil> permissionsUtilProvider;

    public SupportModule_ProvideDefaultLocationSettingsHelperFactory(SupportModule module, Provider<PermissionsUtil> permissionsUtilProvider, Provider<AnalyticsHelper> analyticsHelperProvider) {
        this.module = module;
        this.permissionsUtilProvider = permissionsUtilProvider;
        this.analyticsHelperProvider = analyticsHelperProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LocationSettingsHelper m16get() {
        return provideInstance(this.module, this.permissionsUtilProvider, this.analyticsHelperProvider);
    }

    public static LocationSettingsHelper provideInstance(SupportModule module, Provider<PermissionsUtil> permissionsUtilProvider, Provider<AnalyticsHelper> analyticsHelperProvider) {
        return proxyProvideDefaultLocationSettingsHelper(module, (PermissionsUtil) permissionsUtilProvider.get(), (AnalyticsHelper) analyticsHelperProvider.get());
    }

    public static SupportModule_ProvideDefaultLocationSettingsHelperFactory create(SupportModule module, Provider<PermissionsUtil> permissionsUtilProvider, Provider<AnalyticsHelper> analyticsHelperProvider) {
        return new SupportModule_ProvideDefaultLocationSettingsHelperFactory(module, permissionsUtilProvider, analyticsHelperProvider);
    }

    public static LocationSettingsHelper proxyProvideDefaultLocationSettingsHelper(SupportModule instance, PermissionsUtil permissionsUtil, AnalyticsHelper analyticsHelper) {
        return (LocationSettingsHelper) Preconditions.checkNotNull(instance.provideDefaultLocationSettingsHelper(permissionsUtil, analyticsHelper), "Cannot return null from a non-@Nullable @Provides method");
    }
}
