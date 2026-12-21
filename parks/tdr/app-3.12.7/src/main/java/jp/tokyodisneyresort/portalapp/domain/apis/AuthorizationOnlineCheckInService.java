package jp.tokyodisneyresort.portalapp.domain.apis;

import A7.OnlineCheckinFormV4;
import A7.OnlineCheckinGroupAssignRequest;
import D7.OnlineCheckinResponseV4;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.OnlineCheckinGroupRegistrationResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.OnlineCheckinGroupResponse;
import p144kotlin.Metadata;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Path;

/* JADX INFO: compiled from: AuthorizationOnlineCheckInService.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00042\b\b\u0001\u0010\t\u001a\u00020\bH'¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00042\b\b\u0001\u0010\u000e\u001a\u00020\rH'¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/AuthorizationOnlineCheckInService;", "", "LA7/q;", "onlineCheckInFormV4", "Lretrofit2/Call;", "LD7/n;", "postSmartCheckIn", "(LA7/q;)Lretrofit2/Call;", "", "reservationNumber", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/OnlineCheckinGroupResponse;", "requestOnlineCheckInGroupMembers", "(Ljava/lang/String;)Lretrofit2/Call;", "LA7/r;", "onlineCheckInGroupAssignRequest", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/OnlineCheckinGroupRegistrationResponse;", "requestOnlineCheckInGroupMembersUpdate", "(LA7/r;)Lretrofit2/Call;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface AuthorizationOnlineCheckInService {
    @Headers({"Content-Type: application/json"})
    @POST("rest/v6/onlinecheckin/checkin")
    Call<OnlineCheckinResponseV4> postSmartCheckIn(@Body OnlineCheckinFormV4 onlineCheckInFormV4);

    @GET("rest/v3/onlinecheckin/{reservationNumber}/members")
    Call<OnlineCheckinGroupResponse> requestOnlineCheckInGroupMembers(@Path("reservationNumber") String reservationNumber);

    @POST("rest/v3/onlinecheckin/members")
    Call<OnlineCheckinGroupRegistrationResponse> requestOnlineCheckInGroupMembersUpdate(@Body OnlineCheckinGroupAssignRequest onlineCheckInGroupAssignRequest);
}
