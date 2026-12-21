package com.allegion.accesshub.services;

import com.allegion.accesshub.models.AccessPayloadsMAHResponse;
import com.allegion.accesshub.models.AccessPayloadsMAHWebRequest;
import com.allegion.accesshub.models.GetRightsMAHResponse;
import com.allegion.accesshub.models.IsNoTourAvailableMAHWebRequest;
import io.reactivex.Single;
import java.util.UUID;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.HTTP;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Path;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J2\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\u00072\b\b\u0001\u0010\t\u001a\u00020\nH'J$\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u0007H'J\u0018\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00032\b\b\u0001\u0010\u0010\u001a\u00020\u0011H'¨\u0006\u0012"}, d2 = {"Lcom/allegion/accesshub/services/AlRightsService;", "", "accessPayloads", "Lio/reactivex/Single;", "Lretrofit2/Response;", "Lcom/allegion/accesshub/models/AccessPayloadsMAHResponse;", "accountId", "Ljava/util/UUID;", "accessRightId", "payloadRequest", "Lcom/allegion/accesshub/models/AccessPayloadsMAHWebRequest;", "accessRights", "", "Lcom/allegion/accesshub/models/GetRightsMAHResponse;", "deleteIsNoTourUpdateAvailableAttribute", "Ljava/lang/Void;", "isNoTourAvailableMAHWebRequest", "Lcom/allegion/accesshub/models/IsNoTourAvailableMAHWebRequest;", "AccessHub_prodRelease"}, k = 1, mv = {1, 4, 3})
public interface AlRightsService {
    @Headers({"AlHeader:SUBSCRIPTION_KEY", "AlHeader:DEVICE_SIG", "AlHeader:AUTH"})
    @POST("app/api/accounts/{accountId}/accessrights/{accessRightId}/accessPayloads")
    @NotNull
    Single<Response<AccessPayloadsMAHResponse>> accessPayloads(@Path("accountId") @NotNull UUID accountId, @Path("accessRightId") @NotNull UUID accessRightId, @Body @NotNull AccessPayloadsMAHWebRequest payloadRequest);

    @Headers({"AlHeader:SUBSCRIPTION_KEY", "AlHeader:AUTH"})
    @GET("app/api/accounts/{accountId}/accessrights")
    @NotNull
    Single<Response<GetRightsMAHResponse[]>> accessRights(@Path("accountId") @NotNull UUID accountId);

    @Headers({"AlHeader:SUBSCRIPTION_KEY", "AlHeader:DEVICE_SIG", "AlHeader:AUTH"})
    @NotNull
    @HTTP(hasBody = true, method = "DELETE", path = "app/api/AccessRights/NoTourUpdateAvailable")
    Single<Void> deleteIsNoTourUpdateAvailableAttribute(@Body @NotNull IsNoTourAvailableMAHWebRequest isNoTourAvailableMAHWebRequest);
}
