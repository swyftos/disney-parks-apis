package ba;

import android.os.Build;
import android.webkit.WebSettings;
import ca.p;
import ca.q;
import ca.r;
import ca.s;

/* JADX INFO: loaded from: classes13.dex */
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
        ca.a.h hVar = r.T;
        if (hVar.b()) {
            ca.e.a(webSettings, i);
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
