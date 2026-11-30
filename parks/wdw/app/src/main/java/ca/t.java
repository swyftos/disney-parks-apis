package ca;

import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;

/* JADX INFO: loaded from: classes13.dex */
public class t {
    final WebViewProviderBoundaryInterface a;

    public t(WebViewProviderBoundaryInterface webViewProviderBoundaryInterface) {
        this.a = webViewProviderBoundaryInterface;
    }

    public void a(String str, String[] strArr, ba.g.c cVar) {
        this.a.addWebMessageListener(str, strArr, fq0.a.c(new n(cVar)));
    }
}
