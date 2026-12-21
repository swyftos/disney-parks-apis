package com.disney.cruise.disneycruise.onboard.authentication.viewmodel;

import android.app.Application;
import androidx.work.WorkManager;
import com.disney.cruise.disneycruise.analytics.MyAccountAnalytics;
import com.disney.cruise.disneycruise.analytics.MyAccountMetricsAnalytics;
import com.disney.cruise.disneycruise.repositories.AuthenticationRepository;
import com.go.disney.disneycruise.authentication.AuthenticationListener;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.chat.data.remote.smack.providers.SmackConfigValues;
import com.go.disney.disneycruise.chat.data.repository.ContactRepository;
import com.go.disney.disneycruise.disneyunchartedadventure.data.DuaAssetManager;
import com.go.disney.disneycruise.fcm.FcmTokenData;
import com.go.disney.disneycruise.identity.AdobeIdentityHelper;
import com.go.disney.disneycruise.onboard.settings.NotificationsSettings;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class AuthenticationViewModelFactory_Factory implements Factory<AuthenticationViewModelFactory> {
    private final Provider<AdobeIdentityHelper> adobeIdentityHelperProvider;
    private final Provider<Application> applicationProvider;
    private final Provider<AuthenticationRepository> authenticationRepositoryProvider;
    private final Provider<ContactRepository> contactRepositoryProvider;
    private final Provider<DuaAssetManager> duaAssetManagerProvider;
    private final Provider<FcmTokenData> fcmTokenDataProvider;
    private final Provider<GuestData> guestDataProvider;
    private final Provider<MyAccountAnalytics> myAccountAnalyticsProvider;
    private final Provider<MyAccountMetricsAnalytics> myAccountMetricsAnalyticsProvider;
    private final Provider<AuthenticationListener> notificationAuthenticationListenerProvider;
    private final Provider<NotificationsSettings> notificationsSettingsProvider;
    private final Provider<SmackConfigValues> smackConfigValuesProvider;
    private final Provider<WorkManager> workManagerProvider;

    private AuthenticationViewModelFactory_Factory(Provider<Application> applicationProvider, Provider<GuestData> guestDataProvider, Provider<SmackConfigValues> smackConfigValuesProvider, Provider<FcmTokenData> fcmTokenDataProvider, Provider<AuthenticationRepository> authenticationRepositoryProvider, Provider<ContactRepository> contactRepositoryProvider, Provider<NotificationsSettings> notificationsSettingsProvider, Provider<MyAccountMetricsAnalytics> myAccountMetricsAnalyticsProvider, Provider<AuthenticationListener> notificationAuthenticationListenerProvider, Provider<WorkManager> workManagerProvider, Provider<DuaAssetManager> duaAssetManagerProvider, Provider<MyAccountAnalytics> myAccountAnalyticsProvider, Provider<AdobeIdentityHelper> adobeIdentityHelperProvider) {
        this.applicationProvider = applicationProvider;
        this.guestDataProvider = guestDataProvider;
        this.smackConfigValuesProvider = smackConfigValuesProvider;
        this.fcmTokenDataProvider = fcmTokenDataProvider;
        this.authenticationRepositoryProvider = authenticationRepositoryProvider;
        this.contactRepositoryProvider = contactRepositoryProvider;
        this.notificationsSettingsProvider = notificationsSettingsProvider;
        this.myAccountMetricsAnalyticsProvider = myAccountMetricsAnalyticsProvider;
        this.notificationAuthenticationListenerProvider = notificationAuthenticationListenerProvider;
        this.workManagerProvider = workManagerProvider;
        this.duaAssetManagerProvider = duaAssetManagerProvider;
        this.myAccountAnalyticsProvider = myAccountAnalyticsProvider;
        this.adobeIdentityHelperProvider = adobeIdentityHelperProvider;
    }

    @Override // javax.inject.Provider
    public AuthenticationViewModelFactory get() {
        return newInstance(this.applicationProvider.get(), this.guestDataProvider.get(), this.smackConfigValuesProvider.get(), this.fcmTokenDataProvider.get(), this.authenticationRepositoryProvider.get(), this.contactRepositoryProvider.get(), this.notificationsSettingsProvider.get(), this.myAccountMetricsAnalyticsProvider.get(), this.notificationAuthenticationListenerProvider.get(), this.workManagerProvider.get(), this.duaAssetManagerProvider.get(), this.myAccountAnalyticsProvider.get(), this.adobeIdentityHelperProvider.get());
    }

    public static AuthenticationViewModelFactory_Factory create(Provider<Application> applicationProvider, Provider<GuestData> guestDataProvider, Provider<SmackConfigValues> smackConfigValuesProvider, Provider<FcmTokenData> fcmTokenDataProvider, Provider<AuthenticationRepository> authenticationRepositoryProvider, Provider<ContactRepository> contactRepositoryProvider, Provider<NotificationsSettings> notificationsSettingsProvider, Provider<MyAccountMetricsAnalytics> myAccountMetricsAnalyticsProvider, Provider<AuthenticationListener> notificationAuthenticationListenerProvider, Provider<WorkManager> workManagerProvider, Provider<DuaAssetManager> duaAssetManagerProvider, Provider<MyAccountAnalytics> myAccountAnalyticsProvider, Provider<AdobeIdentityHelper> adobeIdentityHelperProvider) {
        return new AuthenticationViewModelFactory_Factory(applicationProvider, guestDataProvider, smackConfigValuesProvider, fcmTokenDataProvider, authenticationRepositoryProvider, contactRepositoryProvider, notificationsSettingsProvider, myAccountMetricsAnalyticsProvider, notificationAuthenticationListenerProvider, workManagerProvider, duaAssetManagerProvider, myAccountAnalyticsProvider, adobeIdentityHelperProvider);
    }

    public static AuthenticationViewModelFactory newInstance(Application application, GuestData guestData, SmackConfigValues smackConfigValues, FcmTokenData fcmTokenData, AuthenticationRepository authenticationRepository, ContactRepository contactRepository, NotificationsSettings notificationsSettings, MyAccountMetricsAnalytics myAccountMetricsAnalytics, AuthenticationListener notificationAuthenticationListener, WorkManager workManager, DuaAssetManager duaAssetManager, MyAccountAnalytics myAccountAnalytics, AdobeIdentityHelper adobeIdentityHelper) {
        return new AuthenticationViewModelFactory(application, guestData, smackConfigValues, fcmTokenData, authenticationRepository, contactRepository, notificationsSettings, myAccountMetricsAnalytics, notificationAuthenticationListener, workManager, duaAssetManager, myAccountAnalytics, adobeIdentityHelper);
    }
}
