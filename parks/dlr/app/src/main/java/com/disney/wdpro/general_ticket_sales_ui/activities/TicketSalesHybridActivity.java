package com.disney.wdpro.general_ticket_sales_ui.activities;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.webkit.CookieManager;
import android.webkit.WebView;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.disney.wdpro.commons.d;
import com.disney.wdpro.commons.utils.b0;
import com.disney.wdpro.general_ticket_sales_ui.R;
import com.disney.wdpro.general_ticket_sales_ui.di.GeneralTicketSalesUiComponentProvider;
import com.disney.wdpro.general_ticket_sales_ui.plugins.AvailCalendarNavigationPlugin;
import com.disney.wdpro.general_ticket_sales_ui.ui.utils.HybridUtilities;
import com.disney.wdpro.support.util.x;
import com.wdpr.ee.ra.rahybrid.coordinator.HybridCoordinator;
import com.wdpr.ee.ra.rahybrid.hybridFactory.HybridFactory;
import com.wdpr.ee.ra.rahybrid.model.HybridWebConfig;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
import com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPluginListener;
import com.wdpr.ee.ra.rahybrid.plugin.cookie.CookiePlugin;
import com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener;
import com.wdpr.ee.ra.rahybrid.ui.hybrid.HybridFragment;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.tika.utils.StringUtils;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public class TicketSalesHybridActivity extends d implements WebAnalyticsPluginListener, WebViewLifecyclePluginListener, AvailCalendarNavigationPlugin.AvailCalendarNavigationPluginListener {
    public static final String BUNDLE_ENTRY_POINT_KEY = "entryPoint";
    private static final String BUNDLE_URL = "url";
    private HybridWebConfig config;
    private HybridCoordinator coordinator;
    private String entryPoint;
    private LinearLayout loader;
    private List<Class<? extends Plugin>> pluginClasses;
    private String url;

    public static Intent createIntent(Activity activity, String str, String str2) {
        Intent intent = new Intent(activity, (Class<?>) TicketSalesHybridActivity.class);
        intent.putExtra(BUNDLE_ENTRY_POINT_KEY, str);
        intent.putExtra(BUNDLE_URL, str2);
        return intent;
    }

    private void hideLoader() {
        this.loader.setVisibility(8);
    }

    private void setPluginListeners(HybridCoordinator hybridCoordinator) {
        hybridCoordinator.getWebAnalyticsPlugin().setWebAnalyticsPluginListener(this);
        hybridCoordinator.getWebViewLifecyclePlugin().setWebViewLifecyclePluginListener(new x(this, StringUtils.EMPTY, this));
        ((AvailCalendarNavigationPlugin) hybridCoordinator.getPlugin("AvailCalendarNavigationPlugin")).setListener(this);
    }

    private void showLoader() {
        this.loader.setVisibility(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super/*android.app.Activity*/.finish();
        overridePendingTransition(R.anim.slide_in_from_left, R.anim.slide_out_to_right);
    }

    @Override // com.disney.wdpro.general_ticket_sales_ui.plugins.AvailCalendarNavigationPlugin.AvailCalendarNavigationPluginListener
    public void navigateBack() {
        finish();
    }

    public void onCancel(WebView webView, int i, String str) {
        hideLoader();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle bundle) {
        ((GeneralTicketSalesUiComponentProvider) getApplication()).getGeneralTicketSalesUiComponent().inject(this);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.entryPoint = extras.getString(BUNDLE_ENTRY_POINT_KEY);
            this.url = extras.getString(BUNDLE_URL);
        }
        super.onCreate(bundle);
        setContentView(R.layout.activity_ticket_sales_hybrid);
        this.loader = (LinearLayout) findViewById(R.id.loader);
        this.config = HybridUtilities.createHybridWebConfig(this.entryPoint, this.url);
        ArrayList arrayList = new ArrayList();
        this.pluginClasses = arrayList;
        arrayList.add(WebAnalyticsPlugin.class);
        this.pluginClasses.add(CookiePlugin.class);
        this.pluginClasses.add(AvailCalendarNavigationPlugin.class);
        HybridCoordinator hybridCoordinatorMakeCoordinator = HybridFactory.makeCoordinator(this, this.config, this.pluginClasses, (List) null);
        this.coordinator = hybridCoordinatorMakeCoordinator;
        setPluginListeners(hybridCoordinatorMakeCoordinator);
        ((d) this).navigator.v(this.coordinator.getHybridFragment()).o(R.id.hybridfragment).m().navigate();
        getSupportFragmentManager().t1(new FragmentManager.m() { // from class: com.disney.wdpro.general_ticket_sales_ui.activities.TicketSalesHybridActivity.1
            public void onFragmentViewCreated(FragmentManager fragmentManager, Fragment fragment, View view, Bundle bundle2) {
                super.onFragmentViewCreated(fragmentManager, fragment, view, bundle2);
                if (fragment instanceof HybridFragment) {
                    TicketSalesHybridActivity.this.coordinator.load(TicketSalesHybridActivity.this.entryPoint, Collections.EMPTY_MAP);
                }
            }
        }, false);
        if (b0.INSTANCE.a()) {
            return;
        }
        this.coordinator.load(this.entryPoint, (Map) null);
    }

    protected void onDestroy() {
        super/*androidx.appcompat.app.d*/.onDestroy();
        if (b0.INSTANCE.a()) {
            HybridUtilities.clearCookies(CookieManager.getInstance());
        }
    }

    public void onDisabled() {
        hideLoader();
    }

    public void onError(WebView webView, int i, int i2, String str, String str2) {
        hideLoader();
    }

    public void onFinish(WebView webView, String str) {
        hideLoader();
    }

    public void onLoading(WebView webView, int i, String str) {
        showLoader();
    }

    public void onReady(WebView webView, String str, String str2) {
        hideLoader();
    }

    public void onReceivedTrackActionData(WebAnalyticsPlugin webAnalyticsPlugin, String str, Map<String, Object> map) {
        if (map == null || map.isEmpty()) {
            return;
        }
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            entry.setValue(String.valueOf(entry.getValue()));
        }
        ((d) this).analyticsHelper.b(str, (HashMap) map);
    }

    public void onReceivedTrackStateData(WebAnalyticsPlugin webAnalyticsPlugin, String str, Map<String, Object> map) {
        if (map == null || map.isEmpty()) {
            return;
        }
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            entry.setValue(String.valueOf(entry.getValue()));
        }
        ((d) this).analyticsHelper.d(str, getClass().getSimpleName(), (HashMap) map);
    }

    public void onStart(WebView webView, String str) {
        showLoader();
    }

    public void onTimeout(WebView webView, int i, String str, String str2) {
        hideLoader();
    }
}
