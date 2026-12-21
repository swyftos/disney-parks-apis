package com.go.disney.disneycruise.onboard.data.globaleagle;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.network.NetworkConnectionHelper;
import com.go.disney.disneycruise.onboard.app.state.VoyageStateLocalDataSource;
import com.go.disney.disneycruise.onboard.data.globaleagle.local.GlobalEagleLocalDataSource;
import com.go.disney.disneycruise.onboard.data.globaleagle.model.GlobalEagleAccessToken;
import com.go.disney.disneycruise.onboard.data.globaleagle.model.GlobalEagleRegistrationState;
import com.go.disney.disneycruise.onboard.data.globaleagle.remote.GlobalEagleRemoteDataSource;
import com.go.disney.disneycruise.onboard.remote.MegalodonCallback;
import com.go.disney.disneycruise.onboard.settings.NotificationsSettings;
import com.go.disney.disneycruise.util.DateUtils;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class GlobalEagleRepository {
    private String accessToken;
    private boolean executionInProgress;
    private final GuestData guestData;
    private final GlobalEagleLocalDataSource localDataSource;
    private String macAddress;
    private final NetworkConnectionHelper networkConnectionHelper;
    private NotificationsSettings notificationsSettings;
    private GlobalEagleRegistrationStateLiveData registrationStateLiveData;
    private final GlobalEagleRemoteDataSource remoteDataSource;
    private final VoyageShipData voyageShipData;
    private final VoyageStateLocalDataSource voyageStateLocalDataSource;

    public GlobalEagleRepository(GlobalEagleRemoteDataSource remoteDataSource, GlobalEagleLocalDataSource localDataSource, VoyageStateLocalDataSource voyageStateLocalDataSource, VoyageShipData voyageShipData, NetworkConnectionHelper networkConnectionHelper, GuestData guestData, NotificationsSettings notificationsSettings) {
        this.remoteDataSource = remoteDataSource;
        this.localDataSource = localDataSource;
        this.voyageStateLocalDataSource = voyageStateLocalDataSource;
        this.voyageShipData = voyageShipData;
        this.networkConnectionHelper = networkConnectionHelper;
        this.guestData = guestData;
        this.notificationsSettings = notificationsSettings;
        GlobalEagleRegistrationStateLiveData globalEagleRegistrationStateLiveData = new GlobalEagleRegistrationStateLiveData();
        this.registrationStateLiveData = globalEagleRegistrationStateLiveData;
        globalEagleRegistrationStateLiveData.setValue(GlobalEagleRegistrationState.fromInt(localDataSource.getGlobalEagleState()));
    }

    public LiveData<GlobalEagleRegistrationState> getRegistrationStateLiveData() {
        return this.registrationStateLiveData;
    }

    public void executeRegistrationProcess() {
        executeRegistrationProcess(false);
    }

    public void executeRegistrationProcess(boolean forced) {
        if (shouldExecute(forced)) {
            this.executionInProgress = true;
            this.localDataSource.setMacRegistered(false);
            this.registrationStateLiveData.setValue(GlobalEagleRegistrationState.NONE);
            retrieveMacAddress();
            return;
        }
        if (this.localDataSource.isMacRegistered()) {
            this.registrationStateLiveData.setValue(GlobalEagleRegistrationState.MAC_REGISTERED);
        }
    }

    private boolean shouldExecute(boolean forced) {
        if (this.guestData.isAuthenticated() && this.networkConnectionHelper.isConnectedToShipNetwork()) {
            return (!this.localDataSource.isMacRegistered() || forced) && this.voyageStateLocalDataSource.isStateInVoyage() && !this.executionInProgress && this.notificationsSettings.pushNotificationsEnabledByServiceToggle();
        }
        return false;
    }

    private void retrieveMacAddress() {
        this.remoteDataSource.retrieveMacAddress(new MegalodonCallback<String>() { // from class: com.go.disney.disneycruise.onboard.data.globaleagle.GlobalEagleRepository.1
            @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
            public void onResponseSuccess(String address, boolean fromCache) {
                GlobalEagleRepository.this.macAddress = address;
                GlobalEagleRepository.this.registrationStateLiveData.setValue(GlobalEagleRegistrationState.MAC_RETRIEVED);
                GlobalEagleRepository.this.requestAccessToken();
            }

            @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
            public void onResponseError(int errorCode) {
                GlobalEagleRepository.this.resetRegistrationState();
                GlobalEagleRepository.this.executionInProgress = false;
            }

            @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
            public void onFailure(Exception e) {
                GlobalEagleRepository.this.resetRegistrationState();
                GlobalEagleRepository.this.executionInProgress = false;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void requestAccessToken() {
        this.remoteDataSource.requestAccessToken(new MegalodonCallback<GlobalEagleAccessToken>() { // from class: com.go.disney.disneycruise.onboard.data.globaleagle.GlobalEagleRepository.2
            @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
            public void onResponseSuccess(GlobalEagleAccessToken globalEagleAccessToken, boolean fromCache) {
                GlobalEagleRepository.this.accessToken = globalEagleAccessToken.getToken();
                GlobalEagleRepository.this.registerMacAddress();
            }

            @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
            public void onResponseError(int errorCode) {
                GlobalEagleRepository.this.resetRegistrationState();
                GlobalEagleRepository.this.executionInProgress = false;
            }

            @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
            public void onFailure(Exception e) {
                GlobalEagleRepository.this.resetRegistrationState();
                GlobalEagleRepository.this.executionInProgress = false;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void registerMacAddress() {
        this.remoteDataSource.registerMacAddress(this.accessToken, this.macAddress, DateUtils.formatLocalDateTimeTz(DateUtils.addTimeToDate(this.voyageShipData.getDebarkationDate(), TimeUnit.DAYS.toMillis(1L))), new MegalodonCallback<Void>() { // from class: com.go.disney.disneycruise.onboard.data.globaleagle.GlobalEagleRepository.3
            @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
            public void onResponseSuccess(Void ignored, boolean fromCache) {
                GlobalEagleRepository.this.registrationStateLiveData.setValue(GlobalEagleRegistrationState.MAC_REGISTERED);
                GlobalEagleRepository.this.localDataSource.setMacRegistered(true);
                GlobalEagleRepository.this.executionInProgress = false;
            }

            @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
            public void onResponseError(int errorCode) {
                GlobalEagleRepository.this.resetRegistrationState();
                GlobalEagleRepository.this.executionInProgress = false;
            }

            @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
            public void onFailure(Exception e) {
                GlobalEagleRepository.this.resetRegistrationState();
                GlobalEagleRepository.this.executionInProgress = false;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resetRegistrationState() {
        this.registrationStateLiveData.setValue(GlobalEagleRegistrationState.NONE);
    }

    public void clearData() {
        this.localDataSource.clear();
    }

    private class GlobalEagleRegistrationStateLiveData extends MutableLiveData<GlobalEagleRegistrationState> {
        private GlobalEagleRegistrationStateLiveData() {
        }

        public void setValue(GlobalEagleRegistrationState value) {
            super.setValue(value);
            GlobalEagleRepository.this.localDataSource.setGlobalEagleState(value.ordinal());
        }
    }
}
