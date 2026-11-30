package co.ujet.android.clean.presentation.webpage;

import android.graphics.Bitmap;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"co/ujet/android/clean/presentation/webpage/WebPageFragment$onCreateView$2$1", "Landroid/webkit/WebViewClient;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class WebPageFragment$onCreateView$2$1 extends WebViewClient {
    public final /* synthetic */ WebView a;
    public final /* synthetic */ WebPageFragment b;

    public WebPageFragment$onCreateView$2$1(WebView webView, WebPageFragment webPageFragment) {
        this.a = webView;
        this.b = webPageFragment;
    }

    public static final void a(WebPageFragment this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.i == null || this$0.j == null) {
            return;
        }
        WebPageFragment.a(this$0);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageCommitVisible(WebView view, String url) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(url, "url");
        WebPageFragment webPageFragment = this.b;
        if (webPageFragment.i == null || webPageFragment.j == null) {
            return;
        }
        WebPageFragment.a(webPageFragment);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView view, String url) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(url, "url");
        WebPageFragment webPageFragment = this.b;
        if (webPageFragment.i == null || webPageFragment.j == null) {
            return;
        }
        WebPageFragment.a(webPageFragment);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView view, String url, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(url, "url");
        WebView webView = this.a;
        final WebPageFragment webPageFragment = this.b;
        webView.postDelayed(new Runnable() { // from class: co.ujet.android.clean.presentation.webpage.WebPageFragment$onCreateView$2$1$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                WebPageFragment$onCreateView$2$1.a(webPageFragment);
            }
        }, 500L);
    }
}
