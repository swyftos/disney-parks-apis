package jp.tokyodisneyresort.portalapp.ui.webview;

import I8.q0;
import Ka.a;
import Ka.p;
import U7.l1;
import U7.q1;
import U7.t1;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.webkit.ValueCallback;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import androidx.activity.B;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.u;
import androidx.lifecycle.m;
import b0.f;
import com.disney.id.android.P;
import com.disney.id.android.Q;
import com.disney.id.android.Token;
import com.disney.id.android.TokenCallbackData;
import com.disney.id.android.UpdateProfileCallbackData;
import java.io.Serializable;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.webview.BrazeWebViewActivity;
import jp.tokyodisneyresort.portalapp.utils.InterfaceC1284h0;
import jp.tokyodisneyresort.portalapp.utils.Z;
import jp.tokyodisneyresort.portalapp.utils.l0;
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
import x7.e;

/* JADX INFO: compiled from: BrazeWebViewActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 -2\u00020\u00012\u00020\u00022\u00020\u0003:\u0002.\u0012B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\u0005J\u0019\u0010\u000f\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0011\u0010\u0005J\u000f\u0010\u0012\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0005J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001a\u0010\u0019R\u001d\u0010\u001f\u001a\u0004\u0018\u00010\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001d\u0010$\u001a\u0004\u0018\u00010 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u001c\u001a\u0004\b\"\u0010#R\u0016\u0010(\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010,\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006/"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/webview/BrazeWebViewActivity;", "LI8/q0;", "Ljp/tokyodisneyresort/portalapp/ui/webview/BrazeWebView$a;", "Ljp/tokyodisneyresort/portalapp/utils/h0;", "<init>", "()V", "", "swId", "accessToken", "Lza/G;", "N4", "(Ljava/lang/String;Ljava/lang/String;)V", "T4", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "finish", "a", "Landroid/view/View;", "V2", "()Landroid/view/View;", "Lcom/disney/id/android/TokenCallbackData;", "data", "j", "(Lcom/disney/id/android/TokenCallbackData;)V", "N0", "F", "Lza/k;", "S4", "()Ljava/lang/String;", "url", "Lta/n;", "G", "R4", "()Lta/n;", "transitionType", "Lx7/e;", "H", "Lx7/e;", "binding", "", "I", "Z", "shouldShowErrorContent", "J", "b", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class BrazeWebViewActivity extends q0 implements BrazeWebView.a, InterfaceC1284h0 {

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private final k url = l.a(new a() { // from class: wa.f
        @Override // Ka.a
        public final Object invoke() {
            return BrazeWebViewActivity.e5(this.a);
        }
    });

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private final k transitionType = l.a(new a() { // from class: wa.g
        @Override // Ka.a
        public final Object invoke() {
            return BrazeWebViewActivity.d5(this.a);
        }
    });

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private e binding;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private boolean shouldShowErrorContent;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.webview.BrazeWebViewActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: BrazeWebViewActivity.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000e¨\u0006\u0011"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/webview/BrazeWebViewActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "url", "Lta/n;", "transitionType", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Ljava/lang/String;Lta/n;)Landroid/content/Intent;", "KEY_SITE_ID", "Ljava/lang/String;", "KEY_TRANSITION_TYPE", "ERROR_TAG_DISPATCH_REQUEST_ACCESS_TOKEN_AND_SWID", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public static /* synthetic */ Intent b(Companion companion, Context context, String str, n nVar, int i, Object obj) {
            if ((i & 4) != 0) {
                nVar = n.c.b;
            }
            return companion.a(context, str, nVar);
        }

        public final Intent a(Context context, String url, n transitionType) {
            C1346t.f(context, "context");
            C1346t.f(url, "url");
            C1346t.f(transitionType, "transitionType");
            Intent intent = new Intent(context, (Class<?>) BrazeWebViewActivity.class);
            intent.putExtra("key_site_id", url);
            intent.putExtra("key_transition_type", transitionType);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: BrazeWebViewActivity.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/webview/BrazeWebViewActivity$b;", "Lcom/disney/id/android/Q;", "<init>", "(Ljp/tokyodisneyresort/portalapp/ui/webview/BrazeWebViewActivity;)V", "Lcom/disney/id/android/P;", "state", "Lza/G;", "a", "(Lcom/disney/id/android/P;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public final class b implements Q {
        public b() {
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public void a(P state) {
            C1346t.f(state, "state");
            if (state == P.d || state == P.a) {
                u uVar = BrazeWebViewActivity.this;
                FragmentManager supportFragmentManager = uVar.getSupportFragmentManager();
                C1346t.e(supportFragmentManager, "getSupportFragmentManager(...)");
                uVar.c5(uVar, supportFragmentManager);
            }
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            BrazeWebViewActivity.this.getOnBackPressedDispatcher().l();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ BrazeWebViewActivity b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements Ka.l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ d b;

            public a(View view, d dVar) {
                this.a = view;
                this.b = dVar;
            }

            public final void a(Long l) {
                this.a.setOnClickListener(this.b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l) {
                a(l);
                return G.a;
            }
        }

        public d(View view, BrazeWebViewActivity brazeWebViewActivity) {
            this.a = view;
            this.b = brazeWebViewActivity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            e eVar = null;
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            e eVar2 = this.b.binding;
            if (eVar2 == null) {
                C1346t.w("binding");
            } else {
                eVar = eVar2;
            }
            eVar.z.reload();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void N4(String swId, String accessToken) {
        final String string = (accessToken == null || accessToken.length() == 0 || swId == null || swId.length() == 0) ? getString(R.string.api_callback_on_request_access_token_failed) : getString(R.string.api_callback_on_request_access_token_succeeded, swId, accessToken);
        C1346t.c(string);
        e eVar = this.binding;
        if (eVar == null) {
            C1346t.w("binding");
            eVar = null;
        }
        eVar.z.post(new Runnable() { // from class: wa.n
            @Override // java.lang.Runnable
            public final void run() {
                BrazeWebViewActivity.P4(this.a, string);
            }
        });
    }

    static /* synthetic */ void O4(BrazeWebViewActivity brazeWebViewActivity, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        brazeWebViewActivity.N4(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P4(BrazeWebViewActivity brazeWebViewActivity, String str) {
        e eVar = brazeWebViewActivity.binding;
        if (eVar == null) {
            C1346t.w("binding");
            eVar = null;
        }
        eVar.z.evaluateJavascript(str, new ValueCallback() { // from class: wa.e
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                BrazeWebViewActivity.Q4((String) obj);
            }
        });
    }

    private final n R4() {
        return (n) this.transitionType.getValue();
    }

    private final String S4() {
        return (String) this.url.getValue();
    }

    private final void T4() {
        e eVar = this.binding;
        e eVar2 = null;
        if (eVar == null) {
            C1346t.w("binding");
            eVar = null;
        }
        BrazeWebView webView = eVar.z;
        C1346t.e(webView, "webView");
        t1.b(webView);
        e eVar3 = this.binding;
        if (eVar3 == null) {
            C1346t.w("binding");
            eVar3 = null;
        }
        final BrazeWebView brazeWebView = eVar3.z;
        brazeWebView.setListener(this);
        D d2 = new D();
        d2.A(new a() { // from class: wa.i
            @Override // Ka.a
            public final Object invoke() {
                return BrazeWebViewActivity.U4(this.a);
            }
        });
        d2.u(new a() { // from class: wa.j
            @Override // Ka.a
            public final Object invoke() {
                return BrazeWebViewActivity.V4(this.a);
            }
        });
        d2.v(new Ka.l() { // from class: wa.k
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return BrazeWebViewActivity.W4(this.a, brazeWebView, (String) obj);
            }
        });
        brazeWebView.setWebViewClient(d2);
        C1682t c1682t = new C1682t();
        c1682t.l(new p() { // from class: wa.l
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return BrazeWebViewActivity.X4(this.a, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
            }
        });
        brazeWebView.setWebChromeClient(c1682t);
        String strS4 = S4();
        if (strS4 != null) {
            Uri uri = Uri.parse(strS4);
            C1346t.c(uri);
            String strB = l1.b(uri);
            e eVar4 = this.binding;
            if (eVar4 == null) {
                C1346t.w("binding");
                eVar4 = null;
            }
            eVar4.z.loadUrl(strB);
        }
        e eVar5 = this.binding;
        if (eVar5 == null) {
            C1346t.w("binding");
            eVar5 = null;
        }
        OlcToolbar toolbar = eVar5.y;
        C1346t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new c());
        e eVar6 = this.binding;
        if (eVar6 == null) {
            C1346t.w("binding");
            eVar6 = null;
        }
        eVar6.y.x(R.menu.toolbar_close_button_right);
        e eVar7 = this.binding;
        if (eVar7 == null) {
            C1346t.w("binding");
            eVar7 = null;
        }
        eVar7.y.setOnMenuItemClickListener(new Toolbar.h() { // from class: wa.m
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return BrazeWebViewActivity.Y4(this.a, menuItem);
            }
        });
        e eVar8 = this.binding;
        if (eVar8 == null) {
            C1346t.w("binding");
        } else {
            eVar2 = eVar8;
        }
        Button retry = eVar2.w.d;
        C1346t.e(retry, "retry");
        retry.setOnClickListener(new d(retry, this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G U4(BrazeWebViewActivity brazeWebViewActivity) {
        brazeWebViewActivity.shouldShowErrorContent = false;
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G V4(BrazeWebViewActivity brazeWebViewActivity) {
        brazeWebViewActivity.shouldShowErrorContent = true;
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G W4(BrazeWebViewActivity brazeWebViewActivity, BrazeWebView brazeWebView, String str) {
        e eVar = brazeWebViewActivity.binding;
        if (eVar == null) {
            C1346t.w("binding");
            eVar = null;
        }
        eVar.x.setProgress(0);
        e eVar2 = brazeWebViewActivity.binding;
        if (eVar2 == null) {
            C1346t.w("binding");
            eVar2 = null;
        }
        ProgressBar progressBar = eVar2.x;
        C1346t.e(progressBar, "progressBar");
        progressBar.setVisibility(8);
        e eVar3 = brazeWebViewActivity.binding;
        if (eVar3 == null) {
            C1346t.w("binding");
            eVar3 = null;
        }
        BrazeWebView webView = eVar3.z;
        C1346t.e(webView, "webView");
        webView.setVisibility(!brazeWebViewActivity.shouldShowErrorContent ? 0 : 8);
        e eVar4 = brazeWebViewActivity.binding;
        if (eVar4 == null) {
            C1346t.w("binding");
            eVar4 = null;
        }
        RelativeLayout relativeLayoutB = eVar4.w.b();
        C1346t.e(relativeLayoutB, "getRoot(...)");
        relativeLayoutB.setVisibility(brazeWebViewActivity.shouldShowErrorContent ? 0 : 8);
        e eVar5 = brazeWebViewActivity.binding;
        if (eVar5 == null) {
            C1346t.w("binding");
            eVar5 = null;
        }
        eVar5.y.setNavigationIcon(brazeWebView.canGoBack() ? f.f(brazeWebView.getResources(), R.drawable.icon_back_01, (Resources.Theme) null) : null);
        brazeWebViewActivity.o();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G X4(BrazeWebViewActivity brazeWebViewActivity, int i, int i2) {
        e eVar = brazeWebViewActivity.binding;
        e eVar2 = null;
        if (eVar == null) {
            C1346t.w("binding");
            eVar = null;
        }
        ProgressBar progressBar = eVar.x;
        C1346t.e(progressBar, "progressBar");
        progressBar.setVisibility(i < i2 ? 0 : 8);
        e eVar3 = brazeWebViewActivity.binding;
        if (eVar3 == null) {
            C1346t.w("binding");
        } else {
            eVar2 = eVar3;
        }
        eVar2.x.setProgress(i);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean Y4(BrazeWebViewActivity brazeWebViewActivity, MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.close) {
            return false;
        }
        brazeWebViewActivity.finish();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Z4(BrazeWebViewActivity brazeWebViewActivity, B addCallback) {
        C1346t.f(addCallback, "$this$addCallback");
        e eVar = brazeWebViewActivity.binding;
        e eVar2 = null;
        if (eVar == null) {
            C1346t.w("binding");
            eVar = null;
        }
        if (eVar.z.canGoBack()) {
            e eVar3 = brazeWebViewActivity.binding;
            if (eVar3 == null) {
                C1346t.w("binding");
            } else {
                eVar2 = eVar3;
            }
            eVar2.z.goBack();
        } else {
            brazeWebViewActivity.finish();
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G a5(BrazeWebViewActivity brazeWebViewActivity) {
        brazeWebViewActivity.b5();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final n d5(BrazeWebViewActivity brazeWebViewActivity) {
        Serializable serializableExtra = brazeWebViewActivity.getIntent().getSerializableExtra("key_transition_type");
        if (serializableExtra instanceof n) {
            return (n) serializableExtra;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final String e5(BrazeWebViewActivity brazeWebViewActivity) {
        return brazeWebViewActivity.getIntent().getStringExtra("key_site_id");
    }

    @Override // jp.tokyodisneyresort.portalapp.utils.InterfaceC1284h0
    public void N0(TokenCallbackData data) {
        C1346t.f(data, "data");
        O4(this, null, null, 3, null);
    }

    @Override // I8.q0
    public View V2() {
        ViewDataBinding viewDataBinding = this.binding;
        if (viewDataBinding == null) {
            C1346t.w("binding");
            viewDataBinding = null;
        }
        View viewO = viewDataBinding.o();
        C1346t.e(viewO, "getRoot(...)");
        return viewO;
    }

    @Override // jp.tokyodisneyresort.portalapp.utils.InterfaceC1284h0
    public void W(UpdateProfileCallbackData updateProfileCallbackData) {
        InterfaceC1284h0.b.d(this, updateProfileCallbackData);
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.webview.BrazeWebView.a
    public void a() {
        l0.a.b(new b(), new a() { // from class: wa.d
            @Override // Ka.a
            public final Object invoke() {
                return BrazeWebViewActivity.a5(this.a);
            }
        });
    }

    public void b5() {
        InterfaceC1284h0.b.g(this);
    }

    public void c5(Context context, FragmentManager fragmentManager) {
        InterfaceC1284h0.b.h(this, context, fragmentManager);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super/*android.app.Activity*/.finish();
        n nVarR4 = R4();
        if (nVarR4 != null) {
            nVarR4.a(this);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.utils.InterfaceC1284h0
    public void j(TokenCallbackData data) {
        C1346t.f(data, "data");
        Token token = data.getToken();
        String swid = token != null ? token.getSwid() : null;
        Token token2 = data.getToken();
        N4(swid, token2 != null ? token2.getAccessToken() : null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // I8.q0
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.binding = androidx.databinding.f.g(this, R.layout.activity_braze_web_view);
        n nVarR4 = R4();
        if (nVarR4 != null) {
            nVarR4.c(this);
        }
        T4();
        androidx.activity.D.b(getOnBackPressedDispatcher(), (m) null, false, new Ka.l() { // from class: wa.h
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return BrazeWebViewActivity.Z4(this.a, (B) obj);
            }
        }, 3, (Object) null);
    }

    @Override // jp.tokyodisneyresort.portalapp.utils.InterfaceC1284h0
    public void t0(UpdateProfileCallbackData updateProfileCallbackData) {
        InterfaceC1284h0.b.f(this, updateProfileCallbackData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q4(String str) {
    }
}
