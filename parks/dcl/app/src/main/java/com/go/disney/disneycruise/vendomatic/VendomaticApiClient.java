package com.go.disney.disneycruise.vendomatic;

import com.go.disney.disneycruise.network.RetrofitHelper;
import com.go.disney.disneycruise.vendomatic.model.VendomaticApiClientResponseBody;
import com.go.disney.disneycruise.vendomatic.model.VendomaticAuthToken;
import java.util.Map;
import javax.inject.Inject;
import retrofit2.Call;
import retrofit2.Response;

/* JADX INFO: loaded from: classes5.dex */
public class VendomaticApiClient {
    private VendomaticAuthToken authToken;
    private VendomaticEnvironment environment;

    public interface Callback {
        void onFailure();

        void onSuccess(Map<String, String> map);
    }

    @Inject
    public VendomaticApiClient() {
    }

    public void getConfiguration(VendomaticEnvironment vendomaticEnvironment, Callback callback) {
        this.environment = vendomaticEnvironment;
        requestAuthToken(callback);
    }

    private void requestAuthToken(final Callback callback) {
        ((VendomaticApiService) RetrofitHelper.createBasicService(this.environment.getAuthTokenUrl(), VendomaticApiService.class)).getAuthToken("assertion", "public", this.environment.getClientId()).enqueue(new retrofit2.Callback<VendomaticAuthToken>() { // from class: com.go.disney.disneycruise.vendomatic.VendomaticApiClient.1
            @Override // retrofit2.Callback
            public void onResponse(Call<VendomaticAuthToken> call, Response<VendomaticAuthToken> response) {
                if (response.isSuccessful()) {
                    VendomaticApiClient.this.authToken = response.body();
                    VendomaticApiClient.this.requestConfiguration(callback);
                    return;
                }
                callback.onFailure();
            }

            @Override // retrofit2.Callback
            public void onFailure(Call<VendomaticAuthToken> call, Throwable th) {
                callback.onFailure();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void requestConfiguration(final Callback callback) {
        ((VendomaticApiService) RetrofitHelper.createBasicService(this.environment.getConfigurationBaseUrl(), VendomaticApiService.class)).getConfiguration(this.environment.getTemplateId(), this.environment.getConfigId(), this.authToken.getAccessTokenAsHeader()).enqueue(new retrofit2.Callback<VendomaticApiClientResponseBody>() { // from class: com.go.disney.disneycruise.vendomatic.VendomaticApiClient.2
            @Override // retrofit2.Callback
            public void onResponse(Call<VendomaticApiClientResponseBody> call, Response<VendomaticApiClientResponseBody> response) {
                if (response.isSuccessful()) {
                    callback.onSuccess(response.body().getValues());
                } else {
                    callback.onFailure();
                }
            }

            @Override // retrofit2.Callback
            public void onFailure(Call<VendomaticApiClientResponseBody> call, Throwable th) {
                callback.onFailure();
            }
        });
    }
}
