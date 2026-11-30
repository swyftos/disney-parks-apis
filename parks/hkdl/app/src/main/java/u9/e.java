package u9;

import android.os.Build;
import android.webkit.WebSettings;
import v9.p;
import v9.q;
import v9.r;
import v9.s;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class e {
    private e() {
    }

    private static p a(WebSettings webSettings) {
        try {
            return s.c().a(webSettings);
        } catch (ClassCastException e) {
            if (Build.VERSION.SDK_INT == 30 && "android.webkit.WebSettingsWrapper".equals(webSettings.getClass().getCanonicalName())) {
                return new q();
            }
            throw e;
        }
    }

    @Deprecated
    public static void b(WebSettings webSettings, int i) {
        v9.a.h hVar = r.T;
        if (hVar.b()) {
            v9.e.a(webSettings, i);
        } else {
            if (!hVar.c()) {
                throw r.a();
            }
            a(webSettings).a(i);
        }
    }

    @Deprecated
    public static void c(WebSettings webSettings, int i) {
        if (!r.U.c()) {
            throw r.a();
        }
        a(webSettings).b(i);
    }

    public static void d(WebSettings webSettings, boolean z) {
        if (!r.x0.c()) {
            throw r.a();
        }
        a(webSettings).c(z);
    }
}
