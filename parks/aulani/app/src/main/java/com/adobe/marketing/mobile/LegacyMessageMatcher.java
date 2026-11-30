package com.adobe.marketing.mobile;

import com.disney.id.android.error.InternalSDKError;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
abstract class LegacyMessageMatcher {
    private static final String MESSAGE_JSON_KEY = "key";
    private static final String MESSAGE_JSON_MATCHES = "matches";
    private static final String MESSAGE_JSON_VALUES = "values";
    private static final String MESSAGE_MATCHER_STRING_CONTAINS = "co";
    private static final String MESSAGE_MATCHER_STRING_ENDS_WITH = "ew";
    private static final String MESSAGE_MATCHER_STRING_EQUALS = "eq";
    private static final String MESSAGE_MATCHER_STRING_EXISTS = "ex";
    private static final String MESSAGE_MATCHER_STRING_GREATER_THAN = "gt";
    private static final String MESSAGE_MATCHER_STRING_GREATER_THAN_OR_EQUALS = "ge";
    private static final String MESSAGE_MATCHER_STRING_LESS_THAN = "lt";
    private static final String MESSAGE_MATCHER_STRING_LESS_THAN_OR_EQUALS = "le";
    private static final String MESSAGE_MATCHER_STRING_NOT_CONTAINS = "nc";
    private static final String MESSAGE_MATCHER_STRING_NOT_EQUALS = "ne";
    private static final String MESSAGE_MATCHER_STRING_NOT_EXISTS = "nx";
    private static final String MESSAGE_MATCHER_STRING_STARTS_WITH = "sw";
    private static final Map<String, Class> _messageMatcherDictionary = new HashMap<String, Class>() { // from class: com.adobe.marketing.mobile.LegacyMessageMatcher.1
        {
            put(LegacyMessageMatcher.MESSAGE_MATCHER_STRING_EQUALS, LegacyMessageMatcherEquals.class);
            put(LegacyMessageMatcher.MESSAGE_MATCHER_STRING_NOT_EQUALS, LegacyMessageMatcherNotEquals.class);
            put(LegacyMessageMatcher.MESSAGE_MATCHER_STRING_GREATER_THAN, LegacyMessageMatcherGreaterThan.class);
            put(LegacyMessageMatcher.MESSAGE_MATCHER_STRING_GREATER_THAN_OR_EQUALS, LegacyMessageMatcherGreaterThanOrEqual.class);
            put(LegacyMessageMatcher.MESSAGE_MATCHER_STRING_LESS_THAN, LegacyMessageMatcherLessThan.class);
            put(LegacyMessageMatcher.MESSAGE_MATCHER_STRING_LESS_THAN_OR_EQUALS, LegacyMessageMatcherLessThanOrEqual.class);
            put(LegacyMessageMatcher.MESSAGE_MATCHER_STRING_CONTAINS, LegacyMessageMatcherContains.class);
            put(LegacyMessageMatcher.MESSAGE_MATCHER_STRING_NOT_CONTAINS, LegacyMessageMatcherNotContains.class);
            put(LegacyMessageMatcher.MESSAGE_MATCHER_STRING_STARTS_WITH, LegacyMessageMatcherStartsWith.class);
            put(LegacyMessageMatcher.MESSAGE_MATCHER_STRING_ENDS_WITH, LegacyMessageMatcherEndsWith.class);
            put(LegacyMessageMatcher.MESSAGE_MATCHER_STRING_EXISTS, LegacyMessageMatcherExists.class);
            put(LegacyMessageMatcher.MESSAGE_MATCHER_STRING_NOT_EXISTS, LegacyMessageMatcherNotExists.class);
        }
    };
    protected String key;
    protected ArrayList<Object> values;

    protected boolean matches(Object obj) {
        return false;
    }

    LegacyMessageMatcher() {
    }

    protected static LegacyMessageMatcher messageMatcherWithJsonObject(JSONObject jSONObject) {
        String string;
        LegacyMessageMatcherUnknown legacyMessageMatcherUnknownNewInstance;
        try {
            string = jSONObject.getString(MESSAGE_JSON_MATCHES);
            if (string != null && string.length() <= 0) {
                LegacyStaticMethods.logWarningFormat("Messages - message matcher type is empty", new Object[0]);
            }
        } catch (JSONException unused) {
            LegacyStaticMethods.logWarningFormat("Messages - message matcher type is required", new Object[0]);
            string = InternalSDKError.ErrorCodeNames.UNKNOWN;
        }
        Class<LegacyMessageMatcherUnknown> cls = _messageMatcherDictionary.get(string);
        if (cls == null) {
            cls = LegacyMessageMatcherUnknown.class;
            LegacyStaticMethods.logWarningFormat("Messages - message matcher type \"%s\" is invalid", string);
        }
        try {
            legacyMessageMatcherUnknownNewInstance = cls.newInstance();
        } catch (IllegalAccessException e) {
            LegacyStaticMethods.logErrorFormat("Messages - Error creating matcher (%s)", e.getMessage());
            legacyMessageMatcherUnknownNewInstance = null;
        } catch (InstantiationException e2) {
            LegacyStaticMethods.logErrorFormat("Messages - Error creating matcher (%s)", e2.getMessage());
            legacyMessageMatcherUnknownNewInstance = null;
        }
        if (legacyMessageMatcherUnknownNewInstance != null) {
            try {
                String lowerCase = jSONObject.getString("key").toLowerCase();
                legacyMessageMatcherUnknownNewInstance.key = lowerCase;
                if (lowerCase != null && lowerCase.length() <= 0) {
                    LegacyStaticMethods.logWarningFormat("Messages - error creating matcher, key is empty", new Object[0]);
                }
            } catch (NullPointerException unused2) {
                LegacyStaticMethods.logWarningFormat("Messages - error creating matcher, key is required", new Object[0]);
            } catch (JSONException unused3) {
                LegacyStaticMethods.logWarningFormat("Messages - error creating matcher, key is required", new Object[0]);
            }
            try {
                legacyMessageMatcherUnknownNewInstance.values = new ArrayList<>();
                if (!(legacyMessageMatcherUnknownNewInstance instanceof LegacyMessageMatcherExists)) {
                    JSONArray jSONArray = jSONObject.getJSONArray(MESSAGE_JSON_VALUES);
                    int length = jSONArray.length();
                    for (int i = 0; i < length; i++) {
                        legacyMessageMatcherUnknownNewInstance.values.add(jSONArray.get(i));
                    }
                    if (legacyMessageMatcherUnknownNewInstance.values.size() == 0) {
                        LegacyStaticMethods.logWarningFormat("Messages - error creating matcher, values is empty", new Object[0]);
                    }
                }
            } catch (JSONException unused4) {
                LegacyStaticMethods.logWarningFormat("Messages - error creating matcher, values is required", new Object[0]);
            }
        }
        return legacyMessageMatcherUnknownNewInstance;
    }

    protected boolean matchesInMaps(Map<String, Object>... mapArr) {
        Object obj;
        if (mapArr != null && mapArr.length > 0) {
            int length = mapArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    obj = null;
                    break;
                }
                Map<String, Object> map = mapArr[i];
                if (map != null && map.containsKey(this.key)) {
                    obj = map.get(this.key);
                    break;
                }
                i++;
            }
            if (obj != null && matches(obj)) {
                return true;
            }
        }
        return false;
    }

    protected Double tryParseDouble(Object obj) {
        try {
            return Double.valueOf(obj.toString());
        } catch (Exception unused) {
            return null;
        }
    }
}
