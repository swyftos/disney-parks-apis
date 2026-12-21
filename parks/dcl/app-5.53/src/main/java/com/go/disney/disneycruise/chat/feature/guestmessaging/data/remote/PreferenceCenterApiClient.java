package com.go.disney.disneycruise.chat.feature.guestmessaging.data.remote;

import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.chat.feature.guestmessaging.data.model.PromoPreferenceOption;
import com.go.disney.disneycruise.network.RetrofitHelper;
import com.go.disney.disneycruise.onboard.config.ConfigBaseProxy;
import com.go.disney.disneycruise.onboard.remote.MegalodonCallback;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.onboard.remote.RestUtils;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class PreferenceCenterApiClient {
    private final ConfigBaseProxy configBaseProxy;
    private final GuestData guestData;
    private final RemoteConfig remoteConfig;
    private final RetrofitHelper retrofitHelper;

    public PreferenceCenterApiClient(RemoteConfig remoteConfig, ConfigBaseProxy configBaseProxy, GuestData guestData, RetrofitHelper retrofitHelper) {
        this.remoteConfig = remoteConfig;
        this.configBaseProxy = configBaseProxy;
        this.guestData = guestData;
        this.retrofitHelper = retrofitHelper;
    }

    public void getPromoPreferenceOptions(MegalodonCallback<Map<String, PromoPreferenceOption>> callback) {
        ((PreferenceCenterApiService) this.retrofitHelper.createService(this.configBaseProxy.getGuestBaseUrl(), PreferenceCenterApiService.class)).getPromoPreferenceOptions(RestUtils.replaceGuestIdPlaceholderWithActualId(this.remoteConfig.getPromoPreferencesEndpointPath(), String.valueOf(this.guestData.getGuestId())), RestUtils.getAuthorizationHeaderValue(this.guestData.getToken())).enqueue(callback);
    }

    public void updatePromoPreferenceOptions(Map<String, PromoPreferenceOption> preferenceOptionMap, MegalodonCallback<Void> callback) {
        ((PreferenceCenterApiService) this.retrofitHelper.createService(this.configBaseProxy.getGuestBaseUrl(), PreferenceCenterApiService.class)).updatePromoPreferenceOptions(RestUtils.replaceGuestIdPlaceholderWithActualId(this.remoteConfig.getPromoPreferencesEndpointPath(), String.valueOf(this.guestData.getGuestId())), RestUtils.getAuthorizationHeaderValue(this.guestData.getToken()), preferenceOptionMap).enqueue(callback);
    }
}
