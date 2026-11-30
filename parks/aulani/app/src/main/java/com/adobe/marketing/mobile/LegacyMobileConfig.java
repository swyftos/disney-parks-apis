package com.adobe.marketing.mobile;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
final class LegacyMobileConfig {
    private static final String CONFIG_FILE_NAME = "ADBMobileConfig.json";
    private static final String CONFIG_PRIVACY_OPTED_IN = "optedin";
    private static final String CONFIG_PRIVACY_OPTED_OUT = "optedout";
    private static final String CONFIG_PRIVACY_UNKNOWN = "optunknown";
    private static final boolean DEFAULT_AAM_ANALYTICS_FORWARD_ENABLED = false;
    private static final int DEFAULT_AAM_TIMEOUT = 2;
    private static final boolean DEFAULT_BACKDATE_SESSION_INFO = true;
    private static final int DEFAULT_BATCH_LIMIT = 0;
    private static final String DEFAULT_CHARSET = "UTF-8";
    private static final boolean DEFAULT_JSON_CONFIG_COOP_UNSAFE = false;
    private static final int DEFAULT_LIFECYCLE_TIMEOUT = 300;
    private static final int DEFAULT_LOCATION_TIMEOUT = 2;
    private static final boolean DEFAULT_OFFLINE_TRACKING = false;
    private static final int DEFAULT_REFERRER_TIMEOUT = 10;
    private static final boolean DEFAULT_SSL = true;
    private static final String JSON_CONFIG_AAM_ANALYTICS_FORWARD_KEY = "analyticsForwardingEnabled";
    private static final String JSON_CONFIG_AAM_KEY = "audienceManager";
    private static final String JSON_CONFIG_ACQUISITION_KEY = "acquisition";
    private static final String JSON_CONFIG_ANALYTICS_KEY = "analytics";
    private static final String JSON_CONFIG_APP_IDENTIFIER_KEY = "appid";
    private static final String JSON_CONFIG_BACKDATE_SESSION_INFO_KEY = "backdateSessionInfo";
    private static final String JSON_CONFIG_BATCH_LIMIT_KEY = "batchLimit";
    private static final String JSON_CONFIG_CHAR_SET_KEY = "charset";
    private static final String JSON_CONFIG_CLIENT_CODE_KEY = "clientCode";
    private static final String JSON_CONFIG_COOP_UNSAFE_KEY = "coopUnsafe";
    private static final String JSON_CONFIG_ENVIRONMENTID_KEY = "environmentId";
    private static final String JSON_CONFIG_LIFECYCLE_TIMEOUT_KEY = "lifecycleTimeout";
    private static final String JSON_CONFIG_MARKETINGCLOUD_KEY = "marketingCloud";
    private static final String JSON_CONFIG_MESSAGES_KEY = "messages";
    private static final String JSON_CONFIG_MESSAGES_URL_KEY = "messages";
    private static final String JSON_CONFIG_OFFLINE_TRACKING_KEY = "offlineEnabled";
    private static final String JSON_CONFIG_ORGID_KEY = "org";
    private static final String JSON_CONFIG_POINTS_OF_INTEREST_KEY = "poi";
    private static final String JSON_CONFIG_POI_REMOTES_KEY = "analytics.poi";
    private static final String JSON_CONFIG_PRIVACY_DEFAULT_KEY = "privacyDefault";
    private static final String JSON_CONFIG_REFERRER_TIMEOUT_KEY = "referrerTimeout";
    private static final String JSON_CONFIG_REMOTES_KEY = "remotes";
    private static final String JSON_CONFIG_REPORT_SUITES_KEY = "rsids";
    private static final String JSON_CONFIG_SERVER_KEY = "server";
    private static final String JSON_CONFIG_SSL_KEY = "ssl";
    private static final String JSON_CONFIG_TARGET_KEY = "target";
    private static final String JSON_CONFIG_TIMEOUT_KEY = "timeout";
    private static final MobilePrivacyStatus DEFAULT_PRIVACY_STATUS = MobilePrivacyStatus.OPT_IN;
    private static LegacyMobileConfig _instance = null;
    private static final Object _instanceMutex = new Object();
    private static InputStream _userDefinedInputStream = null;
    private static final Object _userDefinedInputStreamMutex = new Object();
    private boolean _networkConnectivity = false;
    private LegacyConfig.AdobeDataCallback _adobeDataCallback = null;
    private String _reportSuiteIds = null;
    private String _trackingServer = null;
    private String _characterSet = "UTF-8";
    private boolean _ssl = true;
    private boolean _offlineTrackingEnabled = false;
    private boolean _backdateSessionInfoEnabled = true;
    private int _lifecycleTimeout = 300;
    private int _referrerTimeout = 10;
    private int _batchLimit = 0;
    private MobilePrivacyStatus _privacyStatus = DEFAULT_PRIVACY_STATUS;
    private List<List<Object>> _pointsOfInterest = null;
    private String _pointsOfInterestURL = null;
    private String _clientCode = null;
    private int _defaultLocationTimeout = 2;
    private long _environmentId = 0;
    private String _aamServer = null;
    private boolean _aamAnalyticsForwardingEnabled = false;
    private int _aamTimeout = 2;
    private String _acquisitionServer = null;
    private String _acquisitionAppIdentifier = null;
    private String _messagesURL = null;
    private ArrayList<LegacyMessage> _inAppMessages = null;
    private ArrayList<LegacyMessage> _callbackTemplates = null;
    private ArrayList<LegacyMessage> _piiRequests = null;
    private String _marketingCloudOrganizationId = null;
    private String _marketingCloudServer = null;
    private boolean _marketingCloudCoopUnsafe = false;

