package v9;

import android.net.Uri;
import android.webkit.WebView;
import java.lang.reflect.InvocationHandler;
import org.chromium.support_lib_boundary.WebMessageBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class n implements WebMessageListenerBoundaryInterface {
    private final u9.g.c a;

    public n(u9.g.c cVar) {
        this.a = cVar;
    }

    public String[] getSupportedFeatures() {
        return new String[]{"WEB_MESSAGE_LISTENER", "WEB_MESSAGE_ARRAY_BUFFER"};
    }

    public void onPostMessage(WebView webView, InvocationHandler invocationHandler, Uri uri, boolean z, InvocationHandler invocationHandler2) {
        u9.b bVarB = m.b((WebMessageBoundaryInterface) mo0.a.a(WebMessageBoundaryInterface.class, invocationHandler));
        if (bVarB != null) {
            this.a.a(webView, bVarB, uri, z, j.c(invocationHandler2));
        }
    }
}
