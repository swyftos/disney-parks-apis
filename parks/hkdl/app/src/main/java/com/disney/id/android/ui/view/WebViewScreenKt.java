package com.disney.id.android.ui.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.ViewGroup;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.p;
import androidx.compose.foundation.layout.v;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.k0;
import com.disney.id.android.network.interceptors.AuthorizationInterceptor;
import com.disney.id.android.network.interceptors.UserAgentInterceptor;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.id.android.ui.IdentityActivity;
import com.disney.id.android.ui.viewmodel.IdentityViewModel;
import com.google.android.gms.vision.barcode.Barcode;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.webView.WebViewInstrumentationCallbacks;
import g1.qa;
import g1.u7;
import java.util.LinkedHashMap;
import k1.c0;
import k1.d3;
import k1.g;
import k1.k2;
import k1.q3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import u2.d0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\u001a5\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0003H\u0001¢\u0006\u0002\u0010\n\u001a-\u0010\u000b\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0003H\u0001¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"WebViewScreen", "", "url", "", "viewModel", "Lcom/disney/id/android/ui/viewmodel/IdentityViewModel;", "isLoading", "", "deviceId", "deviceGrantAssertion", "(Ljava/lang/String;Lcom/disney/id/android/ui/viewmodel/IdentityViewModel;ZLjava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "WebView", "(Ljava/lang/String;Lcom/disney/id/android/ui/viewmodel/IdentityViewModel;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "IdentitySDK_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nWebViewScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WebViewScreen.kt\ncom/disney/id/android/ui/view/WebViewScreenKt\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,79:1\n70#2:80\n67#2,9:81\n77#2:120\n79#3,6:90\n86#3,3:105\n89#3,2:114\n93#3:119\n347#4,9:96\n356#4,3:116\n4206#5,6:108\n1247#6,6:121\n1247#6,6:127\n*S KotlinDebug\n*F\n+ 1 WebViewScreen.kt\ncom/disney/id/android/ui/view/WebViewScreenKt\n*L\n29#1:80\n29#1:81,9\n29#1:120\n29#1:90,6\n29#1:105,3\n29#1:114,2\n29#1:119\n29#1:96,9\n29#1:116,3\n29#1:108,6\n44#1:121,6\n73#1:127,6\n*E\n"})
public final class WebViewScreenKt {
    @SuppressLint({"SetJavaScriptEnabled"})
    public static final void WebView(final String str, final IdentityViewModel identityViewModel, final String str2, final String str3, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(str, "url");
        Intrinsics.checkNotNullParameter(identityViewModel, "viewModel");
        Intrinsics.checkNotNullParameter(str2, "deviceId");
        Intrinsics.checkNotNullParameter(str3, "deviceGrantAssertion");
        Composer composerD = composer.D(1969257763);
        if ((i & 6) == 0) {
            i2 = (composerD.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.R(identityViewModel) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerD.changed(str2) ? 256 : Barcode.ITF;
        }
        if ((i & 3072) == 0) {
            i2 |= composerD.changed(str3) ? 2048 : Barcode.UPC_E;
        }
        if (composerD.g((i2 & 1171) != 1170, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1969257763, i2, -1, "com.disney.id.android.ui.view.WebView (WebViewScreen.kt:42)");
            }
            boolean zR = composerD.R(identityViewModel);
            Object objO = composerD.O();
            if (zR || objO == Composer.a.a()) {
                objO = new Function1() { // from class: com.disney.id.android.ui.view.d
                    public final Object invoke(Object obj) {
                        return WebViewScreenKt.WebView$lambda$5$lambda$4(identityViewModel, (Context) obj);
                    }
                };
                composerD.I(objO);
            }
            Function1 function1 = (Function1) objO;
            boolean z = ((i2 & 896) == 256) | ((i2 & 7168) == 2048) | ((i2 & 14) == 4);
            Object objO2 = composerD.O();
            if (z || objO2 == Composer.a.a()) {
                objO2 = new Function1() { // from class: com.disney.id.android.ui.view.e
                    public final Object invoke(Object obj) {
                        return WebViewScreenKt.WebView$lambda$7$lambda$6(str2, str3, str, (WebView) obj);
                    }
                };
                composerD.I(objO2);
            }
            androidx.compose.ui.viewinterop.d.a(function1, (Modifier) null, (Function1) objO2, composerD, 0, 2);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: com.disney.id.android.ui.view.f
                public final Object invoke(Object obj, Object obj2) {
                    return WebViewScreenKt.WebView$lambda$8(str, identityViewModel, str2, str3, i, (Composer) obj, ((Integer) obj2).intValue());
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
        webView.setBackgroundColor(k0.k(i0.b.h()));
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
    public static final Unit WebView$lambda$8(String str, IdentityViewModel identityViewModel, String str2, String str3, int i, Composer composer, int i2) {
        WebView(str, identityViewModel, str2, str3, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void WebViewScreen(final String str, final IdentityViewModel identityViewModel, final boolean z, final String str2, final String str3, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(str, "url");
        Intrinsics.checkNotNullParameter(identityViewModel, "viewModel");
        Intrinsics.checkNotNullParameter(str2, "deviceId");
        Intrinsics.checkNotNullParameter(str3, "deviceGrantAssertion");
        Composer composerD = composer.D(183211923);
        if ((i & 6) == 0) {
            i2 = (composerD.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.R(identityViewModel) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerD.w(z) ? 256 : Barcode.ITF;
        }
        if ((i & 3072) == 0) {
            i2 |= composerD.changed(str2) ? Barcode.PDF417 : Barcode.UPC_E;
        }
        if ((i & 24576) == 0) {
            i2 |= composerD.changed(str3) ? 16384 : 8192;
        }
        if (composerD.g((i2 & 9363) != 9362, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(183211923, i2, -1, "com.disney.id.android.ui.view.WebViewScreen (WebViewScreen.kt:26)");
            }
            Modifier.a aVar = Modifier.a;
            Modifier modifierF = g3.f(aVar, 0.0f, 1, (Object) null);
            y1.e.a aVar2 = y1.e.a;
            d0 d0VarI = p.i(aVar2.o(), false);
            int iA = g.a(composerD, 0);
            c0 c0VarI = composerD.i();
            Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierF);
            w2.g.a aVar3 = w2.g.y0;
            Function0 function0A = aVar3.a();
            if (composerD.E() == null) {
                g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            Composer composerA = q3.a(composerD);
            q3.b(composerA, d0VarI, aVar3.e());
            q3.b(composerA, c0VarI, aVar3.g());
            Function2 function2B = aVar3.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE, aVar3.f());
            v vVar = v.a;
            int i3 = i2 >> 3;
            WebView(str, identityViewModel, str2, str3, composerD, (i2 & 126) | (i3 & 896) | (i3 & 7168));
            qa.l(c2.a.a(vVar.k(aVar, aVar2.e()), z ? 1.0f : 0.0f), u7.a.a(composerD, u7.b).v(), 0.0f, 0L, 0, composerD, 0, 28);
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: com.disney.id.android.ui.view.c
                public final Object invoke(Object obj, Object obj2) {
                    return WebViewScreenKt.WebViewScreen$lambda$1(str, identityViewModel, z, str2, str3, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WebViewScreen$lambda$1(String str, IdentityViewModel identityViewModel, boolean z, String str2, String str3, int i, Composer composer, int i2) {
        WebViewScreen(str, identityViewModel, z, str2, str3, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }
}
