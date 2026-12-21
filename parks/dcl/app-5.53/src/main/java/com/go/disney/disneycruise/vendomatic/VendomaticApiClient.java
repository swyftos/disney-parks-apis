package com.go.disney.disneycruise.vendomatic;

import com.go.disney.disneycruise.network.RetrofitHelper;
import com.go.disney.disneycruise.vendomatic.model.VendomaticApiClientResponseBody;
import com.go.disney.disneycruise.vendomatic.model.VendomaticAuthToken;
import java.util.Map;
import javax.inject.Inject;
import retrofit2.Call;
import retrofit2.Response;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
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
            public void onResponse(Call<VendomaticAuthToken> call, Response<VendomaticAuthToken> response) {
                if (response.isSuccessful()) {
                    VendomaticApiClient.this.authToken = (VendomaticAuthToken) response.body();
                    VendomaticApiClient.this.requestConfiguration(callback);
                    return;
                }
                callback.onFailure();
            }

            public void onFailure(Call<VendomaticAuthToken> call, Throwable th) {
                callback.onFailure();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void requestConfiguration(final Callback callback) {
        ((VendomaticApiService) RetrofitHelper.createBasicService(this.environment.getConfigurationBaseUrl(), VendomaticApiService.class)).getConfiguration(this.environment.getTemplateId(), this.environment.getConfigId(), this.authToken.getAccessTokenAsHeader()).enqueue(new retrofit2.Callback<VendomaticApiClientResponseBody>() { // from class: com.go.disney.disneycruise.vendomatic.VendomaticApiClient.2
            public void onResponse(Call<VendomaticApiClientResponseBody> call, Response<VendomaticApiClientResponseBody> response) {
                if (response.isSuccessful()) {
                    callback.onSuccess(((VendomaticApiClientResponseBody) response.body()).getValues());
                } else {
                    callback.onFailure();
                }
            }

            public void onFailure(Call<VendomaticApiClientResponseBody> call, Throwable th) {
                callback.onFailure();
            }
        });
    }
}
