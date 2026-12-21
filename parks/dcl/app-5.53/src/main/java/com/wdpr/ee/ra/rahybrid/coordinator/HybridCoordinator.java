package com.wdpr.ee.ra.rahybrid.coordinator;

import com.wdpr.ee.ra.rahybrid.CustomWebViewClient;
import com.wdpr.ee.ra.rahybrid.model.EntryPointsConfig;
import com.wdpr.ee.ra.rahybrid.model.HybridWebConfig;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
import com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.cookie.CookiePlugin;
import com.wdpr.ee.ra.rahybrid.plugin.pageEvents.PageEventsPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.sso.SSOPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePlugin;
import com.wdpr.ee.ra.rahybrid.pluginStore.PluginStore;
import com.wdpr.ee.ra.rahybrid.ui.hybrid.HybridFragment;
import com.wdpr.ee.ra.rahybrid.util.CookiesAndHeadersUtil;
import com.wdpr.ee.ra.rahybrid.util.RAHybridLog;
import com.wdpr.ee.ra.rahybrid.util.UriUtil;
import java.net.HttpCookie;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class HybridCoordinator {
    public static final String TAG = "HybridCoordinator";
    private HybridWebConfig config;
    private EntryPointsConfig currentEntryPointConfig;
    private HybridFragment hybridFragment;
    private PluginStore pluginStore;

    public HybridFragment getHybridFragment() {
        return this.hybridFragment;
    }

    public void setHybridFragment(HybridFragment hybridFragment) {
        this.hybridFragment = hybridFragment;
    }

    public HybridCoordinator(HybridFragment hybridFragment, PluginStore pluginStore, HybridWebConfig hybridWebConfig) {
        this.hybridFragment = hybridFragment;
        this.pluginStore = pluginStore;
        this.config = hybridWebConfig;
    }

    public void load(String str, Map<String, String> map) {
        for (EntryPointsConfig entryPointsConfig : this.config.getEntryPoints()) {
            if (entryPointsConfig.getId().equals(str)) {
                this.currentEntryPointConfig = entryPointsConfig;
                break;
            }
        }
        EntryPointsConfig entryPointsConfig2 = this.currentEntryPointConfig;
        if (entryPointsConfig2 != null) {
            this.currentEntryPointConfig.setStartUrl(UriUtil.replaceTokensFromUrl(entryPointsConfig2.getStartUrl(), map).toString());
            loadUrl(this.currentEntryPointConfig);
        }
    }

    private void loadUrl(EntryPointsConfig entryPointsConfig) {
        boolean zShouldRequireSSO = entryPointsConfig.shouldRequireSSO();
        final boolean zShouldReloadStartUrlOnTokenUpdate = entryPointsConfig.shouldReloadStartUrlOnTokenUpdate();
        SSOPlugin sSOPlugin = getSSOPlugin();
        if (sSOPlugin != null) {
            sSOPlugin.setEntryPointsConfig(entryPointsConfig);
        }
        if (zShouldRequireSSO && sSOPlugin != null && sSOPlugin.getJwt() == null) {
            RAHybridLog.d(TAG, "Request token from SSOPlugin");
            sSOPlugin.addSSOTokenUpdateListener(new SSOPlugin.SSOTokenUpdateListener() { // from class: com.wdpr.ee.ra.rahybrid.coordinator.HybridCoordinator.1
                @Override // com.wdpr.ee.ra.rahybrid.plugin.sso.SSOPlugin.SSOTokenUpdateListener
                public void onTokenUpdateReady(SSOPlugin sSOPlugin2, EntryPointsConfig entryPointsConfig2) {
                    RAHybridLog.d(HybridCoordinator.TAG, "onTokenUpdateReady() requiresSSO startUri : " + entryPointsConfig2.getStartUrl());
                }

                @Override // com.wdpr.ee.ra.rahybrid.plugin.sso.SSOPlugin.SSOTokenUpdateListener
                public void onTokenUpdateSuccess(SSOPlugin sSOPlugin2, EntryPointsConfig entryPointsConfig2) {
                    if (HybridCoordinator.this.hybridFragment.getInteractor() != null && HybridCoordinator.this.hybridFragment.getInteractor().getNavigationInteractor() != null && HybridCoordinator.this.hybridFragment.getInteractor().getNavigationInteractor().getWebViewBridge() != null) {
                        ((CustomWebViewClient) HybridCoordinator.this.hybridFragment.getInteractor().getNavigationInteractor().getWebViewBridge().getWebViewClient()).setEntryPointsConfig(entryPointsConfig2);
                    }
                    List<HttpCookie> listGatherCookies = CookiesAndHeadersUtil.gatherCookies(HybridCoordinator.this.pluginStore);
                    Map<String, String> mapGatherHTTPHeaders = CookiesAndHeadersUtil.gatherHTTPHeaders(HybridCoordinator.this.pluginStore);
                    if (zShouldReloadStartUrlOnTokenUpdate) {
                        RAHybridLog.d(HybridCoordinator.TAG, "onTokenUpdateSuccess() requiresSSO : Loading cookies and Redirecting to " + entryPointsConfig2.getStartUrl());
                        HybridCoordinator.this.hybridFragment.loadUrl(entryPointsConfig2, listGatherCookies, mapGatherHTTPHeaders);
                        return;
                    }
                    RAHybridLog.d(HybridCoordinator.TAG, "onTokenUpdateSuccess() requiresSSO : Loading cookies for " + entryPointsConfig2.getStartUrl());
                    HybridCoordinator.this.hybridFragment.loadCookies(entryPointsConfig2, listGatherCookies);
                }

                @Override // com.wdpr.ee.ra.rahybrid.plugin.sso.SSOPlugin.SSOTokenUpdateListener
                public void onTokenUpdateFailure(SSOPlugin sSOPlugin2, String str) {
                    RAHybridLog.e(HybridCoordinator.TAG, "onTokenUpdateFailure() requiresSSO : " + str);
                }
            });
            sSOPlugin.requestToken();
            return;
        }
        RAHybridLog.d(TAG, "loadUrl() entryPointsConfig : " + entryPointsConfig.toString());
        if (this.hybridFragment.getInteractor() != null && this.hybridFragment.getInteractor().getNavigationInteractor() != null && this.hybridFragment.getInteractor().getNavigationInteractor().getWebViewBridge() != null) {
            ((CustomWebViewClient) this.hybridFragment.getInteractor().getNavigationInteractor().getWebViewBridge().getWebViewClient()).setEntryPointsConfig(entryPointsConfig);
        }
        this.hybridFragment.loadUrl(entryPointsConfig, CookiesAndHeadersUtil.gatherCookies(this.pluginStore), CookiesAndHeadersUtil.gatherHTTPHeaders(this.pluginStore));
    }

    public Plugin getPlugin(String str) {
        return this.pluginStore.getPlugin(str);
    }

    public SSOPlugin getSSOPlugin() {
        return (SSOPlugin) getPlugin("SSOPlugin");
    }

    public CookiePlugin getCookiePlugin() {
        return (CookiePlugin) getPlugin("CookiePlugin");
    }

    public WebViewLifecyclePlugin getWebViewLifecyclePlugin() {
        return (WebViewLifecyclePlugin) getPlugin("WebViewLifecyclePlugin");
    }

    public WebAnalyticsPlugin getWebAnalyticsPlugin() {
        return (WebAnalyticsPlugin) getPlugin("AnalyticsPlugin");
    }

    public PageEventsPlugin getPageEventsPlugin() {
        return (PageEventsPlugin) getPlugin("PageEventsPlugin");
    }
}
