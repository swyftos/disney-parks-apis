package jp.tokyodisneyresort.portalapp.ui.premieraccess;

import D7.PremierAccessAuthorizeResponseV4;
import Ka.l;
import Ka.p;
import Ua.C1878d;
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
import androidx.fragment.app.ActivityC2321u;
import androidx.p013lifecycle.InterfaceC2340m;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$menu;
import jp.tokyodisneyresort.portalapp.flux.stores.PremierAccessScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.premieraccess.PremierAccessAuthorizeFragment;
import jp.tokyodisneyresort.portalapp.utils.I0;
import kotlin.C1653a;
import kotlin.m;
import p088g8.PremierAccessOffer;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p256t7.AbstractC5123z4;
import p283v8.ActionCreate;
import p285va.C5399t;
import p285va.D;
import p296w8.O3;
import p311xa.A0;
import p311xa.H;
import p311xa.v1;
import p337za.G;

/* JADX INFO: compiled from: PremierAccessAuthorizeFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 42\u00020\u00012\u00020\u0002:\u00015B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0004J-\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R(\u0010#\u001a\u00020\u001b8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b\u001c\u0010\u001d\u0012\u0004\b\"\u0010\u0004\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010+\u001a\u00020$8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u00103\u001a\u00020,8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102¨\u00066"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/premieraccess/PremierAccessAuthorizeFragment;", "La7/b;", "Ljp/tokyodisneyresort/portalapp/ui/premieraccess/a;", "<init>", "()V", "LD7/y;", "response", "Lza/G;", "F", "(LD7/y;)V", "L", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lt7/z4;", "b", "Lt7/z4;", "binding", "Lv8/d;", "c", "Lv8/d;", "D", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "getDispatcher$annotations", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;", "d", "Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;", "E", "()Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;)V", "sharedStore", "Lw8/O3;", "e", "Lw8/O3;", "C", "()Lw8/O3;", "setActionCreator", "(Lw8/O3;)V", "actionCreator", "f", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PremierAccessAuthorizeFragment extends p008a7.b implements a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private AbstractC5123z4 binding;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public p283v8.d dispatcher;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public PremierAccessScreenStore sharedStore;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public O3 actionCreator;

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PremierAccessAuthorizeFragment.this.L();
        }
    }

    private final void F(PremierAccessAuthorizeResponseV4 response) {
        String responseContents = response.getResponseContents();
        final String successUrl = response.getSuccessUrl();
        final String errorUrl = response.getErrorUrl();
        PremierAccessOffer premierAccessOfferE = E().F1().e();
        AbstractC5123z4 abstractC5123z4 = null;
        if ((premierAccessOfferE != null ? premierAccessOfferE.getOfferId() : null) == null || responseContents == null) {
            return;
        }
        AbstractC5123z4 abstractC5123z5 = this.binding;
        if (abstractC5123z5 == null) {
            C4448t.w("binding");
        } else {
            abstractC5123z4 = abstractC5123z5;
        }
        final WebView webView = abstractC5123z4.f54426y;
        webView.getSettings().setJavaScriptEnabled(true);
        D d10 = new D();
        d10.y(new l() { // from class: ha.j
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(PremierAccessAuthorizeFragment.G(successUrl, this, errorUrl, (Uri) obj));
            }
        });
        d10.v(new l() { // from class: ha.k
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessAuthorizeFragment.H(this.f34229a, webView, (String) obj);
            }
        });
        webView.setWebViewClient(d10);
        C5399t c5399t = new C5399t();
        c5399t.l(new p() { // from class: ha.l
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return PremierAccessAuthorizeFragment.I(this.f34232a, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
            }
        });
        c5399t.m(new l() { // from class: ha.m
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessAuthorizeFragment.J(this.f34236a, (String) obj);
            }
        });
        webView.setWebChromeClient(c5399t);
        C4448t.e(webView, "apply(...)");
        v1.c(webView, responseContents, "utf-8");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean G(String str, PremierAccessAuthorizeFragment premierAccessAuthorizeFragment, String str2, Uri uri) throws UnsupportedEncodingException {
        m mVarA;
        C4448t.f(uri, "uri");
        if (str != null) {
            String string = uri.toString();
            C4448t.e(string, "toString(...)");
            if (s.N(string, str, false, 2, null)) {
                String string2 = uri.toString();
                C4448t.e(string2, "toString(...)");
                p283v8.d.c(premierAccessAuthorizeFragment.D(), new ActionCreate[]{premierAccessAuthorizeFragment.C().m0(s.Q0(string2, str, ""))}, null, null, 6, null);
                ActivityC2321u activity = premierAccessAuthorizeFragment.getActivity();
                if (activity != null && (mVarA = C1653a.a(activity, R$id.nav_host_fragment)) != null) {
                    mVarA.U(R$id.premierAccessConfirmFragment, false);
                }
                return true;
            }
        }
        if (str2 != null) {
            String string3 = uri.toString();
            C4448t.e(string3, "toString(...)");
            if (s.N(string3, str2, false, 2, null)) {
                String string4 = uri.toString();
                C4448t.e(string4, "toString(...)");
                String strDecode = URLDecoder.decode(s.Q0(string4, str2, ""), C1878d.UTF_8.name());
                p283v8.d dVarD = premierAccessAuthorizeFragment.D();
                O3 o3C = premierAccessAuthorizeFragment.C();
                C4448t.c(strDecode);
                p283v8.d.c(dVarD, new ActionCreate[]{o3C.l0(strDecode)}, null, null, 6, null);
                ActivityC2321u activityC2321uRequireActivity = premierAccessAuthorizeFragment.requireActivity();
                C4448t.e(activityC2321uRequireActivity, "requireActivity(...)");
                C1653a.a(activityC2321uRequireActivity, R$id.nav_host_fragment).U(R$id.premierAccessConfirmFragment, false);
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G H(PremierAccessAuthorizeFragment premierAccessAuthorizeFragment, WebView webView, String str) {
        AbstractC5123z4 abstractC5123z4 = premierAccessAuthorizeFragment.binding;
        if (abstractC5123z4 == null) {
            C4448t.w("binding");
            abstractC5123z4 = null;
        }
        abstractC5123z4.f54425x.setNavigationIcon(webView.canGoBack() ? androidx.core.content.a.e(webView.getContext(), R$drawable.icon_back_01) : null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G I(PremierAccessAuthorizeFragment premierAccessAuthorizeFragment, int i10, int i11) {
        AbstractC5123z4 abstractC5123z4 = premierAccessAuthorizeFragment.binding;
        AbstractC5123z4 abstractC5123z5 = null;
        if (abstractC5123z4 == null) {
            C4448t.w("binding");
            abstractC5123z4 = null;
        }
        ProgressBar progressBar = abstractC5123z4.f54424w;
        C4448t.e(progressBar, "progressBar");
        progressBar.setVisibility(i10 < 100 ? 0 : 8);
        AbstractC5123z4 abstractC5123z6 = premierAccessAuthorizeFragment.binding;
        if (abstractC5123z6 == null) {
            C4448t.w("binding");
        } else {
            abstractC5123z5 = abstractC5123z6;
        }
        abstractC5123z5.f54424w.setProgress(i10);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G J(PremierAccessAuthorizeFragment premierAccessAuthorizeFragment, String title) {
        C4448t.f(title, "title");
        AbstractC5123z4 abstractC5123z4 = premierAccessAuthorizeFragment.binding;
        if (abstractC5123z4 == null) {
            C4448t.w("binding");
            abstractC5123z4 = null;
        }
        abstractC5123z4.f54425x.setTitle(title);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void L() {
        AbstractC5123z4 abstractC5123z4 = this.binding;
        AbstractC5123z4 abstractC5123z5 = null;
        if (abstractC5123z4 == null) {
            C4448t.w("binding");
            abstractC5123z4 = null;
        }
        if (!abstractC5123z4.f54426y.canGoBack()) {
            K(O1.d.a(this), C(), E(), D(), R$id.premierAccessAuthorizeFragment);
            return;
        }
        AbstractC5123z4 abstractC5123z6 = this.binding;
        if (abstractC5123z6 == null) {
            C4448t.w("binding");
        } else {
            abstractC5123z5 = abstractC5123z6;
        }
        abstractC5123z5.f54426y.goBack();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean M(PremierAccessAuthorizeFragment premierAccessAuthorizeFragment, MenuItem menuItem) {
        if (menuItem.getItemId() != R$id.close) {
            return false;
        }
        O1.d.a(premierAccessAuthorizeFragment).R();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G N(PremierAccessAuthorizeFragment premierAccessAuthorizeFragment) {
        premierAccessAuthorizeFragment.L();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G O(PremierAccessAuthorizeFragment premierAccessAuthorizeFragment, PremierAccessAuthorizeResponseV4 premierAccessAuthorizeResponseV4) {
        p283v8.d.c(premierAccessAuthorizeFragment.D(), new ActionCreate[]{premierAccessAuthorizeFragment.C().S()}, null, null, 6, null);
        C4448t.c(premierAccessAuthorizeResponseV4);
        premierAccessAuthorizeFragment.F(premierAccessAuthorizeResponseV4);
        return G.f62060a;
    }

    public final O3 C() {
        O3 o10 = this.actionCreator;
        if (o10 != null) {
            return o10;
        }
        C4448t.w("actionCreator");
        return null;
    }

    public final p283v8.d D() {
        p283v8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    public final PremierAccessScreenStore E() {
        PremierAccessScreenStore premierAccessScreenStore = this.sharedStore;
        if (premierAccessScreenStore != null) {
            return premierAccessScreenStore;
        }
        C4448t.w("sharedStore");
        return null;
    }

    public void K(m mVar, O3 o10, PremierAccessScreenStore premierAccessScreenStore, p283v8.d dVar, int i10) {
        a.C0422a.a(this, mVar, o10, premierAccessScreenStore, dVar, i10);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C4448t.f(inflater, "inflater");
        AbstractC5123z4 abstractC5123z4D = AbstractC5123z4.D(inflater, container, false);
        this.binding = abstractC5123z4D;
        AbstractC5123z4 abstractC5123z4 = null;
        if (abstractC5123z4D == null) {
            C4448t.w("binding");
            abstractC5123z4D = null;
        }
        OlcToolbar toolbar = abstractC5123z4D.f54425x;
        C4448t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new b());
        AbstractC5123z4 abstractC5123z5 = this.binding;
        if (abstractC5123z5 == null) {
            C4448t.w("binding");
            abstractC5123z5 = null;
        }
        abstractC5123z5.f54425x.x(R$menu.toolbar_close_button_right);
        AbstractC5123z4 abstractC5123z6 = this.binding;
        if (abstractC5123z6 == null) {
            C4448t.w("binding");
            abstractC5123z6 = null;
        }
        abstractC5123z6.f54425x.setOnMenuItemClickListener(new Toolbar.h() { // from class: ha.i
            @Override // androidx.appcompat.widget.Toolbar.h
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return PremierAccessAuthorizeFragment.M(this.f34220a, menuItem);
            }
        });
        AbstractC5123z4 abstractC5123z7 = this.binding;
        if (abstractC5123z7 == null) {
            C4448t.w("binding");
        } else {
            abstractC5123z4 = abstractC5123z7;
        }
        return abstractC5123z4.o();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        C4448t.f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        H.a(this, new Ka.a() { // from class: ha.g
            @Override // Ka.a
            public final Object invoke() {
                return PremierAccessAuthorizeFragment.N(this.f34213a);
            }
        });
        I0<PremierAccessAuthorizeResponseV4> i0Z1 = E().z1();
        InterfaceC2340m viewLifecycleOwner = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        A0.z(i0Z1, viewLifecycleOwner, new l() { // from class: ha.h
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessAuthorizeFragment.O(this.f34216a, (PremierAccessAuthorizeResponseV4) obj);
            }
        });
    }
}
