package com.disney.wdpro.support;

import android.content.Context;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.support.permissions.NotificationsSettingsHelper;
import com.disney.wdpro.support.permissions.PermissionsUtil;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class SupportModule_ProvideNotificationsSettingsHelperFactory implements Factory<NotificationsSettingsHelper> {
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<Context> contextProvider;
    private final SupportModule module;
    private final Provider<PermissionsUtil> permissionsUtilProvider;

    public SupportModule_ProvideNotificationsSettingsHelperFactory(SupportModule module, Provider<Context> contextProvider, Provider<PermissionsUtil> permissionsUtilProvider, Provider<AnalyticsHelper> analyticsHelperProvider) {
        this.module = module;
        this.contextProvider = contextProvider;
        this.permissionsUtilProvider = permissionsUtilProvider;
        this.analyticsHelperProvider = analyticsHelperProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public NotificationsSettingsHelper m18get() {
        return provideInstance(this.module, this.contextProvider, this.permissionsUtilProvider, this.analyticsHelperProvider);
    }

    public static NotificationsSettingsHelper provideInstance(SupportModule module, Provider<Context> contextProvider, Provider<PermissionsUtil> permissionsUtilProvider, Provider<AnalyticsHelper> analyticsHelperProvider) {
        return proxyProvideNotificationsSettingsHelper(module, (Context) contextProvider.get(), (PermissionsUtil) permissionsUtilProvider.get(), (AnalyticsHelper) analyticsHelperProvider.get());
    }

    public static SupportModule_ProvideNotificationsSettingsHelperFactory create(SupportModule module, Provider<Context> contextProvider, Provider<PermissionsUtil> permissionsUtilProvider, Provider<AnalyticsHelper> analyticsHelperProvider) {
        return new SupportModule_ProvideNotificationsSettingsHelperFactory(module, contextProvider, permissionsUtilProvider, analyticsHelperProvider);
    }

    public static NotificationsSettingsHelper proxyProvideNotificationsSettingsHelper(SupportModule instance, Context context, PermissionsUtil permissionsUtil, AnalyticsHelper analyticsHelper) {
        return (NotificationsSettingsHelper) Preconditions.checkNotNull(instance.provideNotificationsSettingsHelper(context, permissionsUtil, analyticsHelper), "Cannot return null from a non-@Nullable @Provides method");
    }
}
