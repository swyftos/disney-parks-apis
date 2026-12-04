package I9;

import U7.t1;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.webkit.WebView;
import androidx.constraintlayout.widget.ConstraintLayout;
import jp.tokyodisneyresort.portalapp.R;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p068wa.C1682t;
import p075y9.O;
import p079za.G;
import x7.d2;

/* JADX INFO: compiled from: OnlineCheckInGuideView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001bB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\fH\u0014¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, d2 = {"LI9/l;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "url", "Lza/G;", "P", "(Ljava/lang/String;)V", "K", "onDetachedFromWindow", "()V", "Lx7/d2;", "y", "Lx7/d2;", "binding", "", "z", "Z", "shouldShowErrorView", "A", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class l extends ConstraintLayout {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final d2 binding;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private boolean shouldShowErrorView;

    /* JADX INFO: renamed from: I9.l$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: OnlineCheckInGuideView.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"LI9/l$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "url", "LI9/l;", "a", "(Landroid/content/Context;Ljava/lang/String;)LI9/l;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public final l a(Context context, String url) {
            C1346t.f(context, "context");
            C1346t.f(url, "url");
            l lVar = new l(context, null, 0, 6, null);
            lVar.K(url);
            return lVar;
        }

        private Companion() {
        }
    }

    public /* synthetic */ l(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G L(final l lVar, final String str) {
        lVar.shouldShowErrorView = true;
        lVar.binding.w.setRetryClickListener(new Ka.a() { // from class: I9.k
            @Override // Ka.a
            public final Object invoke() {
                return l.M(this.a, str);
            }
        });
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G M(l lVar, String str) {
        lVar.P(str);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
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
    public static final G N(l lVar) {
        ConstraintLayout errorWebView = lVar.binding.w;
        C1346t.e(errorWebView, "errorWebView");
        errorWebView.setVisibility(lVar.shouldShowErrorView ? 0 : 8);
        lVar.shouldShowErrorView = false;
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean O(View view) {
        return true;
    }

    private final void P(String url) {
        this.shouldShowErrorView = false;
        this.binding.x.loadUrl(url);
    }

    public final void K(final String url) {
        C1346t.f(url, "url");
        O o = new O();
        o.g(new Ka.a() { // from class: I9.h
            @Override // Ka.a
            public final Object invoke() {
                return l.L(this.a, url);
            }
        });
        o.h(new Ka.a() { // from class: I9.i
            @Override // Ka.a
            public final Object invoke() {
                return l.N(this.a);
            }
        });
        WebView webView = this.binding.x;
        C1346t.c(webView);
        t1.b(webView);
        t1.e(webView, R.dimen.webview_font_size);
        webView.setWebViewClient(o);
        webView.setWebChromeClient(new C1682t());
        webView.setOnLongClickListener(new View.OnLongClickListener() { // from class: I9.j
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return l.O(view);
            }
        });
        webView.setLongClickable(false);
        P(url);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onDetachedFromWindow() {
        super/*android.view.View*/.onDetachedFromWindow();
        WebView webView = this.binding.x;
        C1346t.e(webView, "webView");
        t1.a(webView);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public l(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        this.binding = androidx.databinding.f.e(LayoutInflater.from(context), R.layout.custom_online_check_in_guide, this, true);
    }
}
