package jp.tokyodisneyresort.portalapp.domain.apis;

import jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilityFilterResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilityScheduleResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilitySuspensionResponse;
import p144kotlin.Metadata;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;

/* JADX INFO: compiled from: FacilityService.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0004H'¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004H'¢\u0006\u0004\b\f\u0010\n¨\u0006\r"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/FacilityService;", "", "", "date", "Lretrofit2/Call;", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FacilitySuspensionResponse;", "requestFacilitySuspensions", "(Ljava/lang/String;)Lretrofit2/Call;", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FacilityFilterResponse;", "requestFacilityFilters", "()Lretrofit2/Call;", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FacilityScheduleResponse;", "requestFacilitySchedules", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface FacilityService {
    @GET("rest/v1/facilities/filters")
    Call<FacilityFilterResponse> requestFacilityFilters();

    @GET("rest/v1/facilities/schedules")
    Call<FacilityScheduleResponse> requestFacilitySchedules();

    @GET("rest/v1/facilities/suspensions/{date}")
    Call<FacilitySuspensionResponse> requestFacilitySuspensions(@Path("date") String date);
}
