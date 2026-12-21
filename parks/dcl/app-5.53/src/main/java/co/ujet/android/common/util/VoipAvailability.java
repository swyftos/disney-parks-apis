package co.ujet.android.common.util;

import android.app.Activity;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.Keep;
import co.ujet.android.api.ApiManager;
import co.ujet.android.api.constant.HttpMethod;
import co.ujet.android.api.lib.HttpRequest;
import co.ujet.android.api.lib.TaskCallbackWrapper;
import co.ujet.android.api.lib.a;
import co.ujet.android.api.lib.b;
import co.ujet.android.api.request.IceTokenRequest;
import co.ujet.android.clean.data.call.IceToken;
import co.ujet.android.common.TaskCallback;
import co.ujet.android.libs.logger.Logger;
import co.ujet.android.modulemanager.EntryPointFactory;
import co.ujet.android.modulemanager.common.UjetModule;
import co.ujet.android.modulemanager.entrypoints.call.CallTransportFactory;
import co.ujet.android.modulemanager.entrypoints.call.Constants;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.WebViewInstrumentation;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lco/ujet/android/common/util/VoipAvailability;", "", "Companion", "TwilioNetworkTestJsInterface", "VoipAvailabilityCallback", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@Instrumented
@SourceDebugExtension({"SMAP\nVoipAvailability.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VoipAvailability.kt\nco/ujet/android/common/util/VoipAvailability\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,317:1\n1755#2,3:318\n1#3:321\n*S KotlinDebug\n*F\n+ 1 VoipAvailability.kt\nco/ujet/android/common/util/VoipAvailability\n*L\n89#1:318,3\n*E\n"})
public final class VoipAvailability {
    public Activity a;
    public ApiManager b;
    public Executor c;
    public WebView d;
    public int f;
    public double g;
    public double i;
    public double j;
    public boolean k;
    public VoipAvailabilityCallback l;
    public final boolean m;
    public final Object e = new TwilioNetworkTestJsInterface();
    public final Object h = new Object();

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004¨\u0006\u0007"}, d2 = {"Lco/ujet/android/common/util/VoipAvailability$Companion;", "", "", "BANDWIDTH_THRESHOLD", "D", "LATENCY_THRESHOLD", "UDP_CONNECTION_THRESHOLD", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001J)\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\t\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lco/ujet/android/common/util/VoipAvailability$TwilioNetworkTestJsInterface;", "", "", "type", "value", AssuranceConstants.BlobKeys.RESPONSE_KEY_ERROR, "", "onBandwidthTested", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "onUdpConnectivityTested", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public final class TwilioNetworkTestJsInterface {
        public TwilioNetworkTestJsInterface() {
        }

        @JavascriptInterface
        @Keep
        public final void onBandwidthTested(String type, String value, String error) {
            Intrinsics.checkNotNullParameter(value, "value");
            Intrinsics.checkNotNullParameter(error, AssuranceConstants.BlobKeys.RESPONSE_KEY_ERROR);
            if (!TextUtils.isEmpty(error) && !Intrinsics.areEqual("undefined", error)) {
                Logger.f("Failed to test the bandwidth by %s", error);
                return;
            }
            try {
                VoipAvailability.this.i = Double.parseDouble(value);
                Logger.e("Bandwidth: %.2f", Double.valueOf(VoipAvailability.this.i));
            } catch (NumberFormatException e) {
                Logger.e("Failed to test the bandwidth by %s, value: %s", e.getMessage(), value);
            }
        }

        @JavascriptInterface
        @Keep
        public final void onUdpConnectivityTested(String type, String value, String error) {
            Intrinsics.checkNotNullParameter(value, "value");
            Intrinsics.checkNotNullParameter(error, AssuranceConstants.BlobKeys.RESPONSE_KEY_ERROR);
            if (!TextUtils.isEmpty(error) && !Intrinsics.areEqual("undefined", error)) {
                Logger.f("Failed to test the UDP connection by %s", error);
                return;
            }
            try {
                VoipAvailability.this.j = Double.parseDouble(value);
                Logger.e("Elapsed time to establish UDP connection: %.2f", Double.valueOf(VoipAvailability.this.j));
            } catch (NumberFormatException e) {
                Logger.e("Failed to test the UDP connection by %s, value: %s", e.getMessage(), value);
            }
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/common/util/VoipAvailability$VoipAvailabilityCallback;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public interface VoipAvailabilityCallback {
        void onFinished();
    }

    public VoipAvailability(Activity activity, ApiManager apiManager, ExecutorService executorService) {
        boolean z;
        this.a = activity;
        this.b = apiManager;
        this.c = executorService;
        List listProvideEntryPoints = EntryPointFactory.INSTANCE.provideEntryPoints(UjetModule.class);
        if (!(listProvideEntryPoints instanceof Collection) || !listProvideEntryPoints.isEmpty()) {
            Iterator it = listProvideEntryPoints.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                } else if (Intrinsics.areEqual(((UjetModule) it.next()).getModuleName(), Constants.TWILIO_CALL_MODULE)) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        this.m = z;
        this.k = false;
        this.i = -1.0d;
        this.j = -1.0d;
        synchronized (this.h) {
            this.f = 0;
            this.g = 0.0d;
            Unit unit = Unit.INSTANCE;
        }
    }

    public static final void a(VoipAvailability voipAvailability, Runnable runnable) {
        voipAvailability.getClass();
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        voipAvailability.a(b.a(new Object[]{15000L}, 1, Locale.ENGLISH, "window.udp_timeout=%d", "format(...)"), runnable);
    }

    public static final void d(VoipAvailability voipAvailability, Runnable runnable) {
        Intrinsics.checkNotNullParameter(voipAvailability, "this$0");
        Intrinsics.checkNotNullParameter(runnable, "$callback");
        voipAvailability.d(runnable);
    }

    public static final void e(VoipAvailability voipAvailability, Runnable runnable) {
        Intrinsics.checkNotNullParameter(voipAvailability, "this$0");
        Intrinsics.checkNotNullParameter(runnable, "$callback");
        voipAvailability.a("window.test.udp.run(function (result) { window.ujetAndroid.onUdpConnectivityTested(result.type, result.value, result.error);});", runnable);
    }

    public final void b(final Runnable runnable) {
        e(new Runnable() { // from class: co.ujet.android.common.util.VoipAvailability$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                VoipAvailability.b(this.f$0, runnable);
            }
        });
    }

    public final void c(final Runnable runnable) {
        Activity activity = this.a;
        if (activity == null) {
            return;
        }
        Object systemService = activity.getSystemService("connectivity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        NetworkInfo networkInfo = ((ConnectivityManager) systemService).getNetworkInfo(1);
        a((networkInfo == null || !networkInfo.isConnected()) ? new Runnable() { // from class: co.ujet.android.common.util.VoipAvailability$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                VoipAvailability.d(this.f$0, runnable);
            }
        } : new Runnable() { // from class: co.ujet.android.common.util.VoipAvailability$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                VoipAvailability.c(this.f$0, runnable);
            }
        });
    }

