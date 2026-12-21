package com.wdpr.ee.ra.rahybrid.ui.hybrid;

import android.content.Context;
import android.print.PrintAttributes;
import android.print.PrintJob;
import android.print.PrintManager;
import android.webkit.WebView;
import com.wdpr.ee.ra.rahybrid.R$string;
import com.wdpr.ee.ra.rahybrid.WebViewBridge;
import com.wdpr.ee.ra.rahybrid.model.EntryPointsConfig;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
import com.wdpr.ee.ra.rahybrid.plugin.camera.CameraPermissionPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.capabilities.FileChooserDelegable;
import com.wdpr.ee.ra.rahybrid.plugin.geolocation.GeoLocationPermissionPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.print.PrintPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.print.PrintPluginListener;
import com.wdpr.ee.ra.rahybrid.plugin.sso.SSOPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecycleObservable;
import com.wdpr.ee.ra.rahybrid.pluginStore.PluginStore;
import com.wdpr.ee.ra.rahybrid.ui.hybrid.workers.WebViewBridgeWorker;
import com.wdpr.ee.ra.rahybrid.util.CookiesAndHeadersUtil;
import com.wdpr.ee.ra.rahybrid.util.RAHybridLog;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class HybridInteractor extends HybridInteractorLogic implements SSOPlugin.SSOTokenUpdateListener, PrintPluginListener {
    public static final String TAG = "HybridInteractor";
    private HybridFragment hybridFragment;
    private PluginStore pluginStore;
    private List<PrintJob> printJobs;

    public HybridInteractor(HybridFragment hybridFragment, PluginStore pluginStore) {
        this.hybridFragment = hybridFragment;
        this.pluginStore = pluginStore;
        setNavigationInteractor(new HybridNavigationInteractor(pluginStore));
        this.printJobs = new ArrayList();
    }

    public PluginStore getPluginStore() {
        return this.pluginStore;
    }

    @Override // com.wdpr.ee.ra.rahybrid.ui.hybrid.HybridInteractorLogic
    public void webViewCreated(WebView webView) {
        ArrayList arrayList = new ArrayList();
        FileChooserDelegable fileChooserDelegable = null;
        for (Object obj : this.pluginStore.getPlugins()) {
            if (obj instanceof WebViewLifecycleObservable) {
                arrayList.add((WebViewLifecycleObservable) obj);
            }
            if (obj instanceof FileChooserDelegable) {
                fileChooserDelegable = (FileChooserDelegable) obj;
            }
            if (obj instanceof GeoLocationPermissionPlugin) {
                ((GeoLocationPermissionPlugin) obj).getGeoLocationPermissionPluginListener();
            }
            if (obj instanceof CameraPermissionPlugin) {
                ((CameraPermissionPlugin) obj).getCameraPermissionPluginListener();
            }
        }
        WebViewBridge webViewBridgeBuild = new WebViewBridge.Builder().setWebView(webView).setWebViewLifecycleObservableList(arrayList).setNavigationInteractor(this.navigationInteractor).setFileChooserDelegable(fileChooserDelegable).setGeoLocationPermissionPluginListener(null).setCameraPermissionPluginListener(null).build();
        Collection<Plugin> plugins = this.pluginStore.getPlugins();
        ArrayList arrayList2 = new ArrayList();
        Iterator<Plugin> it = plugins.iterator();
        while (it.hasNext()) {
            arrayList2.add(it.next().getId());
        }
        webViewBridgeBuild.setPluginList(arrayList2);
        WebViewBridgeWorker.inject(this.pluginStore, webViewBridgeBuild);
        this.navigationInteractor.setWebViewBridge(webViewBridgeBuild);
    }

    @Override // com.wdpr.ee.ra.rahybrid.ui.hybrid.HybridInteractorLogic
    public void onViewCreated() {
        SSOPlugin sSOPlugin = (SSOPlugin) this.pluginStore.getPlugin("SSOPlugin");
        if (sSOPlugin != null) {
            sSOPlugin.addSSOTokenUpdateListener(this);
        }
        PrintPlugin printPlugin = (PrintPlugin) this.pluginStore.getPlugin("PrintPlugin");
        if (printPlugin != null) {
            printPlugin.setPrintPluginListener(this);
        }
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.print.PrintPluginListener
    public void onReceivedPrintCommand() {
        printCurrentPage();
    }

    private void printCurrentPage() {
        Context context;
        String str = TAG;
        RAHybridLog.d(str, "Initiate print from WebView");
        PrintPlugin printPlugin = (PrintPlugin) this.pluginStore.getPlugin("PrintPlugin");
        if (printPlugin.requirePrintContext()) {
            context = printPlugin.getPrintContext();
        } else {
            context = this.hybridFragment.getContext();
        }
        if (context != null) {
            final PrintManager printManager = (PrintManager) context.getSystemService("print");
            final String str2 = R$string.app_name + " Document";
            final WebView webView = this.hybridFragment.getWebView();
            if (webView == null || printManager == null) {
                return;
            }
            webView.post(new Runnable() { // from class: com.wdpr.ee.ra.rahybrid.ui.hybrid.HybridInteractor$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    HybridInteractor.m1291$r8$lambda$iPQLhs8eMc0NSpEXF0T8bWITt4(this.f$0, webView, str2, printManager);
                }
            });
            return;
        }
        RAHybridLog.e(str, "printCurrentPage() no print context detected!");
    }

    /* JADX INFO: renamed from: $r8$lambda$iPQLhs8eMc0NSpEXF0-T8bWITt4, reason: not valid java name */
    public static /* synthetic */ void m1291$r8$lambda$iPQLhs8eMc0NSpEXF0T8bWITt4(HybridInteractor hybridInteractor, WebView webView, String str, PrintManager printManager) {
        hybridInteractor.getClass();
        hybridInteractor.printJobs.add(printManager.print(str, webView.createPrintDocumentAdapter(str), new PrintAttributes.Builder().build()));
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.sso.SSOPlugin.SSOTokenUpdateListener
    public void onTokenUpdateReady(SSOPlugin sSOPlugin, EntryPointsConfig entryPointsConfig) {
        RAHybridLog.d(TAG, "onTokenUpdateReady() entryPointsConfig : " + entryPointsConfig.toString());
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.sso.SSOPlugin.SSOTokenUpdateListener
    public void onTokenUpdateSuccess(SSOPlugin sSOPlugin, EntryPointsConfig entryPointsConfig) {
        RAHybridLog.d(TAG, "onTokenUpdateSuccess() : Loading cookies, httpHeaders and Redirecting to " + entryPointsConfig.getStartUrl());
        this.hybridFragment.loadUrl(entryPointsConfig, CookiesAndHeadersUtil.gatherCookies(this.pluginStore), CookiesAndHeadersUtil.gatherHTTPHeaders(this.pluginStore));
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.sso.SSOPlugin.SSOTokenUpdateListener
    public void onTokenUpdateFailure(SSOPlugin sSOPlugin, String str) {
        RAHybridLog.e(TAG, "onTokenUpdateFailure() : " + str);
    }
}
