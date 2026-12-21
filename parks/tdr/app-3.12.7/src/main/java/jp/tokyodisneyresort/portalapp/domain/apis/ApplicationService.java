package jp.tokyodisneyresort.portalapp.domain.apis;

import jp.tokyodisneyresort.portalapp.domain.apis.responses.ApplicationGeneralMasterResponseV9;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.HolidayMasterResponse;
import p144kotlin.Metadata;
import retrofit2.Call;
import retrofit2.http.GET;

/* JADX INFO: compiled from: ApplicationService.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H'J\u000e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003H'¨\u0006\u0007"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/ApplicationService;", "", "requestMaster", "Lretrofit2/Call;", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ApplicationGeneralMasterResponseV9;", "requestHoliday", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/HolidayMasterResponse;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ApplicationService {
    @GET("rest/v1/applications/holiday")
    Call<HolidayMasterResponse> requestHoliday();

    @GET("rest/v9/applications/master")
    Call<ApplicationGeneralMasterResponseV9> requestMaster();
}
