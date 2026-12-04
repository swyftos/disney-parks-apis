package jp.tokyodisneyresort.portalapp.ui.photo.authorize;

import Ka.l;
import Ka.p;
import L8.Y;
import U7.C1946s;
import U7.C1960z0;
import U7.t1;
import Ua.s;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.ProgressBar;
import androidx.databinding.f;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m;
import java.util.Arrays;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderAuthorizeResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderRegistResponse;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoCareerCharSet;
import jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.photo.authorize.AuthorizeWebViewFragment;
import jp.tokyodisneyresort.portalapp.ui.photo.list.OrderCompleteFragmentArgs;
import jp.tokyodisneyresort.portalapp.utils.K;
import jp.tokyodisneyresort.portalapp.utils.L;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p066w8.d;
import p066w8.u;
import p068wa.C1682t;
import p068wa.D;
import p070x8.C1741h3;
import p079za.G;
import x7.B4;

/* JADX INFO: compiled from: AuthorizeWebViewFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 :2\u00020\u0001:\u0001;B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\u0003J-\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0018\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\"\u0010!\u001a\u00020\u001a8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010)\u001a\u00020\"8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u00101\u001a\u00020*8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u00109\u001a\u0002028\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108¨\u0006<"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/photo/authorize/AuthorizeWebViewFragment;", "Le7/b;", "<init>", "()V", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderAuthorizeResponse;", "orderAuthorizeResponse", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoCareerCharSet;", "careerCharSet", "Lza/G;", "L", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderAuthorizeResponse;Ljp/tokyodisneyresort/portalapp/domain/data/PhotoCareerCharSet;)V", "F", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "(Landroid/os/Bundle;)V", "Lx7/B4;", "b", "Lx7/B4;", "G", "()Lx7/B4;", "Y", "(Lx7/B4;)V", "binding", "Lw8/d;", "c", "Lw8/d;", "H", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "d", "Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "K", "()Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;)V", "sharedStore", "Lx8/h3;", "e", "Lx8/h3;", "J", "()Lx8/h3;", "setSharedActionCreator", "(Lx8/h3;)V", "sharedActionCreator", "f", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class AuthorizeWebViewFragment extends e7.b {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public B4 binding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @o7.a
    public d dispatcher;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @o7.a
    public PhotoScreenStore sharedStore;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @o7.a
    public C1741h3 sharedActionCreator;

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            AuthorizeWebViewFragment.this.F();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void F() {
        if (G().y.canGoBack()) {
            G().y.goBack();
        } else {
            P1.d.a(this).R();
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0022  */
    private final void L(PhotoOrderAuthorizeResponse orderAuthorizeResponse, PhotoCareerCharSet careerCharSet) {
        String strAn;
        String strBn = orderAuthorizeResponse.bn();
        final String strCn = orderAuthorizeResponse.cn();
        final String strAn2 = orderAuthorizeResponse.an();
        final String strZm = orderAuthorizeResponse.Zm();
        if (careerCharSet == null || (strAn = careerCharSet.an()) == null) {
            strAn = "utf-8";
        } else {
            if (s.i0(strAn)) {
                strAn = null;
            }
            if (strAn == null) {
                strAn = "utf-8";
            }
        }
        WebView webView = G().y;
        webView.getSettings().setJavaScriptEnabled(true);
        D d = new D();
        d.y(new l() { // from class: Q9.g
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(AuthorizeWebViewFragment.O(strCn, strAn2, strZm, this, (Uri) obj));
            }
        });
        webView.setWebViewClient(d);
        C1682t c1682t = new C1682t();
        c1682t.l(new p() { // from class: Q9.h
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return AuthorizeWebViewFragment.M(this.a, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
            }
        });
        c1682t.m(new l() { // from class: Q9.i
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return AuthorizeWebViewFragment.N(this.a, (String) obj);
            }
        });
        webView.setWebChromeClient(c1682t);
        C1346t.e(webView, "apply(...)");
        t1.c(webView, strBn, strAn);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G M(AuthorizeWebViewFragment authorizeWebViewFragment, int i, int i2) {
        ProgressBar progressBar = authorizeWebViewFragment.G().w;
        C1346t.e(progressBar, "progressBar");
        progressBar.setVisibility(i < i2 ? 0 : 8);
        authorizeWebViewFragment.G().w.setProgress(i);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G N(AuthorizeWebViewFragment authorizeWebViewFragment, String title) {
        C1346t.f(title, "title");
        authorizeWebViewFragment.G().x.setTitle(title);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean O(String str, String str2, String str3, AuthorizeWebViewFragment authorizeWebViewFragment, Uri it) {
        String strAn;
        C1346t.f(it, "it");
        String string = it.toString();
        if (!C1346t.a(string, str) && !C1346t.a(string, str2) && !C1346t.a(string, str3)) {
            return false;
        }
        PhotoOrderRegistResponse photoOrderRegistResponse = (PhotoOrderRegistResponse) authorizeWebViewFragment.K().c3().e();
        if (photoOrderRegistResponse == null || (strAn = photoOrderRegistResponse.an()) == null) {
            throw new IllegalStateException();
        }
        d.c(authorizeWebViewFragment.H(), new ActionCreate[]{authorizeWebViewFragment.J().R(strAn)}, u.FULL_SCREEN, null, 4, null);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G P(AuthorizeWebViewFragment authorizeWebViewFragment, PhotoOrderAuthorizeResponse authorizeResponse) {
        C1346t.f(authorizeResponse, "authorizeResponse");
        d.c(authorizeWebViewFragment.H(), new ActionCreate[]{authorizeWebViewFragment.J().s()}, null, null, 6, null);
        authorizeWebViewFragment.L(authorizeResponse, (PhotoCareerCharSet) authorizeWebViewFragment.K().D2().e());
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Q(AuthorizeWebViewFragment authorizeWebViewFragment, boolean z) {
        if (z) {
            AuthorizeWebViewFragmentArgs.Companion companion = AuthorizeWebViewFragmentArgs.INSTANCE;
            Bundle arguments = authorizeWebViewFragment.getArguments();
            C1346t.d(arguments, "null cannot be cast to non-null type android.os.Bundle");
            AuthorizeWebViewFragmentArgs authorizeWebViewFragmentArgsA = companion.a(arguments);
            P1.d.a(authorizeWebViewFragment).M(R.id.action_authorizeWebViewFragment_to_orderCompleteFragment, new OrderCompleteFragmentArgs(authorizeWebViewFragmentArgsA.getFromReorder(), authorizeWebViewFragmentArgsA.getFromOrderCompleteCdBuyButton(), false, 4, null).d());
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G R(final AuthorizeWebViewFragment authorizeWebViewFragment, final B8.b it) {
        C1346t.f(it, "it");
        if (C1946s.q0(it.getError()) || C1946s.o0(it.getError())) {
            Y.Companion companion = Y.INSTANCE;
            Throwable error = it.getError();
            Context contextRequireContext = authorizeWebViewFragment.requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            companion.d(C1946s.h(error, contextRequireContext, false, null, 6, null)).N(authorizeWebViewFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
        } else {
            Ka.a aVar = new Ka.a() { // from class: Q9.e
                @Override // Ka.a
                public final Object invoke() {
                    return AuthorizeWebViewFragment.S(this.a, it);
                }
            };
            Context contextRequireContext2 = authorizeWebViewFragment.requireContext();
            C1346t.e(contextRequireContext2, "requireContext(...)");
            K.s(contextRequireContext2, it.getError(), new Ka.a() { // from class: Q9.f
                @Override // Ka.a
                public final Object invoke() {
                    return AuthorizeWebViewFragment.V();
                }
            }, aVar, L.DIALOG, null, false, 96, null);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G S(AuthorizeWebViewFragment authorizeWebViewFragment, B8.b bVar) {
        d dVarH = authorizeWebViewFragment.H();
        ActionCreate[] actions = bVar.getActions();
        d.c(dVarH, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G V() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G X(AuthorizeWebViewFragment authorizeWebViewFragment) {
        authorizeWebViewFragment.F();
        return G.a;
    }

    public final B4 G() {
        B4 b4 = this.binding;
        if (b4 != null) {
            return b4;
        }
        C1346t.w("binding");
        return null;
    }

    public final d H() {
        d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    public final C1741h3 J() {
        C1741h3 c1741h3 = this.sharedActionCreator;
        if (c1741h3 != null) {
            return c1741h3;
        }
        C1346t.w("sharedActionCreator");
        return null;
    }

    public final PhotoScreenStore K() {
        PhotoScreenStore photoScreenStore = this.sharedStore;
        if (photoScreenStore != null) {
            return photoScreenStore;
        }
        C1346t.w("sharedStore");
        return null;
    }

    public final void Y(B4 b4) {
        C1346t.f(b4, "<set-?>");
        this.binding = b4;
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        LiveData<PhotoOrderAuthorizeResponse> liveDataB2 = K().B2();
        m viewLifecycleOwner = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataB2, viewLifecycleOwner, new l() { // from class: Q9.b
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return AuthorizeWebViewFragment.P(this.a, (PhotoOrderAuthorizeResponse) obj);
            }
        });
        LiveData<Boolean> liveDataY = C1960z0.y(K().I2());
        m viewLifecycleOwner2 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataY, viewLifecycleOwner2, new l() { // from class: Q9.c
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return AuthorizeWebViewFragment.Q(this.a, ((Boolean) obj).booleanValue());
            }
        });
        LiveData<B8.b> liveDataA = K().a();
        m viewLifecycleOwner3 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataA, viewLifecycleOwner3, new l() { // from class: Q9.d
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return AuthorizeWebViewFragment.R(this.a, (B8.b) obj);
            }
        });
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C1346t.f(inflater, "inflater");
        Y((B4) f.e(inflater, R.layout.fragment_authorize_web_view, container, false));
        return G().o();
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        C1346t.f(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        OlcToolbar toolbar = G().x;
        C1346t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new b());
        U7.G.a(this, new Ka.a() { // from class: Q9.a
            @Override // Ka.a
            public final Object invoke() {
                return AuthorizeWebViewFragment.X(this.a);
            }
        });
    }
}
