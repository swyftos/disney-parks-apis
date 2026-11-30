package com.disney.wdpro.opp.dine.mvvm.webpage.presentation.composable;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.ViewGroup;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.compose.ui.e;
import androidx.compose.ui.viewinterop.o;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.webView.WebViewInstrumentationCallbacks;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.m;
import n1.w;
import n1.w3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/webpage/presentation/composable/WebViewComposableModel;", "model", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "WebViewComposable", "(Lcom/disney/wdpro/opp/dine/mvvm/webpage/presentation/composable/WebViewComposableModel;Ln1/m;I)V", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nWebViewComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WebViewComposable.kt\ncom/disney/wdpro/opp/dine/mvvm/webpage/presentation/composable/WebViewComposableKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,94:1\n1282#2,6:95\n1282#2,6:101\n*S KotlinDebug\n*F\n+ 1 WebViewComposable.kt\ncom/disney/wdpro/opp/dine/mvvm/webpage/presentation/composable/WebViewComposableKt\n*L\n53#1:95,6\n80#1:101,6\n*E\n"})
public final class WebViewComposableKt {
    @SuppressLint({"SetJavaScriptEnabled"})
    public static final void WebViewComposable(@NotNull final WebViewComposableModel webViewComposableModel, @Nullable m mVar, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(webViewComposableModel, "model");
        m mVarA = mVar.A(-1384522903);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(webViewComposableModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (w.P()) {
                w.Y(-1384522903, i2, -1, "com.disney.wdpro.opp.dine.mvvm.webpage.presentation.composable.WebViewComposable (WebViewComposable.kt:48)");
            }
            int i3 = i2 & 14;
            boolean z = i3 == 4;
            Object objN = mVarA.N();
            if (z || objN == m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.webpage.presentation.composable.a
                    public final Object invoke(Object obj) {
                        return WebViewComposableKt.WebViewComposable$lambda$0$0(webViewComposableModel, (Context) obj);
                    }
                };
                mVarA.G(objN);
            }
            Function1 function1 = (Function1) objN;
            boolean z2 = i3 == 4;
            Object objN2 = mVarA.N();
            if (z2 || objN2 == m.a.a()) {
                final String str = "text/html; charset=utf-8";
                final String str2 = "UTF-8";
                objN2 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.webpage.presentation.composable.b
                    public final Object invoke(Object obj) {
                        return WebViewComposableKt.WebViewComposable$lambda$1$0(webViewComposableModel, str, str2, (WebView) obj);
                    }
                };
                mVarA.G(objN2);
            }
            o.b(function1, (e) null, (Function1) objN2, mVarA, 0, 2);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.webpage.presentation.composable.c
                public final Object invoke(Object obj, Object obj2) {
                    return WebViewComposableKt.WebViewComposable$lambda$2(webViewComposableModel, i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WebView WebViewComposable$lambda$0$0(final WebViewComposableModel webViewComposableModel, Context context) {
        Intrinsics.checkNotNullParameter(context, "it");
        WebView webView = new WebView(context);
        webView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        webView.getSettings().setAllowFileAccess(false);
        webView.getSettings().setJavaScriptEnabled(true);
        webView.setWebViewClient(new WebViewClient() { // from class: com.disney.wdpro.opp.dine.mvvm.webpage.presentation.composable.WebViewComposableKt$WebViewComposable$1$1$1$1
            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView view, String url) {
                webViewComposableModel.getOnPageFinished().invoke(view, url);
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                Intrinsics.checkNotNullParameter(request, "request");
                return ((Boolean) webViewComposableModel.getShouldOverrideUrlLoading().invoke(view, request)).booleanValue();
            }
        });
        return webView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WebViewComposable$lambda$1$0(WebViewComposableModel webViewComposableModel, String str, String str2, WebView webView) {
        Intrinsics.checkNotNullParameter(webView, "it");
        if (webViewComposableModel.getBaseUrl() != null && webViewComposableModel.getContent() != null) {
            webView.loadDataWithBaseURL(webViewComposableModel.getBaseUrl(), webViewComposableModel.getContent(), str, str2, null);
        } else if (webViewComposableModel.getUrl() != null) {
            String url = webViewComposableModel.getUrl();
            WebViewInstrumentationCallbacks.loadUrlCalled(webView);
            webView.loadUrl(url);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WebViewComposable$lambda$2(WebViewComposableModel webViewComposableModel, int i, m mVar, int i2) {
        WebViewComposable(webViewComposableModel, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
