package com.contentsquare.android.sdk;

import android.webkit.ValueCallback;
import android.webkit.WebView;
import androidx.annotation.MainThread;
import com.amazonaws.services.s3.internal.Constants;
import com.contentsquare.android.core.features.logging.Logger;
import com.contentsquare.android.core.utils.ExtensionsKt;
import java.util.Arrays;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class K8 {

    @NotNull
    public static final Pair d = TuplesKt.to((Object) null, "");

    @NotNull
    public final WebView a;
    public boolean b;

    @NotNull
    public final Logger c;

    public K8(@NotNull WebView webView, boolean z) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        this.a = webView;
        this.b = z;
        this.c = new Logger("WebViewJsExecutor");
    }

    public static final void b(K8 k8, Function1 function1, String str) {
        Pair pair;
        Intrinsics.checkNotNullParameter(k8, "this$0");
        Intrinsics.checkNotNullParameter(function1, "$callback");
        k8.getClass();
        if (str == null || str.length() == 0 || StringsKt.equals(str, Constants.NULL_VERSION_ID, true)) {
            k8.a(k8.a, function1);
            return;
        }
        if (k8.b) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                function1.invoke(TuplesKt.to(ExtensionsKt.getStringOrNull(jSONObject, "serializationId"), jSONObject.optString("serializedDom")));
                return;
            } catch (JSONException e) {
                Q2.a(k8.c, "Failed to serialized WebView result callback to JSON", e);
                pair = d;
            }
        } else {
            pair = TuplesKt.to((Object) null, str);
        }
        function1.invoke(pair);
    }

    public final void a(WebView webView, final Function1<? super Pair<String, String>, Unit> function1) {
        webView.evaluateJavascript("JSON.parse(cs_wvt.push(['serializeWebView']));", new ValueCallback() { // from class: com.contentsquare.android.sdk.K8$$ExternalSyntheticLambda0
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                K8.a(this.f$0, function1, (String) obj);
            }
        });
    }

    @MainThread
    public final void c() {
        this.a.evaluateJavascript("window._uxa.push(['webview:analytics:stop'])", null);
    }

    @MainThread
    public final void d() {
        this.a.evaluateJavascript("window._uxa.push(['webview:replay:stop'])", null);
    }

    public static final void a(K8 k8, Function1 function1, String str) {
        Pair pair;
        Intrinsics.checkNotNullParameter(k8, "this$0");
        Intrinsics.checkNotNullParameter(function1, "$callback");
        k8.getClass();
        if (str == null || str.length() == 0 || StringsKt.equals(str, Constants.NULL_VERSION_ID, true)) {
            k8.c.w("Failed to get tracking tag result callback from WebView");
            pair = d;
        } else {
            pair = TuplesKt.to((Object) null, str);
        }
        function1.invoke(pair);
    }

    @MainThread
    public final void b() {
        this.a.evaluateJavascript("window._uxa.push(['webview:replay:start'])", null);
    }

    @MainThread
    public final void a(@NotNull final L1 l1) {
        Intrinsics.checkNotNullParameter(l1, "callback");
        String str = String.format("JSON.parse(window._uxa.push(['serializeWebView', { withAssets: %s }]));", Arrays.copyOf(new Object[]{String.valueOf(this.b)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(this, *args)");
        this.a.evaluateJavascript(str, new ValueCallback() { // from class: com.contentsquare.android.sdk.K8$$ExternalSyntheticLambda1
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                K8.b(this.f$0, l1, (String) obj);
            }
        });
    }

    @MainThread
    public final void a(@NotNull C8 c8) {
        Intrinsics.checkNotNullParameter(c8, "transformerMode");
        String str = String.format("window._uxa.push(['setAssetTransformerMode', '%s']);", Arrays.copyOf(new Object[]{c8.name()}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(this, *args)");
        this.a.evaluateJavascript(str, null);
    }

    @MainThread
    public final void a() {
        this.a.evaluateJavascript("window._uxa.push(['webview:analytics:start'])", null);
    }
}
