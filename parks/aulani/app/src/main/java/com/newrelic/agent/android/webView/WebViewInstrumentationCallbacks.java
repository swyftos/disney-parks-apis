package com.newrelic.agent.android.webView;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.util.Log;
import android.view.View;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.AdapterView;
import android.widget.CompoundButton;
import android.widget.RadioGroup;
import com.newrelic.agent.android.metric.MetricNames;
import com.newrelic.agent.android.stats.StatsEngine;

/* JADX INFO: loaded from: aulani-dex\classes3.dex */
public class WebViewInstrumentationCallbacks {
    public static void ButtonClicked(View view) {
        try {
            Log.d("ViewCapture ButtonClicked", view.getResources().getResourceName(view.getId()));
        } catch (Exception unused) {
        }
    }

    public static void ButtonLongClicked(View view) {
        try {
            Log.d("ViewCapture ButtonLongClicked", view.getResources().getResourceName(view.getId()));
        } catch (Exception unused) {
        }
    }

    public static void OnListItemClicked(AdapterView adapterView, View view) {
        try {
            Log.d("ViewCapture ListItemClicked", view.getResources().getResourceName(view.getId()));
        } catch (Exception unused) {
        }
    }

    public static void OnDialogButtonClicked(DialogInterface dialogInterface, int i) {
        try {
            if (dialogInterface instanceof AlertDialog) {
                Log.d("ViewCapture", "Dialog Button Clicked: " + ((AlertDialog) dialogInterface).getButton(i).getText().toString());
            }
            Log.d("ViewCapture", "Dialog Button Clicked");
        } catch (Exception unused) {
        }
    }

    public static void OnCheckedChange(CompoundButton compoundButton, boolean z) {
        try {
            Log.d("ViewCapture", compoundButton.getText().toString() + "Checked: " + z);
        } catch (Exception unused) {
        }
    }

    public static void OnCheckedChange(RadioGroup radioGroup, int i) {
        for (int i2 = 0; i2 < radioGroup.getChildCount(); i2++) {
            try {
                View childAt = radioGroup.getChildAt(i2);
                if (childAt instanceof CompoundButton) {
                    CompoundButton compoundButton = (CompoundButton) childAt;
                    if (compoundButton.getId() == i) {
                        Log.d("ViewCapture", compoundButton.getText().toString() + "Checked: " + i);
                    } else {
                        continue;
                    }
                }
            } catch (Exception unused) {
                return;
            }
        }
    }

    public static void loadUrlCalled(WebView webView) {
        StatsEngine.SUPPORTABILITY.inc(MetricNames.SUPPORTABILITY_MOBILE_ANDROID_WEBVIEW_LOAD_URL);
    }

    public static void postUrlCalled(WebView webView) {
        StatsEngine.SUPPORTABILITY.inc(MetricNames.SUPPORTABILITY_MOBILE_ANDROID_WEBVIEW_POST_URL);
    }

    public static void onPageFinishedCalled(WebViewClient webViewClient, WebView webView, String str) {
        StatsEngine.SUPPORTABILITY.inc(MetricNames.SUPPORTABILITY_MOBILE_ANDROID_WEBVIEW_PAGE_FINISHED);
    }
}
