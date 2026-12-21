package jp.tokyodisneyresort.portalapp.domain.apis;

import D7.N;
import p144kotlin.Metadata;
import retrofit2.Call;
import retrofit2.http.GET;

/* JADX INFO: compiled from: UrlService.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H'¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0002H'¢\u0006\u0004\b\u0007\u0010\u0005¨\u0006\b"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/UrlService;", "", "Lretrofit2/Call;", "LD7/N;", "requestUrls", "()Lretrofit2/Call;", "Ljava/lang/Void;", "requestCookies", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface UrlService {
    @GET("rest/v1/signature/cookie")
    Call<Void> requestCookies();

    @GET("rest/v1/external-site-urls")
    Call<N> requestUrls();
}
