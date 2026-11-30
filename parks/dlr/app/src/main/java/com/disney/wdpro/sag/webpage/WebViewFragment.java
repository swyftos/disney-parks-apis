package com.disney.wdpro.sag.webpage;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.sag.R;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.base.ScanAndGoBaseFragment;
import com.disney.wdpro.sag.common.header.HeaderManager;
import com.disney.wdpro.sag.databinding.WebviewFragmentBinding;
import com.disney.wdpro.sag.loader.FullScreenLoaderDialogFragment;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.sag.webpage.di.WebViewModule;
import com.disney.wdpro.support.anim.e;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.webView.WebViewInstrumentationCallbacks;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\u0012\u0010\u0018\u001a\u00020\u00192\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\b\u0010\u001a\u001a\u00020\u0019H\u0016J\b\u0010\u001b\u001a\u00020\u0019H\u0002J\b\u0010\u001c\u001a\u00020\u0019H\u0002J\b\u0010\u001d\u001a\u00020\u0019H\u0002J\b\u0010\u001e\u001a\u00020\u0019H\u0002R\u001b\u0010\u0004\u001a\u00020\u00058VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/disney/wdpro/sag/webpage/WebViewFragment;", "Lcom/disney/wdpro/sag/base/ScanAndGoBaseFragment;", "<init>", "()V", "fullScreenLoader", "Lcom/disney/wdpro/sag/loader/FullScreenLoaderDialogFragment;", "getFullScreenLoader", "()Lcom/disney/wdpro/sag/loader/FullScreenLoaderDialogFragment;", "fullScreenLoader$delegate", "Lkotlin/Lazy;", "binding", "Lcom/disney/wdpro/sag/databinding/WebviewFragmentBinding;", WebViewFragment.ARG_TITLE, "", WebViewFragment.ARG_URL, "textHtml", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onActivityCreated", "", "onDestroy", "gettingArguments", "initWebView", "settingWebViewClient", "initHeader", "Companion", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@Instrumented
public final class WebViewFragment extends ScanAndGoBaseFragment {

    @NotNull
    private static final String ARG_TEXT_HTML = "text_html";

    @NotNull
    private static final String ARG_TITLE = "title";

    @NotNull
    private static final String ARG_URL = "url";

    @NotNull
    private static final String TAG = "WEBVIEW_FRAGMENT";

    @NotNull
    private static final String TEXT_HTML_CHARTSET_UTF8 = "text/html; charset=UTF-8";
    private WebviewFragmentBinding binding;

