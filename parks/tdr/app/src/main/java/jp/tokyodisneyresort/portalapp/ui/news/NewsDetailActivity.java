package jp.tokyodisneyresort.portalapp.ui.news;

import B8.b;
import I8.q0;
import Ka.p;
import U7.C1960z0;
import U7.t1;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.f;
import java.util.Date;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.realm.NewsRealmObject;
import jp.tokyodisneyresort.portalapp.flux.stores.NewsDetailScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.news.NewsDetailActivity;
import jp.tokyodisneyresort.portalapp.utils.M;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p066w8.d;
import p068wa.C1682t;
import p070x8.S2;
import p075y9.O;
import p079za.G;
import p079za.k;
import p079za.l;
import x7.X;

/* JADX INFO: compiled from: NewsDetailActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 ;2\u00020\u0001:\u0001<B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000f\u0010\u0003J\u0011\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001c\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\"\u0010$\u001a\u00020\u001d8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010,\u001a\u00020%8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u00104\u001a\u00020-8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u0010:\u001a\u0002078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b8\u00109¨\u0006="}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/news/NewsDetailActivity;", "LI8/q0;", "<init>", "()V", "", "hasError", "Lza/G;", "T4", "(Z)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "onStop", "onDestroy", "Landroid/view/View;", "V2", "()Landroid/view/View;", "Lx7/X;", "F", "Lx7/X;", "binding", "", "G", "Lza/k;", "K4", "()J", "newsId", "Lw8/d;", "H", "Lw8/d;", "J4", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/NewsDetailScreenStore;", "I", "Ljp/tokyodisneyresort/portalapp/flux/stores/NewsDetailScreenStore;", "L4", "()Ljp/tokyodisneyresort/portalapp/flux/stores/NewsDetailScreenStore;", "setStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/NewsDetailScreenStore;)V", "store", "Lx8/S2;", "J", "Lx8/S2;", "I4", "()Lx8/S2;", "setActionCreator", "(Lx8/S2;)V", "actionCreator", "V", "Z", "Landroid/webkit/WebView;", "W", "Landroid/webkit/WebView;", "webView", "X", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class NewsDetailActivity extends q0 {

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private X binding;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private final k newsId = l.a(new Ka.a() { // from class: y9.x
        @Override // Ka.a
        public final Object invoke() {
            return Long.valueOf(NewsDetailActivity.M4(this.a));
        }
    });

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    @o7.a
    public d dispatcher;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    @o7.a
    public NewsDetailScreenStore store;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    @o7.a
    public S2 actionCreator;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    private boolean hasError;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private WebView webView;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.news.NewsDetailActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: NewsDetailActivity.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/news/NewsDetailActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "newsId", "Landroid/content/Intent;", "a", "(Landroid/content/Context;J)Landroid/content/Intent;", "", "KEY_NEWS_ID", "Ljava/lang/String;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public final Intent a(Context context, long newsId) {
            C1346t.f(context, "context");
            Intent intent = new Intent(context, (Class<?>) NewsDetailActivity.class);
            intent.putExtra("key_news_id", newsId);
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
            NewsDetailActivity.this.getOnBackPressedDispatcher().l();
        }
    }

    private final long K4() {
        return ((Number) this.newsId.getValue()).longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final long M4(NewsDetailActivity newsDetailActivity) {
        return newsDetailActivity.getIntent().getLongExtra("key_news_id", -1L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G N4(NewsDetailActivity newsDetailActivity, B8.b it) {
        C1346t.f(it, "it");
        X x = newsDetailActivity.binding;
        if (x == null) {
            C1346t.w("binding");
            x = null;
        }
        ProgressBar progressBar = x.A;
        C1346t.e(progressBar, "progressBar");
        progressBar.setVisibility(8);
        newsDetailActivity.T4(true);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G O4(final NewsDetailActivity newsDetailActivity) {
        X x = newsDetailActivity.binding;
        X x2 = null;
        if (x == null) {
            C1346t.w("binding");
            x = null;
        }
        x.D.setTitle(newsDetailActivity.getString(R.string.label_error));
        newsDetailActivity.hasError = true;
        X x3 = newsDetailActivity.binding;
        if (x3 == null) {
            C1346t.w("binding");
            x3 = null;
        }
        x3.x.setErrorMessageRes(R.string.label_news_error_message);
        X x4 = newsDetailActivity.binding;
        if (x4 == null) {
            C1346t.w("binding");
        } else {
            x2 = x4;
        }
        x2.x.setRetryClickListener(new Ka.a() { // from class: y9.D
            @Override // Ka.a
            public final Object invoke() {
                return NewsDetailActivity.P4(this.a);
            }
        });
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G P4(NewsDetailActivity newsDetailActivity) {
        X x = newsDetailActivity.binding;
        WebView webView = null;
        if (x == null) {
            C1346t.w("binding");
            x = null;
        }
        x.D.setTitle("");
        NewsRealmObject newsRealmObject = (NewsRealmObject) newsDetailActivity.L4().C().e();
        if (newsRealmObject != null) {
            X x2 = newsDetailActivity.binding;
            if (x2 == null) {
                C1346t.w("binding");
                x2 = null;
            }
            x2.C.setText(newsRealmObject.getTitle());
            X x3 = newsDetailActivity.binding;
            if (x3 == null) {
                C1346t.w("binding");
                x3 = null;
            }
            TextView textView = x3.B;
            Date dateDn = newsRealmObject.dn();
            String string = newsDetailActivity.getString(R.string.label_date_format_1);
            C1346t.e(string, "getString(...)");
            textView.setText(M.a(dateDn, string));
            WebView webView2 = newsDetailActivity.webView;
            if (webView2 == null) {
                C1346t.w("webView");
            } else {
                webView = webView2;
            }
            webView.loadUrl(newsRealmObject.bn());
        } else {
            d.c(newsDetailActivity.J4(), new ActionCreate[]{newsDetailActivity.I4().b(newsDetailActivity.K4())}, null, null, 6, null);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Q4(NewsDetailActivity newsDetailActivity) {
        newsDetailActivity.T4(newsDetailActivity.hasError);
        newsDetailActivity.hasError = false;
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G R4(NewsDetailActivity newsDetailActivity, int i, int i2) {
        X x = newsDetailActivity.binding;
        X x2 = null;
        if (x == null) {
            C1346t.w("binding");
            x = null;
        }
        ProgressBar progressBar = x.A;
        C1346t.e(progressBar, "progressBar");
        progressBar.setVisibility(i < i2 ? 0 : 8);
        X x3 = newsDetailActivity.binding;
        if (x3 == null) {
            C1346t.w("binding");
        } else {
            x2 = x3;
        }
        x2.A.setProgress(i);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G S4(NewsDetailActivity newsDetailActivity, NewsRealmObject it) {
        C1346t.f(it, "it");
        X x = newsDetailActivity.binding;
        WebView webView = null;
        if (x == null) {
            C1346t.w("binding");
            x = null;
        }
        x.C.setText(it.getTitle());
        X x2 = newsDetailActivity.binding;
        if (x2 == null) {
            C1346t.w("binding");
            x2 = null;
        }
        TextView textView = x2.B;
        Date dateDn = it.dn();
        String string = newsDetailActivity.getString(R.string.label_date_format_1);
        C1346t.e(string, "getString(...)");
        textView.setText(M.a(dateDn, string));
        newsDetailActivity.hasError = false;
        X x3 = newsDetailActivity.binding;
        if (x3 == null) {
            C1346t.w("binding");
            x3 = null;
        }
        x3.z.removeAllViews();
        WebView webView2 = newsDetailActivity.webView;
        if (webView2 == null) {
            C1346t.w("webView");
            webView2 = null;
        }
        webView2.loadUrl(it.bn());
        X x4 = newsDetailActivity.binding;
        if (x4 == null) {
            C1346t.w("binding");
            x4 = null;
        }
        LinearLayout linearLayout = x4.z;
        WebView webView3 = newsDetailActivity.webView;
        if (webView3 == null) {
            C1346t.w("webView");
        } else {
            webView = webView3;
        }
        linearLayout.addView(webView);
        return G.a;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void T4(boolean hasError) {
        X x = this.binding;
        X x2 = null;
        if (x == null) {
            C1346t.w("binding");
            x = null;
        }
        ConstraintLayout errorWebView = x.x;
        C1346t.e(errorWebView, "errorWebView");
        errorWebView.setVisibility(hasError ? 0 : 8);
        X x3 = this.binding;
        if (x3 == null) {
            C1346t.w("binding");
        } else {
            x2 = x3;
        }
        NestedScrollView newsContainer = x2.y;
        C1346t.e(newsContainer, "newsContainer");
        newsContainer.setVisibility(hasError ? 8 : 0);
    }

    public final S2 I4() {
        S2 s2 = this.actionCreator;
        if (s2 != null) {
            return s2;
        }
        C1346t.w("actionCreator");
        return null;
    }

    public final d J4() {
        d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    public final NewsDetailScreenStore L4() {
        NewsDetailScreenStore newsDetailScreenStore = this.store;
        if (newsDetailScreenStore != null) {
            return newsDetailScreenStore;
        }
        C1346t.w("store");
        return null;
    }

    @Override // I8.q0
    public View V2() {
        X x = this.binding;
        if (x == null) {
            C1346t.w("binding");
            x = null;
        }
        return x.w;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // I8.q0
    protected void onCreate(Bundle savedInstanceState) {
        d7.a.a(this);
        super.onCreate(savedInstanceState);
        X xG = f.g(this, R.layout.activity_news_detail);
        this.binding = xG;
        if (xG == null) {
            C1346t.w("binding");
            xG = null;
        }
        OlcToolbar toolbar = xG.D;
        C1346t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new b());
        X2().w1("Notice_Detail");
        w7.d.a.k(this, w7.b.x0);
    }

    protected void onDestroy() {
        WebView webView = this.webView;
        if (webView == null) {
            C1346t.w("webView");
            webView = null;
        }
        t1.a(webView);
        super.onDestroy();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // I8.q0
    protected void onStart() {
        super.onStart();
        y4();
        O o = new O();
        o.g(new Ka.a() { // from class: y9.y
            @Override // Ka.a
            public final Object invoke() {
                return NewsDetailActivity.O4(this.a);
            }
        });
        o.h(new Ka.a() { // from class: y9.z
            @Override // Ka.a
            public final Object invoke() {
                return NewsDetailActivity.Q4(this.a);
            }
        });
        C1682t c1682t = new C1682t();
        c1682t.l(new p() { // from class: y9.A
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return NewsDetailActivity.R4(this.a, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
            }
        });
        WebView webView = new WebView(this);
        t1.b(webView);
        t1.e(webView, R.dimen.webview_font_size);
        webView.setWebViewClient(o);
        webView.setWebChromeClient(c1682t);
        this.webView = webView;
        C1960z0.z(L4().C(), this, new Ka.l() { // from class: y9.B
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return NewsDetailActivity.S4(this.a, (NewsRealmObject) obj);
            }
        });
        C1960z0.z(L4().a(), this, new Ka.l() { // from class: y9.C
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return NewsDetailActivity.N4(this.a, (b) obj);
            }
        });
        d.c(J4(), new ActionCreate[]{I4().b(K4())}, null, null, 6, null);
    }

    protected void onStop() {
        super.onStop();
        A4();
    }
}
