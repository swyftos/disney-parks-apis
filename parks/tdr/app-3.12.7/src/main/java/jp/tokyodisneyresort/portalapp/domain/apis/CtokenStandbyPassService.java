package jp.tokyodisneyresort.portalapp.domain.apis;

import A7.StandbyPassAvailableFacilityRequest;
import A7.StandbyPassCancelEntitlementRequest;
import A7.StandbyPassOfferRequest;
import A7.StandbyPassSelectionTimeRequest;
import D7.StandbyPassHourlyAndSlotsAvailabilityResponse;
import L7.EnumC1451l;
import L7.N;
import java.util.Date;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.StandbyPassAvailableFacilityResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.StandbyPassBookResponseV3;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.StandbyPassOfferResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.StandbyPassSelectionTimeResponse;
import p144kotlin.Metadata;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;

/* JADX INFO: compiled from: CtokenStandbyPassService.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J)\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\b\u0010\tJ3\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00062\b\b\u0001\u0010\u000b\u001a\u00020\n2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\r\u001a\u00020\fH'¢\u0006\u0004\b\u000f\u0010\u0010J?\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00062\b\b\u0001\u0010\u0012\u001a\u00020\u00112\b\b\u0001\u0010\u0014\u001a\u00020\u00132\n\b\u0001\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0018\u0010\u0019J)\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u001b\u001a\u00020\u001aH'¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u00062\b\b\u0001\u0010\u001f\u001a\u00020\u0011H'¢\u0006\u0004\b!\u0010\"J\u001f\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\u00062\b\b\u0001\u0010#\u001a\u00020\u0011H'¢\u0006\u0004\b%\u0010\"J\u001f\u0010(\u001a\b\u0012\u0004\u0012\u00020$0\u00062\b\b\u0001\u0010'\u001a\u00020&H'¢\u0006\u0004\b(\u0010)¨\u0006*"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenStandbyPassService;", "", "LL7/l;", "facilityCategory", "LA7/e0;", "standbyPassSelectionTimeRequest", "Lretrofit2/Call;", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/StandbyPassSelectionTimeResponse;", "requestStandbyPassSelection", "(LL7/l;LA7/e0;)Lretrofit2/Call;", "LL7/N;", "parkType", "LA7/b0;", "availableFacilityRequest", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/StandbyPassAvailableFacilityResponse;", "requestStandbyPassFacilities", "(LL7/N;LL7/l;LA7/b0;)Lretrofit2/Call;", "", "facilityCode", "", "partySize", "Ljava/util/Date;", "targetDateTime", "LD7/K;", "requestStandbyPassAvailableTimeAndOffer", "(Ljava/lang/String;ILjava/util/Date;LL7/l;)Lretrofit2/Call;", "LA7/d0;", "offerRequest", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/StandbyPassOfferResponse;", "requestStandbyPassOffer", "(LL7/l;LA7/d0;)Lretrofit2/Call;", "offerId", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/StandbyPassBookResponseV3;", "requestFastPassBookOffer", "(Ljava/lang/String;)Lretrofit2/Call;", "requestId", "Ljava/lang/Void;", "cancelStandbyPassOffer", "LA7/c0;", "entitlementIdList", "cancelEntitlements", "(LA7/c0;)Lretrofit2/Call;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface CtokenStandbyPassService {
    @POST("rest/v1/standby-pass/cancel-entitlements")
    Call<Void> cancelEntitlements(@Body StandbyPassCancelEntitlementRequest entitlementIdList);

    @DELETE("rest/v1/standby-pass/offer/{requestId}")
    Call<Void> cancelStandbyPassOffer(@Path("requestId") String requestId);

    @POST("rest/v3/standby-pass/book/{offerId}")
    Call<StandbyPassBookResponseV3> requestFastPassBookOffer(@Path("offerId") String offerId);

    @POST("rest/v2/standby-pass/available-time/{facilityCode}")
    Call<StandbyPassHourlyAndSlotsAvailabilityResponse> requestStandbyPassAvailableTimeAndOffer(@Path("facilityCode") String facilityCode, @Query("partySize") int partySize, @Query("targetDateTime") Date targetDateTime, @Query("facilityCategory") EnumC1451l facilityCategory);

    @POST("rest/v1/standby-pass/{parkType}")
    Call<StandbyPassAvailableFacilityResponse> requestStandbyPassFacilities(@Path("parkType") N parkType, @Query("facilityCategory") EnumC1451l facilityCategory, @Body StandbyPassAvailableFacilityRequest availableFacilityRequest);

    @POST("rest/v2/standby-pass/offer")
    Call<StandbyPassOfferResponse> requestStandbyPassOffer(@Query("facilityCategory") EnumC1451l facilityCategory, @Body StandbyPassOfferRequest offerRequest);

    @POST("rest/v1/standby-pass/selections")
    Call<StandbyPassSelectionTimeResponse> requestStandbyPassSelection(@Query("facilityCategory") EnumC1451l facilityCategory, @Body StandbyPassSelectionTimeRequest standbyPassSelectionTimeRequest);
}
