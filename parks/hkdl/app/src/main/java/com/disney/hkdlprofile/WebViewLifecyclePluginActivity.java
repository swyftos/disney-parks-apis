package com.disney.hkdlprofile;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import com.disney.hkdlcore.analytics.AnalyticsTracker;
import com.disney.hkdlprofile.data.datasource.LocalLoginTokenDataSource;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.wdpr.ee.ra.rahybrid.coordinator.HybridCoordinator;
import com.wdpr.ee.ra.rahybrid.hybridFactory.HybridFactory;
import com.wdpr.ee.ra.rahybrid.model.HybridWebConfig;
import com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPluginListener;
import com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener;
import com.wdpr.ee.ra.rahybrid.util.RAHybridLog;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Instrumented
public class WebViewLifecyclePluginActivity extends dagger.android.support.b implements WebViewLifecyclePluginListener, WebAnalyticsPluginListener {
    private static final String TAG = "WebViewLifecyclePluginActivity";
    AnalyticsTracker analyticsTracker;
    protected HybridCoordinator coordinator;

    public enum EntryPointID {
        VALID_SITE("validSite"),
        INVALID_HOST_NAME("invalidHostname"),
        STATUS_CODE_500("statusCode500");

        String value;

        EntryPointID(String str) {
            this.value = str;
        }

        String getValue() {
            return this.value;
        }
    }

    public static Intent getIntent(Activity activity) {
        return new Intent(activity, (Class<?>) WebViewLifecyclePluginActivity.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void setupWebViewLifeCycle() {
        setupEntryPointIDSpinner();
        HybridWebConfig hybridWebConfig = (HybridWebConfig) GsonInstrumentation.fromJson(new Gson(), new BufferedReader(new InputStreamReader(getResources().openRawResource(R.raw.hybrid_config_webview_lifecycle_example))), HybridWebConfig.class);
        List list = Collections.EMPTY_LIST;
        HybridCoordinator hybridCoordinatorMakeCoordinator = HybridFactory.makeCoordinator(this, hybridWebConfig, list, list);
        this.coordinator = hybridCoordinatorMakeCoordinator;
        if (hybridCoordinatorMakeCoordinator != null) {
            getSupportFragmentManager().r().v(R.id.web_view_life_cycle_example, this.coordinator.getHybridFragment()).k();
            this.coordinator.getWebViewLifecyclePlugin().setWebViewLifecyclePluginListener(this);
            this.coordinator.getWebAnalyticsPlugin().setWebAnalyticsPluginListener(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void loadURLForWebViewLifeCycle(String str) {
        WebView webView;
        RAHybridLog.d(TAG, "loadURLForWebViewLifeCycle(EntryPointID entryPointID): " + str);
        if (this.coordinator != null) {
            try {
                String profileA2SAccessToken = LocalLoginTokenDataSource.INSTANCE.getProfileA2SAccessToken(this);
                if (profileA2SAccessToken != null && !j.a(profileA2SAccessToken) && (webView = this.coordinator.getHybridFragment().webView) != null) {
                    webView.getSettings().setJavaScriptEnabled(true);
                    webView.getSettings().setDomStorageEnabled(true);
                    webView.evaluateJavascript("window.localStorage.setItem('a2sAccessToken','" + profileA2SAccessToken + "')", null);
                }
            } catch (Exception e) {
                e.getLocalizedMessage();
            }
            this.coordinator.load(str, Collections.EMPTY_MAP);
        }
    }

    public void onCancel(WebView webView, int i, String str) {
        String str2;
        if (i != 3001) {
            str2 = i != 3002 ? "" : "Blocked";
        } else {
            str2 = "Navigation";
        }
        RAHybridLog.d(TAG, "onCancel() Cancelled because of : " + str2 + ", URL : " + str);
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_web_view_lifecycle_plugin);
        getSupportActionBar().w("Your Activity Title");
        getSupportActionBar().s(true);
        setupWebViewLifeCycle();
    }

    public void onDisabled() {
    }

    public void onError(WebView webView, int i, int i2, String str, String str2) {
        String str3;
        if (i != 4001) {
            str3 = i != 4002 ? "" : "Status Code";
        } else {
            str3 = "System";
        }
        RAHybridLog.e(TAG, "onError() Type: " + str3 + ", Error Code: " + i2 + ", Description: " + str + ", URL : " + str2);
    }

    public void onFinish(WebView webView, String str) {
        RAHybridLog.d(TAG, "onFinish() URL : " + str);
    }

    public void onLoading(WebView webView, int i, String str) {
        RAHybridLog.d(TAG, "onLoading() progress : " + i + ", URL : " + str);
    }

    public void onReady(WebView webView, String str, String str2) {
        RAHybridLog.d(TAG, "onReady() JSON Response: " + str + ", URL : " + str2);
    }

    public void onReceivedTrackActionData(WebAnalyticsPlugin webAnalyticsPlugin, String str, Map<String, Object> map) {
        String str2;
        String str3 = "";
        if (map != null) {
            str2 = "";
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                String key = entry.getKey();
                str2 = (String) entry.getValue();
                str3 = key;
            }
        } else {
            str2 = "";
        }
        this.analyticsTracker.trackAction(str3, str2);
    }

    public void onReceivedTrackStateData(WebAnalyticsPlugin webAnalyticsPlugin, String str, Map<String, Object> map) {
        this.analyticsTracker.trackPage(str);
    }

    public void onStart(WebView webView, String str) {
        RAHybridLog.d(TAG, "onStart() URL : " + str);
    }

    public void onTimeout(WebView webView, int i, String str, String str2) {
        String str3;
        if (i != 2002) {
            str3 = i != 5001 ? "" : "Page Ready Timed-out";
        } else {
            str3 = "WebView Finish Timed-out";
        }
        RAHybridLog.e(TAG, "onTimeout() time : " + str3 + ", Description : " + str + ", URL : " + str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void setupEntryPointIDSpinner() {
        Spinner spinner = (Spinner) findViewById(R.id.spinnerEntryPointID);
        final ArrayList arrayList = new ArrayList();
        arrayList.add(EntryPointID.VALID_SITE.getValue());
        arrayList.add(EntryPointID.INVALID_HOST_NAME.getValue());
        arrayList.add(EntryPointID.STATUS_CODE_500.getValue());
        ArrayAdapter arrayAdapter = new ArrayAdapter((Context) this, android.R.layout.simple_spinner_item, (List) arrayList);
        arrayAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter((SpinnerAdapter) arrayAdapter);
        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: com.disney.hkdlprofile.WebViewLifecyclePluginActivity.1
            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
            }

            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onNothingSelected(AdapterView<?> adapterView) {
            }
        });
    }
}