    protected static LegacyMobileConfig getInstance() {
        LegacyMobileConfig legacyMobileConfig;
        synchronized (_instanceMutex) {
            if (_instance == null) {
                _instance = new LegacyMobileConfig();
            }
            legacyMobileConfig = _instance;
        }
        return legacyMobileConfig;
    }

    protected void updateConfig(String str, String str2, MobilePrivacyStatus mobilePrivacyStatus, String str3, int i) {
        this._acquisitionServer = str;
        this._privacyStatus = mobilePrivacyStatus;
        this._acquisitionAppIdentifier = str3;
        this._referrerTimeout = i;
        if (str2 == null || str2.equals(this._messagesURL)) {
            return;
        }
        this._messagesURL = str2;
        LegacyStaticMethods.getMessagesExecutor().execute(new Runnable() { // from class: com.adobe.marketing.mobile.LegacyMobileConfig.1
            @Override // java.lang.Runnable
            public void run() throws Throwable {
                LegacyMobileConfig.this.loadCachedRemotes();
                LegacyMobileConfig.this.updateBlacklist();
            }
        });
        downloadRemoteConfigs();
    }

    private LegacyMobileConfig() {
        startNotifier();
    }

    protected boolean mobileReferrerConfigured() {
        String str = this._acquisitionServer;
        return str != null && this._acquisitionAppIdentifier != null && str.length() > 0 && this._acquisitionAppIdentifier.length() > 0;
    }

    protected void setAdobeDataCallback(LegacyConfig.AdobeDataCallback adobeDataCallback) {
        this._adobeDataCallback = adobeDataCallback;
    }

    protected void invokeAdobeDataCallback(LegacyConfig.MobileDataEvent mobileDataEvent, Map<String, Object> map) {
        LegacyConfig.AdobeDataCallback adobeDataCallback = this._adobeDataCallback;
        if (adobeDataCallback == null) {
            LegacyStaticMethods.logDebugFormat("Config - A callback has not been registered for Adobe events.", new Object[0]);
        } else if (map != null) {
            adobeDataCallback.call(mobileDataEvent, new HashMap(map));
        } else {
            adobeDataCallback.call(mobileDataEvent, null);
        }
    }

    protected boolean getOfflineTrackingEnabled() {
        return this._offlineTrackingEnabled;
    }

    protected boolean getSSL() {
        return this._ssl;
    }

    protected String getMessagesURL() {
        return this._messagesURL;
    }

    protected MobilePrivacyStatus getPrivacyStatus() {
        return this._privacyStatus;
    }

