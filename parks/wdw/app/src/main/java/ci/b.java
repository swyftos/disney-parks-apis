package ci;

import ak.c8;
import ak.wd;
import android.annotation.SuppressLint;
import android.net.Uri;
import android.os.Handler;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.webkit.WebMessage;
import android.webkit.WebMessagePort;
import android.webkit.WebView;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.webView.WebViewInstrumentationCallbacks;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0014\u001a\u00020\f2\n\u0010\u0013\u001a\u00060\u0011j\u0002`\u00122\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010\u001f\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001f\u0010 J-\u0010!\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b!\u0010\u000eR\u001b\u0010'\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&¨\u0006("}, d2 = {"Lci/b;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "Landroid/webkit/WebView;", "webView", "Lak/c8;", "jsInterface", ResidentOffersDataFactory.EMPTY_STRING, "jsInterfaceName", "Landroid/os/Handler;", "taskHandler", ResidentOffersDataFactory.EMPTY_STRING, "j", "(Landroid/webkit/WebView;Lak/c8;Ljava/lang/String;Landroid/os/Handler;)V", "k", "(Lak/c8;Ljava/lang/String;)Ljava/lang/String;", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "jsBuilder", "c", "(Ljava/lang/StringBuilder;Ljava/lang/String;)V", "i", "(Landroid/webkit/WebView;Lak/c8;Landroid/os/Handler;)V", "Landroid/webkit/WebMessage;", "webMessage", "h", "(Landroid/webkit/WebMessage;Lak/c8;)V", "methodName", "Lorg/json/JSONArray;", "jsonArgs", "f", "(Ljava/lang/String;Lorg/json/JSONArray;Lak/c8;)V", "d", "Lcj/c;", "b", "Lkotlin/Lazy;", "g", "()Lcj/c;", "logger", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Instrumented
public final class b {

    @NotNull
    public static final b a = new b();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private static final Lazy logger = LazyKt.lazy(a.l);

    public static final class a extends Lambda implements Function0<cj.c> {
        public static final a l = new a();

        public a() {
            super(0);
        }

        public final Object invoke() {
            return new cj.c("CsJavascriptBridgeInjector");
        }
    }

    /* JADX INFO: renamed from: ci.b$b, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"ci/b$b", "Landroid/webkit/WebMessagePort$WebMessageCallback;", "Landroid/webkit/WebMessagePort;", "port", "Landroid/webkit/WebMessage;", "message", ResidentOffersDataFactory.EMPTY_STRING, "onMessage", "(Landroid/webkit/WebMessagePort;Landroid/webkit/WebMessage;)V", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class C0077b extends WebMessagePort.WebMessageCallback {
        final /* synthetic */ c8 a;

        public C0077b(c8 c8Var) {
            this.a = c8Var;
        }

        @Override // android.webkit.WebMessagePort.WebMessageCallback
        public void onMessage(@Nullable WebMessagePort port, @Nullable WebMessage message) {
            super.onMessage(port, message);
            if (message != null) {
                b.a.h(message, this.a);
            }
        }
    }

    private b() {
    }

    private final void c(StringBuilder jsBuilder, String jsInterfaceName) {
        jsBuilder.append(StringsKt.trimIndent("\n    var csBridgePort = null;\n    window.addEventListener('message', function(event) {\n        var ports = event.ports;\n        if (Array.isArray(ports) && ports.length > 0 && event.data == 'cs:bridge:initialize') {\n            csBridgePort = ports[0];\n            window.CSJavascriptBridge._sendTemp();\n        }\n    }, false);\n    window." + jsInterfaceName + " = {\n        _tempMessages: [],\n        _sendTemp: function() {\n            if (window.CSJavascriptBridge._tempMessages.length > 0) {\n                for (var message of window.CSJavascriptBridge._tempMessages) {\n                    csBridgePort.postMessage(message);\n                }\n                window.CSJavascriptBridge._tempMessages = [];\n            }\n        },\n        _csCall: function(methodName, methodArgs) {\n            var args = new Array();\n            for (var i = 0; i < methodArgs.length; i++) {\n                var raw = methodArgs[i];\n                var str = (raw !== null) ? raw.toString() : \"__CS_NULL__\";\n                args.push(str);\n            }\n            var data = { method: methodName, len: args.length, args: args };\n            var json = JSON.stringify(data);\n            if (csBridgePort) {\n                window.CSJavascriptBridge._sendTemp();\n                csBridgePort.postMessage(json);\n            } else {\n                window.CSJavascriptBridge._tempMessages.push(json);\n            }\n        }\n    };\n"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(WebView webView, c8 c8Var, String str, Handler handler, String str2) {
        Intrinsics.checkNotNullParameter(webView, "$webView");
        Intrinsics.checkNotNullParameter(c8Var, "$jsInterface");
        Intrinsics.checkNotNullParameter(str, "$jsInterfaceName");
        Intrinsics.checkNotNullParameter(handler, "$taskHandler");
        if (!TextUtils.isEmpty(str2) && !str2.equals("undefined") && !str2.equals("null")) {
            a.g().j("Javascript bridge already injected");
            return;
        }
        b bVar = a;
        bVar.g().j("Injecting Javascript bridge");
        bVar.j(webView, c8Var, str, handler);
    }

    private final void f(String methodName, JSONArray jsonArgs, c8 jsInterface) throws JSONException {
        Method[] methods = jsInterface.getClass().getMethods();
        Intrinsics.checkNotNullExpressionValue(methods, "jsInterface.javaClass.methods");
        for (Method method : methods) {
            if (method.getName().equals(methodName)) {
                int length = jsonArgs.length();
                Object[] objArr = new Object[length];
                for (int i = 0; i < length; i++) {
                    Object obj = jsonArgs.get(i);
                    if (Intrinsics.areEqual(obj, "__CS_NULL__") || Intrinsics.areEqual(obj, JSONObject.NULL)) {
                        obj = null;
                    }
                    objArr[i] = obj;
                }
                method.setAccessible(true);
                try {
                    method.invoke(jsInterface, Arrays.copyOf(objArr, length));
                    return;
                } catch (Exception e) {
                    wd.a(g(), "Error while invoking method", e);
                    return;
                }
            }
        }
    }

    private final cj.c g() {
        return (cj.c) logger.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h(WebMessage webMessage, c8 jsInterface) {
        String data = webMessage.getData();
        if (TextUtils.isEmpty(data)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(data);
            String string = jSONObject.getString("method");
            JSONArray jSONArray = jSONObject.getJSONArray("args");
            Intrinsics.checkNotNullExpressionValue(string, "methodName");
            Intrinsics.checkNotNullExpressionValue(jSONArray, "jsonArgs");
            f(string, jSONArray, jsInterface);
        } catch (JSONException e) {
            g().h(e.getMessage());
        }
    }

    @SuppressLint({"WebViewApiAvailability"})
    private final void i(WebView webView, c8 jsInterface, Handler taskHandler) {
        WebMessagePort[] webMessagePortArrCreateWebMessageChannel = webView.createWebMessageChannel();
        if (webMessagePortArrCreateWebMessageChannel != null) {
            WebMessagePort webMessagePort = (WebMessagePort) ArraysKt.getOrNull(webMessagePortArrCreateWebMessageChannel, 0);
            WebMessagePort webMessagePort2 = (WebMessagePort) ArraysKt.getOrNull(webMessagePortArrCreateWebMessageChannel, 1);
            if (webMessagePort == null || webMessagePort2 == null) {
                return;
            }
            webMessagePort.setWebMessageCallback(new C0077b(jsInterface), taskHandler);
            webView.postWebMessage(new WebMessage("cs:bridge:initialize", new WebMessagePort[]{webMessagePort2}), Uri.EMPTY);
        }
    }

    private final void j(WebView webView, c8 jsInterface, String jsInterfaceName, Handler taskHandler) {
        String str = "javascript: " + k(jsInterface, jsInterfaceName);
        WebViewInstrumentationCallbacks.loadUrlCalled(webView);
        webView.loadUrl(str);
        i(webView, jsInterface, taskHandler);
    }

    private final String k(c8 jsInterface, String jsInterfaceName) throws IllegalAccessException, InvocationTargetException {
        Object objInvoke;
        StringBuilder sb = new StringBuilder();
        c(sb, jsInterfaceName);
        Method[] methods = jsInterface.getClass().getMethods();
        Intrinsics.checkNotNullExpressionValue(methods, "jsInterface.javaClass.methods");
        for (Method method : methods) {
            if (method.isAnnotationPresent(JavascriptInterface.class)) {
                String name = method.getName();
                Object string = null;
                if (Intrinsics.areEqual(name, "getVersion")) {
                    string = method.invoke(jsInterface, null);
                } else if (Intrinsics.areEqual(name, "getAssetTransformerMode") && (objInvoke = method.invoke(jsInterface, null)) != null) {
                    string = objInvoke.toString();
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append("window." + jsInterfaceName);
                sb2.append(".");
                sb2.append(method.getName());
                sb2.append(" = function() { this._csCall('");
                sb2.append(method.getName());
                sb2.append("', arguments);");
                if (string != null) {
                    if (string instanceof Number) {
                        sb2.append(" return " + string + ';');
                    } else {
                        sb2.append(" return '" + string + "';");
                    }
                }
                sb2.append(" };");
                sb.append((CharSequence) sb2);
            }
        }
        sb.append("console.log('CSLIB JS Bridge Injected', JSON.stringify(window." + jsInterfaceName + "));");
        String string2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "jsBuilder.toString()");
        return string2;
    }

    public final void d(@NotNull final WebView webView, @NotNull final c8 jsInterface, @NotNull final String jsInterfaceName, @NotNull final Handler taskHandler) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(jsInterface, "jsInterface");
        Intrinsics.checkNotNullParameter(jsInterfaceName, "jsInterfaceName");
        Intrinsics.checkNotNullParameter(taskHandler, "taskHandler");
        webView.evaluateJavascript("window." + jsInterfaceName, new ValueCallback() { // from class: ci.a
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                b.e(webView, jsInterface, jsInterfaceName, taskHandler, (String) obj);
            }
        });
    }
}
