package v9;

import android.webkit.WebView;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class v implements u {
    final WebViewProviderFactoryBoundaryInterface a;

    public v(WebViewProviderFactoryBoundaryInterface webViewProviderFactoryBoundaryInterface) {
        this.a = webViewProviderFactoryBoundaryInterface;
    }

    @Override // v9.u
    public String[] a() {
        return this.a.getSupportedFeatures();
    }

    @Override // v9.u
    public WebViewProviderBoundaryInterface createWebView(WebView webView) {
        return (WebViewProviderBoundaryInterface) mo0.a.a(WebViewProviderBoundaryInterface.class, this.a.createWebView(webView));
    }

    @Override // v9.u
    public StaticsBoundaryInterface getStatics() {
        return (StaticsBoundaryInterface) mo0.a.a(StaticsBoundaryInterface.class, this.a.getStatics());
    }

    @Override // v9.u
    public WebkitToCompatConverterBoundaryInterface getWebkitToCompatConverter() {
        return (WebkitToCompatConverterBoundaryInterface) mo0.a.a(WebkitToCompatConverterBoundaryInterface.class, this.a.getWebkitToCompatConverter());
    }
}
