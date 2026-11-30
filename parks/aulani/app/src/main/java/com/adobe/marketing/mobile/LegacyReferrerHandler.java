package com.adobe.marketing.mobile;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import com.adobe.marketing.mobile.internal.migration.MigrationConstants;
import com.bumptech.glide.load.Key;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class LegacyReferrerHandler {
    static final String ACQUISITION_ADOBE_DATA_PREFIX = "adb";
    static final String ACQUISITION_GOOGLE_REFERRER_NAMESPACE = "a.referrer.campaign.";
    static final String ACQUISITION_REFERRER_DATA_NAMESPACE = "a.acquisition.custom.";
    static final String ACQUISITION_V3_TOKEN = "adb_acq_v3";
    static final HashSet<String> ADOBE_DATA_BLACKLISTED_NAMESPACED_KEYS_SET = new HashSet<String>() { // from class: com.adobe.marketing.mobile.LegacyReferrerHandler.1
        {
            add("a.acquisition.custom.unique_id");
            add("a.acquisition.custom.deeplinkid");
            add("a.acquisition.custom.link_deferred");
        }
    };
    static final String ADOBE_DATA_KEY = "adobeData";
    static final String CONTEXT_DATA_KEY = "contextData";
    static final String DEEP_LINK_KEY = "link_deferred";
    static final String GOOGLE_REFERRER_DATA_KEY = "googleReferrerData";
    static final String OTHER_REFERRER_DATA_KEY = "otherReferrerData";
    private static boolean _referrerProcessed = true;

    protected static void setReferrerProcessed(boolean z) {
        _referrerProcessed = z;
    }

    protected static boolean getReferrerProcessed() {
        return _referrerProcessed;
    }

    protected static void processIntent(Intent intent) {
        processReferrerUrl(getReferrerURLFromIntent(intent));
    }

    protected static boolean isBlackListed(String str) {
        return ADOBE_DATA_BLACKLISTED_NAMESPACED_KEYS_SET.contains(str);
    }

    protected static String getReferrerURLFromIntent(Intent intent) {
        if (intent == null) {
            LegacyStaticMethods.logWarningFormat("Analytics - Unable to process referrer due to an invalid intent parameter", new Object[0]);
            return null;
        }
        if (!intent.getAction().equals("com.android.vending.INSTALL_REFERRER")) {
            LegacyStaticMethods.logDebugFormat("Analytics - Ignoring referrer due to the intent's action not being handled by analytics", new Object[0]);
            return null;
        }
        try {
            Bundle extras = intent.getExtras();
            if (extras != null) {
                extras.containsKey(null);
            }
            String stringExtra = intent.getStringExtra("referrer");
            if (stringExtra != null) {
                try {
                    return URLDecoder.decode(stringExtra, Key.STRING_CHARSET_NAME);
                } catch (Exception unused) {
                    return stringExtra;
                }
            }
        } catch (Exception unused2) {
        }
        return null;
    }

    protected static HashMap<String, Object> parseReferrerURLToMap(String str) {
        HashMap<String, Object> map = new HashMap<>();
        for (String str2 : str.split("&")) {
            String[] strArrSplit = str2.split("=");
            if (strArrSplit.length == 2) {
                map.put(strArrSplit[0], strArrSplit[1]);
            }
        }
        return map;
    }

    protected static void handleGooglePlayAcquisition(HashMap<String, Object> map) {
        String string;
        if (referrerInfoExists()) {
            return;
        }
        final HashMap<String, Object> mapAppendNamespaceToGoogleReferrerFields = appendNamespaceToGoogleReferrerFields(map);
        if (LegacyAcquisition.lifecycleHasRun && mapAppendNamespaceToGoogleReferrerFields.containsKey("a.referrer.campaign.source") && mapAppendNamespaceToGoogleReferrerFields.containsKey("a.referrer.campaign.name")) {
            LegacyStaticMethods.getAnalyticsExecutor().execute(new Runnable() { // from class: com.adobe.marketing.mobile.LegacyReferrerHandler.2
                @Override // java.lang.Runnable
                public void run() {
                    LegacyAcquisition.onAcquisitionDataReceived(mapAppendNamespaceToGoogleReferrerFields);
                }
            });
            LegacyMobileConfig.getInstance().invokeAdobeDataCallback(LegacyConfig.MobileDataEvent.MOBILE_EVENT_ACQUISITION_INSTALL, mapAppendNamespaceToGoogleReferrerFields);
        }
        try {
            SharedPreferences.Editor sharedPreferencesEditor = MobileServicesPlatform.getSharedPreferencesEditor();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(GOOGLE_REFERRER_DATA_KEY, new JSONObject(mapAppendNamespaceToGoogleReferrerFields));
            if (jSONObject instanceof JSONObject) {
                string = JSONObjectInstrumentation.toString(jSONObject);
            } else {
                string = jSONObject.toString();
            }
            sharedPreferencesEditor.putString("ADMS_Referrer_ContextData_Json_String", string);
            sharedPreferencesEditor.commit();
        } catch (LegacyStaticMethods.NullContextException e) {
            LegacyStaticMethods.logErrorFormat("Analytics - Error persisting referrer data (%s)", e.getMessage());
        } catch (JSONException e2) {
            LegacyStaticMethods.logErrorFormat("Analytics - Error persisting referrer data (%s)", e2.getMessage());
        }
        _referrerProcessed = true;
    }

    protected static HashMap<String, Object> appendNamespaceToGoogleReferrerFields(HashMap<String, Object> map) {
        HashMap<String, Object> map2 = new HashMap<>();
        if (map != null && map.size() != 0) {
            HashMap map3 = new HashMap(map);
            if (map3.containsKey(MigrationConstants.V4.Acquisition.DEFAULTS_KEY_REFERRER_UTM_CAMPAIGN)) {
                map2.put("a.referrer.campaign.name", map3.remove(MigrationConstants.V4.Acquisition.DEFAULTS_KEY_REFERRER_UTM_CAMPAIGN));
            }
            if (map3.containsKey(MigrationConstants.V4.Acquisition.DEFAULTS_KEY_REFERRER_UTM_SOURCE)) {
                map2.put("a.referrer.campaign.source", map3.remove(MigrationConstants.V4.Acquisition.DEFAULTS_KEY_REFERRER_UTM_SOURCE));
            }
            if (map3.containsKey(MigrationConstants.V4.Acquisition.DEFAULTS_KEY_REFERRER_UTM_MEDIUM)) {
                map2.put("a.referrer.campaign.medium", map3.remove(MigrationConstants.V4.Acquisition.DEFAULTS_KEY_REFERRER_UTM_MEDIUM));
            }
            if (map3.containsKey(MigrationConstants.V4.Acquisition.DEFAULTS_KEY_REFERRER_UTM_TERM)) {
                map2.put("a.referrer.campaign.term", map3.remove(MigrationConstants.V4.Acquisition.DEFAULTS_KEY_REFERRER_UTM_TERM));
            }
            if (map3.containsKey(MigrationConstants.V4.Acquisition.DEFAULTS_KEY_REFERRER_UTM_CONTENT)) {
                map2.put("a.referrer.campaign.content", map3.remove(MigrationConstants.V4.Acquisition.DEFAULTS_KEY_REFERRER_UTM_CONTENT));
            }
            if (map3.containsKey(MigrationConstants.V4.Acquisition.DEFAULTS_KEY_REFERRER_TRACKINGCODE)) {
                map2.put("a.referrer.campaign.trackingcode", map3.remove(MigrationConstants.V4.Acquisition.DEFAULTS_KEY_REFERRER_TRACKINGCODE));
            }
            for (Map.Entry entry : map3.entrySet()) {
                String str = (String) entry.getKey();
                if (!str.startsWith(ACQUISITION_REFERRER_DATA_NAMESPACE) && !str.startsWith(ACQUISITION_GOOGLE_REFERRER_NAMESPACE)) {
                    str = ACQUISITION_REFERRER_DATA_NAMESPACE + str;
                }
                map2.put(str, entry.getValue());
            }
        }
        return map2;
    }

    protected static HashMap<String, Object> parseGoogleReferrerFields(String str) {
        HashMap<String, Object> map = new HashMap<>();
        if (str == null) {
            return map;
        }
        try {
            map.putAll(getDataFromJSON(new JSONObject(str), GOOGLE_REFERRER_DATA_KEY));
            return map;
        } catch (JSONException e) {
            LegacyStaticMethods.logDebugFormat("Could not retrieve Google referrer data (%s)", e.getMessage());
            map.clear();
            return map;
        }
    }

    protected static void saveReferrerDataFromOtherSource(Map<String, Object> map) {
        String string;
        if (map == null || map.size() == 0) {
            return;
        }
        try {
            SharedPreferences.Editor sharedPreferencesEditor = MobileServicesPlatform.getSharedPreferencesEditor();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(OTHER_REFERRER_DATA_KEY, new JSONObject(map));
            if (jSONObject instanceof JSONObject) {
                string = JSONObjectInstrumentation.toString(jSONObject);
            } else {
                string = jSONObject.toString();
            }
            sharedPreferencesEditor.putString("ADMS_Referrer_ContextData_Json_String", string);
            sharedPreferencesEditor.commit();
        } catch (LegacyStaticMethods.NullContextException e) {
            LegacyStaticMethods.logErrorFormat("Analytics - Error persisting referrer data (%s)", e.getMessage());
        } catch (JSONException e2) {
            LegacyStaticMethods.logErrorFormat("Analytics - Error persisting referrer data (%s)", e2.getMessage());
        }
    }

    protected static HashMap<String, Object> parseOtherReferrerFields(String str) {
        HashMap<String, Object> map = new HashMap<>();
        if (str == null) {
            return map;
        }
        try {
            map.putAll(getDataFromJSON(new JSONObject(str), OTHER_REFERRER_DATA_KEY));
            return map;
        } catch (JSONException e) {
            LegacyStaticMethods.logDebugFormat("Could not retrieve referrer data (%s)", e.getMessage());
            map.clear();
            return map;
        }
    }

    protected static String processReferrerDataFromV3Server(String str) {
        if (str == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            HashMap<String, Object> dataFromJSON = getDataFromJSON(jSONObject, ADOBE_DATA_KEY);
            HashMap map = new HashMap();
            if (dataFromJSON == null || dataFromJSON.size() <= 0) {
                return str;
            }
            for (Map.Entry<String, Object> entry : dataFromJSON.entrySet()) {
                String key = entry.getKey();
                if (!key.startsWith(ACQUISITION_REFERRER_DATA_NAMESPACE)) {
                    key = ACQUISITION_REFERRER_DATA_NAMESPACE + key;
                }
                map.put(key, entry.getValue());
            }
            jSONObject.remove(ADOBE_DATA_KEY);
            jSONObject.put(ADOBE_DATA_KEY, new JSONObject(map));
            if (!(jSONObject instanceof JSONObject)) {
                return jSONObject.toString();
            }
            return JSONObjectInstrumentation.toString(jSONObject);
        } catch (JSONException e) {
            LegacyStaticMethods.logDebugFormat("Could not parse adobeData from the response (%s)", e.getMessage());
            return str;
        }
    }

    protected static HashMap<String, Object> processV3ResponseAndReturnAdobeData(String str) {
        HashMap<String, Object> map = new HashMap<>();
        try {
            HashMap<String, Object> dataFromJSON = getDataFromJSON(new JSONObject(str), ADOBE_DATA_KEY);
            if (dataFromJSON != null && dataFromJSON.size() > 0) {
                map.putAll(filterForBlacklistedKeys(dataFromJSON));
            }
            return map;
        } catch (JSONException e) {
            LegacyStaticMethods.logDebugFormat("Could not parse adobeData from the response (%s)", e.getMessage());
            return map;
        }
    }

    protected static HashMap<String, Object> filterForBlacklistedKeys(HashMap<String, Object> map) {
        if (map == null || map.size() == 0) {
            return null;
        }
        HashMap<String, Object> map2 = new HashMap<>(map);
        Iterator<Map.Entry<String, Object>> it = map2.entrySet().iterator();
        while (it.hasNext()) {
            if (isBlackListed(it.next().getKey())) {
                it.remove();
            }
        }
        return map2;
    }

    protected static void handleV3Acquisition(String str, String str2) {
        String strProcessReferrerDataFromV3Server = processReferrerDataFromV3Server(getReferrerDataFromV3Server(str, str2));
        if (LegacyAcquisition.lifecycleHasRun) {
            if (_referrerProcessed) {
                LegacyStaticMethods.logDebugFormat("Analytics - Acquisition referrer timed out", new Object[0]);
                return;
            }
            final HashMap map = new HashMap();
            JSONObject jSONObjectTranslateV3StringResponseToJSONObject = translateV3StringResponseToJSONObject(strProcessReferrerDataFromV3Server);
            triggerDeepLink(getDeepLinkFromJSON(jSONObjectTranslateV3StringResponseToJSONObject));
            HashMap<String, Object> dataFromJSON = getDataFromJSON(jSONObjectTranslateV3StringResponseToJSONObject, CONTEXT_DATA_KEY);
            map.putAll(dataFromJSON);
            if (dataFromJSON != null && dataFromJSON.size() > 0) {
                map.putAll(processV3ResponseAndReturnAdobeData(strProcessReferrerDataFromV3Server));
            }
            LegacyMobileConfig.getInstance().invokeAdobeDataCallback(LegacyConfig.MobileDataEvent.MOBILE_EVENT_ACQUISITION_INSTALL, map);
            LegacyStaticMethods.getAnalyticsExecutor().execute(new Runnable() { // from class: com.adobe.marketing.mobile.LegacyReferrerHandler.3
                @Override // java.lang.Runnable
                public void run() {
                    LegacyAcquisition.onAcquisitionDataReceived(map);
                }
            });
        }
        try {
            SharedPreferences.Editor sharedPreferencesEditor = MobileServicesPlatform.getSharedPreferencesEditor();
            sharedPreferencesEditor.putString("ADMS_Referrer_ContextData_Json_String", strProcessReferrerDataFromV3Server);
            sharedPreferencesEditor.commit();
        } catch (LegacyStaticMethods.NullContextException e) {
            LegacyStaticMethods.logErrorFormat("Analytics - Error persisting referrer data (%s)", e.getMessage());
        }
        _referrerProcessed = true;
    }

    protected static boolean isV3Response(HashMap<String, Object> map) {
        return ACQUISITION_V3_TOKEN.equals(map.get(MigrationConstants.V4.Acquisition.DEFAULTS_KEY_REFERRER_UTM_SOURCE)) && ACQUISITION_V3_TOKEN.equals(map.get(MigrationConstants.V4.Acquisition.DEFAULTS_KEY_REFERRER_UTM_CAMPAIGN));
    }

    protected static HashMap<String, Object> processV3ResponseAndReturnContextData(String str) {
        return getDataFromJSON(translateV3StringResponseToJSONObject(str), CONTEXT_DATA_KEY);
    }

    protected static void triggerDeepLink(String str) {
        if (str == null) {
            return;
        }
        try {
            Activity currentActivity = LegacyStaticMethods.getCurrentActivity();
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse(str));
            currentActivity.startActivity(intent);
        } catch (LegacyStaticMethods.NullActivityException e) {
            LegacyStaticMethods.logWarningFormat(e.getMessage(), new Object[0]);
        } catch (Exception e2) {
            LegacyStaticMethods.logWarningFormat("Acquisition - Could not load deep link intent for Acquisition (%s)", e2.toString());
        }
    }

    protected static HashMap<String, Object> parseV3ContextDataFromResponse(String str) {
        return getDataFromJSON(translateV3StringResponseToJSONObject(str), CONTEXT_DATA_KEY);
    }

    protected static JSONObject translateV3StringResponseToJSONObject(String str) {
        if (str != null && str.length() != 0) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                try {
                    JSONObject jSONObject2 = jSONObject.getJSONObject(CONTEXT_DATA_KEY);
                    if (jSONObject2 == null) {
                        LegacyStaticMethods.logDebugFormat("Analytics - Unable to parse acquisition service response (no contextData parameter in response)", new Object[0]);
                        return null;
                    }
                    if (!jSONObject2.has("a.referrer.campaign.name")) {
                        LegacyStaticMethods.logDebugFormat("Analytics - Acquisition referrer data was not complete (no a.referrer.campaign.name in context data), ignoring", new Object[0]);
                        return null;
                    }
                    LegacyStaticMethods.logDebugFormat("Analytics - Received Referrer Data(%s)", str);
                    return jSONObject;
                } catch (JSONException unused) {
                    LegacyStaticMethods.logDebugFormat("Analytics - Unable to parse acquisition service response (no contextData parameter in response)", new Object[0]);
                    return null;
                }
            } catch (JSONException e) {
                LegacyStaticMethods.logDebugFormat("Analytics - Unable to parse response(%s)", e.getLocalizedMessage());
            }
        }
        return null;
    }

    protected static HashMap<String, Object> getDataFromJSON(JSONObject jSONObject, String str) {
        HashMap<String, Object> map = new HashMap<>();
        if (jSONObject != null) {
            try {
                JSONObject jSONObject2 = jSONObject.getJSONObject(str);
                if (jSONObject2 != null) {
                    Iterator<String> itKeys = jSONObject2.keys();
                    while (itKeys.hasNext()) {
                        String string = itKeys.next().toString();
                        try {
                            map.put(string, jSONObject2.getString(string));
                        } catch (JSONException unused) {
                            LegacyStaticMethods.logDebugFormat("Analytics - Unable to parse acquisition service response (the value for %s is not a string)", string);
                        }
                    }
                }
            } catch (JSONException unused2) {
            }
        }
        return map;
    }

    protected static String getDeepLinkFromJSON(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject(ADOBE_DATA_KEY);
            if (jSONObject2 == null) {
                return null;
            }
            return jSONObject2.getString("a.acquisition.custom.link_deferred");
        } catch (JSONException unused) {
            return null;
        }
    }

    protected static String getReferrerDataFromV3Server(String str, String str2) {
        if (!LegacyMobileConfig.getInstance().mobileReferrerConfigured()) {
            return null;
        }
        String strGenerateURLForV3 = generateURLForV3(str, str2);
        LegacyStaticMethods.logDebugFormat("Analytics - Trying to fetch referrer data from (%s)", strGenerateURLForV3);
        byte[] bArrRetrieveData = LegacyRequestHandler.retrieveData(strGenerateURLForV3, null, LegacyMobileConfig.getInstance().getReferrerTimeout(), "Analytics");
        if (bArrRetrieveData == null) {
            return null;
        }
        try {
            return new String(bArrRetrieveData, Key.STRING_CHARSET_NAME);
        } catch (UnsupportedEncodingException e) {
            LegacyStaticMethods.logErrorFormat("Analytics - Unable to decode response(%s)", e.getLocalizedMessage());
            return null;
        }
    }

    protected static String generateURLForV3(String str, String str2) {
        StringBuilder sb = new StringBuilder(64);
        LegacyMobileConfig legacyMobileConfig = LegacyMobileConfig.getInstance();
        sb.append(String.format("https://%s/v3/%s/end", legacyMobileConfig.getAcquisitionServer(), legacyMobileConfig.getAcquisitionAppId()));
        StringBuilder sb2 = new StringBuilder(64);
        if (str != null && str.length() > 0) {
            sb2.append(String.format("?a_ugid=%s", LegacyStaticMethods.URLEncode(str)));
        }
        if (str2 != null && str2.length() > 0) {
            sb2.append(sb2.length() > 0 ? "&" : "?");
            sb2.append(String.format("a_cid=%s", LegacyStaticMethods.URLEncode(str2)));
        }
        return sb.append((CharSequence) sb2).toString();
    }

    static void processPlayInstallReferrerUrl(String str) {
        if (referrerInfoExists()) {
            return;
        }
        processReferrerUrl(str);
    }

    private static void processReferrerUrl(String str) {
        if (LegacyStaticMethods.isNullOrEmpty(str)) {
            LegacyStaticMethods.logDebugFormat("Analytics - Ignoring referrer due to the intent's referrer string being empty", new Object[0]);
            return;
        }
        LegacyStaticMethods.logDebugFormat("Analytics - Received referrer information(%s)", str);
        HashMap<String, Object> referrerURLToMap = parseReferrerURLToMap(str);
        if (isV3Response(referrerURLToMap)) {
            MobileServicesExtension.collectV3ReferrerData((String) referrerURLToMap.get(MigrationConstants.V4.Acquisition.DEFAULTS_KEY_REFERRER_UTM_CONTENT));
        } else {
            handleGooglePlayAcquisition(referrerURLToMap);
        }
    }

    private static boolean referrerInfoExists() {
        try {
            return MobileServicesPlatform.getSharedPreferences().contains("ADMS_Referrer_ContextData_Json_String");
        } catch (LegacyStaticMethods.NullContextException unused) {
            LegacyStaticMethods.logDebugFormat("Analytics - Error reading referrer info from preferences.", new Object[0]);
            return false;
        }
    }
}
