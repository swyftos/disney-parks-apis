package com.threatmetrix.TrustDefenderMobile;

import android.annotation.TargetApi;
import android.content.Context;
import android.location.Location;
import android.os.Build;
import android.util.TimingLogger;
import android.view.WindowManager;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.venuenext.vncoredata.utils.Utils;
import com.wdpr.ee.ra.rahybrid.WebViewBridge;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@TargetApi(9)
@Instrumented
class TrustDefenderMobileCore {
    private static final int MAX_ATTR_LEN = 255;
    private static final String TAG = "TrustDefenderMobileCore";
    static final int THM_OPTION_ALL = 3326;
    static final int THM_OPTION_ALL_ASYNC = 3327;

    @Deprecated
    static final int THM_OPTION_ALL_SYNC = 3326;
    static final int THM_OPTION_ALTERNATE_ID = 512;
    static final int THM_OPTION_ASYNC = 1;
    static final int THM_OPTION_BROWSER_PLUGINS = 32;
    static final int THM_OPTION_BROWSER_STRING = 2;
    static final int THM_OPTION_DNS = 1024;
    static final int THM_OPTION_GATHER_URLS = 256;

    @Deprecated
    static final int THM_OPTION_LEAN_ASYNC = 3135;

    @Deprecated
    static final int THM_OPTION_LEAN_SYNC = 3134;
    static final int THM_OPTION_MIME_TYPES = 4;

    @Deprecated
    static final int THM_OPTION_MOST_ASYNC = 3199;

    @Deprecated
    static final int THM_OPTION_MOST_SYNC = 3198;
    static final int THM_OPTION_SCREEN_DIM = 16;
    static final int THM_OPTION_SELF_HASH = 2048;

    @Deprecated
    static final int THM_OPTION_SYNC = 0;
    static final int THM_OPTION_TCP_FP = 64;
    static final int THM_OPTION_TCP_TARPIT = 128;
    static final int THM_OPTION_TIME_ZONE = 8;
    static final int THM_OPTION_VALID_DYNAMIC = 768;
    static final int THM_OPTION_VALID_DYNAMIC_INVERSE = 38;
    static final int THM_OPTION_WEBVIEW = 38;
    public static String version = "2.5-16";
    String m_session_id = null;
    String m_flashCookie = null;
    String m_HTML5Cookie = null;
    String m_cookie = null;
    int m_gmtOffset = 0;
    int m_dstDiff = 0;
    int m_screenWidth = 0;
    int m_screenHeight = 0;
    String m_url = null;
    private String m_imei = null;
    private String m_fontHash = null;
    private String m_fontCount = null;
    String m_referrerURL = null;
    String m_deviceFingerprint = null;
    String m_deviceState = null;
    int m_options = 0;
    String m_org_id = null;
    String m_fp_server = null;
    Location m_location = null;
    ArrayList<String> customAttributes = null;
    TDConfiguration m_config = null;
    private Context m_context = null;
    private String m_api_key = null;
    private TimingLogger m_timings = null;
    private volatile AtomicBoolean m_cancel = null;
    private volatile InternalStatusCode m_status = InternalStatusCode.THM_OK;
    private BrowserInfo m_browser_info = new BrowserInfo();
    private String m_browserStringFromJS = null;
    private String m_self_hash = null;

    TrustDefenderMobileCore() {
    }

    private void setBrowserStringFromJS(String str) {
        this.m_browserStringFromJS = str;
    }

    private void setTimingLogger(TimingLogger timingLogger) {
        this.m_timings = timingLogger;
    }

