package p285va;

import Ka.a;
import Ka.l;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Message;
import android.view.View;
import android.view.Window;
import android.webkit.URLUtil;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.FrameLayout;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p337za.G;

/* JADX INFO: compiled from: VideoEnableWebChromeClient.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\u000b\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ1\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u001c\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R(\u0010)\u001a\b\u0012\u0004\u0012\u00020\n0\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R(\u0010-\u001a\b\u0012\u0004\u0012\u00020\n0\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010$\u001a\u0004\b+\u0010&\"\u0004\b,\u0010(R.\u00106\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020\n0.8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R.\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020\u00100.8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00101\u001a\u0004\b9\u00103\"\u0004\b:\u00105¨\u0006;"}, d2 = {"Lva/y1;", "Landroid/webkit/WebChromeClient;", "Landroid/view/Window;", "window", "<init>", "(Landroid/view/Window;)V", "Landroid/view/View;", "view", "Landroid/webkit/WebChromeClient$CustomViewCallback;", "callback", "Lza/G;", "onShowCustomView", "(Landroid/view/View;Landroid/webkit/WebChromeClient$CustomViewCallback;)V", "onHideCustomView", "()V", "Landroid/webkit/WebView;", "", "isDialog", "isUserGesture", "Landroid/os/Message;", "resultMsg", "onCreateWindow", "(Landroid/webkit/WebView;ZZLandroid/os/Message;)Z", "Landroid/widget/FrameLayout;", "a", "Landroid/widget/FrameLayout;", "getContainer", "()Landroid/widget/FrameLayout;", "container", "b", "Landroid/view/View;", "customView", "c", "Landroid/webkit/WebChromeClient$CustomViewCallback;", "Lkotlin/Function0;", "d", "LKa/a;", "getOnShowVideo", "()LKa/a;", "n", "(LKa/a;)V", "onShowVideo", "e", "getOnHideVideo", "l", "onHideVideo", "Lkotlin/Function1;", "", "f", "LKa/l;", "getOnOpenExternalBrowser", "()LKa/l;", "m", "(LKa/l;)V", "onOpenExternalBrowser", "Landroid/net/Uri;", "g", "getOnCreateWindow", "k", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class y1 extends WebChromeClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final FrameLayout container;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private View customView;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private WebChromeClient.CustomViewCallback callback;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private a<G> onShowVideo;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private a<G> onHideVideo;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private l<? super String, G> onOpenExternalBrowser;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private l<? super Uri, Boolean> onCreateWindow;

    public y1(Window window) {
        C4448t.f(window, "window");
        View decorView = window.getDecorView();
        C4448t.d(decorView, "null cannot be cast to non-null type android.widget.FrameLayout");
        this.container = (FrameLayout) decorView;
        this.onShowVideo = new a() { // from class: va.u1
            @Override // Ka.a
            public final Object invoke() {
                return y1.j();
            }
        };
        this.onHideVideo = new a() { // from class: va.v1
            @Override // Ka.a
            public final Object invoke() {
                return y1.h();
            }
        };
        this.onOpenExternalBrowser = new l() { // from class: va.w1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return y1.i((String) obj);
            }
        };
        this.onCreateWindow = new l() { // from class: va.x1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(y1.f((Uri) obj));
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean f(Uri it) {
        C4448t.f(it, "it");
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G g(y1 y1Var, String str, Uri uri, WebView webView) {
        y1Var.onOpenExternalBrowser.invoke(str);
        webView.getContext().startActivity(new Intent("android.intent.action.VIEW", uri));
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G h() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G i(String it) {
        C4448t.f(it, "it");
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G j() {
        return G.f62060a;
    }

    public final void k(l<? super Uri, Boolean> lVar) {
        C4448t.f(lVar, "<set-?>");
        this.onCreateWindow = lVar;
    }

    public final void l(a<G> aVar) {
        C4448t.f(aVar, "<set-?>");
        this.onHideVideo = aVar;
    }

    public final void m(l<? super String, G> lVar) {
        C4448t.f(lVar, "<set-?>");
        this.onOpenExternalBrowser = lVar;
    }

    public final void n(a<G> aVar) {
        C4448t.f(aVar, "<set-?>");
        this.onShowVideo = aVar;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onCreateWindow(final WebView view, boolean isDialog, boolean isUserGesture, Message resultMsg) {
        C4448t.f(view, "view");
        final String extra = view.getHitTestResult().getExtra();
        if (extra != null && extra.length() > 0 && URLUtil.isNetworkUrl(extra)) {
            final Uri uri = Uri.parse(extra);
            l<? super Uri, Boolean> lVar = this.onCreateWindow;
            C4448t.c(uri);
            if (!lVar.invoke(uri).booleanValue()) {
                P0 p10 = P0.f57553a;
                Context context = view.getContext();
                C4448t.e(context, "getContext(...)");
                p10.n(context, new a() { // from class: va.t1
                    @Override // Ka.a
                    public final Object invoke() {
                        return y1.g(this.f57629a, extra, uri, view);
                    }
                });
            }
        }
        return false;
    }

    @Override // android.webkit.WebChromeClient
    public void onHideCustomView() {
        this.onHideVideo.invoke();
        this.container.removeView(this.customView);
        this.customView = null;
        this.container.setSystemUiVisibility(0);
        WebChromeClient.CustomViewCallback customViewCallback = this.callback;
        if (customViewCallback != null) {
            customViewCallback.onCustomViewHidden();
        }
        this.callback = null;
    }

    @Override // android.webkit.WebChromeClient
    public void onShowCustomView(View view, WebChromeClient.CustomViewCallback callback) {
        this.onShowVideo.invoke();
        if (this.customView != null) {
            onHideCustomView();
            return;
        }
        this.customView = view;
        this.callback = callback;
        this.container.addView(view, new FrameLayout.LayoutParams(-1, -1));
        this.container.setSystemUiVisibility(4);
        this.container.setBackgroundColor(-16777216);
    }
}