    protected List<List<Object>> getPointsOfInterest() {
        return this._pointsOfInterest;
    }

    protected int getReferrerTimeout() {
        return this._referrerTimeout * 1000;
    }

    protected int getAnalyticsResponseType() {
        return this._aamAnalyticsForwardingEnabled ? 10 : 0;
    }

    protected String getAcquisitionAppId() {
        return this._acquisitionAppIdentifier;
    }

    protected String getAcquisitionServer() {
        return this._acquisitionServer;
    }

    protected void downloadRemoteConfigs() {
        LegacyStaticMethods.getMessagesExecutor().execute(new Runnable() { // from class: com.adobe.marketing.mobile.LegacyMobileConfig.2
            @Override // java.lang.Runnable
            public void run() {
                if (LegacyMobileConfig.this._messagesURL == null || LegacyMobileConfig.this._messagesURL.length() <= 0) {
                    LegacyMobileConfig.this.loadMessageImages();
                } else {
                    LegacyRemoteDownload.remoteDownloadSync(LegacyMobileConfig.this._messagesURL, new LegacyRemoteDownload.RemoteDownloadBlock() { // from class: com.adobe.marketing.mobile.LegacyMobileConfig.2.1
                        @Override // com.adobe.marketing.mobile.LegacyRemoteDownload.RemoteDownloadBlock
                        public void call(boolean z, File file) throws Throwable {
                            LegacyMobileConfig.this.updateMessagesData(file);
                            LegacyMobileConfig.this.loadMessageImages();
                            LegacyMobileConfig.this.updateBlacklist();
                        }
                    });
                }
            }
        });
        LegacyStaticMethods.getThirdPartyCallbacksExecutor().execute(new Runnable() { // from class: com.adobe.marketing.mobile.LegacyMobileConfig.3
            @Override // java.lang.Runnable
            public void run() {
                FutureTask futureTask = new FutureTask(new Callable<Void>() { // from class: com.adobe.marketing.mobile.LegacyMobileConfig.3.1
                    @Override // java.util.concurrent.Callable
                    public Void call() throws Exception {
                        return null;
                    }
                });
                LegacyStaticMethods.getMessagesExecutor().execute(futureTask);
                try {
                    futureTask.get();
                } catch (Exception e) {
                    LegacyStaticMethods.logErrorFormat("Data Callback - Error waiting for callbacks being loaded (%s)", e.getMessage());
                }
            }
        });
        LegacyStaticMethods.getPIIExecutor().execute(new Runnable() { // from class: com.adobe.marketing.mobile.LegacyMobileConfig.4
            @Override // java.lang.Runnable
            public void run() {
                FutureTask futureTask = new FutureTask(new Callable<Void>() { // from class: com.adobe.marketing.mobile.LegacyMobileConfig.4.1
                    @Override // java.util.concurrent.Callable
                    public Void call() throws Exception {
                        return null;
                    }
                });
                LegacyStaticMethods.getMessagesExecutor().execute(futureTask);
                try {
                    futureTask.get();
                } catch (Exception e) {
                    LegacyStaticMethods.logErrorFormat("Pii Callback - Error waiting for callbacks being loaded (%s)", e.getMessage());
                }
            }
        });
        String str = this._pointsOfInterestURL;
        if (str == null || str.length() <= 0) {
            return;
        }
        LegacyRemoteDownload.remoteDownloadAsync(this._pointsOfInterestURL, new LegacyRemoteDownload.RemoteDownloadBlock() { // from class: com.adobe.marketing.mobile.LegacyMobileConfig.5
            @Override // com.adobe.marketing.mobile.LegacyRemoteDownload.RemoteDownloadBlock
            public void call(boolean z, final File file) {
                LegacyStaticMethods.getAnalyticsExecutor().execute(new Runnable() { // from class: com.adobe.marketing.mobile.LegacyMobileConfig.5.1
                    @Override // java.lang.Runnable
                    public void run() throws Throwable {
                        if (file != null) {
                            LegacyStaticMethods.logDebugFormat("Config - Using remote definition for points of interest", new Object[0]);
                            LegacyMobileConfig.this.updatePOIData(file);
                        }
                    }
                });
            }
        });
    }

