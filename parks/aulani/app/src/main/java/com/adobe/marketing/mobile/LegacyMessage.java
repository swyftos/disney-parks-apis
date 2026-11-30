package com.adobe.marketing.mobile;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bumptech.glide.load.Key;
import com.disney.wdpro.commons.adobe.AdobeNotificationTrackingHelper;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.io.UnsupportedEncodingException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
abstract class LegacyMessage {
    private static final String ADB_TEMPLATE_CALLBACK_TOKEN_ADVERTISING_IDENTIFIER = "%adid%";
    private static final String ADB_TEMPLATE_CALLBACK_TOKEN_ALL_JSON_ENCODED = "%all_json%";
    private static final String ADB_TEMPLATE_CALLBACK_TOKEN_ALL_URL_ENCODED = "%all_url%";
    private static final String ADB_TEMPLATE_CALLBACK_TOKEN_ISO8601_TIMESTAMP = "%timestampz%";
    private static final String ADB_TEMPLATE_CALLBACK_TOKEN_MARKETING_CLOUD_ID = "%mcid%";
    private static final String ADB_TEMPLATE_CALLBACK_TOKEN_PUSH_IDENTIFIER = "%pushid%";
    private static final String ADB_TEMPLATE_CALLBACK_TOKEN_SDK_CACHEBUST = "%cachebust%";
    private static final String ADB_TEMPLATE_CALLBACK_TOKEN_SDK_VERSION = "%sdkver%";
    private static final String ADB_TEMPLATE_CALLBACK_TOKEN_UNIX_TIMESTAMP = "%timestampu%";
    private static final char ADB_TEMPLATE_TOKEN_END = '}';
    private static final char ADB_TEMPLATE_TOKEN_START = '{';
    protected static final String JSON_CONFIG_ASSETS = "assets";
    private static final String JSON_CONFIG_AUDIENCES = "audiences";
    private static final String JSON_CONFIG_END_DATE = "endDate";
    private static final String JSON_CONFIG_MESSAGE_ID = "messageId";
    private static final String JSON_CONFIG_SHOW_OFFLINE = "showOffline";
    private static final String JSON_CONFIG_SHOW_RULE = "showRule";
    private static final String JSON_CONFIG_START_DATE = "startDate";
    private static final String JSON_CONFIG_TEMPLATE = "template";
    private static final String JSON_CONFIG_TRIGGERS = "triggers";
    private static final boolean JSON_DEFAULT_SHOW_OFFLINE = false;
    private static final String MESSAGE_ENUM_STRING_UNKNOWN = "unknown";
    protected static final String MESSAGE_IMAGE_CACHE_DIR = "messageImages";
    protected static final String MESSAGE_JSON_PAYLOAD = "payload";
    private static final String MESSAGE_SHOW_RULE_STRING_ALWAYS = "always";
    private static final String MESSAGE_SHOW_RULE_STRING_ONCE = "once";
    private static final String MESSAGE_SHOW_RULE_STRING_UNTIL_CLICK = "untilClick";
    private static final String MESSAGE_TEMPLATE_STRING_ALERT = "alert";
    private static final String MESSAGE_TEMPLATE_STRING_CALLBACK = "callback";
    private static final String MESSAGE_TEMPLATE_STRING_FULLSCREEN = "fullscreen";
    private static final String MESSAGE_TEMPLATE_STRING_LOCAL_NOTIFICATION = "local";
    private static final String MESSAGE_TEMPLATE_STRING_OPEN_URL = "openUrl";
    private static final String MESSAGE_TEMPLATE_STRING_PII = "pii";
    private static final String SHARED_PREFERENCES_BLACK_LIST = "messagesBlackList";
    private static HashMap<String, Integer> _blacklist;
    private HashMap<String, Object> _allVars;
    protected ArrayList<ArrayList<String>> assets;
    protected ArrayList<LegacyMessageMatcher> audiences;
    protected Date endDate;
    protected boolean isVisible;
    protected String messageId;
    protected int orientationWhenShown;
    private final SecureRandom randomGen = new SecureRandom();
    protected boolean showOffline;
    protected LegacyMessages.MessageShowRule showRule;
    protected Date startDate;
    protected ArrayList<LegacyMessageMatcher> triggers;
    private static final Long JSON_DEFAULT_START_DATE = 0L;
    private static final Map<String, Class> _messageTypeDictionary = new HashMap<String, Class>() { // from class: com.adobe.marketing.mobile.LegacyMessage.1
        {
            put(LegacyMessage.MESSAGE_TEMPLATE_STRING_LOCAL_NOTIFICATION, LegacyMessageLocalNotification.class);
            put(LegacyMessage.MESSAGE_TEMPLATE_STRING_ALERT, LegacyMessageAlert.class);
            put(LegacyMessage.MESSAGE_TEMPLATE_STRING_FULLSCREEN, LegacyMessageFullScreen.class);
            put(LegacyMessage.MESSAGE_TEMPLATE_STRING_CALLBACK, LegacyMessageTemplateCallback.class);
            put("pii", LegacyMessageTemplatePii.class);
            put(LegacyMessage.MESSAGE_TEMPLATE_STRING_OPEN_URL, LegacyMessageOpenURL.class);
        }
    };
    private static final Object _blacklistMutex = new Object();
    private static final boolean[] tokenDataMask = {false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, true, false, false, false, false, false, false, false, false, true, false, true, true, true, true, true, true, true, true, true, true, false, false, false, false, false, false, false, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, false, false, false, false, true, false, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false};
    private static final Map<String, LegacyMessages.MessageShowRule> _showRuleEnumDictionary = new HashMap<String, LegacyMessages.MessageShowRule>() { // from class: com.adobe.marketing.mobile.LegacyMessage.2
        {
            put("unknown", LegacyMessages.MessageShowRule.MESSAGE_SHOW_RULE_UNKNOWN);
            put(LegacyMessage.MESSAGE_SHOW_RULE_STRING_ALWAYS, LegacyMessages.MessageShowRule.MESSAGE_SHOW_RULE_ALWAYS);
            put(LegacyMessage.MESSAGE_SHOW_RULE_STRING_ONCE, LegacyMessages.MessageShowRule.MESSAGE_SHOW_RULE_ONCE);
            put(LegacyMessage.MESSAGE_SHOW_RULE_STRING_UNTIL_CLICK, LegacyMessages.MessageShowRule.MESSAGE_SHOW_RULE_UNTIL_CLICK);
        }
    };

