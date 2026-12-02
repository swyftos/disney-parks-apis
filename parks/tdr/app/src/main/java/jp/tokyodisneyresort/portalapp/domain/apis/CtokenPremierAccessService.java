package jp.tokyodisneyresort.portalapp.domain.apis;

import D7.PremierAccessAvailableFacilityRequestV2;
import D7.PremierAccessAvailableHoursRequest;
import D7.PremierAccessAvailablePerformanceRequest;
import D7.PremierAccessCheckoutAuthorizeRequest;
import D7.PremierAccessEntertainmentOfferRequest;
import D7.PremierAccessOfferRequest;
import D7.PremierAccessSelectionRequest;
import G7.PremierAccessAvailableHoursAndOfferResponseV2;
import G7.PremierAccessAvailablePerformanceResponse;
import G7.PremierAccessCheckoutAuthorizeResponseV3;
import G7.PremierAccessEntertainmentOfferResponse;
import G7.PremierAccessFacilityResponseV4;
import G7.PremierAccessOfferResponseV2;
import G7.PremierAccessSelectionTimeResponse;
import O7.N;
import kotlin.Metadata;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;

/* JADX INFO: compiled from: CtokenPremierAccessService.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J3\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u0006H'¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\b2\b\b\u0001\u0010\r\u001a\u00020\fH'¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\b2\b\b\u0001\u0010\u0012\u001a\u00020\u0011H'¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\b2\b\b\u0001\u0010\u0016\u001a\u00020\u0004H'¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\b2\b\b\u0001\u0010\u001b\u001a\u00020\u001aH'¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\b2\b\b\u0001\u0010 \u001a\u00020\u001fH'¢\u0006\u0004\b\"\u0010#J\u001f\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\b2\b\b\u0001\u0010%\u001a\u00020$H'¢\u0006\u0004\b'\u0010(J\u001f\u0010,\u001a\b\u0012\u0004\u0012\u00020+0\b2\b\b\u0001\u0010*\u001a\u00020)H'¢\u0006\u0004\b,\u0010-¨\u0006."}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenPremierAccessService;", "", "LO7/N;", "parkType", "", "facilityCategory", "LD7/G;", "premierAccessAvailableFacilityRequest", "Lretrofit2/Call;", "LG7/D;", "requestPremierAccessFacilities", "(LO7/N;Ljava/lang/String;LD7/G;)Lretrofit2/Call;", "LD7/H;", "availableHoursRequest", "LG7/z;", "requestPremierAccessAvailableHoursAndOffer", "(LD7/H;)Lretrofit2/Call;", "LD7/L;", "premierAccessOfferRequest", "LG7/E;", "requestPremierAccessOffer", "(LD7/L;)Lretrofit2/Call;", "requestId", "Ljava/lang/Void;", "cancelPremierAccessOffer", "(Ljava/lang/String;)Lretrofit2/Call;", "LD7/J;", "premierAccessCheckoutAuthorizeRequest", "LG7/B;", "requestPremierAccessCheckoutAuthorized", "(LD7/J;)Lretrofit2/Call;", "LD7/M;", "premierAccessSelectionRequest", "LG7/F;", "requestTicketNextSelectionTime", "(LD7/M;)Lretrofit2/Call;", "LD7/I;", "premierAccessAvailablePerformanceRequest", "LG7/A;", "requestPremierAccessAvailablePerformance", "(LD7/I;)Lretrofit2/Call;", "LD7/K;", "premierAccessEntertainmentOfferRequest", "LG7/C;", "requestPremierAccessEntertainmentOffer", "(LD7/K;)Lretrofit2/Call;", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface CtokenPremierAccessService {
    @DELETE("/rest/v1/premier-access/offer/{requestId}")
    Call<Void> cancelPremierAccessOffer(@Path("requestId") String requestId);

    @POST("/rest/v2/premier-access/available-time/offer")
    Call<PremierAccessAvailableHoursAndOfferResponseV2> requestPremierAccessAvailableHoursAndOffer(@Body PremierAccessAvailableHoursRequest availableHoursRequest);

    @POST("/rest/v1/premier-access/available-performance")
    Call<PremierAccessAvailablePerformanceResponse> requestPremierAccessAvailablePerformance(@Body PremierAccessAvailablePerformanceRequest premierAccessAvailablePerformanceRequest);

    @POST("/rest/v3/premier-access/checkout-authorized")
    Call<PremierAccessCheckoutAuthorizeResponseV3> requestPremierAccessCheckoutAuthorized(@Body PremierAccessCheckoutAuthorizeRequest premierAccessCheckoutAuthorizeRequest);

    @POST("/rest/v1/premier-access/entertainment/offer")
    Call<PremierAccessEntertainmentOfferResponse> requestPremierAccessEntertainmentOffer(@Body PremierAccessEntertainmentOfferRequest premierAccessEntertainmentOfferRequest);

    @POST("/rest/v5/premier-access/available-facility/{parkType}")
    Call<PremierAccessFacilityResponseV4> requestPremierAccessFacilities(@Path("parkType") N parkType, @Query("facilityCategory") String facilityCategory, @Body PremierAccessAvailableFacilityRequestV2 premierAccessAvailableFacilityRequest);

    @POST("/rest/v2/premier-access/offer")
    Call<PremierAccessOfferResponseV2> requestPremierAccessOffer(@Body PremierAccessOfferRequest premierAccessOfferRequest);

    @POST("/rest/v1/premier-access/selections")
    Call<PremierAccessSelectionTimeResponse> requestTicketNextSelectionTime(@Body PremierAccessSelectionRequest premierAccessSelectionRequest);
}
