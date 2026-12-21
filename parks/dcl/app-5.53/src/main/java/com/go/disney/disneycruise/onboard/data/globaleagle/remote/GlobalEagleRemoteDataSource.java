package com.go.disney.disneycruise.onboard.data.globaleagle.remote;

import com.go.disney.disneycruise.onboard.data.globaleagle.model.GlobalEagleAccessToken;
import com.go.disney.disneycruise.onboard.remote.MegalodonCallback;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class GlobalEagleRemoteDataSource {
    private final GlobalEagleApiClient apiClient;

    public GlobalEagleRemoteDataSource(GlobalEagleApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public void requestAccessToken(MegalodonCallback<GlobalEagleAccessToken> callback) {
        this.apiClient.requestAccessToken(callback);
    }

    public void retrieveMacAddress(MegalodonCallback<String> callback) {
        this.apiClient.retrieveMacAddress(callback);
    }

    public void registerMacAddress(String token, String macAddress, String expirationDate, MegalodonCallback<Void> callback) {
        this.apiClient.registerMacAddress(token, macAddress, expirationDate, callback);
    }
}
