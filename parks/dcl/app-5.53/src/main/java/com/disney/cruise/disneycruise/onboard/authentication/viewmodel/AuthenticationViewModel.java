package com.disney.cruise.disneycruise.onboard.authentication.viewmodel;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkManager;
import com.disney.cruise.disneycruise.analytics.MyAccountAnalytics;
import com.disney.cruise.disneycruise.analytics.MyAccountMetricsAnalytics;
import com.disney.cruise.disneycruise.cache.ContentETagCache;
import com.disney.cruise.disneycruise.manager.RefreshManager;
import com.disney.cruise.disneycruise.repositories.AuthenticationRepository;
import com.go.disney.disneycruise.authentication.AuthenticationListener;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.chat.data.remote.smack.providers.SmackConfigValues;
import com.go.disney.disneycruise.chat.data.repository.ContactRepository;
import com.go.disney.disneycruise.chat.workers.ChatWorker;
import com.go.disney.disneycruise.disneyunchartedadventure.data.DuaAssetManager;
import com.go.disney.disneycruise.fcm.FcmTokenData;
import com.go.disney.disneycruise.identity.AdobeIdentityHelper;
import com.go.disney.disneycruise.identity.AuthType;
import com.go.disney.disneycruise.onboard.app.state.ChargingPrivilegesManager;
import com.go.disney.disneycruise.onboard.model.ReservationInfo;
import com.go.disney.disneycruise.onboard.settings.NotificationsSettings;
import com.go.disney.disneycruise.vo.Resource;
import com.go.disney.disneycruise.vo.Status;
import java.util.Date;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class AuthenticationViewModel extends AndroidViewModel {
    private final AdobeIdentityHelper adobeIdentityHelper;
    private final MediatorLiveData<AuthenticationProcessStatus> authenticationProcessStatusLiveData;
    private final AuthenticationRepository authenticationRepository;
    private final ContactRepository contactRepository;
    public LiveData<Resource<Object>> contactsResourceLiveData;
    private final DuaAssetManager duaAssetManager;
    private final ContentETagCache eTagCache;
    private final FcmTokenData fcmTokenData;
    private final GuestData guestData;
    public boolean isMinor;
    public LiveData<Resource<Object>> loginResourceLiveData;
    private final MyAccountAnalytics myAccountAnalytics;
    private final MyAccountMetricsAnalytics myAccountMetricsAnalytics;
    private final AuthenticationListener notificationAuthenticationListener;
    private final NotificationsSettings notificationsSettings;
    public ReservationInfo reservationInfo;
    private final SmackConfigValues smackConfigValues;
    private final WorkManager workManager;

    public enum AuthenticationProcessStatus {
        SUCCESS,
        CONFLICT,
        MINOR_ERROR,
        ADULT_ERROR,
        GENERAL_ERROR
    }

    public AuthenticationViewModel(Application application, GuestData guestData, SmackConfigValues smackConfigValues, FcmTokenData fcmTokenData, AuthenticationRepository authenticationRepository, ContactRepository contactRepository, NotificationsSettings notificationsSettings, MyAccountMetricsAnalytics myAccountMetricsAnalytics, AuthenticationListener notificationAuthenticationListener, WorkManager workManager, DuaAssetManager duaAssetManager, MyAccountAnalytics myAccountAnalytics, AdobeIdentityHelper adobeIdentityHelper) {
        super(application);
        this.guestData = guestData;
        this.smackConfigValues = smackConfigValues;
        this.contactRepository = contactRepository;
        this.authenticationProcessStatusLiveData = new MediatorLiveData<>();
        this.fcmTokenData = fcmTokenData;
        this.authenticationRepository = authenticationRepository;
        this.notificationsSettings = notificationsSettings;
        this.eTagCache = ContentETagCache.getInstance();
        this.myAccountMetricsAnalytics = myAccountMetricsAnalytics;
        this.notificationAuthenticationListener = notificationAuthenticationListener;
        this.workManager = workManager;
        this.myAccountAnalytics = myAccountAnalytics;
        this.adobeIdentityHelper = adobeIdentityHelper;
        this.duaAssetManager = duaAssetManager;
    }

    public void attemptLogin(Date dateOfBirth, String firstName, String lastName, long stateroom) {
        this.isMinor = false;
        ReservationInfo reservationInfo = new ReservationInfo(this.smackConfigValues.getAppInstanceId(), this.notificationsSettings.pushNotificationsEnabledByServiceToggle() ? this.fcmTokenData.getToken() : null, "release");
        this.reservationInfo = reservationInfo;
        reservationInfo.setThirteenPlusData(dateOfBirth, firstName, lastName, stateroom);
        this.reservationInfo.setOverrideDeviceConflict(false);
        login();
    }

    public void attemptLoginMinor(Long pin) {
        this.isMinor = true;
        ReservationInfo reservationInfo = new ReservationInfo(this.smackConfigValues.getAppInstanceId(), this.notificationsSettings.pushNotificationsEnabledByServiceToggle() ? this.fcmTokenData.getToken() : null, "release");
        this.reservationInfo = reservationInfo;
        reservationInfo.setUnderThirteenData(pin.longValue());
        this.reservationInfo.setOverrideDeviceConflict(false);
        login();
    }

    public void forceLogin() {
        this.reservationInfo.setOverrideDeviceConflict(true);
        login();
    }

    public void login() {
        this.authenticationProcessStatusLiveData.removeSource(this.loginResourceLiveData);
        LiveData<Resource<Object>> liveDataLogin = this.authenticationRepository.login(this.reservationInfo);
        this.loginResourceLiveData = liveDataLogin;
        this.authenticationProcessStatusLiveData.addSource(liveDataLogin, new Observer() { // from class: com.disney.cruise.disneycruise.onboard.authentication.viewmodel.AuthenticationViewModel$$ExternalSyntheticLambda0
            public final void onChanged(Object obj) {
                this.f$0.lambda$login$0((Resource) obj);
            }
        });
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.onboard.authentication.viewmodel.AuthenticationViewModel$3, reason: invalid class name */
    static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] $SwitchMap$com$go$disney$disneycruise$vo$Status;

        static {
            int[] iArr = new int[Status.values().length];
            $SwitchMap$com$go$disney$disneycruise$vo$Status = iArr;
            try {
                iArr[Status.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$go$disney$disneycruise$vo$Status[Status.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$login$0(Resource resource) {
        if (resource != null) {
            int i = AnonymousClass3.$SwitchMap$com$go$disney$disneycruise$vo$Status[resource.status.ordinal()];
            if (i == 1) {
                lookUpStateroomContacts();
                return;
            }
            if (i != 2) {
                return;
            }
            if (409 == ((Integer) resource.data).intValue()) {
                this.authenticationProcessStatusLiveData.setValue(AuthenticationProcessStatus.CONFLICT);
                this.myAccountMetricsAnalytics.recordLoginFailedEvent("AUTH_ERROR", this.isMinor, this.reservationInfo.getStateroom());
            } else {
                if (401 == ((Integer) resource.data).intValue()) {
                    if (this.isMinor) {
                        this.authenticationProcessStatusLiveData.setValue(AuthenticationProcessStatus.MINOR_ERROR);
                        this.myAccountMetricsAnalytics.recordLoginFailedEvent("INVALID_PIN", true, null);
                        return;
                    } else {
                        this.authenticationProcessStatusLiveData.setValue(AuthenticationProcessStatus.ADULT_ERROR);
                        this.myAccountMetricsAnalytics.recordLoginFailedEvent("WRONG_CREDENTIALS", false, this.reservationInfo.getStateroom());
                        return;
                    }
                }
                this.authenticationProcessStatusLiveData.setValue(AuthenticationProcessStatus.GENERAL_ERROR);
                this.myAccountMetricsAnalytics.recordLoginFailedEvent("AUTH_ERROR", this.isMinor, this.reservationInfo.getStateroom());
            }
        }
    }

    public LiveData<AuthenticationProcessStatus> getAuthenticationProcessStatusLiveData() {
        return this.authenticationProcessStatusLiveData;
    }

    public void trackAnalyticsState(String tag, boolean atHomeDataMatch) {
        this.myAccountAnalytics.trackLinkReservationState(atHomeDataMatch);
        this.myAccountMetricsAnalytics.trackLinkReservationState(tag);
    }

    public void trackAnalyticsAction(String tag, boolean atHomeDataMatch) {
        this.myAccountAnalytics.trackLinkReservationAction(atHomeDataMatch);
        this.myAccountMetricsAnalytics.trackLinkReservationAction(tag);
    }

    public void checkChargingPrivileges() {
        ChargingPrivilegesManager.getInstance().execute(true, new ChargingPrivilegesManager.Callback() { // from class: com.disney.cruise.disneycruise.onboard.authentication.viewmodel.AuthenticationViewModel.1
            public void onExecutionSuccessful() {
                AuthenticationViewModel.this.executeContentRefresh();
            }

            public void onExecutionFailure() {
                AuthenticationViewModel.this.executeContentRefresh();
            }
        });
    }

    public void executeContentRefresh() {
        this.eTagCache.clear();
        RefreshManager.getInstance().force().execute(1, new RefreshManager.Callback() { // from class: com.disney.cruise.disneycruise.onboard.authentication.viewmodel.AuthenticationViewModel.2
            @Override // com.disney.cruise.disneycruise.manager.RefreshManager.Callback
            public void onExecutionStarted() {
            }

            @Override // com.disney.cruise.disneycruise.manager.RefreshManager.Callback
            public void onExecutionSuccessful() {
                AuthenticationViewModel.this.finalAuthenticationSteps();
            }

            @Override // com.disney.cruise.disneycruise.manager.RefreshManager.Callback
            public void onExecutionFailure() {
                AuthenticationViewModel.this.finalAuthenticationSteps();
            }
        });
    }

    public void lookUpStateroomContacts() {
        LiveData<Resource<Object>> liveDataStoreStateroomContacts = this.contactRepository.storeStateroomContacts();
        this.contactsResourceLiveData = liveDataStoreStateroomContacts;
        this.authenticationProcessStatusLiveData.addSource(liveDataStoreStateroomContacts, new Observer() { // from class: com.disney.cruise.disneycruise.onboard.authentication.viewmodel.AuthenticationViewModel$$ExternalSyntheticLambda1
            public final void onChanged(Object obj) {
                this.f$0.lambda$lookUpStateroomContacts$1((Resource) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$lookUpStateroomContacts$1(Resource resource) {
        this.authenticationProcessStatusLiveData.removeSource(this.contactsResourceLiveData);
        if (Status.SUCCESS == resource.status) {
            checkChargingPrivileges();
            return;
        }
        if (resource.message != null) {
            this.myAccountMetricsAnalytics.recordLoginFailedEvent("LOCAL_DB_ERROR", this.isMinor, this.reservationInfo.getStateroom());
        } else {
            this.myAccountMetricsAnalytics.recordLoginFailedEvent("STATEROOM_ERROR", this.isMinor, this.reservationInfo.getStateroom());
        }
        this.authenticationProcessStatusLiveData.setValue(AuthenticationProcessStatus.GENERAL_ERROR);
        this.guestData.clear();
    }

    public void finalAuthenticationSteps() {
        this.authenticationProcessStatusLiveData.setValue(AuthenticationProcessStatus.SUCCESS);
        loginChat();
        registerUserWithBraze();
        handleDuaAssetsDownload();
        resetIdentities();
    }

    private void handleDuaAssetsDownload() {
        this.duaAssetManager.requestAssets(false);
    }

    private void loginChat() {
        executeChatWorker();
    }

    private void registerUserWithBraze() {
        this.notificationAuthenticationListener.onLogin(this.guestData.getCastawayId());
    }

    private void resetIdentities() {
        this.adobeIdentityHelper.resetIdentities(this.guestData.getCastawayId(), AuthType.CASTAWAY_ID);
    }

    private void executeChatWorker() {
        if (this.guestData.isAuthenticated()) {
            this.workManager.enqueue(OneTimeWorkRequest.from(ChatWorker.class));
        }
    }
}
