package com.go.disney.disneycruise.onboard.remote;

import android.content.Context;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.di.DclCommonsComponentProvider;
import com.go.disney.disneycruise.model.AuthenticationInfo;
import com.go.disney.disneycruise.network.RetrofitHelper;
import com.go.disney.disneycruise.onboard.config.ConfigBaseProxy;
import com.go.disney.disneycruise.onboard.data.guest.model.GcmTokenRequestBody;
import com.go.disney.disneycruise.onboard.data.guest.model.GuestChatInfo;
import com.go.disney.disneycruise.onboard.data.guest.model.ManagePermissionPinRequestBody;
import com.go.disney.disneycruise.onboard.data.guest.model.UpdateGuestRequestBody;
import com.go.disney.disneycruise.onboard.data.guest.remote.GuestApiService;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponentProvider;
import com.go.disney.disneycruise.onboard.model.MinorStateroomGuestPin;
import com.go.disney.disneycruise.onboard.model.ReservationInfo;
import com.squareup.okhttp.ResponseBody;
import java.util.Locale;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class GuestApiClient {
    private static GuestApiClient instance;
    private final ConfigBaseProxy configBaseProxy;
    private final GuestData guestData;
    private final ParkAppConfiguration parkAppConfiguration;
    private final RemoteConfig remoteConfig;
    private final RetrofitHelper retrofitHelper;

    @Deprecated
    public static void init(Context context) {
        instance = new GuestApiClient(context);
    }

    @Deprecated
    public static GuestApiClient getInstance() {
        return instance;
    }

    @Deprecated
    private GuestApiClient(Context context) {
        DclOnBoardCommonsComponent dclOnBoardCommonsComponent = ((DclOnBoardCommonsComponentProvider) context.getApplicationContext()).getDclOnBoardCommonsComponent();
        this.remoteConfig = dclOnBoardCommonsComponent.provideRemoteConfig();
        this.configBaseProxy = dclOnBoardCommonsComponent.provideConfigProxy();
        this.guestData = GuestData.getInstance();
        this.retrofitHelper = ((DclCommonsComponentProvider) context.getApplicationContext()).getDclCommonsComponent().provideRetrofitHelper();
        this.parkAppConfiguration = dclOnBoardCommonsComponent.provideApplicationConfiguration();
    }

    public GuestApiClient(RemoteConfig remoteConfig, GuestData guestData, RetrofitHelper retrofitHelper, ParkAppConfiguration parkAppConfiguration, ConfigBaseProxy configBaseProxy) {
        this.remoteConfig = remoteConfig;
        this.configBaseProxy = configBaseProxy;
        this.guestData = guestData;
        this.retrofitHelper = retrofitHelper;
        this.parkAppConfiguration = parkAppConfiguration;
    }

    public void authenticate(ReservationInfo reservationInfo, DclApiCallback<AuthenticationInfo> callback) {
        ((GuestApiService) this.retrofitHelper.createService(this.configBaseProxy.getAuthenticationBaseUrl(), GuestApiService.class)).authenticate(this.remoteConfig.getAuthenticationEndpointPath(), reservationInfo).enqueue(callback);
    }

    public void updateGuest(String voyageNumber, long guestId, String nickname, MegalodonCallback<Void> callback) {
        ((GuestApiService) this.retrofitHelper.createService(this.configBaseProxy.getGuestBaseUrl(), GuestApiService.class)).updateGuest(this.remoteConfig.getChatUpdateGuestEndpointPath(), RestUtils.getAuthorizationHeaderValue(this.guestData.getToken()), new UpdateGuestRequestBody(voyageNumber, guestId, nickname)).enqueue(callback);
    }

    public void deactivatePermissionPin(String voyageNumber, long primaryGuestId, String minorGuestId, MegalodonCallback<MinorStateroomGuestPin> callback) {
        ((GuestApiService) this.retrofitHelper.createService(this.configBaseProxy.getAuthenticationBaseUrl(), GuestApiService.class)).deactivatePin(this.remoteConfig.getChatDeactivatePinEndpointPath(), new ManagePermissionPinRequestBody(voyageNumber, primaryGuestId, minorGuestId)).enqueue(callback);
    }

    public void requestPermissionPin(String voyageNumber, long primaryGuestId, String minorGuestId, MegalodonCallback<MinorStateroomGuestPin> callback) {
        ((GuestApiService) this.retrofitHelper.createService(this.configBaseProxy.getAuthenticationBaseUrl(), GuestApiService.class)).requestPin(this.remoteConfig.getChatRequestPinEndpointPath(), new ManagePermissionPinRequestBody(voyageNumber, primaryGuestId, minorGuestId)).enqueue(callback);
    }

    public void logout(final MegalodonCallback<ResponseBody> callback) {
        ((GuestApiService) this.retrofitHelper.createService(this.configBaseProxy.getAuthenticationBaseUrl(), GuestApiService.class)).logout(this.remoteConfig.getLogoutEndpointPath(), RestUtils.getAuthorizationHeaderValue(this.guestData.getToken())).enqueue(callback);
    }

    public void sendGcmToken(String deviceToken, String pnEnvironment, MegalodonCallback<ResponseBody> callback) {
        ((GuestApiService) this.retrofitHelper.createService(GuestApiService.class)).sendGcmToken(this.remoteConfig.getSendDeviceTokenEndpointPath(), RestUtils.getAuthorizationHeaderValue(this.guestData.getToken()), new GcmTokenRequestBody(deviceToken, pnEnvironment)).enqueue(callback);
    }

    public void lookupGuest(String voyageNumber, String chatNumber, MegalodonCallback<GuestChatInfo> callback) {
        ((GuestApiService) this.retrofitHelper.createService(this.configBaseProxy.getGuestBaseUrl(), GuestApiService.class)).lookupGuest(String.format(Locale.getDefault(), "%s/%s/%s/data", this.remoteConfig.getChatGuestEndpointPath(), chatNumber, voyageNumber), RestUtils.getAuthorizationHeaderValue(this.guestData.getToken())).enqueue(callback);
    }
}
