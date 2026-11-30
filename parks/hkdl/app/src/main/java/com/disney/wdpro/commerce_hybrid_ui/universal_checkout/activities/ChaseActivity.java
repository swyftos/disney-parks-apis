package com.disney.wdpro.commerce_hybrid_ui.universal_checkout.activities;

import android.R;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.util.Base64;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import android.widget.ProgressBar;
import bp.a;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.disney.wdpro.aligator.d;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.activities.ChaseActivity;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.config.RemoteConfigurationKt;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.support.activities.f;
import com.disney.wdpro.support.dialog.h;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.google.common.base.v;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.webView.WebViewInstrumentationCallbacks;
import com.squareup.otto.Subscribe;
import com.wdpr.ee.ra.rahybrid.coordinator.HybridCoordinator;
import eo.b;
import eo.c;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Map;
import javax.inject.Inject;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 r2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001sB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u0005J\u000f\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\u0005J9\u0010\u0013\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000e2\u0012\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00110\u0010\"\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010\"\u001a\u00020\t2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\tH\u0016¢\u0006\u0004\b$\u0010\u0005J\u000f\u0010%\u001a\u00020\tH\u0016¢\u0006\u0004\b%\u0010\u0005J\u000f\u0010&\u001a\u00020\tH\u0016¢\u0006\u0004\b&\u0010\u0005J\u000f\u0010'\u001a\u00020\tH\u0016¢\u0006\u0004\b'\u0010\u0005J\u0017\u0010*\u001a\u00020\t2\u0006\u0010)\u001a\u00020(H\u0007¢\u0006\u0004\b*\u0010+J\u0015\u0010-\u001a\u00020\t2\u0006\u0010,\u001a\u00020\u0017¢\u0006\u0004\b-\u0010.J\r\u0010/\u001a\u00020\t¢\u0006\u0004\b/\u0010\u0005J\u0017\u00101\u001a\u00020\t2\b\u00100\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b1\u00102J1\u00105\u001a\u00020\t2\b\u00100\u001a\u0004\u0018\u00010\f2\u0006\u00103\u001a\u00020\u00062\u0006\u0010,\u001a\u00020\u00172\u0006\u00104\u001a\u00020\u0006H\u0016¢\u0006\u0004\b5\u00106J\u0017\u00109\u001a\u00020\t2\u0006\u00108\u001a\u000207H\u0007¢\u0006\u0004\b9\u0010:J\u0017\u0010;\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\fH\u0007¢\u0006\u0004\b;\u00102J\u0017\u0010<\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\fH\u0007¢\u0006\u0004\b<\u00102J#\u0010?\u001a\u00020\t2\b\u0010>\u001a\u0004\u0018\u00010=2\b\u00100\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b?\u0010@R\u0018\u0010A\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0018\u0010D\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0018\u0010G\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0018\u0010J\u001a\u0004\u0018\u00010I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0018\u0010M\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0018\u0010P\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0018\u0010S\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0018\u0010V\u001a\u0004\u0018\u00010U8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u0018\u0010Y\u001a\u0004\u0018\u00010X8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u0016\u0010[\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b[\u0010\\R\"\u0010^\u001a\u00020]8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b^\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR\"\u0010e\u001a\u00020d8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\be\u0010f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR\"\u0010l\u001a\u00020k8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bl\u0010m\u001a\u0004\bn\u0010o\"\u0004\bp\u0010q¨\u0006t"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/activities/ChaseActivity;", "Lcom/disney/wdpro/support/activities/f;", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/f$c;", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/f$b;", "<init>", "()V", "", "Y1", "()Z", "", "r2", "g2", "", "initialScriptToEvaluate", "Landroid/webkit/ValueCallback;", "callback", "", "", UXProxyConstants.FlowControl.PARAMS_KEY, "o2", "(Ljava/lang/String;Landroid/webkit/ValueCallback;[Ljava/lang/Object;)Z", "Landroid/text/SpannableString;", "spannableString", "", "index", "path", "W1", "(Landroid/text/SpannableString;ILjava/lang/String;)V", "Landroid/content/Context;", "base", "attachBaseContext", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "onBackPressed", "K", "onDestroy", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LoginDataEvent;", "loginDataEvent", "onLoginEvent", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LoginDataEvent;)V", "progressValue", "p2", "(I)V", "hideLoader", "url", "q2", "(Ljava/lang/String;)V", "showLoader", "onFinishedCalled", "k2", "(Ljava/lang/String;ZIZ)V", "Lgo/a$a;", "event", "onFetchJwtToken", "(Lgo/a$a;)V", "getPDFDocument", "onFinish", "", "alertMessage", "a1", "(Ljava/lang/CharSequence;Ljava/lang/String;)V", "startUrl", "Ljava/lang/String;", "Landroid/webkit/WebView;", "webView", "Landroid/webkit/WebView;", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "coordinator", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/f;", "universalCheckoutHelper", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/f;", "Landroid/view/View;", "loaderContainer", "Landroid/view/View;", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "loader", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "Landroid/widget/ProgressBar;", "progressBar", "Landroid/widget/ProgressBar;", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "webViewHeader", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "Leo/b;", "jsWebViewBridge", "Leo/b;", "originalContext", "Landroid/content/Context;", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "remoteConfiguration", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "c2", "()Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "setRemoteConfiguration", "(Lcom/disney/wdpro/commons/config/RemoteConfiguration;)V", "Lbp/a;", "appVersionUtils", "Lbp/a;", "Z1", "()Lbp/a;", "setAppVersionUtils", "(Lbp/a;)V", "Lgo/a;", "universalCheckoutDataManager", "Lgo/a;", "f2", "()Lgo/a;", "setUniversalCheckoutDataManager", "(Lgo/a;)V", "Companion", "a", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nChaseActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChaseActivity.kt\ncom/disney/wdpro/commerce_hybrid_ui/universal_checkout/activities/ChaseActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,552:1\n1#2:553\n29#3:554\n29#3:555\n*S KotlinDebug\n*F\n+ 1 ChaseActivity.kt\ncom/disney/wdpro/commerce_hybrid_ui/universal_checkout/activities/ChaseActivity\n*L\n426#1:554\n435#1:555\n*E\n"})
public final class ChaseActivity extends f implements com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f.c, com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f.b {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Inject
    public a appVersionUtils;
    private HybridCoordinator coordinator;
    private b jsWebViewBridge;
    private VistaRadialLoader loader;
    private View loaderContainer;
    private Context originalContext;
    private ProgressBar progressBar;

