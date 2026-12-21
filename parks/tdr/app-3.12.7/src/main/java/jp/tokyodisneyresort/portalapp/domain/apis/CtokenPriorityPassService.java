package jp.tokyodisneyresort.portalapp.domain.apis;

import A7.PriorityPassCancelEntitlementRequest;
import A7.PriorityPassFacilityRequest;
import A7.PriorityPassOffersRequestV2;
import A7.PriorityPassSelectionTimeRequest;
import D7.PriorityPassFacilityResponseV2;
import L7.N;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PriorityPassBookOfferResponseV2;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PriorityPassCancelEntitlementResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PriorityPassOffersResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PriorityPassSelectionTimeResponse;
import p144kotlin.Metadata;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.POST;
import retrofit2.http.Path;

/* JADX INFO: compiled from: CtokenPriorityPassService.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00042\b\b\u0001\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u000b\u001a\u00020\nH'¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00042\b\b\u0001\u0010\u0010\u001a\u00020\u000fH'¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00042\b\b\u0001\u0010\u0015\u001a\u00020\u0014H'¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00042\b\b\u0001\u0010\u0019\u001a\u00020\u0014H'¢\u0006\u0004\b\u001b\u0010\u0018J\u001f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00042\b\b\u0001\u0010\u001d\u001a\u00020\u001cH'¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenPriorityPassService;", "", "LA7/Q;", "priorityPassSelectionTimeRequest", "Lretrofit2/Call;", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PriorityPassSelectionTimeResponse;", "requestPriorityPassSelectionTime", "(LA7/Q;)Lretrofit2/Call;", "LL7/N;", "parkType", "LA7/O;", "priorityPassFacilityRequest", "LD7/G;", "requestPriorityPassFacilities", "(LL7/N;LA7/O;)Lretrofit2/Call;", "LA7/P;", "priorityPassOffersRequest", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PriorityPassOffersResponse;", "requestPriorityPassOffer", "(LA7/P;)Lretrofit2/Call;", "", "requestId", "Ljava/lang/Void;", "cancelPriorityPassOffer", "(Ljava/lang/String;)Lretrofit2/Call;", "offerId", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PriorityPassBookOfferResponseV2;", "requestPriorityPassBookOffer", "LA7/N;", "priorityPassCancelEntitlementRequest", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PriorityPassCancelEntitlementResponse;", "cancelEntitlements", "(LA7/N;)Lretrofit2/Call;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface CtokenPriorityPassService {
    @POST("rest/v1/priority-pass/cancel-entitlements")
    Call<PriorityPassCancelEntitlementResponse> cancelEntitlements(@Body PriorityPassCancelEntitlementRequest priorityPassCancelEntitlementRequest);

    @DELETE("rest/v1/priority-pass/requests/{requestId}")
    Call<Void> cancelPriorityPassOffer(@Path("requestId") String requestId);

    @POST("rest/v2/priority-pass/inventory/{offerId}")
    Call<PriorityPassBookOfferResponseV2> requestPriorityPassBookOffer(@Path("offerId") String offerId);

    @POST("rest/v3/priority-pass/{parkType}")
    Call<PriorityPassFacilityResponseV2> requestPriorityPassFacilities(@Path("parkType") N parkType, @Body PriorityPassFacilityRequest priorityPassFacilityRequest);

    @POST("rest/v2/priority-pass/offers")
    Call<PriorityPassOffersResponse> requestPriorityPassOffer(@Body PriorityPassOffersRequestV2 priorityPassOffersRequest);

    @POST("rest/v2/priority-pass/selections")
    Call<PriorityPassSelectionTimeResponse> requestPriorityPassSelectionTime(@Body PriorityPassSelectionTimeRequest priorityPassSelectionTimeRequest);
}
