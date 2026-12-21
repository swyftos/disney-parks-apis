package jp.tokyodisneyresort.portalapp.ui.photo.authorize;

import K8.Z;
import Ka.l;
import Ka.p;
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
import androidx.p013lifecycle.InterfaceC2340m;
import androidx.p013lifecycle.LiveData;
import java.util.Arrays;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderAuthorizeResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderRegistResponse;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoCareerCharSet;
import jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.photo.authorize.AuthorizeWebViewFragment;
import jp.tokyodisneyresort.portalapp.ui.photo.list.OrderCompleteFragmentArgs;
import jp.tokyodisneyresort.portalapp.utils.M;
import jp.tokyodisneyresort.portalapp.utils.N;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p256t7.AbstractC5123z4;
import p283v8.ActionCreate;
import p283v8.d;
import p283v8.v;
import p285va.C5399t;
import p285va.D;
import p296w8.H3;
import p311xa.A0;
import p311xa.C5742s;
import p311xa.H;
import p311xa.v1;
import p337za.G;

/* JADX INFO: compiled from: AuthorizeWebViewFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 :2\u00020\u0001:\u0001;B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\u0003J-\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0018\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\"\u0010!\u001a\u00020\u001a8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010)\u001a\u00020\"8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u00101\u001a\u00020*8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u00109\u001a\u0002028\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108¨\u0006<"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/photo/authorize/AuthorizeWebViewFragment;", "La7/b;", "<init>", "()V", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderAuthorizeResponse;", "orderAuthorizeResponse", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoCareerCharSet;", "careerCharSet", "Lza/G;", "J", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderAuthorizeResponse;Ljp/tokyodisneyresort/portalapp/domain/data/PhotoCareerCharSet;)V", "E", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "(Landroid/os/Bundle;)V", "Lt7/z4;", "b", "Lt7/z4;", "F", "()Lt7/z4;", "W", "(Lt7/z4;)V", "binding", "Lv8/d;", "c", "Lv8/d;", "G", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "d", "Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "I", "()Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;)V", "sharedStore", "Lw8/H3;", "e", "Lw8/H3;", "H", "()Lw8/H3;", "setSharedActionCreator", "(Lw8/H3;)V", "sharedActionCreator", "f", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AuthorizeWebViewFragment extends p008a7.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public AbstractC5123z4 binding;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public d dispatcher;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public PhotoScreenStore sharedStore;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public H3 sharedActionCreator;

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            AuthorizeWebViewFragment.this.E();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void E() {
        if (F().f54426y.canGoBack()) {
            F().f54426y.goBack();
        } else {
            O1.d.a(this).R();
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0022  */
    private final void J(PhotoOrderAuthorizeResponse orderAuthorizeResponse, PhotoCareerCharSet careerCharSet) {
        String strGn;
        String strHn = orderAuthorizeResponse.Hn();
        final String strIn = orderAuthorizeResponse.In();
        final String strGn2 = orderAuthorizeResponse.Gn();
        final String strFn = orderAuthorizeResponse.Fn();
        if (careerCharSet == null || (strGn = careerCharSet.Gn()) == null) {
            strGn = "utf-8";
        } else {
            if (s.i0(strGn)) {
                strGn = null;
            }
            if (strGn == null) {
                strGn = "utf-8";
            }
        }
        WebView webView = F().f54426y;
        webView.getSettings().setJavaScriptEnabled(true);
        D d10 = new D();
        d10.y(new l() { // from class: P9.g
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(AuthorizeWebViewFragment.M(strIn, strGn2, strFn, this, (Uri) obj));
            }
        });
        webView.setWebViewClient(d10);
        C5399t c5399t = new C5399t();
        c5399t.l(new p() { // from class: P9.h
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return AuthorizeWebViewFragment.K(this.f9953a, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
            }
        });
        c5399t.m(new l() { // from class: P9.i
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return AuthorizeWebViewFragment.L(this.f9954a, (String) obj);
            }
        });
        webView.setWebChromeClient(c5399t);
        C4448t.e(webView, "apply(...)");
        v1.c(webView, strHn, strGn);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G K(AuthorizeWebViewFragment authorizeWebViewFragment, int i10, int i11) {
        ProgressBar progressBar = authorizeWebViewFragment.F().f54424w;
        C4448t.e(progressBar, "progressBar");
        progressBar.setVisibility(i10 < i11 ? 0 : 8);
        authorizeWebViewFragment.F().f54424w.setProgress(i10);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G L(AuthorizeWebViewFragment authorizeWebViewFragment, String title) {
        C4448t.f(title, "title");
        authorizeWebViewFragment.F().f54425x.setTitle(title);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean M(String str, String str2, String str3, AuthorizeWebViewFragment authorizeWebViewFragment, Uri it) {
        String strGn;
        C4448t.f(it, "it");
        String string = it.toString();
        if (!C4448t.a(string, str) && !C4448t.a(string, str2) && !C4448t.a(string, str3)) {
            return false;
        }
        PhotoOrderRegistResponse photoOrderRegistResponseE = authorizeWebViewFragment.I().c3().e();
        if (photoOrderRegistResponseE == null || (strGn = photoOrderRegistResponseE.Gn()) == null) {
            throw new IllegalStateException();
        }
        d.c(authorizeWebViewFragment.G(), new ActionCreate[]{authorizeWebViewFragment.H().S(strGn)}, v.FULL_SCREEN, null, 4, null);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G N(AuthorizeWebViewFragment authorizeWebViewFragment, PhotoOrderAuthorizeResponse authorizeResponse) {
        C4448t.f(authorizeResponse, "authorizeResponse");
        d.c(authorizeWebViewFragment.G(), new ActionCreate[]{authorizeWebViewFragment.H().s()}, null, null, 6, null);
        authorizeWebViewFragment.J(authorizeResponse, authorizeWebViewFragment.I().D2().e());
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G O(AuthorizeWebViewFragment authorizeWebViewFragment, boolean z10) {
        if (z10) {
            AuthorizeWebViewFragmentArgs.Companion companion = AuthorizeWebViewFragmentArgs.INSTANCE;
            Bundle arguments = authorizeWebViewFragment.getArguments();
            C4448t.d(arguments, "null cannot be cast to non-null type android.os.Bundle");
            AuthorizeWebViewFragmentArgs authorizeWebViewFragmentArgsA = companion.a(arguments);
            O1.d.a(authorizeWebViewFragment).M(R$id.action_authorizeWebViewFragment_to_orderCompleteFragment, new OrderCompleteFragmentArgs(authorizeWebViewFragmentArgsA.getFromReorder(), authorizeWebViewFragmentArgsA.getFromOrderCompleteCdBuyButton(), false, 4, null).d());
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Q(final AuthorizeWebViewFragment authorizeWebViewFragment, final A8.b it) {
        C4448t.f(it, "it");
        if (C5742s.p0(it.getError()) || C5742s.n0(it.getError())) {
            Z.Companion companion = Z.INSTANCE;
            Throwable error = it.getError();
            Context contextRequireContext = authorizeWebViewFragment.requireContext();
            C4448t.e(contextRequireContext, "requireContext(...)");
            companion.d(C5742s.h(error, contextRequireContext, false, null, 6, null)).L(authorizeWebViewFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
        } else {
            Ka.a aVar = new Ka.a() { // from class: P9.e
                @Override // Ka.a
                public final Object invoke() {
                    return AuthorizeWebViewFragment.R(this.f9947a, it);
                }
            };
            Context contextRequireContext2 = authorizeWebViewFragment.requireContext();
            C4448t.e(contextRequireContext2, "requireContext(...)");
            M.s(contextRequireContext2, it.getError(), new Ka.a() { // from class: P9.f
                @Override // Ka.a
                public final Object invoke() {
                    return AuthorizeWebViewFragment.T();
                }
            }, aVar, N.DIALOG, null, false, 96, null);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G R(AuthorizeWebViewFragment authorizeWebViewFragment, A8.b bVar) {
        d dVarG = authorizeWebViewFragment.G();
        ActionCreate[] actions = bVar.getActions();
        d.c(dVarG, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G T() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G V(AuthorizeWebViewFragment authorizeWebViewFragment) {
        authorizeWebViewFragment.E();
        return G.f62060a;
    }

    public final AbstractC5123z4 F() {
        AbstractC5123z4 abstractC5123z4 = this.binding;
        if (abstractC5123z4 != null) {
            return abstractC5123z4;
        }
        C4448t.w("binding");
        return null;
    }

    public final d G() {
        d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    public final H3 H() {
        H3 h10 = this.sharedActionCreator;
        if (h10 != null) {
            return h10;
        }
        C4448t.w("sharedActionCreator");
        return null;
    }

    public final PhotoScreenStore I() {
        PhotoScreenStore photoScreenStore = this.sharedStore;
        if (photoScreenStore != null) {
            return photoScreenStore;
        }
        C4448t.w("sharedStore");
        return null;
    }

    public final void W(AbstractC5123z4 abstractC5123z4) {
        C4448t.f(abstractC5123z4, "<set-?>");
        this.binding = abstractC5123z4;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        LiveData<PhotoOrderAuthorizeResponse> liveDataB2 = I().B2();
        InterfaceC2340m viewLifecycleOwner = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        A0.z(liveDataB2, viewLifecycleOwner, new l() { // from class: P9.b
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return AuthorizeWebViewFragment.N(this.f9944a, (PhotoOrderAuthorizeResponse) obj);
            }
        });
        LiveData<Boolean> liveDataY = A0.y(I().I2());
        InterfaceC2340m viewLifecycleOwner2 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        A0.z(liveDataY, viewLifecycleOwner2, new l() { // from class: P9.c
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return AuthorizeWebViewFragment.O(this.f9945a, ((Boolean) obj).booleanValue());
            }
        });
        LiveData<A8.b> liveDataA = I().a();
        InterfaceC2340m viewLifecycleOwner3 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        A0.z(liveDataA, viewLifecycleOwner3, new l() { // from class: P9.d
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return AuthorizeWebViewFragment.Q(this.f9946a, (A8.b) obj);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C4448t.f(inflater, "inflater");
        W((AbstractC5123z4) f.e(inflater, R$layout.fragment_authorize_web_view, container, false));
        return F().o();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        C4448t.f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        OlcToolbar toolbar = F().f54425x;
        C4448t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new b());
        H.a(this, new Ka.a() { // from class: P9.a
            @Override // Ka.a
            public final Object invoke() {
                return AuthorizeWebViewFragment.V(this.f9943a);
            }
        });
    }
}
