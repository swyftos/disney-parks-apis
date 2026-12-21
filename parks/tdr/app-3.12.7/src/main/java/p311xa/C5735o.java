package p311xa;

import Ua.s;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.CreditCardResponse;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: xa.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CreditCardResponseExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\"\u0015\u0010\u0004\u001a\u00020\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003\"\u0015\u0010\u0006\u001a\u00020\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0003¨\u0006\u0007"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/responses/CreditCardResponse;", "", "a", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/CreditCardResponse;)Z", "isCardExists", "b", "isCardHolderExists", "portalapp_v3.12.7_20261207_prdRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class C5735o {
    public static final boolean a(CreditCardResponse creditCardResponse) {
        String strFn;
        C4448t.f(creditCardResponse, "<this>");
        String strGn = creditCardResponse.Gn();
        return (strGn == null || s.i0(strGn) || (strFn = creditCardResponse.Fn()) == null || s.i0(strFn)) ? false : true;
    }

    public static final boolean b(CreditCardResponse creditCardResponse) {
        C4448t.f(creditCardResponse, "<this>");
        String strHn = creditCardResponse.Hn();
        return !(strHn == null || s.i0(strHn));
    }
}
