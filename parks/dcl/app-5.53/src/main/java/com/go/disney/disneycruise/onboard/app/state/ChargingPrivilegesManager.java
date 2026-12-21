package com.go.disney.disneycruise.onboard.app.state;

import com.adobe.marketing.mobile.MobileCore;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.onboard.data.assemblyservice.AssemblyServiceApiClient;
import com.go.disney.disneycruise.onboard.data.guest.model.GuestCapabilities;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponentProvider;
import com.go.disney.disneycruise.onboard.remote.DclApiCallback;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ChargingPrivilegesManager {
    private static ChargingPrivilegesManager instance;
    private final AssemblyServiceApiClient assemblyServiceApiClient;
    private boolean executionInProgress;
    private final GuestData guestData;
    private long lastExecutionTime;

    public interface Callback {
        void onExecutionFailure();

        void onExecutionSuccessful();
    }

    private ChargingPrivilegesManager() {
        this.assemblyServiceApiClient = ((DclOnBoardCommonsComponentProvider) MobileCore.getApplication()).getDclOnBoardCommonsComponent().provideAssemblyServiceApiClient();
        this.guestData = ((DclOnBoardCommonsComponentProvider) MobileCore.getApplication()).getDclOnBoardCommonsComponent().provideGuestData();
        this.executionInProgress = false;
    }

    public static ChargingPrivilegesManager getInstance() {
        if (instance == null) {
            instance = new ChargingPrivilegesManager();
        }
        return instance;
    }

    public static ChargingPrivilegesManager getInstanceTestingMode(DclOnBoardCommonsComponentProvider dclOnBoardCommonsComponentProvider) {
        ChargingPrivilegesManager chargingPrivilegesManager = new ChargingPrivilegesManager(dclOnBoardCommonsComponentProvider);
        instance = chargingPrivilegesManager;
        return chargingPrivilegesManager;
    }

    private ChargingPrivilegesManager(DclOnBoardCommonsComponentProvider dclOnBoardCommonsComponentProvider) {
        this.assemblyServiceApiClient = dclOnBoardCommonsComponentProvider.getDclOnBoardCommonsComponent().provideAssemblyServiceApiClient();
        this.guestData = dclOnBoardCommonsComponentProvider.getDclOnBoardCommonsComponent().provideGuestData();
        this.executionInProgress = false;
    }

    public void execute(Callback callback) {
        execute(false, callback);
    }

    public void execute(boolean skipCacheDuration, Callback callback) {
        if (!isGuestAuthenticated() || this.executionInProgress) {
            return;
        }
        if (isRefreshTime() || skipCacheDuration) {
            this.executionInProgress = true;
            checkGuestCapabilities(callback);
        }
    }

    private boolean isGuestAuthenticated() {
        return this.guestData.isAuthenticated();
    }

    private boolean isRefreshTime() {
        return System.currentTimeMillis() < this.lastExecutionTime || System.currentTimeMillis() - this.lastExecutionTime > RemoteConfig.getInstance().getChargingPrivilegesIntervalTime();
    }

    public void checkGuestCapabilities(final Callback callback) {
        this.assemblyServiceApiClient.getGuestCapabilities(new DclApiCallback<GuestCapabilities>() { // from class: com.go.disney.disneycruise.onboard.app.state.ChargingPrivilegesManager.1
            @Override // com.go.disney.disneycruise.onboard.remote.DclApiCallback
            public void onResponseSuccess(GuestCapabilities guestCapabilities, boolean fromCache) {
                ChargingPrivilegesManager.this.storeGuestCapabilitiesData(guestCapabilities.getCapabilities().getCanMakeInAppPurchase(), guestCapabilities.getCapabilities().getHasPurchasePin(), guestCapabilities.getCapabilities().getCanSetMinorPermission(), guestCapabilities.getCapabilities().getCanChatWithCrewMember(), guestCapabilities.getCapabilities().getCanUseBluetooth());
                ChargingPrivilegesManager.this.onExecutionFinished(true, callback);
            }

            @Override // com.go.disney.disneycruise.onboard.remote.DclApiCallback
            public void onResponseError(int errorCode, ResponseBody responseBody) {
                ChargingPrivilegesManager.this.onExecutionFinished(false, callback);
            }

            @Override // com.go.disney.disneycruise.onboard.remote.DclApiCallback
            public void onFailure(Throwable e) {
                ChargingPrivilegesManager.this.onExecutionFinished(false, callback);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void storeGuestCapabilitiesData(boolean privilegesGranted, boolean purchasePinStatus, boolean canSetMinorPermission, boolean chatWithCrewMember, boolean canUseBluetooth) {
        this.guestData.setChargingPrivileges(privilegesGranted);
        this.guestData.setPurchasePin(purchasePinStatus);
        this.guestData.setCanSetMinorPermission(canSetMinorPermission);
        this.guestData.setCanChatWithCrewMember(chatWithCrewMember);
        this.guestData.setCanUseBluetooth(canUseBluetooth);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onExecutionFinished(boolean successful, Callback callback) {
        this.executionInProgress = false;
        if (successful) {
            this.lastExecutionTime = System.currentTimeMillis();
            callback.onExecutionSuccessful();
        } else {
            this.lastExecutionTime = 0L;
            callback.onExecutionFailure();
        }
    }
}
