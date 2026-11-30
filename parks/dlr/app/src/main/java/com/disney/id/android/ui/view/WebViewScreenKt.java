package com.disney.id.android.ui.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.ViewGroup;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.q;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.k0;
import androidx.compose.ui.viewinterop.o;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.network.interceptors.AuthorizationInterceptor;
import com.disney.id.android.network.interceptors.UserAgentInterceptor;
import com.disney.id.android.tracker.CircularEventTrackingQueue;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.id.android.ui.IdentityActivity;
import com.disney.id.android.ui.viewmodel.IdentityViewModel;
import com.disney.wdpro.apcommerce.util.RecyclerViewConstants;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.webView.WebViewInstrumentationCallbacks;
import i1.va;
import i1.z7;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.h;
import n1.m;
import n1.w;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x2.d0;
import z2.g;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a7\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\t\u0010\n\u001a/\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"", "url", "Lcom/disney/id/android/ui/viewmodel/IdentityViewModel;", "viewModel", "", "isLoading", "deviceId", "deviceGrantAssertion", "", "WebViewScreen", "(Ljava/lang/String;Lcom/disney/id/android/ui/viewmodel/IdentityViewModel;ZLjava/lang/String;Ljava/lang/String;Ln1/m;I)V", "WebView", "(Ljava/lang/String;Lcom/disney/id/android/ui/viewmodel/IdentityViewModel;Ljava/lang/String;Ljava/lang/String;Ln1/m;I)V", "IdentitySDK_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
@SourceDebugExtension({"SMAP\nWebViewScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WebViewScreen.kt\ncom/disney/id/android/ui/view/WebViewScreenKt\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,79:1\n70#2:80\n67#2,9:81\n77#2:120\n79#3,6:90\n86#3,3:105\n89#3,2:114\n93#3:119\n347#4,9:96\n356#4,3:116\n4206#5,6:108\n1247#6,6:121\n1247#6,6:127\n*S KotlinDebug\n*F\n+ 1 WebViewScreen.kt\ncom/disney/id/android/ui/view/WebViewScreenKt\n*L\n29#1:80\n29#1:81,9\n29#1:120\n29#1:90,6\n29#1:105,3\n29#1:114,2\n29#1:119\n29#1:96,9\n29#1:116,3\n29#1:108,6\n44#1:121,6\n73#1:127,6\n*E\n"})
public final class WebViewScreenKt {
    @SuppressLint({"SetJavaScriptEnabled"})
    public static final void WebView(@NotNull final String str, @NotNull final IdentityViewModel identityViewModel, @NotNull final String str2, @NotNull final String str3, @Nullable m mVar, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(str, "url");
        Intrinsics.checkNotNullParameter(identityViewModel, "viewModel");
        Intrinsics.checkNotNullParameter(str2, "deviceId");
        Intrinsics.checkNotNullParameter(str3, "deviceGrantAssertion");
        m mVarA = mVar.A(1969257763);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(identityViewModel) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= mVarA.changed(str2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= mVarA.changed(str3) ? 2048 : 1024;
        }
        if (mVarA.e((i2 & 1171) != 1170, i2 & 1)) {
            if (w.P()) {
                w.Y(1969257763, i2, -1, "com.disney.id.android.ui.view.WebView (WebViewScreen.kt:42)");
            }
            boolean zP = mVarA.P(identityViewModel);
            Object objN = mVarA.N();
            if (zP || objN == m.a.a()) {
                objN = new Function1() { // from class: com.disney.id.android.ui.view.d
                    public final Object invoke(Object obj) {
                        return WebViewScreenKt.WebView$lambda$5$lambda$4(identityViewModel, (Context) obj);
                    }
                };
                mVarA.G(objN);
            }
            Function1 function1 = (Function1) objN;
            boolean z = ((i2 & 896) == 256) | ((i2 & 7168) == 2048) | ((i2 & 14) == 4);
            Object objN2 = mVarA.N();
            if (z || objN2 == m.a.a()) {
                objN2 = new Function1() { // from class: com.disney.id.android.ui.view.e
                    public final Object invoke(Object obj) {
                        return WebViewScreenKt.WebView$lambda$7$lambda$6(str2, str3, str, (WebView) obj);
                    }
                };
                mVarA.G(objN2);
            }
            o.b(function1, (androidx.compose.ui.e) null, (Function1) objN2, mVarA, 0, 2);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.id.android.ui.view.f
                public final Object invoke(Object obj, Object obj2) {
                    return WebViewScreenKt.WebView$lambda$8(str, identityViewModel, str2, str3, i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WebView WebView$lambda$5$lambda$4(IdentityViewModel identityViewModel, Context context) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        WebView webView = new WebView(context);
        webView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setLoadWithOverviewMode(true);
        settings.setDomStorageEnabled(true);
        settings.setUseWideViewPort(true);
        settings.setAllowFileAccess(false);
        settings.setBuiltInZoomControls(false);
        webView.setBackgroundColor(k0.j(i0.b.i()));
        webView.setVerticalScrollBarEnabled(false);
        webView.setWebViewClient(identityViewModel.getWebViewClient());
        webView.setTag(IdentityActivity.WEB_VIEW_TAG);
        webView.setVisibility(4);
        identityViewModel.injectBridge(webView);
        webView.getSettings().setUserAgentString(UserAgentInterceptor.INSTANCE.getUserAgent());
        return webView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WebView$lambda$7$lambda$6(String str, String str2, String str3, WebView webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(AuthorizationInterceptor.DEVICE_ID_HEADER, str);
        linkedHashMap.put(AuthorizationInterceptor.DEVICE_TOKEN_HEADER, str2);
        WebViewInstrumentationCallbacks.loadUrlCalled(webView);
        webView.loadUrl(str3, linkedHashMap);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WebView$lambda$8(String str, IdentityViewModel identityViewModel, String str2, String str3, int i, m mVar, int i2) {
        WebView(str, identityViewModel, str2, str3, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void WebViewScreen(@NotNull final String str, @NotNull final IdentityViewModel identityViewModel, final boolean z, @NotNull final String str2, @NotNull final String str3, @Nullable m mVar, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(str, "url");
        Intrinsics.checkNotNullParameter(identityViewModel, "viewModel");
        Intrinsics.checkNotNullParameter(str2, "deviceId");
        Intrinsics.checkNotNullParameter(str3, "deviceGrantAssertion");
        m mVarA = mVar.A(183211923);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(identityViewModel) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= mVarA.t(z) ? CircularEventTrackingQueue.MAXIMUM_NUMBER_OF_REQUESTS : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= mVarA.changed(str2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= mVarA.changed(str3) ? 16384 : 8192;
        }
        if (mVarA.e((i2 & 9363) != 9362, i2 & 1)) {
            if (w.P()) {
                w.Y(183211923, i2, -1, "com.disney.id.android.ui.view.WebViewScreen (WebViewScreen.kt:26)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarF = i3.f(aVar, 0.0f, 1, (Object) null);
            b2.e.a aVar2 = b2.e.a;
            d0 d0VarI = q.i(aVar2.o(), false);
            int iA = h.a(mVarA, 0);
            n1.i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarF);
            g.a aVar3 = g.k0;
            Function0 function0A = aVar3.a();
            if (mVarA.B() == null) {
                h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarI, aVar3.e());
            z4.b(mVarA2, i0VarF, aVar3.g());
            Function2 function2B = aVar3.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iA))) {
                mVarA2.G(Integer.valueOf(iA));
                mVarA2.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA2, eVarE, aVar3.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
            int i3 = i2 >> 3;
            WebView(str, identityViewModel, str2, str3, mVarA, (i2 & RecyclerViewConstants.GUEST_PASS_SELECTION_ITEM) | (i3 & 896) | (i3 & 7168));
            va.l(f2.a.a(wVar.h(aVar, aVar2.e()), z ? 1.0f : 0.0f), z7.a.a(mVarA, z7.b).y(), 0.0f, 0L, 0, mVarA, 0, 28);
            mVarA.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.id.android.ui.view.c
                public final Object invoke(Object obj, Object obj2) {
                    return WebViewScreenKt.WebViewScreen$lambda$1(str, identityViewModel, z, str2, str3, i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WebViewScreen$lambda$1(String str, IdentityViewModel identityViewModel, boolean z, String str2, String str3, int i, m mVar, int i2) {
        WebViewScreen(str, identityViewModel, z, str2, str3, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
