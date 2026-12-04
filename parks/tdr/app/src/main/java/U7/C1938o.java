package U7;

import Ua.s;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.CreditCardResponse;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: ya.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CreditCardResponseExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\"\u0015\u0010\u0004\u001a\u00020\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003\"\u0015\u0010\u0006\u001a\u00020\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0003¨\u0006\u0007"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/responses/CreditCardResponse;", "", "a", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/CreditCardResponse;)Z", "isCardExists", "b", "isCardHolderExists", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1938o {
    public static final boolean a(CreditCardResponse creditCardResponse) {
        String strZm;
        C1346t.f(creditCardResponse, "<this>");
        String strAn = creditCardResponse.an();
        return (strAn == null || s.i0(strAn) || (strZm = creditCardResponse.Zm()) == null || s.i0(strZm)) ? false : true;
    }

    public static final boolean b(CreditCardResponse creditCardResponse) {
        C1346t.f(creditCardResponse, "<this>");
        String strBn = creditCardResponse.bn();
        return !(strBn == null || s.i0(strBn));
    }
}