    final void gatherInfo() throws InterruptedException {
        String androidID;
        if ((this.m_options & 8) != 0) {
            InfoGatherer.TZInfo tZInfo = new InfoGatherer.TZInfo();
            if (InfoGatherer.getTimeZoneInfo(tZInfo)) {
                this.m_dstDiff = tZInfo.dstDiff;
                this.m_gmtOffset = tZInfo.gmtOffset;
            }
            TimingLogger timingLogger = this.m_timings;
            if (timingLogger != null) {
                timingLogger.addSplit("get time zone");
            }
        }
        if (this.m_cookie == null || this.m_flashCookie == null || this.m_HTML5Cookie == null) {
            boolean z = (this.m_options & 512) != 0 && TDID.isDodgySerial();
            String pref = null;
            if (this.m_cookie == null) {
                androidID = TDID.getAndroidID(this.m_context);
                this.m_cookie = TDID.getCookie(androidID, z);
            } else {
                androidID = null;
            }
            TimingLogger timingLogger2 = this.m_timings;
            if (timingLogger2 != null) {
                timingLogger2.addSplit("cookie");
            }
            if (this.m_HTML5Cookie == null) {
                pref = TDID.getPref(this.m_context);
                if (this.m_cancel != null && this.m_cancel.get()) {
                    throw new InterruptedException();
                }
                this.m_HTML5Cookie = TDID.getHTML5Cookie(pref, z);
            }
            TimingLogger timingLogger3 = this.m_timings;
            if (timingLogger3 != null) {
                timingLogger3.addSplit("LSC");
            }
            if (this.m_imei == null) {
                this.m_imei = TDID.getIMEI(this.m_context);
                TimingLogger timingLogger4 = this.m_timings;
                if (timingLogger4 != null) {
                    timingLogger4.addSplit("imei");
                }
            }
            if (this.m_flashCookie == null) {
                if (androidID == null) {
                    androidID = TDID.getAndroidID(this.m_context);
                }
                if (pref == null) {
                    pref = TDID.getPref(this.m_context);
                }
                if (this.m_cancel != null && this.m_cancel.get()) {
                    throw new InterruptedException();
                }
                this.m_flashCookie = TDID.getFlashCookie$26396263(androidID, pref, this.m_imei, z);
            }
            TimingLogger timingLogger5 = this.m_timings;
            if (timingLogger5 != null) {
                timingLogger5.addSplit("Flash");
            }
        }
        if ((this.m_cancel != null && this.m_cancel.get()) || Thread.currentThread().isInterrupted()) {
            throw new InterruptedException();
        }
        if ((this.m_options & 16) != 0 && (this.m_screenHeight == 0 || this.m_screenWidth == 0)) {
            DisplayWrapper displayWrapper = new DisplayWrapper(((WindowManager) this.m_context.getSystemService(WebViewBridge.JAVASCRIPT_WINDOW_PREFIX)).getDefaultDisplay());
            this.m_screenWidth = displayWrapper.getWidth();
            this.m_screenHeight = displayWrapper.getHeight();
        }
        TimingLogger timingLogger6 = this.m_timings;
        if (timingLogger6 != null) {
            timingLogger6.addSplit("get screen dimensions");
        }
        if ((this.m_cancel != null && this.m_cancel.get()) || Thread.currentThread().isInterrupted()) {
            throw new InterruptedException();
        }
        this.m_deviceState = InfoGatherer.getDeviceState();
        TimingLogger timingLogger7 = this.m_timings;
        if (timingLogger7 != null) {
            timingLogger7.addSplit("get device state");
        }
        if ((this.m_cancel != null && this.m_cancel.get()) || Thread.currentThread().isInterrupted()) {
            throw new InterruptedException();
        }
        if (this.m_deviceFingerprint == null) {
            Context context = this.m_context;
            this.m_deviceFingerprint = InfoGatherer.getDeviceFingerprint(context, context);
        }
        TimingLogger timingLogger8 = this.m_timings;
        if (timingLogger8 != null) {
            timingLogger8.addSplit("get device fingerprint");
        }
        if ((this.m_options & THM_OPTION_SELF_HASH) != 0 && this.m_self_hash == null) {
            this.m_self_hash = ApplicationInfoGatherer.checkThisPackage(this.m_context);
            TimingLogger timingLogger9 = this.m_timings;
            if (timingLogger9 != null) {
                timingLogger9.addSplit("get self hash");
            }
        }
        if (this.m_fontCount == null || this.m_fontHash == null) {
            StringBuilder sb = new StringBuilder();
            String fontHashAndCount = InfoGatherer.getFontHashAndCount(sb);
            this.m_fontHash = fontHashAndCount;
            if (fontHashAndCount != null) {
                this.m_fontCount = sb.toString();
            }
        }
        TimingLogger timingLogger10 = this.m_timings;
        if (timingLogger10 != null) {
            timingLogger10.addSplit("Get Fontlist");
        }
    }

    final String getApiKey() {
        return this.m_api_key;
    }

    final TDConfiguration getConfig() {
        return this.m_config;
    }

    final Map<String, String> getConfigurationHeaders() {
        HashMap map = new HashMap();
        map.put("User-Agent", this.m_browserStringFromJS);
        return map;
    }

    final HttpParameterMap getConfigurationParams() {
        HttpParameterMap httpParameterMap = new HttpParameterMap();
        httpParameterMap.add("org_id", this.m_org_id);
        httpParameterMap.add(Utils.Constants.SESSION_ID_KEY, this.m_session_id);
        httpParameterMap.add("os", "android");
        httpParameterMap.add("osVersion", Build.VERSION.RELEASE);
        String str = this.m_api_key;
        if (str != null && !str.isEmpty()) {
            httpParameterMap.add("api_key", this.m_api_key);
        }
        return httpParameterMap;
    }

