package com.adobe.marketing.mobile.analytics.internal;

import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.StringUtils;
import com.adobe.marketing.mobile.util.UrlUtils;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
class ContextDataUtil {
    private static final String LOG_TAG = "ContextDataUtil";
    private static final int MAX_LIMIT = 250;
    private static final boolean[] contextDataMask = {false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, true, false, true, true, true, true, true, true, true, true, true, true, false, false, false, false, false, false, false, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, false, false, false, false, true, false, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false};
    private static final Map<String, String> contextDataKeyAllowList = new HashMap(256);
    private static int contextDataKeyAllowListCount = 0;

    private ContextDataUtil() {
    }

    public static ContextData translateContextData(Map<String, String> map) {
        ContextData contextData = new ContextData();
        for (Map.Entry<String, Object> entry : cleanContextDataDictionary(map).entrySet()) {
            String key = entry.getKey();
            ArrayList arrayList = new ArrayList();
            int i = 0;
            while (true) {
                int iIndexOf = key.indexOf(46, i);
                if (iIndexOf >= 0) {
                    arrayList.add(key.substring(i, iIndexOf));
                    i = iIndexOf + 1;
                }
            }
            arrayList.add(key.substring(i, key.length()));
            addValueToHashMap(entry.getValue(), contextData, arrayList, 0);
        }
        return contextData;
    }

