package com.go.disney.disneycruise.onboard.data.globaleagle.remote;

import com.go.disney.disneycruise.network.RetrofitHelper;
import com.go.disney.disneycruise.onboard.data.globaleagle.model.GlobalEagleAccessToken;
import com.go.disney.disneycruise.onboard.data.globaleagle.model.GlobalEagleRegisterMacAddressBody;
import com.go.disney.disneycruise.onboard.data.globaleagle.model.GlobalEagleRequestTokenBody;
import com.go.disney.disneycruise.onboard.remote.MegalodonCallback;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.onboard.remote.RestUtils;
import com.go.disney.disneycruise.settings.GtmConfig;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class GlobalEagleApiClient {
    private final GtmConfig gtmConfig;
    private final RemoteConfig remoteConfig;
    private final RetrofitHelper retrofitHelper;

    public GlobalEagleApiClient(RetrofitHelper retrofitHelper, GtmConfig gtmConfig, RemoteConfig remoteConfig) {
        this.retrofitHelper = retrofitHelper;
        this.gtmConfig = gtmConfig;
        this.remoteConfig = remoteConfig;
    }

    public void requestAccessToken(MegalodonCallback<GlobalEagleAccessToken> callback) {
        GlobalEagleRequestTokenBody globalEagleRequestTokenBody = new GlobalEagleRequestTokenBody();
        globalEagleRequestTokenBody.setKey(this.gtmConfig.getGlobalEaglePublicKey());
        globalEagleRequestTokenBody.setSecret(this.gtmConfig.getGlobalEagleSecretKey());
        ((GlobalEagleApiService) this.retrofitHelper.createService(GlobalEagleApiService.class, true, false, false)).requestAccessToken(this.remoteConfig.getGlobalEagleTokenEndpointPath(), globalEagleRequestTokenBody).enqueue(callback);
    }

    public void retrieveMacAddress(final MegalodonCallback<String> callback) {
        ((GlobalEagleApiService) this.retrofitHelper.createService(GlobalEagleApiService.class, true, false, false)).retrieveMacAddress(this.remoteConfig.getGlobalEagleMacAddressEndpointPath()).enqueue(new Callback<Void>() { // from class: com.go.disney.disneycruise.onboard.data.globaleagle.remote.GlobalEagleApiClient.1
            public void onResponse(Call<Void> call, Response<Void> response) {
                if (response.code() == 302) {
                    callback.onResponseSuccess(RestUtils.getQueryParamValueFromUrl(response.headers().get("Location"), "MA"), false);
                } else {
                    callback.onResponseError(response.isSuccessful() ? 0 : response.code());
                }
            }

            public void onFailure(Call<Void> call, Throwable t) {
                callback.onFailure(new Exception(t));
            }
        });
    }

    public void registerMacAddress(String token, String macAddress, String expirationDate, MegalodonCallback<Void> callback) {
        GlobalEagleRegisterMacAddressBody globalEagleRegisterMacAddressBody = new GlobalEagleRegisterMacAddressBody();
        globalEagleRegisterMacAddressBody.setMac(macAddress);
        globalEagleRegisterMacAddressBody.setExpiresAt(expirationDate);
        ((GlobalEagleApiService) this.retrofitHelper.createService(GlobalEagleApiService.class, true, false, false)).registerMacAddress(this.remoteConfig.getGlobalEagleCreateAccountEndpointPath(), token, globalEagleRegisterMacAddressBody).enqueue(callback);
    }
}
