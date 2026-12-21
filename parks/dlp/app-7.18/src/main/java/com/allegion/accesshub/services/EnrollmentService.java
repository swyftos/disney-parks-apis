package com.allegion.accesshub.services;

import com.allegion.accesshub.models.CreateAccountMAHResponse;
import com.allegion.accesshub.models.CreateConnectedAccountMAHResponse;
import com.allegion.accesshub.models.CreateConnectedAccountMAHWebRequest;
import com.allegion.accesshub.models.RegisterDeviceMAHResponse;
import com.allegion.accesshub.models.RegisterDeviceMAHWebRequest;
import com.allegion.accesshub.models.RetrieveConnectedAccountMAHResponse;
import java.util.UUID;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Path;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H'J,\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\b\b\u0001\u0010\u0007\u001a\u00020\b2\b\b\u0001\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\n\u001a\u00020\u000bH'J\u0018\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u00032\b\b\u0001\u0010\n\u001a\u00020\u000eH'J\"\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u00032\b\b\u0001\u0010\u0007\u001a\u00020\b2\b\b\u0001\u0010\u0011\u001a\u00020\bH'¨\u0006\u0012"}, d2 = {"Lcom/allegion/accesshub/services/EnrollmentService;", "", "createAccount", "Lretrofit2/Call;", "Lcom/allegion/accesshub/models/CreateAccountMAHResponse;", "createConnectedAccount", "Lcom/allegion/accesshub/models/CreateConnectedAccountMAHResponse;", "accountId", "Ljava/util/UUID;", "integrationId", "request", "Lcom/allegion/accesshub/models/CreateConnectedAccountMAHWebRequest;", "registerDevice", "Lcom/allegion/accesshub/models/RegisterDeviceMAHResponse;", "Lcom/allegion/accesshub/models/RegisterDeviceMAHWebRequest;", "retrieveConnectedAccount", "Lcom/allegion/accesshub/models/RetrieveConnectedAccountMAHResponse;", "connectedAccountId", "AccessHub_prodRelease"}, k = 1, mv = {1, 4, 3})
public interface EnrollmentService {
    @Headers({"AlHeader:SUBSCRIPTION_KEY", "AlHeader:AUTH"})
    @POST("app/api/accounts")
    @NotNull
    Call<CreateAccountMAHResponse> createAccount();

    @Headers({"AlHeader:CONTENT_TYPE_JSON", "AlHeader:SUBSCRIPTION_KEY", "AlHeader:DEVICE_SIG", "AlHeader:AUTH"})
    @POST("app/api/accounts/{accountId}/connectedaccounts/{integrationId}")
    @NotNull
    Call<CreateConnectedAccountMAHResponse> createConnectedAccount(@Path("accountId") @NotNull UUID accountId, @Path("integrationId") @NotNull UUID integrationId, @Body @NotNull CreateConnectedAccountMAHWebRequest request);

    @Headers({"AlHeader:CONTENT_TYPE_JSON", "AlHeader:SUBSCRIPTION_KEY", "AlHeader:DEVICE_SIG"})
    @POST("app/api/mobiledevices")
    @NotNull
    Call<RegisterDeviceMAHResponse> registerDevice(@Body @NotNull RegisterDeviceMAHWebRequest request);

    @Headers({"AlHeader:SUBSCRIPTION_KEY", "AlHeader:AUTH"})
    @GET("app/api/accounts/{accountId}/connectedaccounts/{connectedAccountId}")
    @NotNull
    Call<RetrieveConnectedAccountMAHResponse> retrieveConnectedAccount(@Path("accountId") @NotNull UUID accountId, @Path("connectedAccountId") @NotNull UUID connectedAccountId);
}
