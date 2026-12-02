package jp.tokyodisneyresort.portalapp.domain.apis;

import D7.LogoutForm;
import D7.TokensRefreshForm;
import G7.LogoutResponse;
import G7.TokensRefreshResponseV3;
import kotlin.Metadata;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.Headers;
import retrofit2.http.POST;

/* JADX INFO: compiled from: LoginService.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00042\b\b\u0001\u0010\t\u001a\u00020\bH'¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/LoginService;", "", "LD7/o;", "logoutForm", "Lretrofit2/Call;", "LG7/j;", "logout", "(LD7/o;)Lretrofit2/Call;", "LD7/h0;", "tokensRefreshForm", "LG7/M;", "refreshToken", "(LD7/h0;)Lretrofit2/Call;", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface LoginService {
    @Headers({"Content-Type: application/json"})
    @POST("rest/v2/authentications/logout")
    Call<LogoutResponse> logout(@Body LogoutForm logoutForm);

    @Headers({"Content-Type: application/json"})
    @POST("rest/v3/authentications/refresh")
    Call<TokensRefreshResponseV3> refreshToken(@Body TokensRefreshForm tokensRefreshForm);
}
