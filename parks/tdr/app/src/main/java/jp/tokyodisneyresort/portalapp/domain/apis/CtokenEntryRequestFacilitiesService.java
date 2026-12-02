package jp.tokyodisneyresort.portalapp.domain.apis;

import D7.TicketInfoForm;
import G7.C0169d;
import O7.EnumC0719l;
import O7.N;
import kotlin.Metadata;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;

/* JADX INFO: compiled from: CtokenEntryRequestFacilitiesService.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J3\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u0006H'¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenEntryRequestFacilitiesService;", "", "LO7/N;", "parkType", "LO7/l;", "facilityCategory", "LD7/f0;", "ticketInfoForm", "Lretrofit2/Call;", "LG7/d;", "requestEntryRequestFacilities", "(LO7/N;LO7/l;LD7/f0;)Lretrofit2/Call;", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface CtokenEntryRequestFacilitiesService {
    @POST("rest/v3/entry-request/facilities/{parkType}")
    Call<C0169d> requestEntryRequestFacilities(@Path("parkType") N parkType, @Query("facilityCategory") EnumC0719l facilityCategory, @Body TicketInfoForm ticketInfoForm);
}