    public static Map<String, Object> cleanContextDataDictionary(Map<String, String> map) {
        HashMap map2 = new HashMap();
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String strCleanContextDataKey = cleanContextDataKey(entry.getKey());
                if (strCleanContextDataKey != null) {
                    map2.put(strCleanContextDataKey, entry.getValue());
                }
            }
        }
        return map2;
    }

    public static String cleanContextDataKey(String str) {
        if (str == null) {
            return null;
        }
        Map<String, String> map = contextDataKeyAllowList;
        synchronized (map) {
            try {
                String str2 = map.get(str);
                if (str2 != null) {
                    return str2;
                }
                byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
                byte[] bArr = new byte[bytes.length];
                int i = 0;
                byte b = 0;
                for (byte b2 : bytes) {
                    if ((b2 != 46 || b != 46) && contextDataMask[b2 & 255]) {
                        bArr[i] = b2;
                        i++;
                        b = b2;
                    }
                }
                if (i == 0) {
                    return null;
                }
                int i2 = bArr[0] == 46 ? 1 : 0;
                int i3 = (i - (bArr[i + (-1)] == 46 ? 1 : 0)) - i2;
                if (i3 <= 0) {
                    return null;
                }
                String str3 = new String(bArr, i2, i3, StandardCharsets.UTF_8);
                Map<String, String> map2 = contextDataKeyAllowList;
                synchronized (map2) {
                    try {
                        if (contextDataKeyAllowListCount > MAX_LIMIT) {
                            map2.clear();
                            contextDataKeyAllowListCount = 0;
                        }
                        map2.put(str, str3);
                        contextDataKeyAllowListCount++;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return str3;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void serializeToQueryString(Map<String, Object> map, StringBuilder sb) {
        if (map == null) {
            return;
        }
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            String strUrlEncode = UrlUtils.urlEncode(entry.getKey());
            if (strUrlEncode != null) {
                Object value = entry.getValue();
                if (value instanceof ContextData) {
                    ContextData contextData = (ContextData) value;
                    Object obj = contextData.value;
                    if (obj != null) {
                        serializeKeyValuePair(strUrlEncode, obj, sb);
                    }
                    Map<String, Object> map2 = contextData.data;
                    if (map2 != null && map2.size() > 0) {
                        sb.append("&");
                        sb.append(strUrlEncode);
                        sb.append(".");
                        serializeToQueryString(contextData.data, sb);
                        sb.append("&.");
                        sb.append(strUrlEncode);
                    }
                } else {
                    serializeKeyValuePair(strUrlEncode, value, sb);
                }
            }
        }
    }

    static String join(Iterable<?> iterable, String str) {
        StringBuilder sb = new StringBuilder();
        Iterator<?> it = iterable.iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (!it.hasNext()) {
                break;
            }
            sb.append(str);
        }
        return sb.toString();
    }

    static String appendContextData(Map<String, String> map, String str) {
        if (!StringUtils.isNullOrEmpty(str) && map != null && !map.isEmpty()) {
            Matcher matcher = Pattern.compile(".*(&c\\.(.*)&\\.c).*").matcher(str);
            try {
                if (!matcher.matches() || matcher.group(2) == null) {
                    StringBuilder sb = new StringBuilder(str);
                    HashMap map2 = new HashMap();
                    map2.put(AnalyticsConstants.ANALYTICS_REQUEST_CONTEXT_DATA_KEY, translateContextData(map));
                    serializeToQueryString(map2, sb);
                    return sb.toString();
                }
            } catch (IllegalStateException e) {
                Log.debug("Analytics", LOG_TAG, "Context data matcher failed with %s", e);
            } catch (IndexOutOfBoundsException e2) {
                Log.debug("Analytics", LOG_TAG, "Context data matcher failed with %s", e2);
            }
            try {
                Map<String, String> mapDeserializeContextDataKeyValuePairs = deserializeContextDataKeyValuePairs(matcher.group(2));
                mapDeserializeContextDataKeyValuePairs.putAll(map);
                StringBuilder sb2 = new StringBuilder(str.substring(0, matcher.start(1)));
                HashMap map3 = new HashMap();
                map3.put(AnalyticsConstants.ANALYTICS_REQUEST_CONTEXT_DATA_KEY, translateContextData(mapDeserializeContextDataKeyValuePairs));
                serializeToQueryString(map3, sb2);
                sb2.append(str.substring(matcher.end(1)));
                return sb2.toString();
            } catch (IllegalStateException e3) {
                Log.debug("Analytics", LOG_TAG, "Context data matcher failed with %s", e3);
            } catch (IndexOutOfBoundsException e4) {
                Log.debug("Analytics", LOG_TAG, "Context data matcher failed with %s", e4);
            }
        }
        return str;
    }

    private static void addValueToHashMap(Object obj, ContextData contextData, List<String> list, int i) {
        if (contextData == null || list == null) {
            return;
        }
        int size = list.size();
        String str = i < size ? list.get(i) : null;
        if (str == null) {
            return;
        }
        ContextData contextData2 = new ContextData();
        if (contextData.containsKey(str)) {
            contextData2 = contextData.get(str);
        }
        if (size - 1 == i) {
            contextData2.value = obj;
            contextData.put(str, contextData2);
        } else {
            contextData.put(str, contextData2);
            addValueToHashMap(obj, contextData2, list, i + 1);
        }
    }

    private static void serializeKeyValuePair(String str, Object obj, StringBuilder sb) {
        if (str == null || obj == null || (obj instanceof ContextData) || str.length() <= 0) {
            return;
        }
        if (!(obj instanceof String) || ((String) obj).length() > 0) {
            sb.append("&");
            sb.append(str);
            sb.append("=");
            if (obj instanceof List) {
                sb.append(UrlUtils.urlEncode(join((List) obj, ",")));
            } else {
                sb.append(UrlUtils.urlEncode(obj.toString()));
            }
        }
    }

    public static Map<String, String> deserializeContextDataKeyValuePairs(String str) {
        HashMap map = new HashMap(64);
        ArrayList arrayList = new ArrayList(16);
        for (String str2 : str.split("&")) {
            if (str2.endsWith(".") && !str2.contains("=")) {
                arrayList.add(str2);
            } else if (str2.startsWith(".")) {
                if (!arrayList.isEmpty()) {
                    arrayList.remove(arrayList.size() - 1);
                }
            } else {
                String[] strArrSplit = str2.split("=");
                if (strArrSplit.length == 2) {
                    try {
                        map.put(contextDataStringPath(arrayList, strArrSplit[0]), URLDecoder.decode(strArrSplit[1], String.valueOf(StandardCharsets.UTF_8)));
                    } catch (Exception e) {
                        Log.warning("Analytics", LOG_TAG, "Appending the context data information failed with %s", e);
                    }
                }
            }
        }
        return map;
    }

    private static String contextDataStringPath(List<String> list, String str) {
        StringBuilder sb = new StringBuilder();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            sb.append(it.next());
        }
        sb.append(str);
        return sb.toString();
    }
}
