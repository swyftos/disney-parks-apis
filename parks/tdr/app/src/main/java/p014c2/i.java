package p014c2;

import android.webkit.WebView;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;

/* JADX INFO: compiled from: WebViewProviderFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public interface i {
    String[] a();

    WebViewProviderBoundaryInterface createWebView(WebView webView);

    WebkitToCompatConverterBoundaryInterface getWebkitToCompatConverter();
}
