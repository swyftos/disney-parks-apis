package com.go.disney.disneycruise.onboard.legacyfolio.data.remote;

import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.network.RetrofitHelper;
import com.go.disney.disneycruise.onboard.legacyfolio.data.model.Folio;
import com.go.disney.disneycruise.onboard.remote.MegalodonCallback;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.onboard.remote.RestUtils;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class FolioApiClient {
    private final GuestData guestData;
    private final RemoteConfig remoteConfig;
    private final RetrofitHelper retrofitHelper;

    public FolioApiClient(RemoteConfig remoteConfig, GuestData guestData, RetrofitHelper retrofitHelper) {
        this.remoteConfig = remoteConfig;
        this.guestData = guestData;
        this.retrofitHelper = retrofitHelper;
    }

    public void getFolio(boolean forceCache, MegalodonCallback<Folio> callback) {
        ((FolioApiService) this.retrofitHelper.createService(FolioApiService.class)).getFolio(this.remoteConfig.getFolioEndpointPath(), RestUtils.getAuthorizationHeaderValue(this.guestData.getToken()), forceCache).enqueue(callback);
    }
}
