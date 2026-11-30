package v9;

import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class t {
    final WebViewProviderBoundaryInterface a;

    public t(WebViewProviderBoundaryInterface webViewProviderBoundaryInterface) {
        this.a = webViewProviderBoundaryInterface;
    }

    public void a(String str, String[] strArr, u9.g.c cVar) {
        this.a.addWebMessageListener(str, strArr, mo0.a.c(new n(cVar)));
    }
}
