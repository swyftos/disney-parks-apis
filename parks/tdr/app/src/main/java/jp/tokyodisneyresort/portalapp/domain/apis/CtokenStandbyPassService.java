package jp.tokyodisneyresort.portalapp.domain.apis;

import D7.StandbyPassAvailableFacilityRequest;
import D7.StandbyPassCancelEntitlementRequest;
import D7.StandbyPassOfferRequest;
import D7.StandbyPassSelectionTimeRequest;
import G7.StandbyPassHourlyAndSlotsAvailabilityResponse;
import O7.EnumC0719l;
import O7.N;
import java.util.Date;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.StandbyPassAvailableFacilityResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.StandbyPassBookResponseV3;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.StandbyPassOfferResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.StandbyPassSelectionTimeResponse;
import kotlin.Metadata;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;

/* JADX INFO: compiled from: CtokenStandbyPassService.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J)\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\b\u0010\tJ3\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00062\b\b\u0001\u0010\u000b\u001a\u00020\n2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\r\u001a\u00020\fH'¢\u0006\u0004\b\u000f\u0010\u0010J?\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00062\b\b\u0001\u0010\u0012\u001a\u00020\u00112\b\b\u0001\u0010\u0014\u001a\u00020\u00132\n\b\u0001\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0018\u0010\u0019J)\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u001b\u001a\u00020\u001aH'¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u00062\b\b\u0001\u0010\u001f\u001a\u00020\u0011H'¢\u0006\u0004\b!\u0010\"J\u001f\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\u00062\b\b\u0001\u0010#\u001a\u00020\u0011H'¢\u0006\u0004\b%\u0010\"J\u001f\u0010(\u001a\b\u0012\u0004\u0012\u00020$0\u00062\b\b\u0001\u0010'\u001a\u00020&H'¢\u0006\u0004\b(\u0010)¨\u0006*"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenStandbyPassService;", "", "LO7/l;", "facilityCategory", "LD7/e0;", "standbyPassSelectionTimeRequest", "Lretrofit2/Call;", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/StandbyPassSelectionTimeResponse;", "requestStandbyPassSelection", "(LO7/l;LD7/e0;)Lretrofit2/Call;", "LO7/N;", "parkType", "LD7/b0;", "availableFacilityRequest", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/StandbyPassAvailableFacilityResponse;", "requestStandbyPassFacilities", "(LO7/N;LO7/l;LD7/b0;)Lretrofit2/Call;", "", "facilityCode", "", "partySize", "Ljava/util/Date;", "targetDateTime", "LG7/K;", "requestStandbyPassAvailableTimeAndOffer", "(Ljava/lang/String;ILjava/util/Date;LO7/l;)Lretrofit2/Call;", "LD7/d0;", "offerRequest", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/StandbyPassOfferResponse;", "requestStandbyPassOffer", "(LO7/l;LD7/d0;)Lretrofit2/Call;", "offerId", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/StandbyPassBookResponseV3;", "requestFastPassBookOffer", "(Ljava/lang/String;)Lretrofit2/Call;", "requestId", "Ljava/lang/Void;", "cancelStandbyPassOffer", "LD7/c0;", "entitlementIdList", "cancelEntitlements", "(LD7/c0;)Lretrofit2/Call;", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface CtokenStandbyPassService {
    @POST("rest/v1/standby-pass/cancel-entitlements")
    Call<Void> cancelEntitlements(@Body StandbyPassCancelEntitlementRequest entitlementIdList);

    @DELETE("rest/v1/standby-pass/offer/{requestId}")
    Call<Void> cancelStandbyPassOffer(@Path("requestId") String requestId);

    @POST("rest/v3/standby-pass/book/{offerId}")
    Call<StandbyPassBookResponseV3> requestFastPassBookOffer(@Path("offerId") String offerId);

    @POST("rest/v2/standby-pass/available-time/{facilityCode}")
    Call<StandbyPassHourlyAndSlotsAvailabilityResponse> requestStandbyPassAvailableTimeAndOffer(@Path("facilityCode") String facilityCode, @Query("partySize") int partySize, @Query("targetDateTime") Date targetDateTime, @Query("facilityCategory") EnumC0719l facilityCategory);

    @POST("rest/v1/standby-pass/{parkType}")
    Call<StandbyPassAvailableFacilityResponse> requestStandbyPassFacilities(@Path("parkType") N parkType, @Query("facilityCategory") EnumC0719l facilityCategory, @Body StandbyPassAvailableFacilityRequest availableFacilityRequest);

    @POST("rest/v2/standby-pass/offer")
    Call<StandbyPassOfferResponse> requestStandbyPassOffer(@Query("facilityCategory") EnumC0719l facilityCategory, @Body StandbyPassOfferRequest offerRequest);

    @POST("rest/v1/standby-pass/selections")
    Call<StandbyPassSelectionTimeResponse> requestStandbyPassSelection(@Query("facilityCategory") EnumC0719l facilityCategory, @Body StandbyPassSelectionTimeRequest standbyPassSelectionTimeRequest);
}
