package jp.tokyodisneyresort.portalapp.domain.apis;

import D7.SbpAttractionCancelEntitlementRequest;
import D7.SbpAttractionFacilityRequest;
import D7.SbpAttractionOfferRequestV2;
import G7.SbpAttractionFacilityResponseV2;
import O7.N;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.SbpAttractionBookOfferResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.SbpAttractionCancelEntitlementResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.SbpAttractionOffersResponse;
import kotlin.Metadata;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.POST;
import retrofit2.http.Path;

/* JADX INFO: compiled from: CtokenStandbyPassAttractionService.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J)\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00062\b\b\u0001\u0010\u000b\u001a\u00020\nH'¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00062\b\b\u0001\u0010\u0010\u001a\u00020\u000fH'¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00062\b\b\u0001\u0010\u0014\u001a\u00020\u000fH'¢\u0006\u0004\b\u0016\u0010\u0013J\u001f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00062\b\b\u0001\u0010\u0018\u001a\u00020\u0017H'¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenStandbyPassAttractionService;", "", "LO7/N;", "parkType", "LD7/Y;", "availableFacilityRequest", "Lretrofit2/Call;", "LG7/J;", "requestStandbyPassAttractionFacilities", "(LO7/N;LD7/Y;)Lretrofit2/Call;", "LD7/Z;", "offerRequest", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/SbpAttractionOffersResponse;", "requestStandbyPassAttractionOffer", "(LD7/Z;)Lretrofit2/Call;", "", "offerId", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/SbpAttractionBookOfferResponse;", "requestStandbyPassAttractionBookOffer", "(Ljava/lang/String;)Lretrofit2/Call;", "requestId", "Ljava/lang/Void;", "cancelStandbyPassAttractionOffer", "LD7/X;", "entitlementIdList", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/SbpAttractionCancelEntitlementResponse;", "cancelStandbyPassAttractionEntitlements", "(LD7/X;)Lretrofit2/Call;", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface CtokenStandbyPassAttractionService {
    @POST("rest/v1/sbp/attraction/cancel-entitlements")
    Call<SbpAttractionCancelEntitlementResponse> cancelStandbyPassAttractionEntitlements(@Body SbpAttractionCancelEntitlementRequest entitlementIdList);

    @DELETE("rest/v1/sbp/attraction/requests/{requestId}")
    Call<Void> cancelStandbyPassAttractionOffer(@Path("requestId") String requestId);

    @POST("rest/v1/sbp/attraction/inventory/{offerId}")
    Call<SbpAttractionBookOfferResponse> requestStandbyPassAttractionBookOffer(@Path("offerId") String offerId);

    @POST("rest/v2/sbp/attraction/{parkType}")
    Call<SbpAttractionFacilityResponseV2> requestStandbyPassAttractionFacilities(@Path("parkType") N parkType, @Body SbpAttractionFacilityRequest availableFacilityRequest);

    @POST("rest/v2/sbp/attraction/offer")
    Call<SbpAttractionOffersResponse> requestStandbyPassAttractionOffer(@Body SbpAttractionOfferRequestV2 offerRequest);
}
