package com.threatmetrix.TrustDefenderMobile;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.venuenext.vncoredata.utils.Utils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Instrumented
class BrowserInfoGatherer extends BrowserInfo {
    private static final String TAG = "BrowserInfoGatherer";
    private Context m_context = null;
    private boolean m_needWebView = false;
    private boolean m_jsProblem = false;
    private JavaScriptInterface m_jsInterface = null;
    private JSExecutor m_jsExec = null;
    private CountDownLatch m_browser_info_latch = null;
    private int m_options = 0;

    static class CompleteBrowserInfoRequest implements Runnable {
        BrowserInfoGatherer m_info;
        CountDownLatch m_latch;

        public CompleteBrowserInfoRequest(BrowserInfoGatherer browserInfoGatherer, CountDownLatch countDownLatch) {
            this.m_info = browserInfoGatherer;
            this.m_latch = countDownLatch;
        }

        @Override // java.lang.Runnable
        public void run() {
            throw new NoSuchMethodError();
        }
    }

    BrowserInfoGatherer() {
    }

    static /* synthetic */ void access$500(BrowserInfoGatherer browserInfoGatherer) throws InterruptedException {
        String jSResult;
        if (Thread.currentThread().isInterrupted()) {
            return;
        }
        if ((browserInfoGatherer.m_options & 32) != 0 && (jSResult = browserInfoGatherer.m_jsExec.getJSResult("(function () { var plugins_string='', i=0; for (p=navigator.plugins[0]; i< navigator.plugins.length;p=navigator.plugins[i++]) {  plugins_string += p.name + '<FIELD_SEP>' + p.description + '<FIELD_SEP>' + p.filename + '<FIELD_SEP>' + p.length.toString() + '<REC_SEP>'; } return plugins_string;})();")) != null) {
            browserInfoGatherer.parseBrowserInfo_Plugins(jSResult);
        }
        if (Thread.currentThread().isInterrupted() || (browserInfoGatherer.m_options & 4) == 0) {
            return;
        }
        String jSResult2 = browserInfoGatherer.m_jsExec.getJSResult("navigator.mimeTypes.length");
        if (jSResult2 != null) {
            try {
                browserInfoGatherer.m_mimeTypeCount = Integer.parseInt(jSResult2);
            } catch (NumberFormatException e) {
                LogInstrumentation.e(TAG, "failed to convert", e);
            }
        }
        String jSResult3 = browserInfoGatherer.m_jsExec.getJSResult("(function () { var mime_string='', i=0; for (var m=navigator.mimeTypes[0]; i< navigator.mimeTypes.length;m=navigator.mimeTypes[i++]) {  mime_string += m.type; } return mime_string;})();");
        browserInfoGatherer.m_mimeTypes = jSResult3;
        browserInfoGatherer.m_mimeTypesHash = jSResult3 != null ? StringUtils.MD5(jSResult3) : Utils.Str.EMPTY_STRING;
    }

    private static HashMap<String, String> checkPlugin(ArrayList<HashMap<String, String>> arrayList, String str) {
        for (HashMap<String, String> map : arrayList) {
            String str2 = map.get("name");
            if (str2 != null) {
                Locale locale = Locale.US;
                if (str2.toLowerCase(locale).contains(str.toLowerCase(locale))) {
                    return map;
                }
            }
        }
        return null;
    }

