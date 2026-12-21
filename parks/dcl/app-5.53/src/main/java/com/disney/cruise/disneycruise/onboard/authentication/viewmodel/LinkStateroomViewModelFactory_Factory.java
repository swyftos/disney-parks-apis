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
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.data.childpermission.ChildPermissionManager;
import com.go.disney.disneycruise.onboard.settings.NotificationsSettings;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class LinkStateroomViewModelFactory_Factory implements Factory<LinkStateroomViewModelFactory> {
    private final Provider<AdobeIdentityHelper> adobeIdentityHelperProvider;
    private final Provider<Application> applicationProvider;
    private final Provider<AuthenticationRepository> authenticationRepositoryProvider;
    private final Provider<ChildPermissionManager> childPermissionManagerProvider;
    private final Provider<ContactRepository> contactRepositoryProvider;
    private final Provider<DuaAssetManager> duaAssetManagerProvider;
    private final Provider<FcmTokenData> fcmTokenDataProvider;
    private final Provider<GuestData> guestDataProvider;
    private final Provider<DclOnBoardAnalyticsHelper> helperProvider;
    private final Provider<MyAccountAnalytics> myAccountAnalyticsProvider;
    private final Provider<MyAccountMetricsAnalytics> myAccountMetricsAnalyticsProvider;
    private final Provider<AuthenticationListener> notificationAuthenticationListenerProvider;
    private final Provider<NotificationsSettings> notificationsSettingsProvider;
    private final Provider<SmackConfigValues> smackConfigValuesProvider;
    private final Provider<WorkManager> workManagerProvider;

    private LinkStateroomViewModelFactory_Factory(Provider<Application> applicationProvider, Provider<GuestData> guestDataProvider, Provider<SmackConfigValues> smackConfigValuesProvider, Provider<FcmTokenData> fcmTokenDataProvider, Provider<AuthenticationRepository> authenticationRepositoryProvider, Provider<ContactRepository> contactRepositoryProvider, Provider<NotificationsSettings> notificationsSettingsProvider, Provider<MyAccountAnalytics> myAccountAnalyticsProvider, Provider<MyAccountMetricsAnalytics> myAccountMetricsAnalyticsProvider, Provider<AuthenticationListener> notificationAuthenticationListenerProvider, Provider<ChildPermissionManager> childPermissionManagerProvider, Provider<WorkManager> workManagerProvider, Provider<DclOnBoardAnalyticsHelper> helperProvider, Provider<DuaAssetManager> duaAssetManagerProvider, Provider<AdobeIdentityHelper> adobeIdentityHelperProvider) {
        this.applicationProvider = applicationProvider;
        this.guestDataProvider = guestDataProvider;
        this.smackConfigValuesProvider = smackConfigValuesProvider;
        this.fcmTokenDataProvider = fcmTokenDataProvider;
        this.authenticationRepositoryProvider = authenticationRepositoryProvider;
        this.contactRepositoryProvider = contactRepositoryProvider;
        this.notificationsSettingsProvider = notificationsSettingsProvider;
        this.myAccountAnalyticsProvider = myAccountAnalyticsProvider;
        this.myAccountMetricsAnalyticsProvider = myAccountMetricsAnalyticsProvider;
        this.notificationAuthenticationListenerProvider = notificationAuthenticationListenerProvider;
        this.childPermissionManagerProvider = childPermissionManagerProvider;
        this.workManagerProvider = workManagerProvider;
        this.helperProvider = helperProvider;
        this.duaAssetManagerProvider = duaAssetManagerProvider;
        this.adobeIdentityHelperProvider = adobeIdentityHelperProvider;
    }

    @Override // javax.inject.Provider
    public LinkStateroomViewModelFactory get() {
        return newInstance(this.applicationProvider.get(), this.guestDataProvider.get(), this.smackConfigValuesProvider.get(), this.fcmTokenDataProvider.get(), this.authenticationRepositoryProvider.get(), this.contactRepositoryProvider.get(), this.notificationsSettingsProvider.get(), this.myAccountAnalyticsProvider.get(), this.myAccountMetricsAnalyticsProvider.get(), this.notificationAuthenticationListenerProvider.get(), this.childPermissionManagerProvider.get(), this.workManagerProvider.get(), this.helperProvider.get(), this.duaAssetManagerProvider.get(), this.adobeIdentityHelperProvider.get());
    }

    public static LinkStateroomViewModelFactory_Factory create(Provider<Application> applicationProvider, Provider<GuestData> guestDataProvider, Provider<SmackConfigValues> smackConfigValuesProvider, Provider<FcmTokenData> fcmTokenDataProvider, Provider<AuthenticationRepository> authenticationRepositoryProvider, Provider<ContactRepository> contactRepositoryProvider, Provider<NotificationsSettings> notificationsSettingsProvider, Provider<MyAccountAnalytics> myAccountAnalyticsProvider, Provider<MyAccountMetricsAnalytics> myAccountMetricsAnalyticsProvider, Provider<AuthenticationListener> notificationAuthenticationListenerProvider, Provider<ChildPermissionManager> childPermissionManagerProvider, Provider<WorkManager> workManagerProvider, Provider<DclOnBoardAnalyticsHelper> helperProvider, Provider<DuaAssetManager> duaAssetManagerProvider, Provider<AdobeIdentityHelper> adobeIdentityHelperProvider) {
        return new LinkStateroomViewModelFactory_Factory(applicationProvider, guestDataProvider, smackConfigValuesProvider, fcmTokenDataProvider, authenticationRepositoryProvider, contactRepositoryProvider, notificationsSettingsProvider, myAccountAnalyticsProvider, myAccountMetricsAnalyticsProvider, notificationAuthenticationListenerProvider, childPermissionManagerProvider, workManagerProvider, helperProvider, duaAssetManagerProvider, adobeIdentityHelperProvider);
    }

    public static LinkStateroomViewModelFactory newInstance(Application application, GuestData guestData, SmackConfigValues smackConfigValues, FcmTokenData fcmTokenData, AuthenticationRepository authenticationRepository, ContactRepository contactRepository, NotificationsSettings notificationsSettings, MyAccountAnalytics myAccountAnalytics, MyAccountMetricsAnalytics myAccountMetricsAnalytics, AuthenticationListener notificationAuthenticationListener, ChildPermissionManager childPermissionManager, WorkManager workManager, DclOnBoardAnalyticsHelper helper, DuaAssetManager duaAssetManager, AdobeIdentityHelper adobeIdentityHelper) {
        return new LinkStateroomViewModelFactory(application, guestData, smackConfigValues, fcmTokenData, authenticationRepository, contactRepository, notificationsSettings, myAccountAnalytics, myAccountMetricsAnalytics, notificationAuthenticationListener, childPermissionManager, workManager, helper, duaAssetManager, adobeIdentityHelper);
    }
}
