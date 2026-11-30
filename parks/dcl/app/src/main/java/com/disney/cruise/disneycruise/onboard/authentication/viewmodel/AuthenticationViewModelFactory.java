package com.disney.cruise.disneycruise.onboard.authentication.viewmodel;

import android.app.Application;
import androidx.lifecycle.ViewModelProvider;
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
import com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.OnboardDuaAssetManager;
import com.go.disney.disneycruise.onboard.settings.NotificationsSettings;
import javax.inject.Inject;
import javax.inject.Named;

/* JADX INFO: loaded from: classes3.dex */
public class AuthenticationViewModelFactory implements ViewModelProvider.Factory {
    private final AdobeIdentityHelper adobeIdentityHelper;
    private final Application application;
    private final AuthenticationRepository authenticationRepository;
    private final ContactRepository contactRepository;
    private final DuaAssetManager duaAssetManager;
    private final FcmTokenData fcmTokenData;
    private final GuestData guestData;
    private final MyAccountAnalytics myAccountAnalytics;
    private final MyAccountMetricsAnalytics myAccountMetricsAnalytics;
    private final AuthenticationListener notificationAuthenticationListener;
    private final NotificationsSettings notificationsSettings;
    private final SmackConfigValues smackConfigValues;
    private final WorkManager workManager;

    @Inject
    public AuthenticationViewModelFactory(Application application, GuestData guestData, SmackConfigValues smackConfigValues, FcmTokenData fcmTokenData, AuthenticationRepository authenticationRepository, ContactRepository contactRepository, NotificationsSettings notificationsSettings, MyAccountMetricsAnalytics myAccountMetricsAnalytics, @Named("NotificationAuthenticationListener") AuthenticationListener notificationAuthenticationListener, WorkManager workManager, @Named(OnboardDuaAssetManager.NAME) DuaAssetManager duaAssetManager, MyAccountAnalytics myAccountAnalytics, AdobeIdentityHelper adobeIdentityHelper) {
        this.application = application;
        this.guestData = guestData;
        this.smackConfigValues = smackConfigValues;
        this.fcmTokenData = fcmTokenData;
        this.authenticationRepository = authenticationRepository;
        this.contactRepository = contactRepository;
        this.notificationsSettings = notificationsSettings;
        this.myAccountMetricsAnalytics = myAccountMetricsAnalytics;
        this.notificationAuthenticationListener = notificationAuthenticationListener;
        this.workManager = workManager;
        this.duaAssetManager = duaAssetManager;
        this.myAccountAnalytics = myAccountAnalytics;
        this.adobeIdentityHelper = adobeIdentityHelper;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public AuthenticationViewModel create(Class modelClass) {
        if (AuthenticationViewModel.class.isAssignableFrom(modelClass)) {
            return new AuthenticationViewModel(this.application, this.guestData, this.smackConfigValues, this.fcmTokenData, this.authenticationRepository, this.contactRepository, this.notificationsSettings, this.myAccountMetricsAnalytics, this.notificationAuthenticationListener, this.workManager, this.duaAssetManager, this.myAccountAnalytics, this.adobeIdentityHelper);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
