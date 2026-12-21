package jp.tokyodisneyresort.portalapp.utils;

import android.net.Uri;
import android.webkit.CookieManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p311xa.Z0;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.utils.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CookieUtil.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\r\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, d2 = {"Lza/G;", "a", "()V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class C4387p {
    public static final void a() {
        List listI0;
        Uri uri = Uri.parse(Z0.a(L7.y0.TVC2_RES_ORDER_LIST));
        String string = new Uri.Builder().scheme(uri.getScheme()).authority(uri.getHost()).build().toString();
        C4448t.e(string, "toString(...)");
        CookieManager cookieManager = CookieManager.getInstance();
        String cookie = cookieManager.getCookie(string);
        if (cookie != null && (listI0 = Ua.s.I0(cookie, new String[]{";"}, false, 0, 6, null)) != null) {
            ArrayList arrayList = new ArrayList(C4423q.v(listI0, 10));
            Iterator it = listI0.iterator();
            while (it.hasNext()) {
                arrayList.add(new Ua.p("=.+$").j((String) it.next(), "="));
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                cookieManager.setCookie(string, (String) it2.next());
            }
        }
        cookieManager.flush();
    }
}
