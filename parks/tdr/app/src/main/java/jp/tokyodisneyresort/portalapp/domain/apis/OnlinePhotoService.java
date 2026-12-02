package jp.tokyodisneyresort.portalapp.domain.apis;

import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoAddressResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoMasterResponse;
import kotlin.Metadata;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* JADX INFO: compiled from: OnlinePhotoService.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H'J\u0018\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\b\b\u0001\u0010\u0007\u001a\u00020\bH'¨\u0006\t"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/OnlinePhotoService;", "", "requestPhotoMaster", "Lretrofit2/Call;", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoMasterResponse;", "requestAddresses", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoAddressResponse;", "postalCode", "", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface OnlinePhotoService {
    @GET("rest/v1/photo/addresses")
    Call<PhotoAddressResponse> requestAddresses(@Query("postalCode") String postalCode);

    @GET("rest/v1/photo/master")
    Call<PhotoMasterResponse> requestPhotoMaster();
}
