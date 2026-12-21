package jp.tokyodisneyresort.portalapp.domain.apis;

import A7.TicketInfoForm;
import D7.C0775d;
import L7.EnumC1451l;
import L7.N;
import p144kotlin.Metadata;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;

/* JADX INFO: compiled from: CtokenEntryRequestFacilitiesService.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J3\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u0006H'¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenEntryRequestFacilitiesService;", "", "LL7/N;", "parkType", "LL7/l;", "facilityCategory", "LA7/f0;", "ticketInfoForm", "Lretrofit2/Call;", "LD7/d;", "requestEntryRequestFacilities", "(LL7/N;LL7/l;LA7/f0;)Lretrofit2/Call;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface CtokenEntryRequestFacilitiesService {
    @POST("rest/v3/entry-request/facilities/{parkType}")
    Call<C0775d> requestEntryRequestFacilities(@Path("parkType") N parkType, @Query("facilityCategory") EnumC1451l facilityCategory, @Body TicketInfoForm ticketInfoForm);
}