    protected void updateMessagesData(File file) throws Throwable {
        if (file == null) {
            return;
        }
        FileInputStream fileInputStream = null;
        try {
            try {
                FileInputStream fileInputStream2 = new FileInputStream(file);
                try {
                    loadMessagesDataFromRemote(loadConfigFromStream(fileInputStream2));
                    try {
                        fileInputStream2.close();
                    } catch (IOException e) {
                        LegacyStaticMethods.logErrorFormat("Messages - Unable to close file stream (%s)", e.getLocalizedMessage());
                    }
                } catch (IOException e2) {
                    e = e2;
                    fileInputStream = fileInputStream2;
                    LegacyStaticMethods.logWarningFormat("Messages - Unable to open messages config file, falling back to bundled messages (%s)", e.getLocalizedMessage());
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException e3) {
                            LegacyStaticMethods.logErrorFormat("Messages - Unable to close file stream (%s)", e3.getLocalizedMessage());
                        }
                    }
                } catch (JSONException e4) {
                    e = e4;
                    fileInputStream = fileInputStream2;
                    LegacyStaticMethods.logErrorFormat("Messages - Unable to read messages remote config file, falling back to bundled messages (%s)", e.getLocalizedMessage());
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException e5) {
                            LegacyStaticMethods.logErrorFormat("Messages - Unable to close file stream (%s)", e5.getLocalizedMessage());
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    fileInputStream = fileInputStream2;
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException e6) {
                            LegacyStaticMethods.logErrorFormat("Messages - Unable to close file stream (%s)", e6.getLocalizedMessage());
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e7) {
            e = e7;
        } catch (JSONException e8) {
            e = e8;
        }
    }