    private static String containsPluginNamed(String str, String str2, ArrayList<HashMap<String, String>> arrayList) {
        HashMap<String, String> next;
        String strReplace;
        Iterator<HashMap<String, String>> it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            String str3 = next.get("name");
            if (str3 != null) {
                Locale locale = Locale.US;
                if (str3.toLowerCase(locale).contains(str.toLowerCase(locale))) {
                    break;
                }
            }
        }
        if (next != null) {
            strReplace = next.get("name").replace("[abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXY -]", Utils.Str.EMPTY_STRING);
            if (!strReplace.isEmpty()) {
                strReplace = "true";
            }
        } else {
            strReplace = "false";
        }
        return str2 + "^" + strReplace + "!";
    }

    private void getBrowserInfo() throws InterruptedException {
        String jSResult;
        if (Thread.currentThread().isInterrupted()) {
            return;
        }
        if ((this.m_options & 32) != 0 && (jSResult = this.m_jsExec.getJSResult("(function () { var plugins_string='', i=0; for (p=navigator.plugins[0]; i< navigator.plugins.length;p=navigator.plugins[i++]) {  plugins_string += p.name + '<FIELD_SEP>' + p.description + '<FIELD_SEP>' + p.filename + '<FIELD_SEP>' + p.length.toString() + '<REC_SEP>'; } return plugins_string;})();")) != null) {
            parseBrowserInfo_Plugins(jSResult);
        }
        if (Thread.currentThread().isInterrupted() || (this.m_options & 4) == 0) {
            return;
        }
        String jSResult2 = this.m_jsExec.getJSResult("navigator.mimeTypes.length");
        if (jSResult2 != null) {
            try {
                this.m_mimeTypeCount = Integer.parseInt(jSResult2);
            } catch (NumberFormatException e) {
                LogInstrumentation.e(TAG, "failed to convert", e);
            }
        }
        String jSResult3 = this.m_jsExec.getJSResult("(function () { var mime_string='', i=0; for (var m=navigator.mimeTypes[0]; i< navigator.mimeTypes.length;m=navigator.mimeTypes[i++]) {  mime_string += m.type; } return mime_string;})();");
        this.m_mimeTypes = jSResult3;
        if (jSResult3 != null) {
            this.m_mimeTypesHash = StringUtils.MD5(jSResult3);
        } else {
            this.m_mimeTypesHash = Utils.Str.EMPTY_STRING;
        }
    }

    private void parseBrowserInfo() {
        int i;
        if ((this.m_options & 32) == 0 || this.m_jsInterface.returnedValues.size() <= 0) {
            i = 0;
        } else {
            String str = this.m_jsInterface.returnedValues.get(0);
            if (str == null || str.isEmpty()) {
                this.m_browserPluginsFromJSHash = Utils.Str.EMPTY_STRING;
            } else {
                parseBrowserInfo_Plugins(str);
            }
            i = 1;
        }
        if (Thread.currentThread().isInterrupted() || (this.m_options & 4) == 0 || this.m_jsInterface.returnedValues.size() <= i) {
            return;
        }
        String str2 = this.m_jsInterface.returnedValues.get(i);
        int i2 = i + 1;
        if (str2 == null || str2.isEmpty()) {
            this.m_mimeTypeCount = 0;
        } else {
            try {
                this.m_mimeTypeCount = Integer.parseInt(str2);
            } catch (NumberFormatException e) {
                LogInstrumentation.e(TAG, "failed to convert", e);
                this.m_mimeTypeCount = 0;
            }
        }
        if (this.m_mimeTypeCount > 0 && this.m_jsInterface.returnedValues.size() > i2) {
            this.m_mimeTypes = this.m_jsInterface.returnedValues.get(i2);
        }
        String str3 = this.m_mimeTypes;
        if (str3 != null) {
            this.m_mimeTypesHash = StringUtils.MD5(str3);
        } else {
            this.m_mimeTypesHash = Utils.Str.EMPTY_STRING;
        }
    }

    private void parseBrowserInfo_Plugins(String str) {
        String strReplaceAll = str.replaceAll("(<FIELD_SEP>|<REC_SEP>)", Utils.Str.EMPTY_STRING);
        this.m_browserPluginsFromJS = strReplaceAll;
        this.m_browserPluginsFromJSHash = StringUtils.MD5(strReplaceAll);
        ArrayList arrayList = new ArrayList();
        for (String str2 : str.split("<REC_SEP>")) {
            if (Thread.currentThread().isInterrupted()) {
                return;
            }
            HashMap map = new HashMap();
            String[] strArrSplit = str2.split("<FIELD_SEP>");
            if (strArrSplit.length == 4) {
                map.put("name", strArrSplit[0]);
                map.put("description", strArrSplit[1]);
                map.put("filename", strArrSplit[2]);
                map.put("length", strArrSplit[3]);
                arrayList.add(map);
            }
        }
        this.m_browserPluginCount = Integer.toString(arrayList.size());
        this.m_browserPlugins = containsPluginNamed("QuickTime Plug-in", "plugin_quicktime", arrayList) + containsPluginNamed("Adobe Acrobat", "plugin_adobe_acrobat", arrayList) + containsPluginNamed("Java", "plugin_java", arrayList) + containsPluginNamed("SVG Viewer", "plugin_svg_viewer", arrayList) + containsPluginNamed("Flash", "plugin_flash", arrayList) + containsPluginNamed("Windows Media Player", "plugin_windows_media_player", arrayList) + containsPluginNamed("Silverlight", "plugin_silverlight", arrayList) + containsPluginNamed("Real Player", "plugin_realplayer", arrayList) + containsPluginNamed("ShockWave Director", "plugin_shockwave", arrayList) + containsPluginNamed("VLC", "plugin_vlc_player", arrayList) + containsPluginNamed("DevalVR", "plugin_devalvr", arrayList);
    }

    private boolean webViewOkay() {
        return (this.m_jsExec == null || this.m_jsProblem) ? false : true;
    }

    final void getBrowserInfoHelper() {
        int i = 1;
        boolean z = JSExecutor.isBrokenJSInterface() || JSExecutor.hasAsyncInterface();
        if (z) {
            int i2 = this.m_options;
            i = (i2 & 32) != 0 ? 2 : 1;
            if ((i2 & 4) != 0) {
                i += 2;
            }
        }
        this.m_browser_info_latch = new CountDownLatch(i);
        Handler handler = new Handler(Looper.getMainLooper());
        this.m_browser_info_latch.hashCode();
        this.m_jsInterface.setLatch(z ? this.m_browser_info_latch : null);
        handler.post(new CompleteBrowserInfoRequest(this, this.m_browser_info_latch) { // from class: com.threatmetrix.TrustDefenderMobile.BrowserInfoGatherer.2
            @Override // com.threatmetrix.TrustDefenderMobile.BrowserInfoGatherer.CompleteBrowserInfoRequest, java.lang.Runnable
            public final void run() {
                try {
                    String unused = BrowserInfoGatherer.TAG;
                    BrowserInfoGatherer.access$500(this.m_info);
                } catch (InterruptedException unused2) {
                    String unused3 = BrowserInfoGatherer.TAG;
                }
                if (this.m_latch != null) {
                    String unused4 = BrowserInfoGatherer.TAG;
                    this.m_latch.hashCode();
                    this.m_latch.getCount();
                    this.m_latch.countDown();
                }
            }
        });
    }

    @Override // com.threatmetrix.TrustDefenderMobile.BrowserInfo
    public final String getBrowserStringFromJS() {
        if (this.m_browserPluginsFromJS == null) {
            JSExecutor jSExecutor = this.m_jsExec;
            if (jSExecutor == null || this.m_jsProblem) {
                this.m_browserStringFromJS = JSExecutor.getUserAgentString();
            } else {
                this.m_browserStringFromJS = jSExecutor.getUserAgentString(this.m_context);
            }
        }
        return this.m_browserStringFromJS;
    }

    final boolean initJSExecutor(Context context, boolean z, int i) {
        JSExecutor jSExecutor;
        this.m_context = context;
        this.m_needWebView = z;
        this.m_options = i;
        if (!z) {
            return false;
        }
        Objects.toString(this.m_jsExec);
        JSExecutor jSExecutor2 = this.m_jsExec;
        (jSExecutor2 != null ? Boolean.valueOf(jSExecutor2.hasBadOptions(z)) : "true").toString();
        if ((!this.m_jsProblem && this.m_jsExec == null) || ((jSExecutor = this.m_jsExec) != null && jSExecutor.hasBadOptions(this.m_needWebView))) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            Handler handler = new Handler(Looper.getMainLooper());
            this.m_jsInterface = new JavaScriptInterface(JSExecutor.isBrokenJSInterface() || JSExecutor.hasAsyncInterface() ? countDownLatch : null);
            countDownLatch.hashCode();
            countDownLatch.getCount();
            handler.post(new CompleteBrowserInfoRequest(this, countDownLatch) { // from class: com.threatmetrix.TrustDefenderMobile.BrowserInfoGatherer.1
                @Override // com.threatmetrix.TrustDefenderMobile.BrowserInfoGatherer.CompleteBrowserInfoRequest, java.lang.Runnable
                public final void run() {
                    String unused = BrowserInfoGatherer.TAG;
                    this.m_info.m_jsExec = new JSExecutor(BrowserInfoGatherer.this.m_context, BrowserInfoGatherer.this.m_jsInterface, BrowserInfoGatherer.this.m_needWebView);
                    try {
                        this.m_info.m_jsExec.init();
                    } catch (InterruptedException unused2) {
                        LogInstrumentation.e(BrowserInfoGatherer.TAG, "Interrupted initing js engine");
                    }
                    String unused3 = BrowserInfoGatherer.TAG;
                    if (this.m_latch != null) {
                        String unused4 = BrowserInfoGatherer.TAG;
                        this.m_latch.hashCode();
                        this.m_latch.getCount();
                        this.m_latch.countDown();
                    }
                }
            });
            try {
                if (!countDownLatch.await(10L, TimeUnit.SECONDS)) {
                    this.m_jsProblem = true;
                    LogInstrumentation.e(TAG, "initJSExecutor no response from UI thread before timeout using init latch: " + countDownLatch.hashCode() + " with count: " + countDownLatch.getCount());
                    return false;
                }
            } catch (InterruptedException unused) {
                LogInstrumentation.e(TAG, "Interrupted initing js engine");
                return false;
            }
        }
        return true;
    }

    final boolean shouldCallBrowserInfoHelper() {
        return (this.m_jsExec == null || this.m_jsProblem || !this.m_needWebView) ? false : true;
    }

    final void waitForBrowserInfoHelper() {
        int i;
        if (this.m_browser_info_latch != null) {
            try {
                this.m_browser_info_latch.getCount();
                this.m_browser_info_latch.hashCode();
                if (!this.m_browser_info_latch.await(10L, TimeUnit.SECONDS)) {
                    LogInstrumentation.e(TAG, "getBrowserInfo no response from UI thread before timeout using latch: " + this.m_browser_info_latch.hashCode() + " with count: " + this.m_browser_info_latch.getCount());
                    this.m_jsProblem = true;
                    return;
                }
                if (JSExecutor.isBrokenJSInterface() || JSExecutor.hasAsyncInterface()) {
                    if ((this.m_options & 32) == 0 || this.m_jsInterface.returnedValues.size() <= 0) {
                        i = 0;
                    } else {
                        String str = this.m_jsInterface.returnedValues.get(0);
                        if (str == null || str.isEmpty()) {
                            this.m_browserPluginsFromJSHash = Utils.Str.EMPTY_STRING;
                        } else {
                            parseBrowserInfo_Plugins(str);
                        }
                        i = 1;
                    }
                    if (Thread.currentThread().isInterrupted() || (this.m_options & 4) == 0 || this.m_jsInterface.returnedValues.size() <= i) {
                        return;
                    }
                    String str2 = this.m_jsInterface.returnedValues.get(i);
                    int i2 = i + 1;
                    if (str2 == null || str2.isEmpty()) {
                        this.m_mimeTypeCount = 0;
                    } else {
                        try {
                            this.m_mimeTypeCount = Integer.parseInt(str2);
                        } catch (NumberFormatException e) {
                            LogInstrumentation.e(TAG, "failed to convert", e);
                            this.m_mimeTypeCount = 0;
                        }
                    }
                    if (this.m_mimeTypeCount > 0 && this.m_jsInterface.returnedValues.size() > i2) {
                        this.m_mimeTypes = this.m_jsInterface.returnedValues.get(i2);
                    }
                    String str3 = this.m_mimeTypes;
                    if (str3 != null) {
                        this.m_mimeTypesHash = StringUtils.MD5(str3);
                    } else {
                        this.m_mimeTypesHash = Utils.Str.EMPTY_STRING;
                    }
                }
            } catch (InterruptedException e2) {
                LogInstrumentation.e(TAG, "getBrowserInfo interrupted", e2);
            }
        }
    }
}