    @Nullable
    private String url;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: fullScreenLoader$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy fullScreenLoader = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.sag.webpage.a
        public final Object invoke() {
            return WebViewFragment.fullScreenLoader_delegate$lambda$0();
        }
    });

    @NotNull
    private String title = "";

    @NotNull
    private String textHtml = "";

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/sag/webpage/WebViewFragment$Companion;", "", "<init>", "()V", "TAG", "", "TEXT_HTML_CHARTSET_UTF8", "ARG_TITLE", "ARG_URL", "ARG_TEXT_HTML", "createNavigationEntry", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", WebViewFragment.ARG_TITLE, WebViewFragment.ARG_URL, "textHtml", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nWebViewFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WebViewFragment.kt\ncom/disney/wdpro/sag/webpage/WebViewFragment$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,124:1\n1#2:125\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ FragmentNavigationEntry createNavigationEntry$default(Companion companion, String str, String str2, String str3, int i, Object obj) {
            if ((i & 2) != 0) {
                str2 = null;
            }
            if ((i & 4) != 0) {
                str3 = null;
            }
            return companion.createNavigationEntry(str, str2, str3);
        }

        @NotNull
        public final FragmentNavigationEntry createNavigationEntry(@NotNull String title, @Nullable String url, @Nullable String textHtml) {
            Intrinsics.checkNotNullParameter(title, WebViewFragment.ARG_TITLE);
            WebViewFragment webViewFragment = new WebViewFragment();
            Bundle bundle = new Bundle();
            bundle.putString(WebViewFragment.ARG_TITLE, title);
            if (url != null) {
                bundle.putString(WebViewFragment.ARG_URL, url);
            }
            if (textHtml != null) {
                bundle.putString(WebViewFragment.ARG_TEXT_HTML, textHtml);
            }
            webViewFragment.setArguments(bundle);
            FragmentNavigationEntry fragmentNavigationEntryK = new FragmentNavigationEntry.b(webViewFragment).withAnimations(new e()).p(WebViewFragment.TAG).k();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryK, "build(...)");
            return fragmentNavigationEntryK;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FullScreenLoaderDialogFragment fullScreenLoader_delegate$lambda$0() {
        return FullScreenLoaderDialogFragment.INSTANCE.createNewInstance(Integer.valueOf(R.string.loading), Integer.valueOf(R.color.scanngo_color_transparent_white), FullScreenLoaderDialogFragment.LoaderPosition.CENTER);
    }

    private final void gettingArguments() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            if (arguments.containsKey(ARG_TITLE)) {
                String string = arguments.getString(ARG_TITLE, "");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                this.title = string;
            }
            if (arguments.containsKey(ARG_URL)) {
                this.url = arguments.getString(ARG_URL);
            }
            if (arguments.containsKey(ARG_TEXT_HTML)) {
                String string2 = arguments.getString(ARG_TEXT_HTML, "");
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                this.textHtml = string2;
            }
        }
    }

    private final void initHeader() {
        HeaderManager headerManager = getHeaderManager();
        headerManager.updateTitle(this.title);
        headerManager.modifyHeaderRightView(null);
        headerManager.hideDismissNavigation();
    }

    private final void initWebView() {
        String str = this.textHtml;
        WebviewFragmentBinding webviewFragmentBinding = null;
        if (str != null && !StringsKt.isBlank(str)) {
            WebviewFragmentBinding webviewFragmentBinding2 = this.binding;
            if (webviewFragmentBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                webviewFragmentBinding2 = null;
            }
            webviewFragmentBinding2.webView.loadData(this.textHtml, TEXT_HTML_CHARTSET_UTF8, null);
            return;
        }
        String str2 = this.url;
        if (str2 == null || StringsKt.isBlank(str2)) {
            return;
        }
        settingWebViewClient();
        ScanAndGoBaseFragment.addLoaderFragment$default(this, null, null, 3, null);
        String str3 = this.url;
        if (str3 != null) {
            WebviewFragmentBinding webviewFragmentBinding3 = this.binding;
            if (webviewFragmentBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                webviewFragmentBinding = webviewFragmentBinding3;
            }
            WebView webView = webviewFragmentBinding.webView;
            WebViewInstrumentationCallbacks.loadUrlCalled(webView);
            webView.loadUrl(str3);
        }
    }

    private final void settingWebViewClient() {
        WebviewFragmentBinding webviewFragmentBinding = this.binding;
        WebviewFragmentBinding webviewFragmentBinding2 = null;
        if (webviewFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            webviewFragmentBinding = null;
        }
        WebSettings settings = webviewFragmentBinding.webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(true);
        settings.setDomStorageEnabled(true);
        settings.setAllowFileAccess(false);
        WebviewFragmentBinding webviewFragmentBinding3 = this.binding;
        if (webviewFragmentBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            webviewFragmentBinding2 = webviewFragmentBinding3;
        }
        webviewFragmentBinding2.webView.setWebViewClient(new WebViewClient() { // from class: com.disney.wdpro.sag.webpage.WebViewFragment.settingWebViewClient.2
            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView view, String url) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(url, WebViewFragment.ARG_URL);
                WebViewFragment.this.removeLoaderFragment();
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(url, WebViewFragment.ARG_URL);
                WebViewInstrumentationCallbacks.loadUrlCalled(view);
                view.loadUrl(url);
                return true;
            }
        });
    }

    @Override // com.disney.wdpro.sag.base.ScanAndGoBaseFragment
    @NotNull
    public FullScreenLoaderDialogFragment getFullScreenLoader() {
        return (FullScreenLoaderDialogFragment) this.fullScreenLoader.getValue();
    }

    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        getScanAndGoComponent().getWebViewSubcomponentBuilder().webViewModule(new WebViewModule(this)).build().inject(this);
        gettingArguments();
        initHeader();
        initWebView();
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        WebviewFragmentBinding webviewFragmentBindingInflate = WebviewFragmentBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(webviewFragmentBindingInflate, "inflate(...)");
        this.binding = webviewFragmentBindingInflate;
        if (webviewFragmentBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            webviewFragmentBindingInflate = null;
        }
        ConstraintLayout root = webviewFragmentBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    public void onDestroy() {
        super.onDestroy();
        WebviewFragmentBinding webviewFragmentBinding = this.binding;
        if (webviewFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            webviewFragmentBinding = null;
        }
        WebView webView = webviewFragmentBinding.webView;
        if (webView != null) {
            webView.stopLoading();
        }
    }
}
