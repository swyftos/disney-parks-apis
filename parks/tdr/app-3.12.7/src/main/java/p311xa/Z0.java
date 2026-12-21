package p311xa;

import Ia.b;
import L7.y0;
import io.realm.M;
import jp.tokyodisneyresort.portalapp.domain.data.Url;
import jp.tokyodisneyresort.portalapp.utils.B0;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: SiteIdTypeExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\"\u0015\u0010\u0004\u001a\u00020\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"LL7/y0;", "", "a", "(LL7/y0;)Ljava/lang/String;", "url", "portalapp_v3.12.7_20261207_prdRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class Z0 {
    public static final String a(y0 y0Var) {
        String strI9;
        C4448t.f(y0Var, "<this>");
        M mC = B0.f46809a.c();
        try {
            Url url = (Url) mC.x1(Url.class).t("siteIdTypeValue", y0Var.getValue()).x();
            if (url == null || (strI9 = url.i9()) == null) {
                strI9 = "";
            }
            b.a(mC, null);
            return strI9;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                b.a(mC, th);
                throw th2;
            }
        }
    }
}
