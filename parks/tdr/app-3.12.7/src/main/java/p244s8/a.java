package p244s8;

import D7.ParkShoppingTokenResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.TpsTokenService;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ServerErrorException;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: TpsUrlLogic.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ%\u0010\u000f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0012\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\u0012\u0010\u0010J%\u0010\u0014\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\u0014\u0010\u0010J\u001d\u0010\u0015\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\u0015\u0010\rJ\u001d\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\u0017\u0010\rJ%\u0010\u0019\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\t¢\u0006\u0004\b\u0019\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001a¨\u0006\u001b"}, d2 = {"Ls8/a;", "", "Ljp/tokyodisneyresort/portalapp/domain/apis/TpsTokenService;", "tpsTokenService", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/apis/TpsTokenService;)V", "LD7/s;", "h", "()LD7/s;", "", "baseUrl", "token", "g", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "keyword", "f", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "barcodeValue", "c", "deepLinkQuery", "a", "b", "articleUrl", "e", "itemCode", "d", "Ljp/tokyodisneyresort/portalapp/domain/apis/TpsTokenService;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final TpsTokenService tpsTokenService;

    @p139k7.a
    public a(TpsTokenService tpsTokenService) {
        C4448t.f(tpsTokenService, "tpsTokenService");
        this.tpsTokenService = tpsTokenService;
    }

    public final String a(String baseUrl, String deepLinkQuery, String token) {
        C4448t.f(baseUrl, "baseUrl");
        C4448t.f(deepLinkQuery, "deepLinkQuery");
        C4448t.f(token, "token");
        return baseUrl + deepLinkQuery + "&tk=" + token;
    }

    public final String b(String baseUrl, String token) {
        C4448t.f(baseUrl, "baseUrl");
        C4448t.f(token, "token");
        return baseUrl + "landing.html?tk=" + token + "&start=2";
    }

    public final String c(String baseUrl, String barcodeValue, String token) {
        C4448t.f(baseUrl, "baseUrl");
        C4448t.f(barcodeValue, "barcodeValue");
        C4448t.f(token, "token");
        return baseUrl + "landing.html?tk=" + token + "&start=4&md=5&bc=" + barcodeValue;
    }

    public final String d(String baseUrl, String token, String itemCode) {
        C4448t.f(baseUrl, "baseUrl");
        C4448t.f(token, "token");
        C4448t.f(itemCode, "itemCode");
        return baseUrl + "landing.html?tk=" + token + "&start=3&prod_cd=" + itemCode;
    }

    public final String e(String articleUrl, String token) {
        C4448t.f(articleUrl, "articleUrl");
        C4448t.f(token, "token");
        return articleUrl + token;
    }

    public final String f(String baseUrl, String keyword, String token) {
        C4448t.f(baseUrl, "baseUrl");
        C4448t.f(keyword, "keyword");
        C4448t.f(token, "token");
        return baseUrl + "landing.html?tk=" + token + "&start=4&md=1&sk=" + keyword;
    }

    public final String g(String baseUrl, String token) {
        C4448t.f(baseUrl, "baseUrl");
        C4448t.f(token, "token");
        return baseUrl + "landing.html?tk=" + token + "&start=1";
    }

    public final ParkShoppingTokenResponse h() throws ServerErrorException {
        ParkShoppingTokenResponse parkShoppingTokenResponseBody = this.tpsTokenService.get().execute().body();
        if (parkShoppingTokenResponseBody != null) {
            return parkShoppingTokenResponseBody;
        }
        throw new ServerErrorException(null, null, 3, null);
    }
}
