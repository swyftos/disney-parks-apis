package jp.tokyodisneyresort.portalapp.ui.premieraccess;

import G7.y;
import Ka.l;
import Ka.p;
import U7.C1960z0;
import U7.t1;
import Ua.C0462d;
import Ua.s;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.ProgressBar;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.u;
import h8.m;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.flux.stores.PremierAccessScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.premieraccess.PremierAccessAuthorizeFragment;
import jp.tokyodisneyresort.portalapp.utils.G0;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p068wa.C1682t;
import p068wa.D;
import p070x8.C1802o3;
import p079za.G;
import x7.B4;

/* JADX INFO: compiled from: PremierAccessAuthorizeFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 42\u00020\u00012\u00020\u0002:\u00015B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0004J-\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R(\u0010#\u001a\u00020\u001b8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b\u001c\u0010\u001d\u0012\u0004\b\"\u0010\u0004\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010+\u001a\u00020$8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u00103\u001a\u00020,8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102¨\u00066"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/premieraccess/PremierAccessAuthorizeFragment;", "Le7/b;", "Ljp/tokyodisneyresort/portalapp/ui/premieraccess/a;", "<init>", "()V", "LG7/y;", "response", "Lza/G;", "G", "(LG7/y;)V", "N", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lx7/B4;", "b", "Lx7/B4;", "binding", "Lw8/d;", "c", "Lw8/d;", "D", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "getDispatcher$annotations", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;", "d", "Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;", "F", "()Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;)V", "sharedStore", "Lx8/o3;", "e", "Lx8/o3;", "C", "()Lx8/o3;", "setActionCreator", "(Lx8/o3;)V", "actionCreator", "f", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class PremierAccessAuthorizeFragment extends e7.b implements a {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private B4 binding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @o7.a
    public p066w8.d dispatcher;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @o7.a
    public PremierAccessScreenStore sharedStore;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @o7.a
    public C1802o3 actionCreator;

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PremierAccessAuthorizeFragment.this.N();
        }
    }

    private final void G(y response) {
        String strE = response.e();
        final String strF = response.f();
        final String strB = response.b();
        m mVar = (m) F().F1().e();
        B4 b4 = null;
        if ((mVar != null ? mVar.c() : null) == null || strE == null) {
            return;
        }
        B4 b5 = this.binding;
        if (b5 == null) {
            C1346t.w("binding");
        } else {
            b4 = b5;
        }
        final WebView webView = b4.y;
        webView.getSettings().setJavaScriptEnabled(true);
        D d = new D();
        d.y(new l() { // from class: ia.i
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(PremierAccessAuthorizeFragment.H(strF, this, strB, (Uri) obj));
            }
        });
        d.v(new l() { // from class: ia.j
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessAuthorizeFragment.J(this.a, webView, (String) obj);
            }
        });
        webView.setWebViewClient(d);
        C1682t c1682t = new C1682t();
        c1682t.l(new p() { // from class: ia.k
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return PremierAccessAuthorizeFragment.K(this.a, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
            }
        });
        c1682t.m(new l() { // from class: ia.l
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessAuthorizeFragment.L(this.a, (String) obj);
            }
        });
        webView.setWebChromeClient(c1682t);
        C1346t.e(webView, "apply(...)");
        t1.c(webView, strE, "utf-8");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean H(String str, PremierAccessAuthorizeFragment premierAccessAuthorizeFragment, String str2, Uri uri) throws UnsupportedEncodingException {
        O1.m mVarA;
        C1346t.f(uri, "uri");
        if (str != null) {
            String string = uri.toString();
            C1346t.e(string, "toString(...)");
            if (s.N(string, str, false, 2, null)) {
                String string2 = uri.toString();
                C1346t.e(string2, "toString(...)");
                p066w8.d.c(premierAccessAuthorizeFragment.D(), new ActionCreate[]{premierAccessAuthorizeFragment.C().n0(s.Q0(string2, str, ""))}, null, null, 6, null);
                u activity = premierAccessAuthorizeFragment.getActivity();
                if (activity != null && (mVarA = O1.a.a(activity, R.id.nav_host_fragment)) != null) {
                    mVarA.U(R.id.premierAccessConfirmFragment, false);
                }
                return true;
            }
        }
        if (str2 != null) {
            String string3 = uri.toString();
            C1346t.e(string3, "toString(...)");
            if (s.N(string3, str2, false, 2, null)) {
                String string4 = uri.toString();
                C1346t.e(string4, "toString(...)");
                String strDecode = URLDecoder.decode(s.Q0(string4, str2, ""), C0462d.UTF_8.name());
                p066w8.d dVarD = premierAccessAuthorizeFragment.D();
                C1802o3 c1802o3C = premierAccessAuthorizeFragment.C();
                C1346t.c(strDecode);
                p066w8.d.c(dVarD, new ActionCreate[]{c1802o3C.m0(strDecode)}, null, null, 6, null);
                u uVarRequireActivity = premierAccessAuthorizeFragment.requireActivity();
                C1346t.e(uVarRequireActivity, "requireActivity(...)");
                O1.a.a(uVarRequireActivity, R.id.nav_host_fragment).U(R.id.premierAccessConfirmFragment, false);
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G J(PremierAccessAuthorizeFragment premierAccessAuthorizeFragment, WebView webView, String str) {
        B4 b4 = premierAccessAuthorizeFragment.binding;
        if (b4 == null) {
            C1346t.w("binding");
            b4 = null;
        }
        b4.x.setNavigationIcon(webView.canGoBack() ? androidx.core.content.a.e(webView.getContext(), R.drawable.icon_back_01) : null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G K(PremierAccessAuthorizeFragment premierAccessAuthorizeFragment, int i, int i2) {
        B4 b4 = premierAccessAuthorizeFragment.binding;
        B4 b5 = null;
        if (b4 == null) {
            C1346t.w("binding");
            b4 = null;
        }
        ProgressBar progressBar = b4.w;
        C1346t.e(progressBar, "progressBar");
        progressBar.setVisibility(i < 100 ? 0 : 8);
        B4 b6 = premierAccessAuthorizeFragment.binding;
        if (b6 == null) {
            C1346t.w("binding");
        } else {
            b5 = b6;
        }
        b5.w.setProgress(i);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G L(PremierAccessAuthorizeFragment premierAccessAuthorizeFragment, String title) {
        C1346t.f(title, "title");
        B4 b4 = premierAccessAuthorizeFragment.binding;
        if (b4 == null) {
            C1346t.w("binding");
            b4 = null;
        }
        b4.x.setTitle(title);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void N() {
        B4 b4 = this.binding;
        B4 b5 = null;
        if (b4 == null) {
            C1346t.w("binding");
            b4 = null;
        }
        if (!b4.y.canGoBack()) {
            M(P1.d.a(this), C(), F(), D(), R.id.premierAccessAuthorizeFragment);
            return;
        }
        B4 b6 = this.binding;
        if (b6 == null) {
            C1346t.w("binding");
        } else {
            b5 = b6;
        }
        b5.y.goBack();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean O(PremierAccessAuthorizeFragment premierAccessAuthorizeFragment, MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.close) {
            return false;
        }
        P1.d.a(premierAccessAuthorizeFragment).R();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G P(PremierAccessAuthorizeFragment premierAccessAuthorizeFragment) {
        premierAccessAuthorizeFragment.N();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Q(PremierAccessAuthorizeFragment premierAccessAuthorizeFragment, y yVar) {
        p066w8.d.c(premierAccessAuthorizeFragment.D(), new ActionCreate[]{premierAccessAuthorizeFragment.C().T()}, null, null, 6, null);
        C1346t.c(yVar);
        premierAccessAuthorizeFragment.G(yVar);
        return G.a;
    }

    public final C1802o3 C() {
        C1802o3 c1802o3 = this.actionCreator;
        if (c1802o3 != null) {
            return c1802o3;
        }
        C1346t.w("actionCreator");
        return null;
    }

    public final p066w8.d D() {
        p066w8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    public final PremierAccessScreenStore F() {
        PremierAccessScreenStore premierAccessScreenStore = this.sharedStore;
        if (premierAccessScreenStore != null) {
            return premierAccessScreenStore;
        }
        C1346t.w("sharedStore");
        return null;
    }

    public void M(O1.m mVar, C1802o3 c1802o3, PremierAccessScreenStore premierAccessScreenStore, p066w8.d dVar, int i) {
        a.C0153a.a(this, mVar, c1802o3, premierAccessScreenStore, dVar, i);
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C1346t.f(inflater, "inflater");
        B4 b4D = B4.D(inflater, container, false);
        this.binding = b4D;
        ViewDataBinding viewDataBinding = null;
        if (b4D == null) {
            C1346t.w("binding");
            b4D = null;
        }
        OlcToolbar toolbar = b4D.x;
        C1346t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new b());
        B4 b4 = this.binding;
        if (b4 == null) {
            C1346t.w("binding");
            b4 = null;
        }
        b4.x.x(R.menu.toolbar_close_button_right);
        B4 b5 = this.binding;
        if (b5 == null) {
            C1346t.w("binding");
            b5 = null;
        }
        b5.x.setOnMenuItemClickListener(new Toolbar.h() { // from class: ia.h
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return PremierAccessAuthorizeFragment.O(this.a, menuItem);
            }
        });
        ViewDataBinding viewDataBinding2 = this.binding;
        if (viewDataBinding2 == null) {
            C1346t.w("binding");
        } else {
            viewDataBinding = viewDataBinding2;
        }
        return viewDataBinding.o();
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        C1346t.f(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        U7.G.a(this, new Ka.a() { // from class: ia.f
            @Override // Ka.a
            public final Object invoke() {
                return PremierAccessAuthorizeFragment.P(this.a);
            }
        });
        G0<y> g0Z1 = F().z1();
        androidx.lifecycle.m viewLifecycleOwner = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1960z0.z(g0Z1, viewLifecycleOwner, new l() { // from class: ia.g
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessAuthorizeFragment.Q(this.a, (y) obj);
            }
        });
    }
}
