package p039n9;

import Ka.a;
import U7.y0;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.o;
import com.github.mmin18.widget.RealtimeBlurView;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.ui.common.LinkTextView;
import jp.tokyodisneyresort.portalapp.ui.webview.WebViewActivity;
import n0.e0;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;
import x7.T3;

/* JADX INFO: renamed from: n9.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BeforeLoginDialogFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001dB\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R(\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u0006¨\u0006\u001e"}, d2 = {"Ln9/e;", "Landroidx/fragment/app/o;", "Lkotlin/Function0;", "Lza/G;", "onAgreedListener", "<init>", "(LKa/a;)V", "Landroid/view/View;", "V", "()Landroid/view/View;", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "C", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "onStart", "()V", "q", "LKa/a;", "Lx7/T3;", "r", "Lx7/T3;", "binding", "s", "a0", "()LKa/a;", "c0", "onCloseListener", "t", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1423e extends o {

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final a<G> onAgreedListener;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private T3 binding;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private a<G> onCloseListener;

    /* JADX INFO: renamed from: n9.e$b */
    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            C1423e.this.a0().invoke();
            C1423e.this.w();
        }
    }

    /* JADX INFO: renamed from: n9.e$c */
    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            C1423e.this.a0().invoke();
            C1423e.this.w();
        }
    }

    /* JADX INFO: renamed from: n9.e$d */
    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            C1423e.this.onAgreedListener.invoke();
            C1423e.this.w();
        }
    }

    public C1423e(a<G> onAgreedListener) {
        C1346t.f(onAgreedListener, "onAgreedListener");
        this.onAgreedListener = onAgreedListener;
        this.onCloseListener = new a() { // from class: n9.a
            @Override // Ka.a
            public final Object invoke() {
                return C1423e.b0();
            }
        };
    }

    private final View V() {
        this.binding = T3.D(getLayoutInflater());
        J(true);
        T3 t3 = this.binding;
        ViewDataBinding viewDataBinding = null;
        if (t3 == null) {
            C1346t.w("binding");
            t3 = null;
        }
        LinkTextView linkTextView = t3.z;
        linkTextView.v();
        linkTextView.s(R.string.label_dialog_register_term, R.color.b3, false, new a() { // from class: n9.b
            @Override // Ka.a
            public final Object invoke() {
                return C1423e.X(this.a);
            }
        });
        linkTextView.s(R.string.label_dialog_register_policy, R.color.b3, false, new a() { // from class: n9.c
            @Override // Ka.a
            public final Object invoke() {
                return C1423e.Y(this.a);
            }
        });
        linkTextView.s(R.string.label_faq_login_link, R.color.b3, false, new a() { // from class: n9.d
            @Override // Ka.a
            public final Object invoke() {
                return C1423e.Z(this.a);
            }
        });
        T3 t4 = this.binding;
        if (t4 == null) {
            C1346t.w("binding");
            t4 = null;
        }
        RealtimeBlurView container = t4.y;
        C1346t.e(container, "container");
        container.setOnClickListener(new b());
        T3 t5 = this.binding;
        if (t5 == null) {
            C1346t.w("binding");
            t5 = null;
        }
        AppCompatImageView closeImage = t5.x;
        C1346t.e(closeImage, "closeImage");
        closeImage.setOnClickListener(new c());
        T3 t6 = this.binding;
        if (t6 == null) {
            C1346t.w("binding");
            t6 = null;
        }
        Button agreeRegisterButton = t6.w;
        C1346t.e(agreeRegisterButton, "agreeRegisterButton");
        agreeRegisterButton.setOnClickListener(new d());
        ViewDataBinding viewDataBinding2 = this.binding;
        if (viewDataBinding2 == null) {
            C1346t.w("binding");
        } else {
            viewDataBinding = viewDataBinding2;
        }
        View viewO = viewDataBinding.o();
        C1346t.e(viewO, "getRoot(...)");
        return viewO;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G X(C1423e c1423e) {
        WebViewActivity.Companion companion = WebViewActivity.INSTANCE;
        Context contextRequireContext = c1423e.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        c1423e.startActivity(WebViewActivity.Companion.b(companion, contextRequireContext, y0.a(O7.y0.t), false, null, 12, null));
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Y(C1423e c1423e) {
        WebViewActivity.Companion companion = WebViewActivity.INSTANCE;
        Context contextRequireContext = c1423e.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        c1423e.startActivity(WebViewActivity.Companion.b(companion, contextRequireContext, y0.a(O7.y0.r), false, null, 12, null));
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Z(C1423e c1423e) {
        WebViewActivity.Companion companion = WebViewActivity.INSTANCE;
        Context contextRequireContext = c1423e.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        c1423e.startActivity(WebViewActivity.Companion.b(companion, contextRequireContext, y0.a(O7.y0.k), false, null, 12, null));
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G b0() {
        return G.a;
    }

    public Dialog C(Bundle savedInstanceState) {
        Dialog dialog = new Dialog(requireContext());
        dialog.setContentView(V());
        Window window = dialog.getWindow();
        if (window != null) {
            e0.b(window, false);
        }
        return dialog;
    }

    public final a<G> a0() {
        return this.onCloseListener;
    }

    public final void c0(a<G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.onCloseListener = aVar;
    }

    public void onStart() {
        Window window;
        super.onStart();
        Dialog dialogA = A();
        if (dialogA == null || (window = dialogA.getWindow()) == null) {
            return;
        }
        window.setLayout(-1, -1);
        window.setBackgroundDrawable(new ColorDrawable(0));
        window.clearFlags(2);
    }
}
