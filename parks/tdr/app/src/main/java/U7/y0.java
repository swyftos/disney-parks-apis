package U7;

import Ia.b;
import io.realm.M;
import java.io.IOException;
import jp.tokyodisneyresort.portalapp.domain.data.Url;
import jp.tokyodisneyresort.portalapp.utils.z0;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: ya.X0, reason: from Kotlin metadata */
/* JADX INFO: compiled from: SiteIdTypeExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\"\u0015\u0010\u0004\u001a\u00020\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"LO7/y0;", "", "a", "(LO7/y0;)Ljava/lang/String;", "url", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class y0 {
    public static final String a(O7.y0 y0Var) throws IOException {
        String strE9;
        C1346t.f(y0Var, "<this>");
        M mC = z0.a.c();
        try {
            Url url = (Url) mC.x1(Url.class).t("siteIdTypeValue", y0Var.b()).x();
            if (url == null || (strE9 = url.e9()) == null) {
                strE9 = "";
            }
            b.a(mC, null);
            return strE9;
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
