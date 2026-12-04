package jp.tokyodisneyresort.portalapp.ui.phototutorial;

import I8.q0;
import Ka.a;
import Ka.l;
import L8.Y;
import U7.l1;
import U7.t1;
import U7.y0;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.activity.B;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.f;
import androidx.lifecycle.m;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.ui.phototutorial.PhotoTutorialActivity;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p068wa.C1682t;
import p068wa.D;
import p079za.G;
import w7.d;
import x7.n0;

/* JADX INFO: compiled from: PhotoTutorialActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 \u00172\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000b\u0010\u0003J\u0011\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0019"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/phototutorial/PhotoTutorialActivity;", "LI8/q0;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lza/G;", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "onStop", "onDestroy", "Landroid/view/View;", "V2", "()Landroid/view/View;", "Lx7/n0;", "F", "Lx7/n0;", "binding", "", "G", "Z", "shouldShowErrorContent", "H", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class PhotoTutorialActivity extends q0 {

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private n0 binding;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private boolean shouldShowErrorContent;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.phototutorial.PhotoTutorialActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PhotoTutorialActivity.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/phototutorial/PhotoTutorialActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "a", "(Landroid/content/Context;)Landroid/content/Intent;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public final Intent a(Context context) {
            C1346t.f(context, "context");
            return new Intent(context, (Class<?>) PhotoTutorialActivity.class);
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
            PhotoTutorialActivity.this.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G J4(PhotoTutorialActivity photoTutorialActivity) {
        photoTutorialActivity.finish();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G K4(B addCallback) {
        C1346t.f(addCallback, "$this$addCallback");
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G L4(PhotoTutorialActivity photoTutorialActivity) {
        photoTutorialActivity.shouldShowErrorContent = false;
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G M4(PhotoTutorialActivity photoTutorialActivity) {
        photoTutorialActivity.shouldShowErrorContent = true;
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
    public static final G N4(PhotoTutorialActivity photoTutorialActivity, String str) {
        n0 n0Var = photoTutorialActivity.binding;
        n0 n0Var2 = null;
        if (n0Var == null) {
            C1346t.w("binding");
            n0Var = null;
        }
        WebView webView = n0Var.A;
        C1346t.e(webView, "webView");
        webView.setVisibility(!photoTutorialActivity.shouldShowErrorContent ? 0 : 8);
        n0 n0Var3 = photoTutorialActivity.binding;
        if (n0Var3 == null) {
            C1346t.w("binding");
            n0Var3 = null;
        }
        RelativeLayout errorContent = n0Var3.y.b;
        C1346t.e(errorContent, "errorContent");
        errorContent.setVisibility(photoTutorialActivity.shouldShowErrorContent ? 0 : 8);
        n0 n0Var4 = photoTutorialActivity.binding;
        if (n0Var4 == null) {
            C1346t.w("binding");
            n0Var4 = null;
        }
        Toolbar toolbar = n0Var4.z;
        C1346t.e(toolbar, "toolbar");
        toolbar.setVisibility(photoTutorialActivity.shouldShowErrorContent ? 0 : 8);
        n0 n0Var5 = photoTutorialActivity.binding;
        if (n0Var5 == null) {
            C1346t.w("binding");
        } else {
            n0Var2 = n0Var5;
        }
        TextView buttonSkip = n0Var2.w;
        C1346t.e(buttonSkip, "buttonSkip");
        buttonSkip.setVisibility(photoTutorialActivity.shouldShowErrorContent ? 8 : 0);
        photoTutorialActivity.o();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G O4(PhotoTutorialActivity photoTutorialActivity, String title) {
        C1346t.f(title, "title");
        n0 n0Var = photoTutorialActivity.binding;
        if (n0Var == null) {
            C1346t.w("binding");
            n0Var = null;
        }
        n0Var.z.setTitle(title);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean P4(PhotoTutorialActivity photoTutorialActivity, MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.close) {
            return false;
        }
        photoTutorialActivity.finish();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G Q4(PhotoTutorialActivity photoTutorialActivity, Y.a build) {
        C1346t.f(build, "$this$build");
        build.f(photoTutorialActivity.getString(R.string.label_web_view_url_not_found_error));
        return G.a;
    }

    @Override // I8.q0
    public View V2() {
        n0 n0Var = this.binding;
        if (n0Var == null) {
            C1346t.w("binding");
            n0Var = null;
        }
        return n0Var.x;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // I8.q0
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.binding = f.g(this, R.layout.activity_photo_tutorial);
        Uri uri = Uri.parse(y0.a(O7.y0.B));
        C1346t.c(uri);
        String strB = l1.b(uri);
        n0 n0Var = this.binding;
        n0 n0Var2 = null;
        if (n0Var == null) {
            C1346t.w("binding");
            n0Var = null;
        }
        WebView webView = n0Var.A;
        C1346t.e(webView, "webView");
        t1.b(webView);
        n0 n0Var3 = this.binding;
        if (n0Var3 == null) {
            C1346t.w("binding");
            n0Var3 = null;
        }
        WebView webView2 = n0Var3.A;
        D d = new D();
        d.D(l1.k(uri));
        d.C(l1.g(uri));
        d.A(new a() { // from class: ha.a
            @Override // Ka.a
            public final Object invoke() {
                return PhotoTutorialActivity.L4(this.a);
            }
        });
        d.u(new a() { // from class: ha.b
            @Override // Ka.a
            public final Object invoke() {
                return PhotoTutorialActivity.M4(this.a);
            }
        });
        d.v(new l() { // from class: ha.c
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoTutorialActivity.N4(this.a, (String) obj);
            }
        });
        webView2.setWebViewClient(d);
        C1682t c1682t = new C1682t();
        c1682t.m(new l() { // from class: ha.d
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoTutorialActivity.O4(this.a, (String) obj);
            }
        });
        webView2.setWebChromeClient(c1682t);
        n0 n0Var4 = this.binding;
        if (n0Var4 == null) {
            C1346t.w("binding");
            n0Var4 = null;
        }
        TextView buttonSkip = n0Var4.w;
        C1346t.e(buttonSkip, "buttonSkip");
        buttonSkip.setOnClickListener(new b());
        n0 n0Var5 = this.binding;
        if (n0Var5 == null) {
            C1346t.w("binding");
            n0Var5 = null;
        }
        n0Var5.z.x(R.menu.toolbar_close_button_right);
        n0 n0Var6 = this.binding;
        if (n0Var6 == null) {
            C1346t.w("binding");
            n0Var6 = null;
        }
        n0Var6.z.setOnMenuItemClickListener(new Toolbar.h() { // from class: ha.e
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return PhotoTutorialActivity.P4(this.a, menuItem);
            }
        });
        if (strB.length() == 0) {
            Y yB = Y.INSTANCE.b(new l() { // from class: ha.f
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return PhotoTutorialActivity.Q4(this.a, (Y.a) obj);
                }
            });
            yB.g0(new a() { // from class: ha.g
                @Override // Ka.a
                public final Object invoke() {
                    return PhotoTutorialActivity.J4(this.a);
                }
            });
            yB.N(getSupportFragmentManager(), "OlcBlurDialogFragment");
        } else {
            n0 n0Var7 = this.binding;
            if (n0Var7 == null) {
                C1346t.w("binding");
            } else {
                n0Var2 = n0Var7;
            }
            n0Var2.A.loadUrl(strB);
            x4(this);
            X2().w1("Onlinephoto_Tutorial");
            d.a.k(this, w7.b.i1);
        }
        v7.f.a.m1(false);
        androidx.activity.D.b(getOnBackPressedDispatcher(), (m) null, false, new l() { // from class: ha.h
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoTutorialActivity.K4((B) obj);
            }
        }, 3, (Object) null);
    }

    protected void onDestroy() {
        n0 n0Var = this.binding;
        if (n0Var == null) {
            C1346t.w("binding");
            n0Var = null;
        }
        WebView webView = n0Var.A;
        C1346t.e(webView, "webView");
        t1.a(webView);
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
