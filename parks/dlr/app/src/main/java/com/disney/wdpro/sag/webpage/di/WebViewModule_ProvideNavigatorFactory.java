package com.disney.wdpro.sag.webpage.di;

import com.disney.wdpro.sag.common.NavigationProvider;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class WebViewModule_ProvideNavigatorFactory implements e<NavigationProvider> {
    private final WebViewModule module;

    private WebViewModule_ProvideNavigatorFactory(WebViewModule webViewModule) {
        this.module = webViewModule;
    }

    public static WebViewModule_ProvideNavigatorFactory create(WebViewModule webViewModule) {
        return new WebViewModule_ProvideNavigatorFactory(webViewModule);
    }

    public static NavigationProvider provideNavigator(WebViewModule webViewModule) {
        return (NavigationProvider) i.e(webViewModule.provideNavigator());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public NavigationProvider m331get() {
        return provideNavigator(this.module);
    }
}
