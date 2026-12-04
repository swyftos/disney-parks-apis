package p014c2;

import Rb.a;
import android.webkit.WebView;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;

/* JADX INFO: compiled from: WebViewProviderFactoryAdapter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class j implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    WebViewProviderFactoryBoundaryInterface f13761a;

    public j(WebViewProviderFactoryBoundaryInterface webViewProviderFactoryBoundaryInterface) {
        this.f13761a = webViewProviderFactoryBoundaryInterface;
    }

    @Override // p014c2.i
    public String[] a() {
        return this.f13761a.getSupportedFeatures();
    }

    @Override // p014c2.i
    public WebViewProviderBoundaryInterface createWebView(WebView webView) {
        return (WebViewProviderBoundaryInterface) a.a(WebViewProviderBoundaryInterface.class, this.f13761a.createWebView(webView));
    }

    @Override // p014c2.i
    public WebkitToCompatConverterBoundaryInterface getWebkitToCompatConverter() {
        return (WebkitToCompatConverterBoundaryInterface) a.a(WebkitToCompatConverterBoundaryInterface.class, this.f13761a.getWebkitToCompatConverter());
    }
}
