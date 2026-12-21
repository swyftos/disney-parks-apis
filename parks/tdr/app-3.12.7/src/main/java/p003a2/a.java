package p003a2;

import android.annotation.SuppressLint;
import android.webkit.WebSettings;
import p017b2.e;
import p017b2.f;
import p017b2.g;

/* JADX INFO: compiled from: WebSettingsCompat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class a {
    private static e a(WebSettings webSettings) {
        return g.c().a(webSettings);
    }

    @SuppressLint({"NewApi"})
    public static void b(WebSettings webSettings, int i10) {
        f fVar = f.FORCE_DARK;
        if (fVar.k()) {
            webSettings.setForceDark(i10);
        } else {
            if (!fVar.l()) {
                throw f.g();
            }
            a(webSettings).a(i10);
        }
    }

    @SuppressLint({"NewApi"})
    public static void c(WebSettings webSettings, int i10) {
        if (!f.FORCE_DARK_STRATEGY.l()) {
            throw f.g();
        }
        a(webSettings).b(i10);
    }
}
