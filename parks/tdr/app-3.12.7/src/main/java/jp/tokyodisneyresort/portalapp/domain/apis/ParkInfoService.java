package jp.tokyodisneyresort.portalapp.domain.apis;

import D7.q;
import D7.r;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.ParkConditionResponseV3;
import p144kotlin.Metadata;
import retrofit2.Call;
import retrofit2.http.GET;

/* JADX INFO: compiled from: ParkInfoService.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H'¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0002H'¢\u0006\u0004\b\u0007\u0010\u0005J\u0015\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0002H'¢\u0006\u0004\b\t\u0010\u0005¨\u0006\n"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/ParkInfoService;", "", "Lretrofit2/Call;", "LD7/r;", "requestParkCalendars", "()Lretrofit2/Call;", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ParkConditionResponseV3;", "requestParkConditions", "LD7/q;", "requestParkAreas", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ParkInfoService {
    @GET("rest/v2/parks/areas")
    Call<q> requestParkAreas();

    @GET("rest/v1/parks/calendars")
    Call<r> requestParkCalendars();

    @GET("rest/v3/parks/conditions")
    Call<ParkConditionResponseV3> requestParkConditions();
}
