package com.go.disney.disneycruise.chat.feature.guestmessaging.data.remote;

import com.go.disney.disneycruise.chat.feature.guestmessaging.data.model.PromoPreferenceOption;
import com.go.disney.disneycruise.onboard.remote.MegalodonCallback;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class PreferenceCenterRemoteDataSource {
    private final PreferenceCenterApiClient apiClient;

    public PreferenceCenterRemoteDataSource(PreferenceCenterApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public void getPromoPreferenceOptions(MegalodonCallback<Map<String, PromoPreferenceOption>> callback) {
        this.apiClient.getPromoPreferenceOptions(callback);
    }

    public void updatePromoPreferenceOption(PromoPreferenceOption preferenceOption, MegalodonCallback<Void> callback) {
        HashMap map = new HashMap();
        map.put(preferenceOption.getKey(), preferenceOption);
        this.apiClient.updatePromoPreferenceOptions(map, callback);
    }
}
