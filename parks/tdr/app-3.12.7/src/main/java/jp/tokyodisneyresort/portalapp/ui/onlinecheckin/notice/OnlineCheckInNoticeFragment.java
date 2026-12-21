package jp.tokyodisneyresort.portalapp.ui.onlinecheckin.notice;

import K9.OnlineCheckInNoticeFragmentArgs;
import Ka.l;
import Ka.p;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.fragment.app.ActivityC2321u;
import androidx.fragment.app.Fragment;
import androidx.p013lifecycle.InterfaceC2340m;
import androidx.p013lifecycle.LiveData;
import androidx.view.OnBackPressedDispatcher;
import java.util.Date;
import jp.tokyodisneyresort.portalapp.R$dimen;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.realm.OnlineCheckInNoticeInfo;
import jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.common.OlcWebViewErrorView;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.notice.OnlineCheckInNoticeFragment;
import kotlin.g;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.AbstractC4450v;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.jvm.internal.O;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p256t7.D5;
import p283v8.ActionCreate;
import p283v8.d;
import p285va.C5399t;
import p296w8.C5617x3;
import p310x9.T;
import p311xa.A0;
import p311xa.f1;
import p311xa.v1;
import p337za.G;

/* JADX INFO: compiled from: OnlineCheckInNoticeFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0003R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\"\u0010!\u001a\u00020\u001a8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010)\u001a\u00020\"8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u00101\u001a\u00020*8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001b\u00107\u001a\u0002028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u0016\u0010;\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010?\u001a\u00020<8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b=\u0010>¨\u0006@"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/notice/OnlineCheckInNoticeFragment;", "La7/b;", "<init>", "()V", "", "url", "Lza/G;", "I", "(Ljava/lang/String;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "Lt7/D5;", "b", "Lt7/D5;", "binding", "Lv8/d;", "c", "Lv8/d;", "z", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/OnlineCheckInScreenStore;", "d", "Ljp/tokyodisneyresort/portalapp/flux/stores/OnlineCheckInScreenStore;", "C", "()Ljp/tokyodisneyresort/portalapp/flux/stores/OnlineCheckInScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/OnlineCheckInScreenStore;)V", "sharedStore", "Lw8/x3;", "e", "Lw8/x3;", "A", "()Lw8/x3;", "setSharedActionCreator", "(Lw8/x3;)V", "sharedActionCreator", "LK9/f;", "f", "LN1/g;", "y", "()LK9/f;", "args", "", "g", "Z", "shouldShowErrorView", "Landroid/webkit/WebView;", "h", "Landroid/webkit/WebView;", "webView", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OnlineCheckInNoticeFragment extends p008a7.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private D5 binding;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public d dispatcher;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public OnlineCheckInScreenStore sharedStore;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public C5617x3 sharedActionCreator;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final g args = new g(O.b(OnlineCheckInNoticeFragmentArgs.class), new b(this));

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean shouldShowErrorView;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private WebView webView;

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            OnBackPressedDispatcher onBackPressedDispatcher;
            ActivityC2321u activity = OnlineCheckInNoticeFragment.this.getActivity();
            if (activity == null || (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) == null) {
                return;
            }
            onBackPressedDispatcher.l();
        }
    }

    /* JADX INFO: compiled from: FragmentNavArgsLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LN1/f;", "Args", "Landroid/os/Bundle;", "a", "()Landroid/os/Bundle;"}, k = 3, mv = {2, 1, 0})
    public static final class b extends AbstractC4450v implements Ka.a<Bundle> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f45679a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Fragment fragment) {
            super(0);
            this.f45679a = fragment;
        }

        @Override // Ka.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Bundle invoke() {
            Bundle arguments = this.f45679a.getArguments();
            if (arguments != null) {
                return arguments;
            }
            throw new IllegalStateException("Fragment " + this.f45679a + " has null arguments");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G D(final OnlineCheckInNoticeFragment onlineCheckInNoticeFragment, final OnlineCheckInNoticeInfo notice) {
        String strA;
        C4448t.f(notice, "notice");
        D5 d10 = onlineCheckInNoticeFragment.binding;
        WebView webView = null;
        if (d10 == null) {
            C4448t.w("binding");
            d10 = null;
        }
        d10.f52017B.setText(notice.getTitle());
        D5 d11 = onlineCheckInNoticeFragment.binding;
        if (d11 == null) {
            C4448t.w("binding");
            d11 = null;
        }
        TextView textUpdatedAt = d11.f52018C;
        C4448t.e(textUpdatedAt, "textUpdatedAt");
        Date dateHn = notice.Hn();
        if (dateHn != null) {
            String string = onlineCheckInNoticeFragment.getString(R$string.label_online_check_in_information_notice_updated_at_format);
            C4448t.e(string, "getString(...)");
            strA = jp.tokyodisneyresort.portalapp.utils.O.a(dateHn, string);
        } else {
            strA = null;
        }
        f1.l(textUpdatedAt, strA);
        T t10 = new T();
        t10.g(new Ka.a() { // from class: K9.b
            @Override // Ka.a
            public final Object invoke() {
                return OnlineCheckInNoticeFragment.E(this.f5064a, notice);
            }
        });
        t10.h(new Ka.a() { // from class: K9.c
            @Override // Ka.a
            public final Object invoke() {
                return OnlineCheckInNoticeFragment.G(this.f5066a);
            }
        });
        C5399t c5399t = new C5399t();
        c5399t.l(new p() { // from class: K9.d
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return OnlineCheckInNoticeFragment.H(this.f5067a, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
            }
        });
        WebView webView2 = onlineCheckInNoticeFragment.webView;
        if (webView2 == null) {
            C4448t.w("webView");
            webView2 = null;
        }
        v1.b(webView2);
        v1.e(webView2, R$dimen.webview_font_size);
        webView2.setWebViewClient(t10);
        webView2.setWebChromeClient(c5399t);
        webView2.loadUrl(notice.i9());
        D5 d12 = onlineCheckInNoticeFragment.binding;
        if (d12 == null) {
            C4448t.w("binding");
            d12 = null;
        }
        LinearLayout linearLayout = d12.f52022y;
        WebView webView3 = onlineCheckInNoticeFragment.webView;
        if (webView3 == null) {
            C4448t.w("webView");
        } else {
            webView = webView3;
        }
        linearLayout.addView(webView);
        onlineCheckInNoticeFragment.I(notice.i9());
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G E(final OnlineCheckInNoticeFragment onlineCheckInNoticeFragment, final OnlineCheckInNoticeInfo onlineCheckInNoticeInfo) {
        onlineCheckInNoticeFragment.shouldShowErrorView = true;
        D5 d10 = onlineCheckInNoticeFragment.binding;
        if (d10 == null) {
            C4448t.w("binding");
            d10 = null;
        }
        d10.f52021x.setRetryClickListener(new Ka.a() { // from class: K9.e
            @Override // Ka.a
            public final Object invoke() {
                return OnlineCheckInNoticeFragment.F(this.f5068a, onlineCheckInNoticeInfo);
            }
        });
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G F(OnlineCheckInNoticeFragment onlineCheckInNoticeFragment, OnlineCheckInNoticeInfo onlineCheckInNoticeInfo) {
        onlineCheckInNoticeFragment.I(onlineCheckInNoticeInfo.i9());
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G G(OnlineCheckInNoticeFragment onlineCheckInNoticeFragment) {
        D5 d10 = onlineCheckInNoticeFragment.binding;
        if (d10 == null) {
            C4448t.w("binding");
            d10 = null;
        }
        OlcWebViewErrorView errorWebView = d10.f52021x;
        C4448t.e(errorWebView, "errorWebView");
        errorWebView.setVisibility(onlineCheckInNoticeFragment.shouldShowErrorView ? 0 : 8);
        onlineCheckInNoticeFragment.shouldShowErrorView = false;
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G H(OnlineCheckInNoticeFragment onlineCheckInNoticeFragment, int i10, int i11) {
        D5 d10 = onlineCheckInNoticeFragment.binding;
        D5 d11 = null;
        if (d10 == null) {
            C4448t.w("binding");
            d10 = null;
        }
        ProgressBar progressBar = d10.f52023z;
        C4448t.e(progressBar, "progressBar");
        progressBar.setVisibility(i10 < i11 ? 0 : 8);
        D5 d12 = onlineCheckInNoticeFragment.binding;
        if (d12 == null) {
            C4448t.w("binding");
        } else {
            d11 = d12;
        }
        d11.f52023z.setProgress(i10);
        return G.f62060a;
    }

    private final void I(String url) {
        this.shouldShowErrorView = false;
        WebView webView = this.webView;
        if (webView == null) {
            C4448t.w("webView");
            webView = null;
        }
        webView.loadUrl(url);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final OnlineCheckInNoticeFragmentArgs y() {
        return (OnlineCheckInNoticeFragmentArgs) this.args.getValue();
    }

    public final C5617x3 A() {
        C5617x3 c5617x3 = this.sharedActionCreator;
        if (c5617x3 != null) {
            return c5617x3;
        }
        C4448t.w("sharedActionCreator");
        return null;
    }

    public final OnlineCheckInScreenStore C() {
        OnlineCheckInScreenStore onlineCheckInScreenStore = this.sharedStore;
        if (onlineCheckInScreenStore != null) {
            return onlineCheckInScreenStore;
        }
        C4448t.w("sharedStore");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C4448t.f(inflater, "inflater");
        D5 d5D = D5.D(inflater, container, false);
        this.binding = d5D;
        if (d5D == null) {
            C4448t.w("binding");
            d5D = null;
        }
        View viewO = d5D.o();
        C4448t.e(viewO, "getRoot(...)");
        return viewO;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        WebView webView = this.webView;
        if (webView == null) {
            C4448t.w("webView");
            webView = null;
        }
        v1.a(webView);
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        C4448t.f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.webView = new WebView(requireContext());
        D5 d10 = this.binding;
        if (d10 == null) {
            C4448t.w("binding");
            d10 = null;
        }
        OlcToolbar toolbar = d10.f52019D;
        C4448t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new a());
        LiveData<OnlineCheckInNoticeInfo> liveDataW = C().W();
        InterfaceC2340m viewLifecycleOwner = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        A0.z(liveDataW, viewLifecycleOwner, new l() { // from class: K9.a
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OnlineCheckInNoticeFragment.D(this.f5063a, (OnlineCheckInNoticeInfo) obj);
            }
        });
        d.c(z(), new ActionCreate[]{A().k(y().getNoticeId()), A().s(y().getId(), y().getNoticeId())}, null, null, 6, null);
        C4877d c4877d = C4877d.f51552a;
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        c4877d.k(contextRequireContext, EnumC4875b.ONLINE_CHECK_IN_NOTICE);
    }

    public final d z() {
        d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }
}
