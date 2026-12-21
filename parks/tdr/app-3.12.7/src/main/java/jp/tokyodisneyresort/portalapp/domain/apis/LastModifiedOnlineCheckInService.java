package jp.tokyodisneyresort.portalapp.domain.apis;

import D7.OnlineCheckinKeyResponseV4;
import p144kotlin.Metadata;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;

/* JADX INFO: compiled from: LastModifiedOnlineCheckInService.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J)\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u0002H'¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/LastModifiedOnlineCheckInService;", "", "", "receiptNo", "hotelCode", "Lretrofit2/Call;", "LD7/l;", "requestDownloadKey", "(Ljava/lang/String;Ljava/lang/String;)Lretrofit2/Call;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface LastModifiedOnlineCheckInService {
    @GET("rest/v6/onlinecheckin/key/{receiptNo}/{hotelCode}")
    Call<OnlineCheckinKeyResponseV4> requestDownloadKey(@Path("receiptNo") String receiptNo, @Path("hotelCode") String hotelCode);
}