    protected String getPointsOfInterestURL() {
        return this._pointsOfInterestURL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.adobe.marketing.mobile.LegacyMobileConfig] */
    protected void updatePOIData(File file) throws Throwable {
        if (file == null) {
            return;
        }
        ?? r1 = 0;
        String str = null;
        FileInputStream fileInputStream = null;
        FileInputStream fileInputStream2 = null;
        try {
            try {
                FileInputStream fileInputStream3 = new FileInputStream(file);
                try {
                    JSONObject jSONObjectLoadConfigFromStream = loadConfigFromStream(fileInputStream3);
                    if (jSONObjectLoadConfigFromStream != null) {
                        JSONObject jSONObject = jSONObjectLoadConfigFromStream.getJSONObject(JSON_CONFIG_ANALYTICS_KEY);
                        String str2 = JSON_CONFIG_POINTS_OF_INTEREST_KEY;
                        loadPoiFromJsonArray(jSONObject.getJSONArray(JSON_CONFIG_POINTS_OF_INTEREST_KEY));
                        str = str2;
                    }
                    try {
                        fileInputStream3.close();
                    } catch (IOException e) {
                        LegacyStaticMethods.logErrorFormat("Config - Unable to close file stream (%s)", e.getLocalizedMessage());
                        r1 = str;
                    }
                } catch (IOException e2) {
                    e = e2;
                    fileInputStream = fileInputStream3;
                    LegacyStaticMethods.logWarningFormat("Config - Unable to open points of interest config file, falling back to bundled poi (%s)", e.getLocalizedMessage());
                    r1 = fileInputStream;
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                            r1 = fileInputStream;
                        } catch (IOException e3) {
                            LegacyStaticMethods.logErrorFormat("Config - Unable to close file stream (%s)", e3.getLocalizedMessage());
                            r1 = fileInputStream;
                        }
                    }
                } catch (JSONException e4) {
                    e = e4;
                    fileInputStream2 = fileInputStream3;
                    LegacyStaticMethods.logErrorFormat("Config - Unable to read points of interest remote config file, falling back to bundled poi (%s)", e.getLocalizedMessage());
                    r1 = fileInputStream2;
                    if (fileInputStream2 != null) {
                        try {
                            fileInputStream2.close();
                            r1 = fileInputStream2;
                        } catch (IOException e5) {
                            LegacyStaticMethods.logErrorFormat("Config - Unable to close file stream (%s)", e5.getLocalizedMessage());
                            r1 = fileInputStream2;
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    r1 = fileInputStream3;
                    if (r1 != 0) {
                        try {
                            r1.close();
                        } catch (IOException e6) {
                            LegacyStaticMethods.logErrorFormat("Config - Unable to close file stream (%s)", e6.getLocalizedMessage());
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e7) {
            e = e7;
        } catch (JSONException e8) {
            e = e8;
        }
    }

    protected ArrayList<LegacyMessage> getInAppMessages() {
        return this._inAppMessages;
    }

    protected String getInAppMessageURL() {
        return this._messagesURL;
    }

    protected ArrayList<LegacyMessage> getCallbackTemplates() {
        return this._callbackTemplates;
    }

    protected ArrayList<LegacyMessage> getPiiRequests() {
        return this._piiRequests;
    }

    protected void loadCachedRemotes() throws Throwable {
        String str = this._messagesURL;
        if (str != null && str.length() > 0) {
            updateMessagesData(LegacyRemoteDownload.getFileForCachedURL(this._messagesURL));
        }
        String str2 = this._pointsOfInterestURL;
        if (str2 == null || str2.length() <= 0) {
            return;
        }
        updatePOIData(LegacyRemoteDownload.getFileForCachedURL(this._pointsOfInterestURL));
    }

    private JSONObject loadConfigFromStream(InputStream inputStream) throws JSONException, IOException {
        try {
            if (inputStream == null) {
                return null;
            }
            try {
                byte[] bArr = new byte[inputStream.available()];
                inputStream.read(bArr);
                JSONObject jSONObject = new JSONObject(new String(bArr, "UTF-8"));
                try {
                    inputStream.close();
                    return jSONObject;
                } catch (IOException e) {
                    LegacyStaticMethods.logErrorFormat("Config - Unable to close stream (%s)", e.getMessage());
                    return jSONObject;
                }
            } catch (IOException e2) {
                LegacyStaticMethods.logErrorFormat("Config - Exception when reading config (%s)", e2.getMessage());
                try {
                    inputStream.close();
                } catch (IOException e3) {
                    LegacyStaticMethods.logErrorFormat("Config - Unable to close stream (%s)", e3.getMessage());
                }
                return new JSONObject();
            } catch (NullPointerException e4) {
                LegacyStaticMethods.logErrorFormat("Config - Stream closed when attempting to load config (%s)", e4.getMessage());
                try {
                    inputStream.close();
                } catch (IOException e5) {
                    LegacyStaticMethods.logErrorFormat("Config - Unable to close stream (%s)", e5.getMessage());
                }
                return new JSONObject();
            }
        } catch (Throwable th) {
            try {
                inputStream.close();
            } catch (IOException e6) {
                LegacyStaticMethods.logErrorFormat("Config - Unable to close stream (%s)", e6.getMessage());
            }
            throw th;
        }
    }

    protected static void setUserDefinedConfigPath(InputStream inputStream) {
        synchronized (_userDefinedInputStreamMutex) {
            if (_userDefinedInputStream == null) {
                _userDefinedInputStream = inputStream;
            }
        }
    }

    private MobilePrivacyStatus privacyStatusFromString(String str) {
        if (str != null) {
            if (str.equalsIgnoreCase(CONFIG_PRIVACY_OPTED_IN)) {
                return MobilePrivacyStatus.OPT_IN;
            }
            if (str.equalsIgnoreCase(CONFIG_PRIVACY_OPTED_OUT)) {
                return MobilePrivacyStatus.OPT_OUT;
            }
            if (str.equalsIgnoreCase(CONFIG_PRIVACY_UNKNOWN)) {
                return MobilePrivacyStatus.UNKNOWN;
            }
        }
        return DEFAULT_PRIVACY_STATUS;
    }

    private void loadPoiFromJsonArray(JSONArray jSONArray) {
        if (jSONArray == null) {
            return;
        }
        try {
            this._pointsOfInterest = new ArrayList();
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONArray jSONArray2 = jSONArray.getJSONArray(i);
                ArrayList arrayList = new ArrayList(4);
                arrayList.add(jSONArray2.getString(0));
                arrayList.add(Double.valueOf(jSONArray2.getDouble(1)));
                arrayList.add(Double.valueOf(jSONArray2.getDouble(2)));
                arrayList.add(Double.valueOf(jSONArray2.getDouble(3)));
                this._pointsOfInterest.add(arrayList);
            }
        } catch (JSONException e) {
            LegacyStaticMethods.logErrorFormat("Messages - Unable to parse remote points of interest JSON (%s)", e.getMessage());
        }
    }

    private void loadMessagesDataFromRemote(JSONObject jSONObject) {
        JSONArray jSONArray;
        if (jSONObject == null) {
            LegacyStaticMethods.logDebugFormat("Messages - Remote messages config was null, falling back to bundled messages", new Object[0]);
            LegacyRemoteDownload.deleteFilesInDirectory("messageImages");
            return;
        }
        try {
            jSONArray = jSONObject.getJSONArray("messages");
        } catch (JSONException unused) {
            LegacyStaticMethods.logDebugFormat("Messages - Remote messages not configured, falling back to bundled messages", new Object[0]);
            jSONArray = null;
        }
        LegacyStaticMethods.logDebugFormat("Messages - Using remote definition for messages", new Object[0]);
        if (jSONArray == null || jSONArray.length() <= 0) {
            LegacyRemoteDownload.deleteFilesInDirectory("messageImages");
            this._inAppMessages = null;
            this._callbackTemplates = null;
            this._piiRequests = null;
            return;
        }
        loadMessagesFromJsonArray(jSONArray);
    }

    private void loadMessagesFromJsonArray(JSONArray jSONArray) {
        try {
            ArrayList<LegacyMessage> arrayList = new ArrayList<>();
            ArrayList<LegacyMessage> arrayList2 = new ArrayList<>();
            ArrayList<LegacyMessage> arrayList3 = new ArrayList<>();
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                LegacyMessage legacyMessageMessageWithJsonObject = LegacyMessage.messageWithJsonObject(jSONArray.getJSONObject(i));
                if (legacyMessageMessageWithJsonObject != null) {
                    LegacyStaticMethods.logDebugFormat("Messages - loaded message - %s", legacyMessageMessageWithJsonObject.description());
                    if (legacyMessageMessageWithJsonObject.getClass() == LegacyMessageTemplatePii.class) {
                        arrayList3.add(legacyMessageMessageWithJsonObject);
                    } else if (legacyMessageMessageWithJsonObject.getClass() == LegacyMessageTemplateCallback.class || legacyMessageMessageWithJsonObject.getClass() == LegacyMessageOpenURL.class) {
                        arrayList2.add(legacyMessageMessageWithJsonObject);
                    } else {
                        arrayList.add(legacyMessageMessageWithJsonObject);
                    }
                }
            }
            this._inAppMessages = arrayList;
            this._callbackTemplates = arrayList2;
            this._piiRequests = arrayList3;
        } catch (JSONException e) {
            LegacyStaticMethods.logErrorFormat("Messages - Unable to parse messages JSON (%s)", e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateBlacklist() {
        ArrayList<LegacyMessage> arrayList = this._inAppMessages;
        if (arrayList != null) {
            for (LegacyMessage legacyMessage : arrayList) {
                HashMap<String, Integer> mapLoadBlacklist = legacyMessage.loadBlacklist();
                if (legacyMessage.isBlacklisted() && legacyMessage.showRule.getValue() != mapLoadBlacklist.get(legacyMessage.messageId).intValue()) {
                    legacyMessage.removeFromBlacklist();
                }
            }
        }
        ArrayList<LegacyMessage> arrayList2 = this._callbackTemplates;
        if (arrayList2 != null) {
            for (LegacyMessage legacyMessage2 : arrayList2) {
                HashMap<String, Integer> mapLoadBlacklist2 = legacyMessage2.loadBlacklist();
                if (legacyMessage2.isBlacklisted() && legacyMessage2.showRule.getValue() != mapLoadBlacklist2.get(legacyMessage2.messageId).intValue()) {
                    legacyMessage2.removeFromBlacklist();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadMessageImages() {
        final ArrayList arrayList = this._inAppMessages != null ? new ArrayList(this._inAppMessages) : null;
        LegacyStaticMethods.getMessageImageCachingExecutor().execute(new Runnable() { // from class: com.adobe.marketing.mobile.LegacyMobileConfig.6
            @Override // java.lang.Runnable
            public void run() {
                List list = arrayList;
                if (list == null || list.size() <= 0) {
                    LegacyRemoteDownload.deleteFilesInDirectory("messageImages");
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                for (LegacyMessage legacyMessage : arrayList) {
                    if (legacyMessage.assets != null && legacyMessage.assets.size() > 0) {
                        for (ArrayList<String> arrayList3 : legacyMessage.assets) {
                            if (arrayList3.size() > 0) {
                                for (String str : arrayList3) {
                                    arrayList2.add(str);
                                    LegacyRemoteDownload.remoteDownloadSync(str, 10000, 10000, null, "messageImages");
                                }
                            }
                        }
                    }
                }
                if (arrayList2.size() > 0) {
                    LegacyRemoteDownload.deleteFilesForDirectoryNotInList("messageImages", arrayList2);
                } else {
                    LegacyRemoteDownload.deleteFilesInDirectory("messageImages");
                }
            }
        });
    }

    protected boolean networkConnectivity() {
        return LegacyStaticMethods.isWearableApp() || this._networkConnectivity;
    }

    protected void startNotifier() {
        Context applicationContext;
        IntentFilter intentFilter = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
        try {
            applicationContext = LegacyStaticMethods.getSharedContext().getApplicationContext();
        } catch (LegacyStaticMethods.NullContextException e) {
            LegacyStaticMethods.logErrorFormat("Analytics - Error registering network receiver (%s)", e.getMessage());
            applicationContext = null;
        }
        if (applicationContext == null) {
            return;
        }
        applicationContext.registerReceiver(new BroadcastReceiver() { // from class: com.adobe.marketing.mobile.LegacyMobileConfig.7
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                LegacyMobileConfig legacyMobileConfig = LegacyMobileConfig.this;
                legacyMobileConfig._networkConnectivity = legacyMobileConfig.getNetworkConnectivity(context);
                LegacyStaticMethods.logDebugFormat("Analytics - Network status changed (unreachable)", new Object[0]);
            }
        }, intentFilter);
    }

    protected boolean getNetworkConnectivity(Context context) {
        boolean z = true;
        if (context != null) {
            try {
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                if (connectivityManager != null) {
                    NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                    if (activeNetworkInfo != null) {
                        return activeNetworkInfo.isAvailable() && activeNetworkInfo.isConnected();
                    }
                    try {
                        LegacyStaticMethods.logWarningFormat("Analytics - Unable to determine connectivity status due to there being no default network currently active", new Object[0]);
                        return false;
                    } catch (NullPointerException e) {
                        e = e;
                        z = false;
                        LegacyStaticMethods.logWarningFormat("Analytics - Unable to determine connectivity status due to an unexpected error (%s)", e.getLocalizedMessage());
                        return z;
                    } catch (SecurityException e2) {
                        e = e2;
                        z = false;
                        LegacyStaticMethods.logErrorFormat("Analytics - Unable to access connectivity status due to a security error (%s)", e.getLocalizedMessage());
                        return z;
                    } catch (Exception e3) {
                        e = e3;
                        z = false;
                        LegacyStaticMethods.logWarningFormat("Analytics - Unable to access connectivity status due to an unexpected error (%s)", e.getLocalizedMessage());
                        return z;
                    }
                }
                LegacyStaticMethods.logWarningFormat("Analytics - Unable to determine connectivity status due to the system service requested being unrecognized", new Object[0]);
                return true;
            } catch (NullPointerException e4) {
                e = e4;
            } catch (SecurityException e5) {
                e = e5;
            } catch (Exception e6) {
                e = e6;
            }
        }
        return z;
    }
}
