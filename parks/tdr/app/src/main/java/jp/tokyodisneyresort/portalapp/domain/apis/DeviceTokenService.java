package jp.tokyodisneyresort.portalapp.domain.apis;

import D7.RegistDeviceTokenForm;
import kotlin.Metadata;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.Headers;
import retrofit2.http.POST;

/* JADX INFO: compiled from: DeviceTokenService.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/DeviceTokenService;", "", "LD7/U;", "registDeviceTokenForm", "Lretrofit2/Call;", "Ljava/lang/Void;", "postDeviceToken", "(LD7/U;)Lretrofit2/Call;", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface DeviceTokenService {
    @Headers({"Content-Type: application/json"})
    @POST("rest/v1/authentications/devicetoken")
    Call<Void> postDeviceToken(@Body RegistDeviceTokenForm registDeviceTokenForm);
}
