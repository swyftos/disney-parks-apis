package H9;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.webkit.WebView;
import androidx.constraintlayout.widget.ConstraintLayout;
import jp.tokyodisneyresort.portalapp.R$dimen;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.OlcWebViewErrorView;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p256t7.AbstractC4907b2;
import p285va.C5399t;
import p310x9.T;
import p311xa.v1;
import p337za.G;

/* JADX INFO: compiled from: OnlineCheckInGuideView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001bB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\fH\u0014¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, d2 = {"LH9/l;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "url", "Lza/G;", "Q", "(Ljava/lang/String;)V", "L", "onDetachedFromWindow", "()V", "Lt7/b2;", "y", "Lt7/b2;", "binding", "", "z", "Z", "shouldShowErrorView", "A", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class l extends ConstraintLayout {

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final AbstractC4907b2 binding;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private boolean shouldShowErrorView;

    /* JADX INFO: renamed from: H9.l$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: OnlineCheckInGuideView.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"LH9/l$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "url", "LH9/l;", "a", "(Landroid/content/Context;Ljava/lang/String;)LH9/l;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public final l a(Context context, String url) {
            C4448t.f(context, "context");
            C4448t.f(url, "url");
            l lVar = new l(context, null, 0, 6, null);
            lVar.L(url);
            return lVar;
        }

        private Companion() {
        }
    }

    public /* synthetic */ l(Context context, AttributeSet attributeSet, int i10, int i11, C4440k c4440k) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G M(final l lVar, final String str) {
        lVar.shouldShowErrorView = true;
        lVar.binding.f53171w.setRetryClickListener(new Ka.a() { // from class: H9.k
            @Override // Ka.a
            public final Object invoke() {
                return l.N(this.f2615a, str);
            }
        });
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G N(l lVar, String str) {
        lVar.Q(str);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G O(l lVar) {
        OlcWebViewErrorView errorWebView = lVar.binding.f53171w;
        C4448t.e(errorWebView, "errorWebView");
        errorWebView.setVisibility(lVar.shouldShowErrorView ? 0 : 8);
        lVar.shouldShowErrorView = false;
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean P(View view) {
        return true;
    }

    private final void Q(String url) {
        this.shouldShowErrorView = false;
        this.binding.f53172x.loadUrl(url);
    }

    public final void L(final String url) {
        C4448t.f(url, "url");
        T t10 = new T();
        t10.g(new Ka.a() { // from class: H9.h
            @Override // Ka.a
            public final Object invoke() {
                return l.M(this.f2612a, url);
            }
        });
        t10.h(new Ka.a() { // from class: H9.i
            @Override // Ka.a
            public final Object invoke() {
                return l.O(this.f2614a);
            }
        });
        WebView webView = this.binding.f53172x;
        C4448t.c(webView);
        v1.b(webView);
        v1.e(webView, R$dimen.webview_font_size);
        webView.setWebViewClient(t10);
        webView.setWebChromeClient(new C5399t());
        webView.setOnLongClickListener(new View.OnLongClickListener() { // from class: H9.j
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return l.P(view);
            }
        });
        webView.setLongClickable(false);
        Q(url);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        WebView webView = this.binding.f53172x;
        C4448t.e(webView, "webView");
        v1.a(webView);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C4448t.f(context, "context");
        this.binding = (AbstractC4907b2) androidx.databinding.f.e(LayoutInflater.from(context), R$layout.custom_online_check_in_guide, this, true);
    }
}