    LegacyMessage() {
    }

    protected static LegacyMessage messageWithJsonObject(JSONObject jSONObject) {
        String string = "";
        try {
            string = jSONObject.getString("template");
            LegacyMessage legacyMessage = (LegacyMessage) _messageTypeDictionary.get(string).newInstance();
            if (legacyMessage.initWithPayloadObject(jSONObject)) {
                return legacyMessage;
            }
            return null;
        } catch (IllegalAccessException e) {
            LegacyStaticMethods.logWarningFormat("Messages - unable to create instance of message (%s)", e.getMessage());
            return null;
        } catch (InstantiationException e2) {
            LegacyStaticMethods.logWarningFormat("Messages - unable to create instance of message (%s)", e2.getMessage());
            return null;
        } catch (NullPointerException unused) {
            LegacyStaticMethods.logWarningFormat("Messages - invalid template specified for message (%s)", string);
            return null;
        } catch (JSONException unused2) {
            LegacyStaticMethods.logWarningFormat("Messages - template is required for in-app message", new Object[0]);
            return null;
        }
    }

    protected boolean initWithPayloadObject(JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.length() != 0) {
            try {
                String string = jSONObject.getString("messageId");
                this.messageId = string;
                if (string.length() <= 0) {
                    LegacyStaticMethods.logWarningFormat("Messages - Unable to create message, messageId is empty", new Object[0]);
                    return false;
                }
                try {
                    String string2 = jSONObject.getString(JSON_CONFIG_SHOW_RULE);
                    LegacyMessages.MessageShowRule messageShowRuleMessageShowRuleFromString = messageShowRuleFromString(string2);
                    this.showRule = messageShowRuleMessageShowRuleFromString;
                    if (messageShowRuleMessageShowRuleFromString == null || messageShowRuleMessageShowRuleFromString == LegacyMessages.MessageShowRule.MESSAGE_SHOW_RULE_UNKNOWN) {
                        LegacyStaticMethods.logWarningFormat("Messages - Unable to create message \"%s\", showRule not valid (%s)", this.messageId, string2);
                        return false;
                    }
                    try {
                        this.startDate = new Date(jSONObject.getLong("startDate") * 1000);
                    } catch (JSONException unused) {
                        LegacyStaticMethods.logDebugFormat("Messages - Tried to read startDate from message \"%s\" but none found. Using default value", this.messageId);
                        this.startDate = new Date(JSON_DEFAULT_START_DATE.longValue() * 1000);
                    }
                    try {
                        this.endDate = new Date(jSONObject.getLong("endDate") * 1000);
                    } catch (JSONException unused2) {
                        LegacyStaticMethods.logDebugFormat("Messages - Tried to read endDate from message \"%s\" but none found. Using default value", this.messageId);
                    }
                    try {
                        this.showOffline = jSONObject.getBoolean(JSON_CONFIG_SHOW_OFFLINE);
                    } catch (JSONException unused3) {
                        LegacyStaticMethods.logDebugFormat("Messages - Tried to read showOffline from message \"%s\" but none found. Using default value", this.messageId);
                        this.showOffline = false;
                    }
                    this.audiences = new ArrayList<>();
                    try {
                        JSONArray jSONArray = jSONObject.getJSONArray(JSON_CONFIG_AUDIENCES);
                        int length = jSONArray.length();
                        for (int i = 0; i < length; i++) {
                            this.audiences.add(LegacyMessageMatcher.messageMatcherWithJsonObject(jSONArray.getJSONObject(i)));
                        }
                    } catch (JSONException e) {
                        LegacyStaticMethods.logDebugFormat("Messages - failed to read audience for message \"%s\", error: %s", this.messageId, e.getMessage());
                    }
                    this.triggers = new ArrayList<>();
                    try {
                        JSONArray jSONArray2 = jSONObject.getJSONArray(JSON_CONFIG_TRIGGERS);
                        int length2 = jSONArray2.length();
                        for (int i2 = 0; i2 < length2; i2++) {
                            this.triggers.add(LegacyMessageMatcher.messageMatcherWithJsonObject(jSONArray2.getJSONObject(i2)));
                        }
                    } catch (JSONException e2) {
                        LegacyStaticMethods.logDebugFormat("Messages - failed to read trigger for message \"%s\", error: %s", this.messageId, e2.getMessage());
                    }
                    if (this.triggers.size() <= 0) {
                        LegacyStaticMethods.logWarningFormat("Messages - Unable to load message \"%s\" - at least one valid trigger is required for a message", this.messageId);
                        return false;
                    }
                    this.isVisible = false;
                    return true;
                } catch (JSONException unused4) {
                    LegacyStaticMethods.logWarningFormat("Messages - Unable to create message \"%s\", showRule is required", this.messageId);
                    return false;
                }
            } catch (JSONException unused5) {
                LegacyStaticMethods.logWarningFormat("Messages - Unable to create message, messageId is required", new Object[0]);
            }
        }
        return false;
    }

    protected void blacklist() {
        synchronized (_blacklistMutex) {
            if (_blacklist == null) {
                _blacklist = loadBlacklist();
            }
            _blacklist.put(this.messageId, Integer.valueOf(this.showRule.getValue()));
            LegacyStaticMethods.logDebugFormat("Messages - adding message \"%s\" to blacklist", this.messageId);
            try {
                SharedPreferences.Editor sharedPreferencesEditor = MobileServicesPlatform.getSharedPreferencesEditor();
                sharedPreferencesEditor.putString("messagesBlackList", stringFromMap(_blacklist));
                sharedPreferencesEditor.commit();
            } catch (LegacyStaticMethods.NullContextException e) {
                LegacyStaticMethods.logErrorFormat("Messages - Error persisting blacklist map (%s).", e.getMessage());
            }
        }
    }

    protected void removeFromBlacklist() {
        if (isBlacklisted()) {
            synchronized (_blacklistMutex) {
                _blacklist.remove(this.messageId);
                LegacyStaticMethods.logDebugFormat("Messages - removing message \"%s\" from blacklist", this.messageId);
                try {
                    SharedPreferences.Editor sharedPreferencesEditor = MobileServicesPlatform.getSharedPreferencesEditor();
                    sharedPreferencesEditor.putString("messagesBlackList", stringFromMap(_blacklist));
                    sharedPreferencesEditor.commit();
                } catch (LegacyStaticMethods.NullContextException e) {
                    LegacyStaticMethods.logErrorFormat("Messages - Error persisting blacklist map (%s).", e.getMessage());
                }
            }
        }
    }

    protected boolean isBlacklisted() {
        boolean z;
        synchronized (_blacklistMutex) {
            if (_blacklist == null) {
                _blacklist = loadBlacklist();
            }
            z = _blacklist.get(this.messageId) != null;
        }
        return z;
    }

    protected HashMap<String, Integer> loadBlacklist() {
        try {
            String string = MobileServicesPlatform.getSharedPreferences().getString("messagesBlackList", null);
            if (string == null) {
                return new HashMap<>();
            }
            return mapFromString(string);
        } catch (LegacyStaticMethods.NullContextException e) {
            LegacyStaticMethods.logDebugFormat("Messaging - Unable to get shared preferences while loading blacklist. (%s)", e.getMessage());
            return new HashMap<>();
        }
    }

    protected boolean shouldShowForVariables(Map<String, Object> map, Map<String, Object> map2, Map<String, Object> map3) {
        if (this.isVisible && this.orientationWhenShown != LegacyStaticMethods.getCurrentOrientation() && (this instanceof LegacyMessageAlert)) {
            return true;
        }
        if (LegacyMessages.getCurrentMessage() != null && !(this instanceof LegacyMessageLocalNotification) && !(this instanceof LegacyMessageTemplateCallback)) {
            return false;
        }
        HashMap map4 = map2 != null ? new HashMap(map2) : new HashMap();
        if (map != null) {
            map4.putAll(map);
        }
        if (map4.size() <= 0) {
            return false;
        }
        map4.putAll(getExpansionTokensForVariables(map4));
        if (map3 != null) {
            map4.putAll(map3);
        }
        this._allVars = new HashMap<>(map4);
        if (isBlacklisted()) {
            return false;
        }
        if (!LegacyMobileConfig.getInstance().networkConnectivity() && !this.showOffline) {
            return false;
        }
        Date date = new Date(LegacyStaticMethods.getTimeSince1970() * 1000);
        if (date.before(this.startDate)) {
            return false;
        }
        Date date2 = this.endDate;
        if (date2 != null && date.after(date2)) {
            return false;
        }
        Iterator<LegacyMessageMatcher> it = this.audiences.iterator();
        while (it.hasNext()) {
            if (!it.next().matchesInMaps(map3)) {
                return false;
            }
        }
        Map<String, Object> mapCleanContextDataDictionary = LegacyStaticMethods.cleanContextDataDictionary(map2);
        Iterator<LegacyMessageMatcher> it2 = this.triggers.iterator();
        while (it2.hasNext()) {
            if (!it2.next().matchesInMaps(map, mapCleanContextDataDictionary)) {
                return false;
            }
        }
        return true;
    }

    protected void messageTriggered() {
        HashMap map = new HashMap();
        map.put("a.message.id", this.messageId);
        map.put("a.message.triggered", AdobeNotificationTrackingHelper.ACTION_OPENED);
        MobileServicesExtension.trackInternalAction("In-App Message", map);
    }

    protected void show() {
        this.orientationWhenShown = LegacyStaticMethods.getCurrentOrientation();
        if (this.showRule == LegacyMessages.MessageShowRule.MESSAGE_SHOW_RULE_ONCE) {
            blacklist();
        }
        if ((this instanceof LegacyMessageAlert) || (this instanceof LegacyMessageFullScreen)) {
            LegacyMessages.setCurrentMessage(this);
        }
    }

    protected void viewed() {
        HashMap map = new HashMap();
        map.put("a.message.id", this.messageId);
        map.put("a.message.viewed", AdobeNotificationTrackingHelper.ACTION_OPENED);
        MobileServicesExtension.trackInternalAction("In-App Message", map);
        LegacyMessages.setCurrentMessage(null);
    }

    protected void clickedThrough() {
        HashMap map = new HashMap();
        map.put("a.message.id", this.messageId);
        map.put("a.message.clicked", AdobeNotificationTrackingHelper.ACTION_OPENED);
        MobileServicesExtension.trackInternalAction("In-App Message", map);
        if (this.showRule == LegacyMessages.MessageShowRule.MESSAGE_SHOW_RULE_UNTIL_CLICK) {
            blacklist();
        }
        LegacyMessages.setCurrentMessage(null);
    }

    private HashMap<String, Object> getExpansionTokensForVariables(Map<String, Object> map) {
        String string;
        HashMap<String, Object> map2 = new HashMap<>(9);
        map2.put(ADB_TEMPLATE_CALLBACK_TOKEN_SDK_VERSION, "4.17.0-AN");
        map2.put(ADB_TEMPLATE_CALLBACK_TOKEN_SDK_CACHEBUST, String.valueOf(this.randomGen.nextInt(100000000)));
        map2.put(ADB_TEMPLATE_CALLBACK_TOKEN_ADVERTISING_IDENTIFIER, MobileServicesState.getSharedInstance().getAdvertisingIdentifier());
        map2.put(ADB_TEMPLATE_CALLBACK_TOKEN_UNIX_TIMESTAMP, String.valueOf(LegacyStaticMethods.getTimeSince1970()));
        map2.put(ADB_TEMPLATE_CALLBACK_TOKEN_ISO8601_TIMESTAMP, LegacyStaticMethods.getIso8601Date());
        map2.put(ADB_TEMPLATE_CALLBACK_TOKEN_PUSH_IDENTIFIER, MobileServicesState.getSharedInstance().getPushIdentifier());
        map2.put(ADB_TEMPLATE_CALLBACK_TOKEN_MARKETING_CLOUD_ID, MobileServicesState.getSharedInstance().getMarketingCloudID() != null ? MobileServicesState.getSharedInstance().getMarketingCloudID() : "");
        ArrayList arrayList = new ArrayList();
        HashMap map3 = new HashMap();
        for (String str : map.keySet()) {
            if (str != null) {
                Object obj = map.get(str);
                String string2 = obj == null ? "" : obj.toString();
                arrayList.add(LegacyStaticMethods.URLEncode(str) + "=" + LegacyStaticMethods.URLEncode(string2));
                map3.put(str, string2);
            }
        }
        map2.put(ADB_TEMPLATE_CALLBACK_TOKEN_ALL_URL_ENCODED, TextUtils.join("&", arrayList));
        try {
            JSONObject jSONObject = new JSONObject(map3);
            if (jSONObject instanceof JSONObject) {
                string = JSONObjectInstrumentation.toString(jSONObject);
            } else {
                string = jSONObject.toString();
            }
            if (string.length() > 0) {
                map2.put(ADB_TEMPLATE_CALLBACK_TOKEN_ALL_JSON_ENCODED, string);
            }
            return map2;
        } catch (NullPointerException e) {
            LegacyStaticMethods.logDebugFormat("Data Callback - unable to create json string for vars:  (%s)", e.getLocalizedMessage());
            return map2;
        }
    }

    protected HashMap<String, String> buildExpansionsForTokens(ArrayList<String> arrayList, boolean z) {
        if (arrayList == null || arrayList.size() == 0) {
            return new HashMap<>();
        }
        HashMap<String, String> map = new HashMap<>(arrayList.size());
        for (String str : arrayList) {
            Object obj = this._allVars.get(str.substring(1, str.length() - 1).toLowerCase());
            String string = obj == null ? "" : obj.toString();
            if (z) {
                string = LegacyStaticMethods.URLEncode(string);
            }
            map.put(str, string);
        }
        return map;
    }

    protected ArrayList<String> findTokensForExpansion(String str) {
        if (str == null || str.length() <= 0) {
            return null;
        }
        ArrayList<String> arrayList = new ArrayList<>(32);
        int length = str.length();
        int i = 0;
        while (i < length) {
            if (str.charAt(i) == '{') {
                int i2 = i + 1;
                while (i2 < length && str.charAt(i2) != '}') {
                    i2++;
                }
                if (i2 == length) {
                    break;
                }
                String strSubstring = str.substring(i, i2 + 1);
                if (tokenIsValid(strSubstring.substring(1, strSubstring.length() - 1))) {
                    arrayList.add(strSubstring);
                    i = i2;
                }
            }
            i++;
        }
        return arrayList;
    }

    private boolean tokenIsValid(String str) {
        try {
            for (byte b : str.getBytes(Key.STRING_CHARSET_NAME)) {
                if (!tokenDataMask[b & 255]) {
                    return false;
                }
            }
            return true;
        } catch (UnsupportedEncodingException e) {
            LegacyStaticMethods.logErrorFormat("Data Callback - Unable to validate token (%s)", e.getLocalizedMessage());
            return false;
        }
    }

    protected String description() {
        return "Message ID: " + this.messageId + "; Show Rule: " + this.showRule.toString() + "; Blacklisted: " + isBlacklisted();
    }

    private static LegacyMessages.MessageShowRule messageShowRuleFromString(String str) {
        return _showRuleEnumDictionary.get(str);
    }

    private HashMap<String, Integer> mapFromString(String str) {
        HashMap<String, Integer> map = new HashMap<>();
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, Integer.valueOf(jSONObject.getInt(next)));
            }
            return map;
        } catch (JSONException e) {
            LegacyStaticMethods.logErrorFormat("Messages- Unable to deserialize blacklist(%s)", e.getMessage());
            return map;
        }
    }

    private String stringFromMap(Map<String, Integer> map) {
        JSONObject jSONObject = new JSONObject(map);
        return !(jSONObject instanceof JSONObject) ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject);
    }
}
