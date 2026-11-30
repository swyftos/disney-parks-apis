package ca;

import android.webkit.WebView;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;

/* JADX INFO: loaded from: classes13.dex */
public class v implements u {
    final WebViewProviderFactoryBoundaryInterface a;

    public v(WebViewProviderFactoryBoundaryInterface webViewProviderFactoryBoundaryInterface) {
        this.a = webViewProviderFactoryBoundaryInterface;
    }

    @Override // ca.u
    public String[] a() {
        return this.a.getSupportedFeatures();
    }

    @Override // ca.u
    public WebViewProviderBoundaryInterface createWebView(WebView webView) {
        return (WebViewProviderBoundaryInterface) fq0.a.a(WebViewProviderBoundaryInterface.class, this.a.createWebView(webView));
    }

    @Override // ca.u
    public StaticsBoundaryInterface getStatics() {
        return (StaticsBoundaryInterface) fq0.a.a(StaticsBoundaryInterface.class, this.a.getStatics());
    }

    @Override // ca.u
    public WebkitToCompatConverterBoundaryInterface getWebkitToCompatConverter() {
        return (WebkitToCompatConverterBoundaryInterface) fq0.a.a(WebkitToCompatConverterBoundaryInterface.class, this.a.getWebkitToCompatConverter());
    }
}
