package com.disney.wdpro.glimmer.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSWebLoadInstrument;
import com.networkbench.agent.impl.instrumentation.NBSWebViewClient;
import com.sensorsdata.analytics.android.sdk.jsbridge.JSHookAop;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0002\u0013\u0014B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\rJ\u0010\u0010\u0010\u001a\u00020\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ\b\u0010\u0011\u001a\u00020\u000fH\u0002J\b\u0010\u0012\u001a\u00020\u000fH\u0002R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/glimmer/widget/GlimmerWebView;", "Landroid/webkit/WebView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "url", "", "listener", "Lcom/disney/wdpro/glimmer/widget/GlimmerWebView$OnDeepLinkResultListener;", "setOnDeepLinkResultListener", "", "load", "loadUrl", "setWebSetting", "OnDeepLinkResultListener", "GlimmerWebViewClient", "glimmer-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GlimmerWebView extends WebView {
    private OnDeepLinkResultListener listener;
    private String url;

    private static final class GlimmerWebViewClient extends NBSWebViewClient {
        private OnDeepLinkResultListener listener;

        public GlimmerWebViewClient(OnDeepLinkResultListener onDeepLinkResultListener) {
            this.listener = onDeepLinkResultListener;
        }

        private final boolean shouldOpenUrlByBrowser(WebView webView, String str) {
            List listEmptyList;
            Boolean boolValueOf = str != null ? Boolean.valueOf(StringsKt.startsWith$default(str, "wdpr-shdr://", false, 2, (Object) null)) : null;
            Intrinsics.checkNotNull(boolValueOf);
            if (!boolValueOf.booleanValue()) {
                return false;
            }
            List listSplit = new Regex("wdpr-shdr://").split(str, 0);
            if (!listSplit.isEmpty()) {
                ListIterator listIterator = listSplit.listIterator(listSplit.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        listEmptyList = CollectionsKt.emptyList();
                        break;
                    }
                    if (((String) listIterator.previous()).length() != 0) {
                        listEmptyList = CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                        break;
                    }
                }
            } else {
                listEmptyList = CollectionsKt.emptyList();
                break;
            }
            String[] strArr = (String[]) listEmptyList.toArray(new String[0]);
            if (!(strArr.length == 0)) {
                String str2 = strArr[1];
                OnDeepLinkResultListener onDeepLinkResultListener = this.listener;
                if (onDeepLinkResultListener != null) {
                    onDeepLinkResultListener.onDeepLinkResult(str2);
                }
            }
            return true;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            if ((webResourceRequest != null ? webResourceRequest.getUrl() : null) != null) {
                return shouldOpenUrlByBrowser(webView, webResourceRequest.getUrl().toString());
            }
            return false;
        }
    }

    public interface OnDeepLinkResultListener {
        void onDeepLinkResult(String str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GlimmerWebView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GlimmerWebView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ GlimmerWebView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    private final void loadUrl() {
        setWebSetting();
        String str = this.url;
        if (str != null) {
            JSHookAop.loadUrl(this, str);
            NBSWebLoadInstrument.loadUrl((View) this, str);
        }
    }

    private final void setWebSetting() {
        WebSettings settings = getSettings();
        Intrinsics.checkNotNullExpressionValue(settings, "getSettings(...)");
        settings.setCacheMode(-1);
        String str = this.url;
        Intrinsics.checkNotNull(str);
        settings.setJavaScriptEnabled(!StringsKt.startsWith$default(str, "file://", false, 2, (Object) null));
        settings.setDomStorageEnabled(true);
        settings.setDatabaseEnabled(true);
        settings.setSavePassword(false);
        settings.setAllowFileAccess(false);
        setWebViewClient(new GlimmerWebViewClient(this.listener));
    }

    public final void load(String url) {
        this.url = url;
        loadUrl();
    }

    public final void setOnDeepLinkResultListener(OnDeepLinkResultListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }
}
