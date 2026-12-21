package com.go.disney.disneycruise.onboard.content.data.remote;

import com.go.disney.disneycruise.network.NetworkPreferences;
import com.go.disney.disneycruise.network.RetrofitHelper;
import com.go.disney.disneycruise.network.ServiceResponseData;
import com.go.disney.disneycruise.onboard.config.ConfigBaseProxy;
import com.go.disney.disneycruise.onboard.content.data.model.ContentTmp;
import com.go.disney.disneycruise.onboard.content.data.model.FutureCruiseContent;
import com.go.disney.disneycruise.onboard.content.di.DclOnBoardContentScope;
import com.go.disney.disneycruise.onboard.remote.MegalodonCallback;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.onboard.remote.RestUtils;
import com.go.disney.disneycruise.settings.GtmConfig;
import com.go.disney.disneycruise.util.DateUtils;
import java.util.Date;
import javax.inject.Inject;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@DclOnBoardContentScope
public class ContentApiClient {
    private final ConfigBaseProxy configBaseProxy;
    private final GtmConfig gtmConfig;
    private final NetworkPreferences networkPreferences;
    private final RemoteConfig remoteConfig;
    private final RetrofitHelper retrofitHelper;

    @Inject
    public ContentApiClient(GtmConfig gtmConfig, RemoteConfig remoteConfig, ConfigBaseProxy configBaseProxy, RetrofitHelper retrofitHelper, NetworkPreferences networkPreferences) {
        this.gtmConfig = gtmConfig;
        this.remoteConfig = remoteConfig;
        this.configBaseProxy = configBaseProxy;
        this.retrofitHelper = retrofitHelper;
        this.networkPreferences = networkPreferences;
    }

    public void getContentTmp(MegalodonCallback<ContentTmp> callback) {
        ((ContentApiService) this.retrofitHelper.createService(ContentApiService.class)).getContentTmp(this.remoteConfig.getContentEndpointPath(), this.gtmConfig.getBaseImageUrl()).enqueue(callback);
    }

    public void getFutureCruiseContent(final MegalodonCallback<FutureCruiseContent> callback) {
        ((ContentApiService) this.retrofitHelper.createService(this.configBaseProxy.getGuestBaseUrl(), ContentApiService.class)).getFutureCruiseContent(this.remoteConfig.getFutureCruiseContentEndpointPath(), RestUtils.getAuthenticatedGuestToken()).enqueue(new Callback<FutureCruiseContent>() { // from class: com.go.disney.disneycruise.onboard.content.data.remote.ContentApiClient.1
            public void onResponse(Call<FutureCruiseContent> call, Response<FutureCruiseContent> response) {
                ServiceResponseData serviceResponseData = new ServiceResponseData(null, null, DateUtils.formatLocalDateTime(new Date()), response.headers().get("ETag"), Integer.valueOf(response.code()));
                if (response.isSuccessful()) {
                    ContentApiClient.this.networkPreferences.putFutureCruiseContentSuccessCall(serviceResponseData);
                } else {
                    ContentApiClient.this.networkPreferences.putFutureCruiseContentFailedCall(serviceResponseData);
                }
                callback.onResponse(call, response);
            }

            public void onFailure(Call<FutureCruiseContent> call, Throwable t) {
                ContentApiClient.this.networkPreferences.putFutureCruiseContentFailedCall(new ServiceResponseData(null, null, DateUtils.formatLocalDateTime(new Date()), call.request().headers().get("ETag"), null));
                callback.onFailure(call, t);
            }
        });
    }
}
