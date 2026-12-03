package U7;

import android.content.Context;
import java.util.Date;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.utils.M;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: ya.w, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: compiled from: FastPassAttractionExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0019\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0005¨\u0006\u0007"}, d2 = {"LU7/s;", "Landroid/content/Context;", "context", "", "b", "(LU7/s;Landroid/content/Context;)Ljava/lang/String;", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1954w {
    public static final String a(s sVar, Context context) {
        C1346t.f(sVar, "<this>");
        C1346t.f(context, "context");
        Date dateE = sVar.e();
        String string = context.getString(R.string.label_time);
        C1346t.e(string, "getString(...)");
        return M.a(dateE, string);
    }

    public static final String b(s sVar, Context context) {
        C1346t.f(sVar, "<this>");
        C1346t.f(context, "context");
        Date dateH = sVar.h();
        String string = context.getString(R.string.label_time);
        C1346t.e(string, "getString(...)");
        return M.a(dateH, string);
    }
}
