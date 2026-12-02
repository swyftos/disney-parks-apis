package jp.tokyodisneyresort.portalapp.ui.onlinecheckin.notice;

import Ka.l;
import Ka.p;
import L9.OnlineCheckInNoticeFragmentArgs;
import O1.g;
import U7.C1960z0;
import U7.d1;
import U7.t1;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.activity.OnBackPressedDispatcher;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.u;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m;
import java.util.Date;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.realm.OnlineCheckInNoticeInfo;
import jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.notice.OnlineCheckInNoticeFragment;
import jp.tokyodisneyresort.portalapp.utils.M;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.AbstractC1348v;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.jvm.internal.O;
import p066w8.ActionCreate;
import p066w8.d;
import p068wa.C1682t;
import p070x8.X2;
import p079za.G;
import x7.F5;

/* JADX INFO: compiled from: OnlineCheckInNoticeFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0003R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\"\u0010!\u001a\u00020\u001a8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010)\u001a\u00020\"8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u00101\u001a\u00020*8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001b\u00107\u001a\u0002028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u0016\u0010;\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010?\u001a\u00020<8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b=\u0010>¨\u0006@"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/notice/OnlineCheckInNoticeFragment;", "Le7/b;", "<init>", "()V", "", "url", "Lza/G;", "K", "(Ljava/lang/String;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "Lx7/F5;", "b", "Lx7/F5;", "binding", "Lw8/d;", "c", "Lw8/d;", "A", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/OnlineCheckInScreenStore;", "d", "Ljp/tokyodisneyresort/portalapp/flux/stores/OnlineCheckInScreenStore;", "C", "()Ljp/tokyodisneyresort/portalapp/flux/stores/OnlineCheckInScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/OnlineCheckInScreenStore;)V", "sharedStore", "Lx8/X2;", "e", "Lx8/X2;", "B", "()Lx8/X2;", "setSharedActionCreator", "(Lx8/X2;)V", "sharedActionCreator", "LL9/f;", "f", "LO1/g;", "y", "()LL9/f;", "args", "", "g", "Z", "shouldShowErrorView", "Landroid/webkit/WebView;", "h", "Landroid/webkit/WebView;", "webView", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class OnlineCheckInNoticeFragment extends e7.b {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private F5 binding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @o7.a
    public d dispatcher;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @o7.a
    public OnlineCheckInScreenStore sharedStore;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @o7.a
    public X2 sharedActionCreator;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final g args = new g(O.b(OnlineCheckInNoticeFragmentArgs.class), new b(this));

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private boolean shouldShowErrorView;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private WebView webView;

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            OnBackPressedDispatcher onBackPressedDispatcher;
            u activity = OnlineCheckInNoticeFragment.this.getActivity();
            if (activity == null || (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) == null) {
                return;
            }
            onBackPressedDispatcher.l();
        }
    }

    /* JADX INFO: compiled from: FragmentNavArgsLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LO1/f;", "Args", "Landroid/os/Bundle;", "a", "()Landroid/os/Bundle;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    public static final class b extends AbstractC1348v implements Ka.a<Bundle> {
        final /* synthetic */ Fragment a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Fragment fragment) {
            super(0);
            this.a = fragment;
        }

        @Override // Ka.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Bundle invoke() {
            Bundle arguments = this.a.getArguments();
            if (arguments != null) {
                return arguments;
            }
            throw new IllegalStateException("Fragment " + this.a + " has null arguments");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G D(final OnlineCheckInNoticeFragment onlineCheckInNoticeFragment, final OnlineCheckInNoticeInfo notice) {
        String strA;
        C1346t.f(notice, "notice");
        F5 f5 = onlineCheckInNoticeFragment.binding;
        WebView webView = null;
        if (f5 == null) {
            C1346t.w("binding");
            f5 = null;
        }
        f5.B.setText(notice.getTitle());
        F5 f6 = onlineCheckInNoticeFragment.binding;
        if (f6 == null) {
            C1346t.w("binding");
            f6 = null;
        }
        TextView textUpdatedAt = f6.C;
        C1346t.e(textUpdatedAt, "textUpdatedAt");
        Date dateBn = notice.bn();
        if (dateBn != null) {
            String string = onlineCheckInNoticeFragment.getString(R.string.label_online_check_in_information_notice_updated_at_format);
            C1346t.e(string, "getString(...)");
            strA = M.a(dateBn, string);
        } else {
            strA = null;
        }
        d1.l(textUpdatedAt, strA);
        p075y9.O o = new p075y9.O();
        o.g(new Ka.a() { // from class: L9.b
            @Override // Ka.a
            public final Object invoke() {
                return OnlineCheckInNoticeFragment.F(this.a, notice);
            }
        });
        o.h(new Ka.a() { // from class: L9.c
            @Override // Ka.a
            public final Object invoke() {
                return OnlineCheckInNoticeFragment.H(this.a);
            }
        });
        C1682t c1682t = new C1682t();
        c1682t.l(new p() { // from class: L9.d
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return OnlineCheckInNoticeFragment.J(this.a, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
            }
        });
        WebView webView2 = onlineCheckInNoticeFragment.webView;
        if (webView2 == null) {
            C1346t.w("webView");
            webView2 = null;
        }
        t1.b(webView2);
        t1.e(webView2, R.dimen.webview_font_size);
        webView2.setWebViewClient(o);
        webView2.setWebChromeClient(c1682t);
        webView2.loadUrl(notice.e9());
        F5 f7 = onlineCheckInNoticeFragment.binding;
        if (f7 == null) {
            C1346t.w("binding");
            f7 = null;
        }
        LinearLayout linearLayout = f7.y;
        WebView webView3 = onlineCheckInNoticeFragment.webView;
        if (webView3 == null) {
            C1346t.w("webView");
        } else {
            webView = webView3;
        }
        linearLayout.addView(webView);
        onlineCheckInNoticeFragment.K(notice.e9());
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G F(final OnlineCheckInNoticeFragment onlineCheckInNoticeFragment, final OnlineCheckInNoticeInfo onlineCheckInNoticeInfo) {
        onlineCheckInNoticeFragment.shouldShowErrorView = true;
        F5 f5 = onlineCheckInNoticeFragment.binding;
        if (f5 == null) {
            C1346t.w("binding");
            f5 = null;
        }
        f5.x.setRetryClickListener(new Ka.a() { // from class: L9.e
            @Override // Ka.a
            public final Object invoke() {
                return OnlineCheckInNoticeFragment.G(this.a, onlineCheckInNoticeInfo);
            }
        });
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G G(OnlineCheckInNoticeFragment onlineCheckInNoticeFragment, OnlineCheckInNoticeInfo onlineCheckInNoticeInfo) {
        onlineCheckInNoticeFragment.K(onlineCheckInNoticeInfo.e9());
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
    public static final G H(OnlineCheckInNoticeFragment onlineCheckInNoticeFragment) {
        F5 f5 = onlineCheckInNoticeFragment.binding;
        if (f5 == null) {
            C1346t.w("binding");
            f5 = null;
        }
        ConstraintLayout errorWebView = f5.x;
        C1346t.e(errorWebView, "errorWebView");
        errorWebView.setVisibility(onlineCheckInNoticeFragment.shouldShowErrorView ? 0 : 8);
        onlineCheckInNoticeFragment.shouldShowErrorView = false;
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G J(OnlineCheckInNoticeFragment onlineCheckInNoticeFragment, int i, int i2) {
        F5 f5 = onlineCheckInNoticeFragment.binding;
        F5 f6 = null;
        if (f5 == null) {
            C1346t.w("binding");
            f5 = null;
        }
        ProgressBar progressBar = f5.z;
        C1346t.e(progressBar, "progressBar");
        progressBar.setVisibility(i < i2 ? 0 : 8);
        F5 f7 = onlineCheckInNoticeFragment.binding;
        if (f7 == null) {
            C1346t.w("binding");
        } else {
            f6 = f7;
        }
        f6.z.setProgress(i);
        return G.a;
    }

    private final void K(String url) {
        this.shouldShowErrorView = false;
        WebView webView = this.webView;
        if (webView == null) {
            C1346t.w("webView");
            webView = null;
        }
        webView.loadUrl(url);
    }

    private final OnlineCheckInNoticeFragmentArgs y() {
        return (OnlineCheckInNoticeFragmentArgs) this.args.getValue();
    }

    public final d A() {
        d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    public final X2 B() {
        X2 x2 = this.sharedActionCreator;
        if (x2 != null) {
            return x2;
        }
        C1346t.w("sharedActionCreator");
        return null;
    }

    public final OnlineCheckInScreenStore C() {
        OnlineCheckInScreenStore onlineCheckInScreenStore = this.sharedStore;
        if (onlineCheckInScreenStore != null) {
            return onlineCheckInScreenStore;
        }
        C1346t.w("sharedStore");
        return null;
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C1346t.f(inflater, "inflater");
        ViewDataBinding viewDataBindingD = F5.D(inflater, container, false);
        this.binding = viewDataBindingD;
        if (viewDataBindingD == null) {
            C1346t.w("binding");
            viewDataBindingD = null;
        }
        View viewO = viewDataBindingD.o();
        C1346t.e(viewO, "getRoot(...)");
        return viewO;
    }

    public void onDestroyView() {
        WebView webView = this.webView;
        if (webView == null) {
            C1346t.w("webView");
            webView = null;
        }
        t1.a(webView);
        super/*androidx.fragment.app.Fragment*/.onDestroyView();
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        C1346t.f(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        this.webView = new WebView(requireContext());
        F5 f5 = this.binding;
        if (f5 == null) {
            C1346t.w("binding");
            f5 = null;
        }
        OlcToolbar toolbar = f5.D;
        C1346t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new a());
        LiveData<OnlineCheckInNoticeInfo> liveDataW = C().W();
        m viewLifecycleOwner = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataW, viewLifecycleOwner, new l() { // from class: L9.a
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OnlineCheckInNoticeFragment.D(this.a, (OnlineCheckInNoticeInfo) obj);
            }
        });
        d.c(A(), new ActionCreate[]{B().k(y().getNoticeId()), B().s(y().getId(), y().getNoticeId())}, null, null, 6, null);
        w7.d dVar = w7.d.a;
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        dVar.k(contextRequireContext, w7.b.A2);
    }
}