    @Inject
    public RemoteConfiguration remoteConfiguration;
    private String startUrl;
    private com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f universalCheckoutHelper;
    private WebView webView;
    private SnowballHeader webViewHeader;

    /* JADX INFO: renamed from: com.disney.wdpro.commerce_hybrid_ui.universal_checkout.activities.ChaseActivity$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u000f\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/activities/ChaseActivity$a;", "", "<init>", "()V", "Landroid/app/Activity;", "currentActivity", "", "url", "Landroid/content/Intent;", "a", "(Landroid/app/Activity;Ljava/lang/String;)Landroid/content/Intent;", "", "CHASE_REQUEST_CODE", "I", "DISMISS_DVIC_RESULT_CODE", "BUNDLE_URL", "Ljava/lang/String;", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final Intent a(Activity currentActivity, String url) {
            Intent intent = new Intent(currentActivity, (Class<?>) ChaseActivity.class);
            intent.putExtra("BUNDLE_URL", url);
            intent.putExtra("aligator_extra_activity_type", d.STACK);
            return intent;
        }

        private Companion() {
        }
    }

    private final void W1(SpannableString spannableString, int index, String path) {
        if (index != -1) {
            spannableString.setSpan(new jo.a(), index, path.length() + index, 33);
        }
    }

    private final boolean Y1() {
        boolean zAreEqual;
        String url;
        WebView webView = this.webView;
        Boolean boolValueOf = null;
        if ((webView != null ? webView.getUrl() : null) != null) {
            String str = this.startUrl;
            if (str != null) {
                WebView webView2 = this.webView;
                if (webView2 != null && (url = webView2.getUrl()) != null) {
                    boolValueOf = Boolean.valueOf(StringsKt.contains$default(url, str, false, 2, (Object) null));
                }
                zAreEqual = Intrinsics.areEqual(boolValueOf, Boolean.FALSE);
            } else {
                zAreEqual = false;
            }
            if (zAreEqual) {
                WebView webView3 = this.webView;
                if (webView3 != null && webView3.canGoBack()) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void g2() {
        runOnUiThread(new Runnable() { // from class: ao.a
            @Override // java.lang.Runnable
            public final void run() {
                ChaseActivity.i2(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i2(ChaseActivity chaseActivity) {
        try {
            chaseActivity.o2("require('appkit-utilities/jsBridge/handlers').jsHandlers.shouldNativeHandleButtonPressed(\"%s\")", new ValueCallback() { // from class: ao.d
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    ChaseActivity.j2((String) obj);
                }
            }, "CANCEL");
        } catch (Exception e) {
            ExceptionsKt.stackTraceToString(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j2(String str) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l2(String str, ChaseActivity chaseActivity, DialogInterface dialogInterface, int i) {
        com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f fVar;
        Intrinsics.checkNotNull(str);
        if (StringsKt.contains$default(str, "chase-gateway", false, 2, (Object) null) && (fVar = chaseActivity.universalCheckoutHelper) != null) {
            fVar.b0();
        }
        com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f fVar2 = chaseActivity.universalCheckoutHelper;
        if (fVar2 != null) {
            fVar2.c(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n2(ChaseActivity chaseActivity, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(dialogInterface, "dialog");
        com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f fVar = chaseActivity.universalCheckoutHelper;
        if (fVar != null) {
            fVar.a0();
        }
        dialogInterface.dismiss();
    }

    private final boolean o2(String initialScriptToEvaluate, ValueCallback<String> callback, Object... params) {
        try {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            Object[] objArrCopyOf = Arrays.copyOf(params, params.length);
            String str = String.format(initialScriptToEvaluate, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            WebView webView = this.webView;
            if (webView == null) {
                return true;
            }
            webView.evaluateJavascript(str, callback);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    private final void r2() {
        WebView webView = this.webView;
        if (webView != null) {
            webView.goBack();
        }
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f.c
    public void K() {
    }

    public final a Z1() {
        a aVar = this.appVersionUtils;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appVersionUtils");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f.b
    public void a1(CharSequence alertMessage, final String url) {
        SpannableString spannableString = new SpannableString(StringsKt.replace$default(String.valueOf(alertMessage), "®", "®", false, 4, (Object) null));
        String string = spannableString.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        int iIndexOf$default = StringsKt.indexOf$default(string, "®", 0, false, 6, (Object) null);
        String string2 = spannableString.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        int iLastIndexOf$default = StringsKt.lastIndexOf$default(string2, "®", 0, false, 6, (Object) null);
        W1(spannableString, iIndexOf$default, "®");
        W1(spannableString, iLastIndexOf$default, "®");
        new h.a(this).f(spannableString).e(false).i(zm.f.universal_checkout_common_continue, new DialogInterface.OnClickListener() { // from class: ao.b
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                ChaseActivity.l2(url, this, dialogInterface, i);
            }
        }).g(getString(R.string.cancel), new DialogInterface.OnClickListener() { // from class: ao.c
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                ChaseActivity.n2(this.a, dialogInterface, i);
            }
        }).l();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void attachBaseContext(Context base) {
        Intrinsics.checkNotNullParameter(base, "base");
        super/*com.disney.wdpro.commons.d*/.attachBaseContext(base);
        this.originalContext = base;
    }

    public final RemoteConfiguration c2() {
        RemoteConfiguration remoteConfiguration = this.remoteConfiguration;
        if (remoteConfiguration != null) {
            return remoteConfiguration;
        }
        Intrinsics.throwUninitializedPropertyAccessException("remoteConfiguration");
        return null;
    }

    public final go.a f2() {
        Intrinsics.throwUninitializedPropertyAccessException("universalCheckoutDataManager");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JavascriptInterface
    public final void getPDFDocument(String params) {
        Intrinsics.checkNotNullParameter(params, UXProxyConstants.FlowControl.PARAMS_KEY);
        eo.a aVar = eo.a.INSTANCE;
        Map<String, String> mapA = aVar.a(params);
        if (mapA == null) {
            LogInstrumentation.e(ChaseActivity.class.getSimpleName(), "paramsMap is null");
            g2();
            return;
        }
        String str = mapA.get("contentType");
        String str2 = mapA.get("url");
        String str3 = mapA.get("data");
        if (str3 != null && str3.length() != 0) {
            try {
                String strDecode = URLDecoder.decode(str3, StandardCharsets.UTF_8.name());
                c cVar = c.INSTANCE;
                cVar.viewPdfFile(cVar.writeBytesAsFile(this, Base64.decode(strDecode, 0)), this, aVar.b(this));
                return;
            } catch (Exception e) {
                ExceptionsKt.stackTraceToString(e);
                g2();
                return;
            }
        }
        if (str2 == null || str2.length() == 0) {
            g2();
            return;
        }
        try {
            if (StringsKt.equals(str, "pdf", true)) {
                Intent intent = new Intent("android.intent.action.VIEW");
                String strDecode2 = URLDecoder.decode(str2, StandardCharsets.UTF_8.name());
                Intrinsics.checkNotNullExpressionValue(strDecode2, "decode(...)");
                intent.setDataAndType(Uri.parse(strDecode2), "application/pdf");
                intent.addFlags(1);
                startActivity(intent);
                return;
            }
            if (!StringsKt.equals(str, "html", true)) {
                g2();
                return;
            }
            Intent intent2 = new Intent("android.intent.action.VIEW");
            String strDecode3 = URLDecoder.decode(str2, StandardCharsets.UTF_8.name());
            Intrinsics.checkNotNullExpressionValue(strDecode3, "decode(...)");
            intent2.setData(Uri.parse(strDecode3));
            intent2.addFlags(1);
            startActivity(intent2);
        } catch (Exception e2) {
            ExceptionsKt.stackTraceToString(e2);
            g2();
        }
    }

    public final void hideLoader() {
        VistaRadialLoader vistaRadialLoader = this.loader;
        if (vistaRadialLoader != null) {
            vistaRadialLoader.stop();
        }
        View view = this.loaderContainer;
        if (view != null) {
            view.setVisibility(8);
        }
        ProgressBar progressBar = this.progressBar;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f.c
    public void k2(String url, boolean showLoader, int progressValue, boolean onFinishedCalled) {
        WebView webView;
        if (url == null || !StringsKt.contains$default(url, "visa-card", false, 2, (Object) null)) {
            SnowballHeader snowballHeader = this.webViewHeader;
            if (snowballHeader != null) {
                snowballHeader.setVisibility(0);
            }
        } else {
            SnowballHeader snowballHeader2 = this.webViewHeader;
            if (snowballHeader2 != null) {
                snowballHeader2.setVisibility(8);
            }
        }
        if (showLoader) {
            p2(progressValue);
        } else {
            hideLoader();
            if (Z1().b(RemoteConfigurationKt.getAsString(c2(), "minAppVersionForChaseDAO"), false) && onFinishedCalled && (webView = this.webView) != null) {
                WebViewInstrumentationCallbacks.loadUrlCalled(webView);
                webView.loadUrl("javascript:" + ((String) null));
            }
        }
        if (url != null) {
            q2(url);
        }
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f.c
    public void onBackPressed() {
        com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f fVar;
        HybridCoordinator hybridCoordinator = this.coordinator;
        if (hybridCoordinator != null) {
            Intrinsics.checkNotNull(hybridCoordinator);
            if (hybridCoordinator.getHybridFragment() != null && (fVar = this.universalCheckoutHelper) != null && fVar.getIsModalOpened()) {
                HybridCoordinator hybridCoordinator2 = this.coordinator;
                Intrinsics.checkNotNull(hybridCoordinator2);
                hybridCoordinator2.getHybridFragment().sendBackButtonEvent();
                return;
            }
        }
        if (Y1()) {
            r2();
            return;
        }
        SnowballHeader snowballHeader = this.webViewHeader;
        if (snowballHeader == null || snowballHeader.getVisibility() != 8) {
            super.onBackPressed();
        } else {
            f2();
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(Bundle savedInstanceState) {
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.commerce_hybrid_ui.common.di.CommerceHybridComponentProvider");
        ((jn.b) application).a();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onDestroy() {
        super/*androidx.appcompat.app.d*/.onDestroy();
        c cVar = c.INSTANCE;
        cVar.deletePdfAgreementsDir(cVar.getPdfAgreementsDir(this));
        WebView webView = this.webView;
        if (webView != null) {
            webView.clearCache(true);
        }
        WebView webView2 = this.webView;
        if (webView2 != null) {
            webView2.stopLoading();
        }
    }

    @Subscribe
    public final void onFetchJwtToken(go.a.C0078a event) {
        Intrinsics.checkNotNullParameter(event, "event");
        com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f fVar = this.universalCheckoutHelper;
        if (fVar != null) {
            fVar.W();
        }
    }

    @JavascriptInterface
    public final void onFinish(String params) {
        Intrinsics.checkNotNullParameter(params, UXProxyConstants.FlowControl.PARAMS_KEY);
        f2();
        throw null;
    }

    @Subscribe
    public final void onLoginEvent(ProfileManager.LoginDataEvent loginDataEvent) {
        Intrinsics.checkNotNullParameter(loginDataEvent, "loginDataEvent");
        if (loginDataEvent.isSuccess()) {
            f2();
            throw null;
        }
        hideLoader();
        com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f fVar = this.universalCheckoutHelper;
        if (fVar != null) {
            fVar.k0(true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onResume() {
        super/*com.disney.wdpro.commons.d*/.onResume();
        com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f fVar = this.universalCheckoutHelper;
        if (fVar != null) {
            fVar.l0();
        }
    }

    public final void p2(int progressValue) {
        VistaRadialLoader vistaRadialLoader = this.loader;
        if (vistaRadialLoader != null) {
            vistaRadialLoader.B();
        }
        ProgressBar progressBar = this.progressBar;
        if (progressBar != null) {
            progressBar.setVisibility(0);
        }
        ProgressBar progressBar2 = this.progressBar;
        if (progressBar2 != null) {
            progressBar2.setProgress(progressValue);
        }
        View view = this.loaderContainer;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    public final void q2(String url) {
        String host;
        if (v.b(url)) {
            host = null;
        } else {
            try {
                host = new URI(url).getHost();
            } catch (URISyntaxException e) {
                e.printStackTrace();
                host = null;
            }
        }
        SnowballHeader snowballHeader = this.webViewHeader;
        if (snowballHeader != null) {
            snowballHeader.setHeaderTitle(host);
        }
    }
}
