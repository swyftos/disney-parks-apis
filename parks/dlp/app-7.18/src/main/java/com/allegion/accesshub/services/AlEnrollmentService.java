package com.allegion.accesshub.services;

import com.allegion.accesshub.models.CreateAccountMAHResponse;
import com.allegion.accesshub.models.CreateConnectedAccountMAHResponse;
import com.allegion.accesshub.models.CreateConnectedAccountMAHWebRequest;
import com.allegion.accesshub.models.PhoneVerificationMAHResponse;
import com.allegion.accesshub.models.PhoneVerificationMAHWebRequest;
import com.allegion.accesshub.models.RegisterDeviceMAHResponse;
import com.allegion.accesshub.models.RegisterDeviceMAHWebRequest;
import com.allegion.accesshub.models.RetrieveConnectedAccountMAHResponse;
import io.reactivex.Single;
import java.util.UUID;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Path;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J2\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\u00072\b\b\u0001\u0010\t\u001a\u00020\nH'J(\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\r\u001a\u00020\u0007H'J\u0014\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u00040\u0003H'J\u001e\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00040\u00032\b\b\u0001\u0010\u0012\u001a\u00020\u0013H'J\u001e\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00040\u00032\b\b\u0001\u0010\t\u001a\u00020\u0016H'¨\u0006\u0017"}, d2 = {"Lcom/allegion/accesshub/services/AlEnrollmentService;", "", "connectedAccount", "Lio/reactivex/Single;", "Lretrofit2/Response;", "Lcom/allegion/accesshub/models/CreateConnectedAccountMAHResponse;", "accountId", "Ljava/util/UUID;", "integrationId", "request", "Lcom/allegion/accesshub/models/CreateConnectedAccountMAHWebRequest;", "connectedAccountDescription", "Lcom/allegion/accesshub/models/RetrieveConnectedAccountMAHResponse;", "connectedAccountId", "createAccount", "Lcom/allegion/accesshub/models/CreateAccountMAHResponse;", "phoneVerification", "Lcom/allegion/accesshub/models/PhoneVerificationMAHResponse;", "phone", "Lcom/allegion/accesshub/models/PhoneVerificationMAHWebRequest;", "registerDevice", "Lcom/allegion/accesshub/models/RegisterDeviceMAHResponse;", "Lcom/allegion/accesshub/models/RegisterDeviceMAHWebRequest;", "AccessHub_prodRelease"}, k = 1, mv = {1, 4, 3})
public interface AlEnrollmentService {
    @Headers({"AlHeader:CONTENT_TYPE_JSON", "AlHeader:SUBSCRIPTION_KEY", "AlHeader:DEVICE_SIG", "AlHeader:AUTH"})
    @POST("app/api/accounts/{accountId}/connectedaccounts/{integrationId}")
    @NotNull
    Single<Response<CreateConnectedAccountMAHResponse>> connectedAccount(@Path("accountId") @NotNull UUID accountId, @Path("integrationId") @NotNull UUID integrationId, @Body @NotNull CreateConnectedAccountMAHWebRequest request);

    @Headers({"AlHeader:SUBSCRIPTION_KEY", "AlHeader:AUTH"})
    @GET("app/api/accounts/{accountId}/connectedaccounts/{connectedAccountId}")
    @NotNull
    Single<Response<RetrieveConnectedAccountMAHResponse>> connectedAccountDescription(@Path("accountId") @NotNull UUID accountId, @Path("connectedAccountId") @NotNull UUID connectedAccountId);

    @Headers({"AlHeader:SUBSCRIPTION_KEY", "AlHeader:AUTH"})
    @POST("app/api/accounts")
    @NotNull
    Single<Response<CreateAccountMAHResponse>> createAccount();

    @POST("app/api/phoneverification")
    @NotNull
    Single<Response<PhoneVerificationMAHResponse>> phoneVerification(@Body @NotNull PhoneVerificationMAHWebRequest phone);

    @Headers({"AlHeader:CONTENT_TYPE_JSON", "AlHeader:SUBSCRIPTION_KEY", "AlHeader:DEVICE_SIG"})
    @POST("app/api/mobiledevices")
    @NotNull
    Single<Response<RegisterDeviceMAHResponse>> registerDevice(@Body @NotNull RegisterDeviceMAHWebRequest request);
}
