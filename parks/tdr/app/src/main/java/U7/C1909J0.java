package U7;

import i8.c;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionV2;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardEntitlementV2;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: ya.J0, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: compiled from: PriorityPassInfoExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006\"\u0015\u0010\b\u001a\u00020\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0003¨\u0006\t"}, d2 = {"Li8/c;", "", "c", "(Li8/c;)Z", "", "b", "(Li8/c;)Ljava/lang/String;", "a", "hasCancelableTicket", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1909J0 {
    public static final boolean a(c cVar) {
        C1346t.f(cVar, "<this>");
        List listPe = cVar.Pe();
        if (listPe != null && listPe.isEmpty()) {
            return false;
        }
        Iterator it = listPe.iterator();
        while (it.hasNext()) {
            if (((FastPassStandardEntitlementV2) it.next()).Zm()) {
                return true;
            }
        }
        return false;
    }

    public static final String b(c cVar) {
        C1346t.f(cVar, "<this>");
        if (cVar.a() instanceof AttractionV2) {
            return cVar.a().Zm();
        }
        return null;
    }

    public static final boolean c(c cVar) {
        C1346t.f(cVar, "<this>");
        return a(cVar) && C1959z.u(cVar, new Date(), null, 2, null);
    }
}
