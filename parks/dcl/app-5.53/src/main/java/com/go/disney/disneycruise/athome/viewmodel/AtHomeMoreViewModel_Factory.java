package com.go.disney.disneycruise.athome.viewmodel;

import com.disney.wdpro.commons.navigation.NavigationExecutor;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.go.disney.disneycruise.athome.data.AtHomeGuestData;
import com.go.disney.disneycruise.athome.manager.AccountSettingListener;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import com.go.disney.disneycruise.identity.AdobeIdentityHelper;
import com.go.disney.disneycruise.more.data.MoreDataManager;
import com.go.disney.disneycruise.navigation.DclRouter;
import com.go.disney.disneycruise.settings.GtmConfig;
import com.go.disney.disneycruise.util.ResourceProvider;
import com.go.disney.disneycruise.widget.OnHyperlinkClickListener;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class AtHomeMoreViewModel_Factory implements Factory<AtHomeMoreViewModel> {
    private final Provider<AccountSettingListener> accountSettingListenerProvider;
    private final Provider<AdobeIdentityHelper> adobeIdentityHelperProvider;
    private final Provider<AtHomeAnalytics> atHomeAnalyticsProvider;
    private final Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider;
    private final Provider<AtHomeGuestData> atHomeGuestDataProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<MoreDataManager> dataManagerProvider;
    private final Provider<GtmConfig> gtmConfigProvider;
    private final Provider<NavigationExecutor> navigationExecutorProvider;
    private final Provider<OnHyperlinkClickListener> onHyperlinkClickListenerProvider;
    private final Provider<ProfileManager> profileManagerProvider;
    private final Provider<ResourceProvider> resourceProvider;
    private final Provider<DclRouter> routerProvider;

    private AtHomeMoreViewModel_Factory(Provider<MoreDataManager> dataManagerProvider, Provider<AuthenticationManager> authenticationManagerProvider, Provider<AtHomeAnalytics> atHomeAnalyticsProvider, Provider<ProfileManager> profileManagerProvider, Provider<OnHyperlinkClickListener> onHyperlinkClickListenerProvider, Provider<ResourceProvider> resourceProvider, Provider<DclRouter> routerProvider, Provider<NavigationExecutor> navigationExecutorProvider, Provider<AccountSettingListener> accountSettingListenerProvider, Provider<AtHomeGuestData> atHomeGuestDataProvider, Provider<GtmConfig> gtmConfigProvider, Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider, Provider<AdobeIdentityHelper> adobeIdentityHelperProvider) {
        this.dataManagerProvider = dataManagerProvider;
        this.authenticationManagerProvider = authenticationManagerProvider;
        this.atHomeAnalyticsProvider = atHomeAnalyticsProvider;
        this.profileManagerProvider = profileManagerProvider;
        this.onHyperlinkClickListenerProvider = onHyperlinkClickListenerProvider;
        this.resourceProvider = resourceProvider;
        this.routerProvider = routerProvider;
        this.navigationExecutorProvider = navigationExecutorProvider;
        this.accountSettingListenerProvider = accountSettingListenerProvider;
        this.atHomeGuestDataProvider = atHomeGuestDataProvider;
        this.gtmConfigProvider = gtmConfigProvider;
        this.atHomeConfigPreferenceProvider = atHomeConfigPreferenceProvider;
        this.adobeIdentityHelperProvider = adobeIdentityHelperProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AtHomeMoreViewModel m522get() {
        return newInstance((MoreDataManager) this.dataManagerProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (AtHomeAnalytics) this.atHomeAnalyticsProvider.get(), (ProfileManager) this.profileManagerProvider.get(), (OnHyperlinkClickListener) this.onHyperlinkClickListenerProvider.get(), (ResourceProvider) this.resourceProvider.get(), (DclRouter) this.routerProvider.get(), (NavigationExecutor) this.navigationExecutorProvider.get(), (AccountSettingListener) this.accountSettingListenerProvider.get(), (AtHomeGuestData) this.atHomeGuestDataProvider.get(), (GtmConfig) this.gtmConfigProvider.get(), (AtHomeConfigPreference) this.atHomeConfigPreferenceProvider.get(), (AdobeIdentityHelper) this.adobeIdentityHelperProvider.get());
    }

    public static AtHomeMoreViewModel_Factory create(Provider<MoreDataManager> dataManagerProvider, Provider<AuthenticationManager> authenticationManagerProvider, Provider<AtHomeAnalytics> atHomeAnalyticsProvider, Provider<ProfileManager> profileManagerProvider, Provider<OnHyperlinkClickListener> onHyperlinkClickListenerProvider, Provider<ResourceProvider> resourceProvider, Provider<DclRouter> routerProvider, Provider<NavigationExecutor> navigationExecutorProvider, Provider<AccountSettingListener> accountSettingListenerProvider, Provider<AtHomeGuestData> atHomeGuestDataProvider, Provider<GtmConfig> gtmConfigProvider, Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider, Provider<AdobeIdentityHelper> adobeIdentityHelperProvider) {
        return new AtHomeMoreViewModel_Factory(dataManagerProvider, authenticationManagerProvider, atHomeAnalyticsProvider, profileManagerProvider, onHyperlinkClickListenerProvider, resourceProvider, routerProvider, navigationExecutorProvider, accountSettingListenerProvider, atHomeGuestDataProvider, gtmConfigProvider, atHomeConfigPreferenceProvider, adobeIdentityHelperProvider);
    }

    public static AtHomeMoreViewModel newInstance(MoreDataManager dataManager, AuthenticationManager authenticationManager, AtHomeAnalytics atHomeAnalytics, ProfileManager profileManager, OnHyperlinkClickListener onHyperlinkClickListener, ResourceProvider resourceProvider, DclRouter router, NavigationExecutor navigationExecutor, AccountSettingListener accountSettingListener, AtHomeGuestData atHomeGuestData, GtmConfig gtmConfig, AtHomeConfigPreference atHomeConfigPreference, AdobeIdentityHelper adobeIdentityHelper) {
        return new AtHomeMoreViewModel(dataManager, authenticationManager, atHomeAnalytics, profileManager, onHyperlinkClickListener, resourceProvider, router, navigationExecutor, accountSettingListener, atHomeGuestData, gtmConfig, atHomeConfigPreference, adobeIdentityHelper);
    }
}
