package yj;

import android.webkit.ValueCallback;
import android.webkit.WebView;
import java.util.Arrays;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class k9 {
    public static final Pair d = TuplesKt.to((Object) null, "");
    public final WebView a;
    public boolean b;
    public final aj.c c;

    public k9(WebView webView, boolean z) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        this.a = webView;
        this.b = z;
        this.c = new aj.c("WebViewJsExecutor");
    }

    public static final void d(k9 k9Var, Function1 function1, String str) {
        Intrinsics.checkNotNullParameter(k9Var, "this$0");
        Intrinsics.checkNotNullParameter(function1, "$callback");
        k9Var.getClass();
        if (str != null && str.length() != 0 && !StringsKt.equals(str, "null", true)) {
            function1.invoke(TuplesKt.to((Object) null, str));
        } else {
            k9Var.c.l("Failed to get tracking tag result callback from WebView");
            function1.invoke(d);
        }
    }

    public static final void g(k9 k9Var, Function1 function1, String str) {
        Intrinsics.checkNotNullParameter(k9Var, "this$0");
        Intrinsics.checkNotNullParameter(function1, "$callback");
        k9Var.getClass();
        if (str == null || str.length() == 0 || StringsKt.equals(str, "null", true)) {
            k9Var.b(k9Var.a, function1);
            return;
        }
        if (!k9Var.b) {
            function1.invoke(TuplesKt.to((Object) null, str));
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            function1.invoke(TuplesKt.to(ej.g.g(jSONObject, "serializationId"), jSONObject.optString("serializedDom")));
        } catch (JSONException e) {
            wd.a(k9Var.c, "Failed to serialized WebView result callback to JSON", e);
            function1.invoke(d);
        }
    }

    public final void a() {
        this.a.evaluateJavascript("window._uxa.push(['webview:analytics:start'])", null);
    }

    public final void b(WebView webView, final Function1<? super Pair<String, String>, Unit> function1) {
        webView.evaluateJavascript("JSON.parse(cs_wvt.push(['serializeWebView']));", new ValueCallback() { // from class: yj.j9
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                k9.d(this.a, function1, (String) obj);
            }
        });
    }

    public final void c(d6 d6Var) {
        Intrinsics.checkNotNullParameter(d6Var, "transformerMode");
        String str = String.format("window._uxa.push(['setAssetTransformerMode', '%s']);", Arrays.copyOf(new Object[]{d6Var.name()}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(this, *args)");
        this.a.evaluateJavascript(str, null);
    }

    public final void e(final y9.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "callback");
        String str = String.format("JSON.parse(window._uxa.push(['serializeWebView', { withAssets: %s }]));", Arrays.copyOf(new Object[]{String.valueOf(this.b)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(this, *args)");
        this.a.evaluateJavascript(str, new ValueCallback() { // from class: yj.i9
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                k9.g(this.a, cVar, (String) obj);
            }
        });
    }

    public final void f() {
        this.a.evaluateJavascript("window._uxa.push(['webview:replay:start'])", null);
    }

    public final void h() {
        this.a.evaluateJavascript("window._uxa.push(['webview:analytics:stop'])", null);
    }

    public final void i() {
        this.a.evaluateJavascript("window._uxa.push(['webview:replay:stop'])", null);
    }
}
