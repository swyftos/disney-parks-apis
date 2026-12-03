package jp.tokyodisneyresort.portalapp.domain.apis;

import G7.OnlineCheckinKeyStatusResponseV4;
import kotlin.Metadata;
import retrofit2.Call;
import retrofit2.http.GET;

/* JADX INFO: compiled from: ETagOnlineCheckInService.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H'¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/ETagOnlineCheckInService;", "", "Lretrofit2/Call;", "LG7/m;", "requestOnlineCheckInKeyStatuses", "()Lretrofit2/Call;", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ETagOnlineCheckInService {
    @GET("rest/v5/onlinecheckin/statuses")
    Call<OnlineCheckinKeyStatusResponseV4> requestOnlineCheckInKeyStatuses();
}
