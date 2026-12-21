package jp.tokyodisneyresort.portalapp.ui.news;

import A8.b;
import H8.p0;
import Ka.p;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.f;
import java.util.Date;
import jp.tokyodisneyresort.portalapp.R$dimen;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.realm.NewsRealmObject;
import jp.tokyodisneyresort.portalapp.flux.stores.NewsDetailScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.common.OlcWebViewErrorView;
import jp.tokyodisneyresort.portalapp.ui.news.NewsDetailActivity;
import jp.tokyodisneyresort.portalapp.utils.O;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p246sa.n;
import p256t7.X;
import p283v8.ActionCreate;
import p283v8.d;
import p285va.C5399t;
import p296w8.C5590s3;
import p310x9.T;
import p311xa.A0;
import p311xa.v1;
import p337za.G;
import p337za.k;
import p337za.l;

/* JADX INFO: compiled from: NewsDetailActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 A2\u00020\u0001:\u0001BB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0003J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001d\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\"\u0010%\u001a\u00020\u001e8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010-\u001a\u00020&8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u00105\u001a\u00020.8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010;\u001a\u0002088\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b9\u0010:R\u001d\u0010@\u001a\u0004\u0018\u00010<8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b=\u0010\u001a\u001a\u0004\b>\u0010?¨\u0006C"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/news/NewsDetailActivity;", "LH8/p0;", "<init>", "()V", "", "hasError", "Lza/G;", "T4", "(Z)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "onStop", "onDestroy", "finish", "Landroid/view/View;", "U2", "()Landroid/view/View;", "Lt7/X;", "E", "Lt7/X;", "binding", "", "F", "Lza/k;", "J4", "()J", "newsId", "Lv8/d;", "G", "Lv8/d;", "I4", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/NewsDetailScreenStore;", "H", "Ljp/tokyodisneyresort/portalapp/flux/stores/NewsDetailScreenStore;", "K4", "()Ljp/tokyodisneyresort/portalapp/flux/stores/NewsDetailScreenStore;", "setStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/NewsDetailScreenStore;)V", "store", "Lw8/s3;", "I", "Lw8/s3;", "H4", "()Lw8/s3;", "setActionCreator", "(Lw8/s3;)V", "actionCreator", "J", "Z", "Landroid/webkit/WebView;", "V", "Landroid/webkit/WebView;", "webView", "Lsa/n;", "W", "L4", "()Lsa/n;", "transitionType", "X", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NewsDetailActivity extends p0 {

    /* JADX INFO: renamed from: X, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private X binding;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public d dispatcher;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public NewsDetailScreenStore store;

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public C5590s3 actionCreator;

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
    private boolean hasError;

    /* JADX INFO: renamed from: V, reason: collision with root package name and from kotlin metadata */
    private WebView webView;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    private final k newsId = l.a(new Ka.a() { // from class: x9.z
        @Override // Ka.a
        public final Object invoke() {
            return Long.valueOf(NewsDetailActivity.M4(this.f60517a));
        }
    });

    /* JADX INFO: renamed from: W, reason: collision with root package name and from kotlin metadata */
    private final k transitionType = l.a(new Ka.a() { // from class: x9.A
        @Override // Ka.a
        public final Object invoke() {
            return NewsDetailActivity.U4(this.f60464a);
        }
    });

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.news.NewsDetailActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: NewsDetailActivity.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/news/NewsDetailActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "newsId", "Landroid/content/Intent;", "a", "(Landroid/content/Context;J)Landroid/content/Intent;", "", "KEY_NEWS_ID", "Ljava/lang/String;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public final Intent a(Context context, long newsId) {
            C4448t.f(context, "context");
            Intent intent = new Intent(context, (Class<?>) NewsDetailActivity.class);
            intent.putExtra("key_news_id", newsId);
            intent.putExtra("key_transition_type", n.e.f51692b);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            NewsDetailActivity.this.getOnBackPressedDispatcher().l();
        }
    }

    private final long J4() {
        return ((Number) this.newsId.getValue()).longValue();
    }

    private final n L4() {
        return (n) this.transitionType.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long M4(NewsDetailActivity newsDetailActivity) {
        return newsDetailActivity.getIntent().getLongExtra("key_news_id", -1L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G N4(NewsDetailActivity newsDetailActivity, NewsRealmObject it) {
        C4448t.f(it, "it");
        X x10 = newsDetailActivity.binding;
        WebView webView = null;
        if (x10 == null) {
            C4448t.w("binding");
            x10 = null;
        }
        x10.f52993C.setText(it.getTitle());
        X x11 = newsDetailActivity.binding;
        if (x11 == null) {
            C4448t.w("binding");
            x11 = null;
        }
        TextView textView = x11.f52992B;
        Date dateJn = it.Jn();
        String string = newsDetailActivity.getString(R$string.label_date_format_1);
        C4448t.e(string, "getString(...)");
        textView.setText(O.a(dateJn, string));
        newsDetailActivity.hasError = false;
        X x12 = newsDetailActivity.binding;
        if (x12 == null) {
            C4448t.w("binding");
            x12 = null;
        }
        x12.f52998z.removeAllViews();
        WebView webView2 = newsDetailActivity.webView;
        if (webView2 == null) {
            C4448t.w("webView");
            webView2 = null;
        }
        webView2.loadUrl(it.Hn());
        X x13 = newsDetailActivity.binding;
        if (x13 == null) {
            C4448t.w("binding");
            x13 = null;
        }
        LinearLayout linearLayout = x13.f52998z;
        WebView webView3 = newsDetailActivity.webView;
        if (webView3 == null) {
            C4448t.w("webView");
        } else {
            webView = webView3;
        }
        linearLayout.addView(webView);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G O4(NewsDetailActivity newsDetailActivity, A8.b it) {
        C4448t.f(it, "it");
        X x10 = newsDetailActivity.binding;
        if (x10 == null) {
            C4448t.w("binding");
            x10 = null;
        }
        ProgressBar progressBar = x10.f52991A;
        C4448t.e(progressBar, "progressBar");
        progressBar.setVisibility(8);
        newsDetailActivity.T4(true);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G P4(final NewsDetailActivity newsDetailActivity) {
        X x10 = newsDetailActivity.binding;
        X x11 = null;
        if (x10 == null) {
            C4448t.w("binding");
            x10 = null;
        }
        x10.f52994D.setTitle(newsDetailActivity.getString(R$string.label_error));
        newsDetailActivity.hasError = true;
        X x12 = newsDetailActivity.binding;
        if (x12 == null) {
            C4448t.w("binding");
            x12 = null;
        }
        x12.f52996x.setErrorMessageRes(R$string.label_news_error_message);
        X x13 = newsDetailActivity.binding;
        if (x13 == null) {
            C4448t.w("binding");
        } else {
            x11 = x13;
        }
        x11.f52996x.setRetryClickListener(new Ka.a() { // from class: x9.G
            @Override // Ka.a
            public final Object invoke() {
                return NewsDetailActivity.Q4(this.f60470a);
            }
        });
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Q4(NewsDetailActivity newsDetailActivity) {
        X x10 = newsDetailActivity.binding;
        WebView webView = null;
        if (x10 == null) {
            C4448t.w("binding");
            x10 = null;
        }
        x10.f52994D.setTitle("");
        NewsRealmObject newsRealmObjectE = newsDetailActivity.K4().C().e();
        if (newsRealmObjectE != null) {
            X x11 = newsDetailActivity.binding;
            if (x11 == null) {
                C4448t.w("binding");
                x11 = null;
            }
            x11.f52993C.setText(newsRealmObjectE.getTitle());
            X x12 = newsDetailActivity.binding;
            if (x12 == null) {
                C4448t.w("binding");
                x12 = null;
            }
            TextView textView = x12.f52992B;
            Date dateJn = newsRealmObjectE.Jn();
            String string = newsDetailActivity.getString(R$string.label_date_format_1);
            C4448t.e(string, "getString(...)");
            textView.setText(O.a(dateJn, string));
            WebView webView2 = newsDetailActivity.webView;
            if (webView2 == null) {
                C4448t.w("webView");
            } else {
                webView = webView2;
            }
            webView.loadUrl(newsRealmObjectE.Hn());
        } else {
            d.c(newsDetailActivity.I4(), new ActionCreate[]{newsDetailActivity.H4().b(newsDetailActivity.J4())}, null, null, 6, null);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G R4(NewsDetailActivity newsDetailActivity) {
        newsDetailActivity.T4(newsDetailActivity.hasError);
        newsDetailActivity.hasError = false;
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G S4(NewsDetailActivity newsDetailActivity, int i10, int i11) {
        X x10 = newsDetailActivity.binding;
        X x11 = null;
        if (x10 == null) {
            C4448t.w("binding");
            x10 = null;
        }
        ProgressBar progressBar = x10.f52991A;
        C4448t.e(progressBar, "progressBar");
        progressBar.setVisibility(i10 < i11 ? 0 : 8);
        X x12 = newsDetailActivity.binding;
        if (x12 == null) {
            C4448t.w("binding");
        } else {
            x11 = x12;
        }
        x11.f52991A.setProgress(i10);
        return G.f62060a;
    }

    private final void T4(boolean hasError) {
        X x10 = this.binding;
        X x11 = null;
        if (x10 == null) {
            C4448t.w("binding");
            x10 = null;
        }
        OlcWebViewErrorView errorWebView = x10.f52996x;
        C4448t.e(errorWebView, "errorWebView");
        errorWebView.setVisibility(hasError ? 0 : 8);
        X x12 = this.binding;
        if (x12 == null) {
            C4448t.w("binding");
        } else {
            x11 = x12;
        }
        NestedScrollView newsContainer = x11.f52997y;
        C4448t.e(newsContainer, "newsContainer");
        newsContainer.setVisibility(hasError ? 8 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n U4(NewsDetailActivity newsDetailActivity) {
        Object serializableExtra;
        Intent intent = newsDetailActivity.getIntent();
        C4448t.e(intent, "getIntent(...)");
        if (Build.VERSION.SDK_INT >= 33) {
            serializableExtra = intent.getSerializableExtra("key_transition_type", n.class);
        } else {
            Object serializableExtra2 = intent.getSerializableExtra("key_transition_type");
            if (!(serializableExtra2 instanceof n)) {
                serializableExtra2 = null;
            }
            serializableExtra = (n) serializableExtra2;
        }
        return (n) serializableExtra;
    }

    public final C5590s3 H4() {
        C5590s3 c5590s3 = this.actionCreator;
        if (c5590s3 != null) {
            return c5590s3;
        }
        C4448t.w("actionCreator");
        return null;
    }

    public final d I4() {
        d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    public final NewsDetailScreenStore K4() {
        NewsDetailScreenStore newsDetailScreenStore = this.store;
        if (newsDetailScreenStore != null) {
            return newsDetailScreenStore;
        }
        C4448t.w("store");
        return null;
    }

    @Override // H8.p0
    public View U2() {
        X x10 = this.binding;
        if (x10 == null) {
            C4448t.w("binding");
            x10 = null;
        }
        return x10.f52995w;
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        n nVarL4 = L4();
        if (nVarL4 != null) {
            nVarL4.a(this);
        }
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, androidx.view.ComponentActivity, androidx.core.app.e, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        Z6.a.a(this);
        super.onCreate(savedInstanceState);
        X x10 = (X) f.g(this, R$layout.activity_news_detail);
        this.binding = x10;
        if (x10 == null) {
            C4448t.w("binding");
            x10 = null;
        }
        OlcToolbar toolbar = x10.f52994D;
        C4448t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new b());
        W2().w1("Notice_Detail", String.valueOf(J4()));
        C4877d.f51552a.k(this, EnumC4875b.USER_NEWS_DETAIL);
        n nVarL4 = L4();
        if (nVarL4 != null) {
            nVarL4.c(this);
        }
    }

    @Override // androidx.appcompat.app.c, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onDestroy() {
        WebView webView = this.webView;
        if (webView == null) {
            C4448t.w("webView");
            webView = null;
        }
        v1.a(webView);
        super.onDestroy();
    }

    @Override // H8.p0, androidx.appcompat.app.c, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onStart() {
        super.onStart();
        w4();
        T t10 = new T();
        t10.g(new Ka.a() { // from class: x9.B
            @Override // Ka.a
            public final Object invoke() {
                return NewsDetailActivity.P4(this.f60465a);
            }
        });
        t10.h(new Ka.a() { // from class: x9.C
            @Override // Ka.a
            public final Object invoke() {
                return NewsDetailActivity.R4(this.f60466a);
            }
        });
        C5399t c5399t = new C5399t();
        c5399t.l(new p() { // from class: x9.D
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return NewsDetailActivity.S4(this.f60467a, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
            }
        });
        WebView webView = new WebView(this);
        v1.b(webView);
        v1.e(webView, R$dimen.webview_font_size);
        webView.setWebViewClient(t10);
        webView.setWebChromeClient(c5399t);
        this.webView = webView;
        A0.z(K4().C(), this, new Ka.l() { // from class: x9.E
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return NewsDetailActivity.N4(this.f60468a, (NewsRealmObject) obj);
            }
        });
        A0.z(K4().a(), this, new Ka.l() { // from class: x9.F
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return NewsDetailActivity.O4(this.f60469a, (b) obj);
            }
        });
        d.c(I4(), new ActionCreate[]{H4().b(J4())}, null, null, 6, null);
    }

    @Override // androidx.appcompat.app.c, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onStop() {
        super.onStop();
        y4();
    }
}
