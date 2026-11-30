package ak;

import android.webkit.WebView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class q5 implements x8 {

    @NotNull
    public final gj.t a;

    public q5() {
        gj.t tVar = new gj.t();
        Intrinsics.checkNotNullParameter(tVar, "systemInstantiable");
        this.a = tVar;
    }

    @Override // ak.x8
    public final long a(@NotNull WebView webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        return this.a.b(webView);
    }
}
