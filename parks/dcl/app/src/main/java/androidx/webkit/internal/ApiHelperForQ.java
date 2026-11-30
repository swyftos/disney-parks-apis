package androidx.webkit.internal;

import android.webkit.WebSettings;

/* JADX INFO: loaded from: classes.dex */
public class ApiHelperForQ {
    private ApiHelperForQ() {
    }

    @Deprecated
    public static void setForceDark(WebSettings webSettings, int i) {
        webSettings.setForceDark(i);
    }
}
