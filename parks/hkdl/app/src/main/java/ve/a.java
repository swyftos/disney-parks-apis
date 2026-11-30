package ve;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import androidx.appcompat.app.d;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.r;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;
import ue.e;
import ue.j;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Instrumented
public class a extends e {
    public static final String POPUP_BRIDGE_NAME = "popupBridge";
    public static final String POPUP_BRIDGE_URL_HOST = "popupbridgev1";
    private WebView c;
    private String d;

    /* JADX INFO: renamed from: ve.a$a, reason: collision with other inner class name */
    class RunnableC0256a implements Runnable {
        final /* synthetic */ String a;

        RunnableC0256a(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.c.evaluateJavascript(this.a, null);
        }
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    public static a newInstance(d dVar, WebView webView) throws IllegalArgumentException {
        return newInstance((r) dVar, webView);
    }

    private void q2(String str) {
        this.c.post(new RunnableC0256a(str));
    }

    @JavascriptInterface
    public String getReturnUrlPrefix() {
        return String.format("%s://%s/", getReturnUrlScheme(), POPUP_BRIDGE_URL_HOST);
    }

    @Override // ue.e
    public String getReturnUrlScheme() {
        return this.d;
    }

    @Override // ue.e
    public void onAttach(Context context) {
        super.onAttach(context);
        this.d = context.getPackageName().toLowerCase().replace("_", "") + ".popupbridge";
    }

    @Override // ue.e, ue.f
    public void onBrowserSwitchResult(int i, j jVar, Uri uri) {
        String string;
        if (jVar.b() == 2) {
            q2("if (typeof window.popupBridge.onCancel === 'function') {  window.popupBridge.onCancel();} else {  window.popupBridge.onComplete(null, null);}");
            return;
        }
        String str = null;
        if (jVar.b() == 1) {
            if (uri == null || !uri.getScheme().equals(getReturnUrlScheme()) || !uri.getHost().equals(POPUP_BRIDGE_URL_HOST)) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            if (queryParameterNames != null && !queryParameterNames.isEmpty()) {
                for (String str2 : queryParameterNames) {
                    try {
                        jSONObject2.put(str2, uri.getQueryParameter(str2));
                    } catch (JSONException e) {
                        str = "new Error('Failed to parse query items from return URL. " + e.getLocalizedMessage() + "')";
                    }
                }
            }
            try {
                jSONObject.put("path", uri.getPath());
                jSONObject.put("queryItems", jSONObject2);
                jSONObject.put("hash", uri.getFragment());
            } catch (JSONException unused) {
            }
            string = JSONObjectInstrumentation.toString(jSONObject);
        } else if (jVar.b() == 3) {
            str = "new Error('" + jVar.a() + "')";
            string = null;
        } else {
            string = null;
        }
        q2(String.format("window.popupBridge.onComplete(%s, %s);", str, string));
    }

    @Override // ue.e
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setRetainInstance(true);
    }

    @JavascriptInterface
    public void open(String str) {
        browserSwitch(1, str);
    }

    @JavascriptInterface
    public void sendMessage(String str) {
    }

    public void setMessageListener(b bVar) {
    }

    public void setNavigationListener(c cVar) {
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    public static a newInstance(r rVar, WebView webView) throws IllegalArgumentException {
        if (rVar == null) {
            throw new IllegalArgumentException("Activity is null");
        }
        if (webView == null) {
            throw new IllegalArgumentException("WebView is null");
        }
        FragmentManager supportFragmentManager = rVar.getSupportFragmentManager();
        a aVar = (a) supportFragmentManager.o0("com.braintreepayments.popupbridge");
        if (aVar == null) {
            aVar = new a();
            aVar.setArguments(new Bundle());
            try {
                try {
                    supportFragmentManager.r().f(aVar, "com.braintreepayments.popupbridge").m();
                } catch (IllegalStateException | NullPointerException unused) {
                    supportFragmentManager.r().f(aVar, "com.braintreepayments.popupbridge").k();
                    try {
                        supportFragmentManager.k0();
                    } catch (IllegalStateException unused2) {
                    }
                }
            } catch (IllegalStateException e) {
                throw new IllegalArgumentException(e.getMessage());
            }
        }
        webView.getSettings().setJavaScriptEnabled(true);
        aVar.c = webView;
        webView.addJavascriptInterface(aVar, POPUP_BRIDGE_NAME);
        return aVar;
    }

    @JavascriptInterface
    public void sendMessage(String str, String str2) {
    }
}
