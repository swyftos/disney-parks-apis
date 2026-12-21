package com.couchbase.lite.internal.utils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class JSONUtils {
    private static final ThreadLocal<SimpleDateFormat> DATE_FORMAT = new ThreadLocal<SimpleDateFormat>() { // from class: com.couchbase.lite.internal.utils.JSONUtils.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        public synchronized SimpleDateFormat initialValue() {
            SimpleDateFormat simpleDateFormat;
            simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.ENGLISH);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
            return simpleDateFormat;
        }
    };

    private JSONUtils() {
    }

    public static JSONObject toJSON(Map<?, ?> map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            jSONObject.put(entry.getKey().toString(), toJSON(entry.getValue()));
        }
        return jSONObject;
    }

    public static JSONArray toJSON(List<?> list) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        Iterator<?> it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put(toJSON(it.next()));
        }
        return jSONArray;
    }

    public static String toJSONString(Date date) {
        return DATE_FORMAT.get().format(date);
    }

    public static Object toJSON(Object obj) throws JSONException {
        if (obj instanceof Map) {
            return toJSON((Map<?, ?>) obj);
        }
        if (obj instanceof List) {
            return toJSON((List<?>) obj);
        }
        return obj == null ? JSONObject.NULL : obj;
    }

    public static Map<String, Object> fromJSON(JSONObject jSONObject) throws JSONException {
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            map.put(next, fromJSON(jSONObject.get(next)));
        }
        return map;
    }

    public static List<Object> fromJSON(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            arrayList.add(fromJSON(jSONArray.get(i)));
        }
        return arrayList;
    }

    private static Object fromJSON(Object obj) throws JSONException {
        if (obj instanceof JSONObject) {
            return fromJSON((JSONObject) obj);
        }
        if (obj instanceof JSONArray) {
            return fromJSON((JSONArray) obj);
        }
        if (obj == JSONObject.NULL) {
            return null;
        }
        return obj;
    }

    public static Date toDate(String str) {
        if (str == null) {
            return null;
        }
        try {
            return DATE_FORMAT.get().parse(str);
        } catch (ParseException unused) {
            return null;
        }
    }
}
