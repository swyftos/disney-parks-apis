package nm0;

import android.net.Uri;
import android.webkit.WebView;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import u9.g;
import u9.h;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ#\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\f¢\u0006\u0004\b\u000f\u0010\u0010J7\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR$\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lnm0/f;", "Lu9/g$c;", "<init>", "()V", "", "type", "Lorg/json/JSONObject;", "payload", "b", "(Ljava/lang/String;Lorg/json/JSONObject;)Lorg/json/JSONObject;", "Landroid/webkit/WebView;", "webView", "", "allowedOriginRules", "", "c", "(Landroid/webkit/WebView;Ljava/util/Set;)V", "view", "Lu9/b;", "message", "Landroid/net/Uri;", "sourceOrigin", "", "isMainFrame", "Lu9/a;", "replyProxy", "a", "(Landroid/webkit/WebView;Lu9/b;Landroid/net/Uri;ZLu9/a;)V", "Lom0/a;", "sessionExtender", "Lom0/a;", "getSessionExtender", "()Lom0/a;", "d", "(Lom0/a;)V", "webview-heapjs_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Instrumented
public final class f implements g.c {
    public static final f a = new f();

    private f() {
    }

    private final JSONObject b(String type, JSONObject payload) {
        if (Intrinsics.areEqual(type, "heapjs-extend-session")) {
            payload.getString("sessionId");
            payload.getLong("expirationDate");
            return null;
        }
        lm0.b.h(lm0.b.a, "Unknown message type " + type + " from WebView.", null, null, 6, null);
        return null;
    }

    public void a(WebView view, u9.b message, Uri sourceOrigin, boolean isMainFrame, u9.a replyProxy) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(sourceOrigin, "sourceOrigin");
        Intrinsics.checkNotNullParameter(replyProxy, "replyProxy");
        try {
            String strB = message.b();
            if (strB == null) {
                return;
            }
            JSONObject jSONObject = new JSONObject(strB);
            String type = jSONObject.getString("type");
            Intrinsics.checkNotNullExpressionValue(type, "type");
            JSONObject jSONObjectB = b(type, jSONObject);
            if (jSONObjectB != null && h.a("WEB_MESSAGE_LISTENER")) {
                replyProxy.a(JSONObjectInstrumentation.toString(jSONObjectB));
            }
        } catch (ThreadDeath e) {
            throw e;
        } catch (Throwable th) {
            lm0.b.a.g("Failed to process message from WebView.", null, th);
        }
    }

    public final void c(WebView webView, Set<String> allowedOriginRules) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(allowedOriginRules, "allowedOriginRules");
        try {
            if (h.a("WEB_MESSAGE_LISTENER")) {
                g.a(webView, "HeapAndroidBridge", allowedOriginRules, this);
            } else {
                lm0.b.h(lm0.b.a, "Device does not support WebView message listeners.", null, null, 6, null);
            }
        } catch (IllegalArgumentException e) {
            lm0.b.a.g("Failed to attach to WebView because " + allowedOriginRules + " is an invalid origin list.", null, e);
        } catch (ThreadDeath e2) {
            throw e2;
        } catch (Throwable th) {
            lm0.b.a.g("Failed to attach to WebView due to an unexpected exception.", null, th);
        }
    }

    public final void d(om0.a aVar) {
    }
}