    final String getConfigurationPath() {
        return "https://" + this.m_fp_server + "/fp/mobile/conf";
    }

    final String getFPServer() {
        return this.m_fp_server;
    }

    final String getOrgID() {
        return this.m_org_id;
    }

    final HttpParameterMap getRiskBodyParameterMap() throws Throwable {
        String uRLs;
        List<String> listCheckURLs = InfoGatherer.checkURLs(this.m_context, this.m_config.jb_paths);
        int size = listCheckURLs.size();
        String strListToSeperatedString = StringUtils.ListToSeperatedString(listCheckURLs, ";");
        TimingLogger timingLogger = this.m_timings;
        if (timingLogger != null) {
            timingLogger.addSplit("Check URLs");
        }
        TDConfiguration tDConfiguration = this.m_config;
        int i = tDConfiguration.options & 256;
        String strValueOf = Utils.Str.EMPTY_STRING;
        if (i != 0) {
            uRLs = InfoGatherer.getURLs(tDConfiguration.ex_paths);
            TimingLogger timingLogger2 = this.m_timings;
            if (timingLogger2 != null) {
                timingLogger2.addSplit("get URLs");
            }
        } else {
            uRLs = Utils.Str.EMPTY_STRING;
        }
        HttpParameterMap httpParameterMap = new HttpParameterMap();
        httpParameterMap.setPostValueLengthLimit(255);
        httpParameterMap.add("w", this.m_config.w);
        httpParameterMap.add("c", String.valueOf(this.m_gmtOffset));
        httpParameterMap.add("z", String.valueOf(this.m_dstDiff));
        httpParameterMap.add("f", this.m_screenWidth + "x" + this.m_screenHeight);
        httpParameterMap.add("lh", this.m_url, true);
        httpParameterMap.add("dr", this.m_referrerURL, true);
        if (!this.m_browser_info.m_browserPluginCount.equals("0")) {
            httpParameterMap.add("p", this.m_browser_info.m_browserPlugins, true);
            httpParameterMap.add("pl", this.m_browser_info.m_browserPluginCount, true);
            httpParameterMap.add("ph", this.m_browser_info.m_browserPluginsFromJSHash, true);
        }
        httpParameterMap.add("hh", StringUtils.MD5(this.m_org_id + this.m_session_id));
        BrowserInfo browserInfo = this.m_browser_info;
        if (browserInfo.m_mimeTypeCount > 0) {
            httpParameterMap.add("mt", browserInfo.m_mimeTypesHash);
            httpParameterMap.add("mn", String.valueOf(this.m_browser_info.m_mimeTypeCount));
        }
        httpParameterMap.add("mdf", this.m_deviceFingerprint, true);
        httpParameterMap.add("mds", this.m_deviceState, true);
        httpParameterMap.add("imei", this.m_imei, true);
        Location location = this.m_location;
        if (location != null) {
            httpParameterMap.add("tdlat", String.valueOf(location.getLatitude()));
            httpParameterMap.add("tdlon", String.valueOf(this.m_location.getLongitude()));
            httpParameterMap.add("tdlacc", String.valueOf(this.m_location.getAccuracy()));
        }
        ArrayList<String> arrayList = this.customAttributes;
        if (arrayList != null && arrayList.size() > 0) {
            int i2 = 0;
            for (String str : this.customAttributes) {
                StringBuilder sb = new StringBuilder("aca");
                int i3 = i2 + 1;
                sb.append(i2);
                httpParameterMap.add(sb.toString(), str, true);
                if (i3 >= 5) {
                    break;
                }
                i2 = i3;
            }
        }
        httpParameterMap.add("ah", this.m_self_hash);
        httpParameterMap.add("la", this.m_config.w + this.m_HTML5Cookie);
        httpParameterMap.add("lq", this.m_browserStringFromJS);
        String string = Integer.toString(new Random().nextInt(10000) + 10000);
        httpParameterMap.add("nu", string.substring(string.length() + (-4)));
        httpParameterMap.add("fc", this.m_config.w + this.m_flashCookie);
        httpParameterMap.add("ftsn", this.m_fontCount);
        httpParameterMap.add("fts", this.m_fontHash, true);
        httpParameterMap.add("v", Build.VERSION.RELEASE, true);
        httpParameterMap.add("o", Build.BRAND, true);
        httpParameterMap.add("mf", Build.MODEL, true);
        httpParameterMap.add("l", Locale.getDefault().getLanguage(), true);
        httpParameterMap.add("fg", this.m_flashCookie);
        httpParameterMap.add("ls", this.m_HTML5Cookie);
        if (this.m_config.jb_paths.size() != 0) {
            strValueOf = String.valueOf(size);
        }
        httpParameterMap.add("gr", strValueOf);
        httpParameterMap.add("grr", strListToSeperatedString);
        httpParameterMap.add("at", "agent_mobile");
        httpParameterMap.add("av", version);
        httpParameterMap.add("ex3", uRLs);
        HttpParameterMap httpParameterMap2 = new HttpParameterMap();
        httpParameterMap2.add("org_id", this.m_org_id);
        httpParameterMap2.add(Utils.Constants.SESSION_ID_KEY, this.m_session_id);
        TimingLogger timingLogger3 = this.m_timings;
        if (timingLogger3 != null) {
            timingLogger3.addSplit("params without xor");
        }
        String urlEncodedParamString = httpParameterMap.getUrlEncodedParamString();
        TimingLogger timingLogger4 = this.m_timings;
        if (timingLogger4 != null) {
            timingLogger4.addSplit("url encoding");
        }
        httpParameterMap2.add("ja", StringUtils.xor(urlEncodedParamString, this.m_session_id));
        httpParameterMap2.add("h", "0").add("m", "2");
        TimingLogger timingLogger5 = this.m_timings;
        if (timingLogger5 != null) {
            timingLogger5.addSplit("Params xor'd");
        }
        return httpParameterMap2;
    }

