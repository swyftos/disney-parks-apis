package androidx.webkit.internal;

import androidx.webkit.WebNavigationClient;
import androidx.webkit.WebViewFeature;
import java.lang.reflect.InvocationHandler;
import org.chromium.support_lib_boundary.WebViewNavigationClientBoundaryInterface;

/* JADX INFO: loaded from: aulani-dex\classes3.dex */
public class WebNavigationClientAdapter implements WebViewNavigationClientBoundaryInterface {
    WebNavigationClient mWebNavigationClient;

    public WebNavigationClientAdapter(WebNavigationClient webNavigationClient) {
        this.mWebNavigationClient = webNavigationClient;
    }

    public WebNavigationClient getWebNavigationClient() {
        return this.mWebNavigationClient;
    }

    public void onNavigationStarted(InvocationHandler invocationHandler) {
        this.mWebNavigationClient.onNavigationStarted(NavigationImpl.forInvocationHandler(invocationHandler));
    }

    public void onNavigationRedirected(InvocationHandler invocationHandler) {
        this.mWebNavigationClient.onNavigationRedirected(NavigationImpl.forInvocationHandler(invocationHandler));
    }

    public void onNavigationCompleted(InvocationHandler invocationHandler) {
        this.mWebNavigationClient.onNavigationCompleted(NavigationImpl.forInvocationHandler(invocationHandler));
    }

    public void onPageDeleted(InvocationHandler invocationHandler) {
        this.mWebNavigationClient.onPageDeleted(PageImpl.forInvocationHandler(invocationHandler));
    }

    public void onPageLoadEventFired(InvocationHandler invocationHandler) {
        this.mWebNavigationClient.onPageLoadEventFired(PageImpl.forInvocationHandler(invocationHandler));
    }

    public void onPageDOMContentLoadedEventFired(InvocationHandler invocationHandler) {
        this.mWebNavigationClient.onPageDomContentLoadedEventFired(PageImpl.forInvocationHandler(invocationHandler));
    }

    public void onFirstContentfulPaint(InvocationHandler invocationHandler) {
        this.mWebNavigationClient.onFirstContentfulPaint(PageImpl.forInvocationHandler(invocationHandler));
    }

    public String[] getSupportedFeatures() {
        return new String[]{WebViewFeature.NAVIGATION_CALLBACK_BASIC};
    }
}
