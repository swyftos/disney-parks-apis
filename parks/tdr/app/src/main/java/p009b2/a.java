package p009b2;

import android.annotation.SuppressLint;
import android.webkit.WebSettings;
import p014c2.e;
import p014c2.f;
import p014c2.g;

/* JADX INFO: compiled from: WebSettingsCompat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class a {
    private static e a(WebSettings webSettings) {
        return g.c().a(webSettings);
    }

    @SuppressLint({"NewApi"})
    public static void b(WebSettings webSettings, int i5) {
        f fVar = f.FORCE_DARK;
        if (fVar.k()) {
            webSettings.setForceDark(i5);
        } else {
            if (!fVar.l()) {
                throw f.g();
            }
            a(webSettings).a(i5);
        }
    }

    @SuppressLint({"NewApi"})
    public static void c(WebSettings webSettings, int i5) {
        if (!f.FORCE_DARK_STRATEGY.l()) {
            throw f.g();
        }
        a(webSettings).b(i5);
    }
}