    final Map<String, String> getRiskDataHeaders() {
        HashMap map = new HashMap();
        String str = this.m_browserStringFromJS;
        if (str != null && !str.isEmpty()) {
            map.put("User-Agent", this.m_browserStringFromJS);
        }
        if (this.m_cookie == null) {
            map.put("Cookie", "thx_guid=");
        } else {
            map.put("Cookie", "thx_guid=" + this.m_cookie);
        }
        map.put("Referer", this.m_referrerURL);
        map.put("Content-Type", "application/x-www-form-urlencoded");
        return map;
    }

    final String getSessionID() {
        return this.m_session_id;
    }

    final InternalStatusCode getStatus() {
        this.m_status.toString();
        return this.m_status;
    }

    final void reset() {
        this.m_cookie = null;
        this.m_gmtOffset = 0;
        this.m_dstDiff = 0;
        this.m_deviceState = null;
        this.m_location = null;
        this.m_config = null;
    }

    final void setApiKey(String str) {
        this.m_api_key = str;
    }

    final void setBrowserInfo(BrowserInfo browserInfo) {
        this.m_browser_info = browserInfo;
    }

    final void setCancelObject(AtomicBoolean atomicBoolean) {
        this.m_cancel = atomicBoolean;
    }

    final void setConfig(TDConfiguration tDConfiguration) {
        this.m_config = tDConfiguration;
    }

    final void setContext(Context context) {
        this.m_context = context;
    }

    final void setCustomAttributes(List<String> list) {
        if (list == null || list.isEmpty()) {
            this.customAttributes.clear();
        } else {
            this.customAttributes = new ArrayList<>(list);
        }
    }

    final boolean setFPServer(String str) {
        if (str == null) {
            str = "h.online-metrix.net";
        }
        try {
            new URL("https://" + str);
            this.m_fp_server = str;
            return true;
        } catch (MalformedURLException e) {
            LogInstrumentation.e(TAG, "Invalid hostname " + str, e);
            return false;
        }
    }

    final void setLocation(Location location) {
        this.m_location = location;
    }

    final boolean setOrgID(String str) {
        if (str == null || str.length() != 8) {
            LogInstrumentation.e(TAG, "Invalid org_id");
            return false;
        }
        this.m_org_id = str;
        return true;
    }

    final boolean setProfileOptions(int i) {
        if ((i & 1) == 0) {
            LogInstrumentation.e(TAG, "Synchronous is deprecated, please switch to ASYNC");
            return false;
        }
        this.m_options = i;
        return true;
    }

    final void setSessionID(String str) {
        this.m_session_id = str;
    }

    final void setStatus(InternalStatusCode internalStatusCode) {
        this.m_status = internalStatusCode;
    }

    final boolean setURLS(String str, String str2) {
        if (str2 == null || str2.isEmpty()) {
            str2 = "TrustDefenderMobileSDK";
        }
        this.m_referrerURL = "http://" + str2;
        if (str == null || str.length() <= 0) {
            this.m_url = "http://" + str2 + "/mobile";
            return true;
        }
        this.m_url = str;
        if (str.compareToIgnoreCase(this.m_referrerURL) != 0) {
            return true;
        }
        this.m_url = str + "mobile";
        return true;
    }
}
