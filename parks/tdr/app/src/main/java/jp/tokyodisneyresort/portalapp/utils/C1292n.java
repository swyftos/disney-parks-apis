package jp.tokyodisneyresort.portalapp.utils;

import android.net.Uri;
import android.webkit.CookieManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.utils.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CookieUtil.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\r\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, d2 = {"Lza/G;", "a", "()V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1292n {
    public static final void a() {
        List listI0;
        Uri uri = Uri.parse(U7.y0.a(O7.y0.g));
        String string = new Uri.Builder().scheme(uri.getScheme()).authority(uri.getHost()).build().toString();
        C1346t.e(string, "toString(...)");
        CookieManager cookieManager = CookieManager.getInstance();
        String cookie = cookieManager.getCookie(string);
        if (cookie != null && (listI0 = Ua.s.I0(cookie, new String[]{";"}, false, 0, 6, null)) != null) {
            ArrayList arrayList = new ArrayList(C1321q.v(listI0, 10));
            Iterator it = listI0.iterator();
            while (it.hasNext()) {
                arrayList.add(new Ua.p("=.+$").k((String) it.next(), "="));
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                cookieManager.setCookie(string, (String) it2.next());
            }
        }
        cookieManager.flush();
    }
}
