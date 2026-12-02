package jp.tokyodisneyresort.portalapp.ui.webview;

import I8.q0;
import Ka.a;
import Ka.p;
import L8.Y;
import U7.l1;
import U7.t1;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import androidx.activity.B;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.m;
import b0.f;
import java.io.Serializable;
import java.net.URL;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.webview.WebViewActivity;
import jp.tokyodisneyresort.portalapp.utils.C1287j;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p058ta.n;
import p068wa.C1682t;
import p068wa.D;
import p079za.G;
import p079za.k;
import p079za.l;

/* JADX INFO: compiled from: WebViewActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 @2\u00020\u0001:\u0001AB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0011\u0010\u0003J\u0011\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u001b\u0010\u001a\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001f\u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001d\u0010\u001eR\u001b\u0010$\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u0017\u001a\u0004\b\"\u0010#R\u001b\u0010)\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\u0017\u001a\u0004\b'\u0010(R\u001b\u0010,\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010\u0017\u001a\u0004\b+\u0010\u0019R\u001b\u00101\u001a\u00020-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010\u0017\u001a\u0004\b/\u00100R\u0016\u00104\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u001d\u0010\u0005\u001a\u0004\u0018\u00010\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u0010\u0017\u001a\u0004\b6\u00107R\u001b\u0010;\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b8\u0010\u0017\u001a\u0004\b9\u0010:R\u001d\u0010?\u001a\u0004\u0018\u00010<8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b3\u0010\u0017\u001a\u0004\b=\u0010>¨\u0006B"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/webview/WebViewActivity;", "LI8/q0;", "<init>", "()V", "", "url", "", "Y4", "(Ljava/lang/String;)Z", "Landroid/os/Bundle;", "savedInstanceState", "Lza/G;", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "onStop", "finish", "onDestroy", "Landroid/view/View;", "V2", "()Landroid/view/View;", "Landroid/widget/RelativeLayout;", "F", "Lza/k;", "O4", "()Landroid/widget/RelativeLayout;", "container", "Ljp/tokyodisneyresort/portalapp/ui/common/OlcToolbar;", "G", "T4", "()Ljp/tokyodisneyresort/portalapp/ui/common/OlcToolbar;", "toolbar", "Landroid/widget/ProgressBar;", "H", "R4", "()Landroid/widget/ProgressBar;", "progressBar", "Landroid/webkit/WebView;", "I", "W4", "()Landroid/webkit/WebView;", "webView", "J", "P4", "errorContent", "Landroid/widget/Button;", "V", "S4", "()Landroid/widget/Button;", "retry", "W", "Z", "shouldShowErrorContent", "X", "V4", "()Ljava/lang/String;", "Y", "Q4", "()Z", "hideBackButton", "Lta/n;", "U4", "()Lta/n;", "transitionType", "i0", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class WebViewActivity extends q0 {

    /* JADX INFO: renamed from: i0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private boolean shouldShowErrorContent;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private final k container = C1287j.d(this, R.id.container);

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private final k toolbar = C1287j.d(this, R.id.toolbar);

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final k progressBar = C1287j.d(this, R.id.progress_bar);

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final k webView = C1287j.d(this, R.id.web_view);

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private final k errorContent = C1287j.d(this, R.id.error_content);

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    private final k retry = C1287j.d(this, R.id.retry);

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private final k url = l.a(new a() { // from class: wa.K1
        @Override // Ka.a
        public final Object invoke() {
            return WebViewActivity.j5(this.a);
        }
    });

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    private final k hideBackButton = l.a(new a() { // from class: wa.A1
        @Override // Ka.a
        public final Object invoke() {
            return Boolean.valueOf(WebViewActivity.X4(this.a));
        }
    });

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    private final k transitionType = l.a(new a() { // from class: wa.B1
        @Override // Ka.a
        public final Object invoke() {
            return WebViewActivity.i5(this.a);
        }
    });

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.webview.WebViewActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: WebViewActivity.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010¨\u0006\u0013"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/webview/WebViewActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "url", "", "hideBackButton", "Lta/n;", "transitionType", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Ljava/lang/String;ZLta/n;)Landroid/content/Intent;", "KEY_URL", "Ljava/lang/String;", "KEY_HIDE_BACK_BUTTON", "KEY_TRANSITION_TYPE", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public static /* synthetic */ Intent b(Companion companion, Context context, String str, boolean z, n nVar, int i, Object obj) {
            if ((i & 4) != 0) {
                z = false;
            }
            if ((i & 8) != 0) {
                nVar = null;
            }
            return companion.a(context, str, z, nVar);
        }

        public final Intent a(Context context, String url, boolean hideBackButton, n transitionType) {
            C1346t.f(context, "context");
            C1346t.f(url, "url");
            Intent intent = new Intent(context, (Class<?>) WebViewActivity.class);
            intent.putExtra("key_url", url);
            intent.putExtra("key_hide_back_button", hideBackButton);
            if (transitionType != null) {
                intent.putExtra("key_transition_type", transitionType);
            }
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            WebViewActivity.this.W4().reload();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            WebViewActivity.this.getOnBackPressedDispatcher().l();
        }
    }

    private final RelativeLayout O4() {
        return (RelativeLayout) this.container.getValue();
    }

    private final RelativeLayout P4() {
        return (RelativeLayout) this.errorContent.getValue();
    }

    private final boolean Q4() {
        return ((Boolean) this.hideBackButton.getValue()).booleanValue();
    }

    private final ProgressBar R4() {
        return (ProgressBar) this.progressBar.getValue();
    }

    private final Button S4() {
        return (Button) this.retry.getValue();
    }

    private final OlcToolbar T4() {
        return (OlcToolbar) this.toolbar.getValue();
    }

    private final n U4() {
        return (n) this.transitionType.getValue();
    }

    private final String V4() {
        return (String) this.url.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final WebView W4() {
        return (WebView) this.webView.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean X4(WebViewActivity webViewActivity) {
        return webViewActivity.getIntent().getBooleanExtra("key_hide_back_button", false);
    }

    private final boolean Y4(String url) {
        try {
            new URL(url);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Z4(WebViewActivity webViewActivity) {
        webViewActivity.shouldShowErrorContent = false;
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G a5(WebViewActivity webViewActivity) {
        webViewActivity.shouldShowErrorContent = true;
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G b5(WebViewActivity webViewActivity, WebView webView, String str) {
        webViewActivity.W4().setVisibility(webViewActivity.shouldShowErrorContent ? 8 : 0);
        webViewActivity.P4().setVisibility(webViewActivity.shouldShowErrorContent ? 0 : 8);
        OlcToolbar olcToolbarT4 = webViewActivity.T4();
        Drawable drawableF = null;
        if (webView.canGoBack() && !webViewActivity.shouldShowErrorContent) {
            drawableF = f.f(webView.getResources(), R.drawable.icon_back_01, (Resources.Theme) null);
        }
        olcToolbarT4.setNavigationIcon(drawableF);
        webViewActivity.o();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G c5(WebViewActivity webViewActivity, int i, int i2) {
        webViewActivity.R4().setVisibility(i < i2 ? 0 : 8);
        webViewActivity.R4().setProgress(i);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G d5(WebViewActivity webViewActivity, String title) {
        C1346t.f(title, "title");
        OlcToolbar olcToolbarT4 = webViewActivity.T4();
        if (webViewActivity.shouldShowErrorContent) {
            title = webViewActivity.getString(R.string.label_error);
        }
        olcToolbarT4.setTitle(title);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean e5(WebViewActivity webViewActivity, MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.close) {
            return false;
        }
        webViewActivity.finish();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G f5(WebViewActivity webViewActivity, Y.a build) {
        C1346t.f(build, "$this$build");
        build.f(webViewActivity.getString(R.string.label_web_view_url_not_found_error));
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G g5(WebViewActivity webViewActivity) {
        webViewActivity.finish();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G h5(WebViewActivity webViewActivity, B addCallback) {
        C1346t.f(addCallback, "$this$addCallback");
        if (webViewActivity.W4().canGoBack()) {
            webViewActivity.W4().goBack();
        } else {
            webViewActivity.finish();
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final n i5(WebViewActivity webViewActivity) {
        Serializable serializableExtra = webViewActivity.getIntent().getSerializableExtra("key_transition_type");
        if (serializableExtra instanceof n) {
            return (n) serializableExtra;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final String j5(WebViewActivity webViewActivity) {
        return webViewActivity.getIntent().getStringExtra("key_url");
    }

    @Override // I8.q0
    public View V2() {
        return O4();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super/*android.app.Activity*/.finish();
        n nVarU4 = U4();
        if (nVarU4 != null) {
            nVarU4.a(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // I8.q0
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        androidx.databinding.f.g(this, R.layout.activity_web_view);
        n nVarU4 = U4();
        if (nVarU4 != null) {
            nVarU4.c(this);
        }
        Uri uri = Uri.parse(V4());
        C1346t.c(uri);
        String strB = l1.b(uri);
        t1.b(W4());
        final WebView webViewW4 = W4();
        D d = new D();
        d.D(l1.k(uri));
        d.C(l1.g(uri));
        d.A(new a() { // from class: wa.z1
            @Override // Ka.a
            public final Object invoke() {
                return WebViewActivity.Z4(this.a);
            }
        });
        d.u(new a() { // from class: wa.C1
            @Override // Ka.a
            public final Object invoke() {
                return WebViewActivity.a5(this.a);
            }
        });
        d.v(new Ka.l() { // from class: wa.D1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return WebViewActivity.b5(this.a, webViewW4, (String) obj);
            }
        });
        webViewW4.setWebViewClient(d);
        C1682t c1682t = new C1682t();
        c1682t.l(new p() { // from class: wa.E1
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return WebViewActivity.c5(this.a, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
            }
        });
        c1682t.m(new Ka.l() { // from class: wa.F1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return WebViewActivity.d5(this.a, (String) obj);
            }
        });
        webViewW4.setWebChromeClient(c1682t);
        if (Q4()) {
            T4().setNavigationIcon(null);
        }
        T4().setNavigationOnClickListener(new c());
        T4().x(R.menu.toolbar_close_button_right);
        T4().setOnMenuItemClickListener(new Toolbar.h() { // from class: wa.G1
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return WebViewActivity.e5(this.a, menuItem);
            }
        });
        S4().setOnClickListener(new b());
        if (strB.length() == 0) {
            Y yB = Y.INSTANCE.b(new Ka.l() { // from class: wa.H1
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return WebViewActivity.f5(this.a, (Y.a) obj);
                }
            });
            yB.g0(new a() { // from class: wa.I1
                @Override // Ka.a
                public final Object invoke() {
                    return WebViewActivity.g5(this.a);
                }
            });
            yB.N(getSupportFragmentManager(), "OlcBlurDialogFragment");
        } else if (Y4(strB)) {
            W4().loadUrl(strB);
            X2().S1(V4());
            x4(this);
        } else {
            t1.d(W4(), strB, null, 2, null);
            x4(this);
        }
        androidx.activity.D.b(getOnBackPressedDispatcher(), (m) null, false, new Ka.l() { // from class: wa.J1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return WebViewActivity.h5(this.a, (B) obj);
            }
        }, 3, (Object) null);
    }

    protected void onDestroy() {
        t1.a(W4());
        super.onDestroy();
    }

    @Override // I8.q0
    protected void onStart() {
        super.onStart();
        y4();
    }

    protected void onStop() {
        super.onStop();
        A4();
    }
}