    public static final void b(VoipAvailability voipAvailability, Runnable runnable) {
        Intrinsics.checkNotNullParameter(voipAvailability, "this$0");
        Intrinsics.checkNotNullParameter(runnable, "$callback");
        voipAvailability.a("window.test.bandwidth.run(function (result) { window.ujetAndroid.onBandwidthTested(result.type, result.value, result.error);});", runnable);
    }

    public static final void c(VoipAvailability voipAvailability, Runnable runnable) {
        Intrinsics.checkNotNullParameter(voipAvailability, "this$0");
        Intrinsics.checkNotNullParameter(runnable, "$callback");
        voipAvailability.b(runnable);
    }

    public final void d(final Runnable runnable) {
        e(new Runnable() { // from class: co.ujet.android.common.util.VoipAvailability$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                VoipAvailability.e(this.f$0, runnable);
            }
        });
    }

    public final void e(final Runnable runnable) {
        if (this.b == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(EntryPointFactory.INSTANCE.provideEntryPoint(CallTransportFactory.class));
        ApiManager apiManager = this.b;
        if (apiManager != null) {
            TaskCallback<IceToken[]> taskCallback = new TaskCallback<IceToken[]>() { // from class: co.ujet.android.common.util.VoipAvailability$setPublicTurnTokens$1
                @Override // co.ujet.android.common.TaskCallback
                public final void onTaskFailure() {
                    Logger.f("Failed to get the token for ICE", new Object[0]);
                    runnable.run();
                }

                @Override // co.ujet.android.common.TaskCallback
                public final void onTaskSuccess(IceToken[] iceTokenArr) {
                    IceToken[] iceTokenArr2 = iceTokenArr;
                    Intrinsics.checkNotNullParameter(iceTokenArr2, "iceTokens");
                    String strA = iceTokenArr2.length > 0 ? iceTokenArr2[0].a() : null;
                    if (strA == null) {
                        Logger.e("Couldn't get the ice token for Twilio", new Object[0]);
                        runnable.run();
                    } else {
                        VoipAvailability voipAvailability = this.a;
                        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                        voipAvailability.a(a.a(new Object[]{strA}, 1, "window.publicTurn=JSON.parse('%s');", "format(...)"), runnable);
                    }
                }
            };
            Intrinsics.checkNotNullParameter(arrayList, "callTransportFactories");
            Intrinsics.checkNotNullParameter(taskCallback, "callback");
            HttpRequest.Builder builder = new HttpRequest.Builder(apiManager.d, "calls/ice_tokens", HttpMethod.Post);
            builder.g = apiManager.b.serialize(new IceTokenRequest(arrayList));
            builder.a("Content-Type", "application/json; charset=UTF-8");
            apiManager.c.a(builder.a(), IceToken[].class, new TaskCallbackWrapper(taskCallback));
        }
    }

    public final void b() {
        a();
        if (this.m) {
            c(new Runnable() { // from class: co.ujet.android.common.util.VoipAvailability$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    VoipAvailability.b(this.f$0);
                }
            });
        }
    }

    public static final void b(VoipAvailability voipAvailability) {
        Intrinsics.checkNotNullParameter(voipAvailability, "this$0");
        voipAvailability.k = true;
        VoipAvailabilityCallback voipAvailabilityCallback = voipAvailability.l;
        if (voipAvailabilityCallback != null) {
            voipAvailabilityCallback.onFinished();
        }
    }

    public final void a(final Runnable runnable) {
        Activity activity = this.a;
        Context applicationContext = activity != null ? activity.getApplicationContext() : null;
        if (applicationContext == null) {
            return;
        }
        if (this.d != null) {
            runnable.run();
            return;
        }
        if (WebViewUtil.b(applicationContext)) {
            Logger.f("Web view is disabled", new Object[0]);
            WebViewUtil.a(applicationContext);
            return;
        }
        WebView webView = new WebView(applicationContext);
        this.d = webView;
        WebSettings settings = webView.getSettings();
        if (settings != null) {
            settings.setJavaScriptEnabled(true);
        }
        WebView webView2 = this.d;
        WebSettings settings2 = webView2 != null ? webView2.getSettings() : null;
        if (settings2 != null) {
            settings2.setCacheMode(2);
        }
        WebView webView3 = this.d;
        if (webView3 != null) {
            webView3.setWebChromeClient(new WebChromeClient());
        }
        WebView webView4 = this.d;
        if (webView4 != null) {
            webView4.setWebViewClient(new WebViewClient() { // from class: co.ujet.android.common.util.VoipAvailability$addWebView$1
                @Override // android.webkit.WebViewClient
                public final void onPageFinished(WebView webView5, String str) {
                    Intrinsics.checkNotNullParameter(webView5, "view");
                    Intrinsics.checkNotNullParameter(str, "url");
                    super.onPageFinished(webView5, str);
                    VoipAvailability.a(this.a, runnable);
                }
            });
        }
        WebView webView5 = this.d;
        if (webView5 != null) {
            WebViewInstrumentation.loadUrl(webView5, "file:///android_asset/twilio/twilio-network-test.html");
        }
        WebView webView6 = this.d;
        if (webView6 != null) {
            webView6.addJavascriptInterface(this.e, "ujetAndroid");
        }
        Activity activity2 = this.a;
        if (activity2 != null) {
            activity2.addContentView(this.d, new ViewGroup.LayoutParams(0, 0));
        }
    }

    public final void a(final String str, final Runnable runnable) {
        WebView webView = this.d;
        if (webView == null) {
            return;
        }
        webView.evaluateJavascript(str, new ValueCallback() { // from class: co.ujet.android.common.util.VoipAvailability$$ExternalSyntheticLambda6
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                VoipAvailability.a(str, runnable, (String) obj);
            }
        });
    }

    public static final void a(String str, Runnable runnable, String str2) {
        Intrinsics.checkNotNullParameter(str, "$script");
        Logger.a("%s\n=>%s", str, str2);
        if (runnable != null) {
            runnable.run();
        }
    }

    public final boolean a(double d) {
        if (1.0d <= d) {
            return false;
        }
        if (this.m) {
            double d2 = this.i;
            if (0.0d <= d2 && d2 < 10.0d * d) {
                return false;
            }
            double d3 = this.j;
            if (0.0d <= d3 && (((double) 1) - d) * 15000.0d < d3) {
                return false;
            }
        }
        synchronized (this.h) {
            int i = this.f;
            if (i > 0 && (((double) 1) - d) * 10000.0d < this.g / ((double) i)) {
                return false;
            }
            Unit unit = Unit.INSTANCE;
            return true;
        }
    }

    public final void a() {
        if (this.c == null) {
            return;
        }
        for (int i = 0; i < 3; i++) {
            Executor executor = this.c;
            if (executor != null) {
                executor.execute(new Runnable() { // from class: co.ujet.android.common.util.VoipAvailability$$ExternalSyntheticLambda3
                    @Override // java.lang.Runnable
                    public final void run() throws Throwable {
                        VoipAvailability.a(this.f$0);
                    }
                });
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x004c  */
    /* JADX WARN: Code duplicated, block: B:35:0x0077 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x004f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x007d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static final void a(VoipAvailability voipAvailability) throws Throwable {
        IOException e;
        Socket socket;
        long jElapsedRealtime;
        Intrinsics.checkNotNullParameter(voipAvailability, "this$0");
        Socket socket2 = null;
        try {
            try {
                long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                InetSocketAddress inetSocketAddress = new InetSocketAddress("google.com", 80);
                socket = new Socket();
                try {
                    socket.setSoTimeout(11000);
                    socket.connect(inetSocketAddress, 11000);
                    socket.close();
                    jElapsedRealtime = SystemClock.elapsedRealtime() - jElapsedRealtime2;
                    socket.close();
                } catch (IOException e2) {
                    e = e2;
                    try {
                        e.printStackTrace();
                        jElapsedRealtime = -1;
                        if (socket != null) {
                            socket.close();
                        }
                        if (jElapsedRealtime > 0) {
                            synchronized (voipAvailability.h) {
                                int i = voipAvailability.f + 1;
                                voipAvailability.f = i;
                                double d = voipAvailability.g + jElapsedRealtime;
                                voipAvailability.g = d;
                                Logger.e("Average latency to Google: %f, count: %d", Double.valueOf(d / ((double) i)), Integer.valueOf(voipAvailability.f));
                                Unit unit = Unit.INSTANCE;
                            }
                        }
                    } catch (Throwable th) {
                        th = th;
                        socket2 = socket;
                        socket = socket2;
                        if (socket != null) {
                            try {
                                socket.close();
                            } catch (IOException e3) {
                                e3.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (socket != null) {
                        socket.close();
                    }
                    throw th;
                }
            } catch (IOException e4) {
                e4.printStackTrace();
            }
        } catch (IOException e5) {
            e = e5;
            socket = null;
        } catch (Throwable th3) {
            th = th3;
            socket = socket2;
            if (socket != null) {
                socket.close();
            }
            throw th;
        }
        if (jElapsedRealtime > 0) {
            synchronized (voipAvailability.h) {
                int i2 = voipAvailability.f + 1;
                voipAvailability.f = i2;
                double d2 = voipAvailability.g + jElapsedRealtime;
                voipAvailability.g = d2;
                Logger.e("Average latency to Google: %f, count: %d", Double.valueOf(d2 / ((double) i2)), Integer.valueOf(voipAvailability.f));
                Unit unit2 = Unit.INSTANCE;
            }
        }
    }
}
