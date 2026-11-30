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

/* JADX INFO: loaded from: classes5.dex */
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

    @Override // javax.inject.Provider
    public AtHomeMoreViewModel get() {
        return newInstance(this.dataManagerProvider.get(), this.authenticationManagerProvider.get(), this.atHomeAnalyticsProvider.get(), this.profileManagerProvider.get(), this.onHyperlinkClickListenerProvider.get(), this.resourceProvider.get(), this.routerProvider.get(), this.navigationExecutorProvider.get(), this.accountSettingListenerProvider.get(), this.atHomeGuestDataProvider.get(), this.gtmConfigProvider.get(), this.atHomeConfigPreferenceProvider.get(), this.adobeIdentityHelperProvider.get());
    }

    public static AtHomeMoreViewModel_Factory create(Provider<MoreDataManager> dataManagerProvider, Provider<AuthenticationManager> authenticationManagerProvider, Provider<AtHomeAnalytics> atHomeAnalyticsProvider, Provider<ProfileManager> profileManagerProvider, Provider<OnHyperlinkClickListener> onHyperlinkClickListenerProvider, Provider<ResourceProvider> resourceProvider, Provider<DclRouter> routerProvider, Provider<NavigationExecutor> navigationExecutorProvider, Provider<AccountSettingListener> accountSettingListenerProvider, Provider<AtHomeGuestData> atHomeGuestDataProvider, Provider<GtmConfig> gtmConfigProvider, Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider, Provider<AdobeIdentityHelper> adobeIdentityHelperProvider) {
        return new AtHomeMoreViewModel_Factory(dataManagerProvider, authenticationManagerProvider, atHomeAnalyticsProvider, profileManagerProvider, onHyperlinkClickListenerProvider, resourceProvider, routerProvider, navigationExecutorProvider, accountSettingListenerProvider, atHomeGuestDataProvider, gtmConfigProvider, atHomeConfigPreferenceProvider, adobeIdentityHelperProvider);
    }

    public static AtHomeMoreViewModel newInstance(MoreDataManager dataManager, AuthenticationManager authenticationManager, AtHomeAnalytics atHomeAnalytics, ProfileManager profileManager, OnHyperlinkClickListener onHyperlinkClickListener, ResourceProvider resourceProvider, DclRouter router, NavigationExecutor navigationExecutor, AccountSettingListener accountSettingListener, AtHomeGuestData atHomeGuestData, GtmConfig gtmConfig, AtHomeConfigPreference atHomeConfigPreference, AdobeIdentityHelper adobeIdentityHelper) {
        return new AtHomeMoreViewModel(dataManager, authenticationManager, atHomeAnalytics, profileManager, onHyperlinkClickListener, resourceProvider, router, navigationExecutor, accountSettingListener, atHomeGuestData, gtmConfig, atHomeConfigPreference, adobeIdentityHelper);
    }
}
