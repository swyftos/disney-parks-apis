package yj;

import android.webkit.WebView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class q5 implements x8 {
    public final ej.t a;

    public q5() {
        ej.t tVar = new ej.t();
        Intrinsics.checkNotNullParameter(tVar, "systemInstantiable");
        this.a = tVar;
    }

    @Override // yj.x8
    public final long a(WebView webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        return this.a.b(webView);
    }
}
