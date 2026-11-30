package com.go.disney.disneycruise.onboard.data.config.remote;

import com.go.disney.disneycruise.network.RetrofitHelper;
import com.go.disney.disneycruise.onboard.remote.MegalodonCallback;
import com.go.disney.disneycruise.settings.GtmConfig;
import com.google.gson.internal.LinkedTreeMap;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes5.dex */
public class ConfigApiClient {
    private final GtmConfig gtmConfig;
    private final RetrofitHelper retrofitHelper;

    @Inject
    public ConfigApiClient(GtmConfig gtmConfig, RetrofitHelper retrofitHelper) {
        this.gtmConfig = gtmConfig;
        this.retrofitHelper = retrofitHelper;
    }

    public void getConfig(MegalodonCallback<LinkedTreeMap<String, String>> callback) {
        ((ConfigApiService) this.retrofitHelper.createService(ConfigApiService.class)).getConfig(this.gtmConfig.getConfigEndpointPath()).enqueue(callback);
    }
}
