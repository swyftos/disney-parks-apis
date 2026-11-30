package com.disney.wdpro.paymentsui.barcodescanner.client;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Instrumented
public final class DecodeHintManager {
    private static final Pattern COMMA = Pattern.compile(",");
    private static final String TAG = "DecodeHintManager";

    private DecodeHintManager() {
    }

    static Map<com.google.zxing.e, ?> parseDecodeHints(Uri uri) {
        String strSubstring;
        String encodedQuery = uri.getEncodedQuery();
        if (encodedQuery == null || encodedQuery.isEmpty()) {
            return null;
        }
        Map<String, String> mapSplitQuery = splitQuery(encodedQuery);
        EnumMap enumMap = new EnumMap(com.google.zxing.e.class);
        for (com.google.zxing.e eVar : com.google.zxing.e.values()) {
            if (eVar != com.google.zxing.e.CHARACTER_SET && eVar != com.google.zxing.e.NEED_RESULT_POINT_CALLBACK && eVar != com.google.zxing.e.POSSIBLE_FORMATS && (strSubstring = mapSplitQuery.get(eVar.name())) != null) {
                if (eVar.getValueType().equals(Object.class)) {
                    enumMap.put(eVar, strSubstring);
                } else if (eVar.getValueType().equals(Void.class)) {
                    enumMap.put(eVar, Boolean.TRUE);
                } else if (eVar.getValueType().equals(String.class)) {
                    enumMap.put(eVar, strSubstring);
                } else if (eVar.getValueType().equals(Boolean.class)) {
                    if (strSubstring.isEmpty()) {
                        enumMap.put(eVar, Boolean.TRUE);
                    } else if ("0".equals(strSubstring) || "false".equalsIgnoreCase(strSubstring) || "no".equalsIgnoreCase(strSubstring)) {
                        enumMap.put(eVar, Boolean.FALSE);
                    } else {
                        enumMap.put(eVar, Boolean.TRUE);
                    }
                } else if (eVar.getValueType().equals(int[].class)) {
                    if (!strSubstring.isEmpty() && strSubstring.charAt(strSubstring.length() - 1) == ',') {
                        strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
                    }
                    String[] strArrSplit = COMMA.split(strSubstring);
                    int[] iArr = new int[strArrSplit.length];
                    for (int i = 0; i < strArrSplit.length; i++) {
                        try {
                            iArr[i] = Integer.parseInt(strArrSplit[i]);
                        } catch (NumberFormatException unused) {
                            LogInstrumentation.w(TAG, "Skipping array of integers hint " + eVar + " due to invalid numeric value: '" + strArrSplit[i] + '\'');
                            iArr = null;
                        }
                    }
                    if (iArr != null) {
                        enumMap.put(eVar, iArr);
                    }
                } else {
                    LogInstrumentation.w(TAG, "Unsupported hint type '" + eVar + "' of type " + eVar.getValueType());
                }
            }
        }
        LogInstrumentation.i(TAG, "Hints from the URI: " + enumMap);
        return enumMap;
    }

    private static Map<String, String> splitQuery(String str) {
        String strDecode;
        HashMap map = new HashMap();
        int i = 0;
        while (i < str.length()) {
            if (str.charAt(i) == '&') {
                i++;
            } else {
                int iIndexOf = str.indexOf(38, i);
                int iIndexOf2 = str.indexOf(61, i);
                String strDecode2 = "";
                if (iIndexOf < 0) {
                    if (iIndexOf2 < 0) {
                        strDecode = Uri.decode(str.substring(i).replace('+', ' '));
                    } else {
                        String strDecode3 = Uri.decode(str.substring(i, iIndexOf2).replace('+', ' '));
                        strDecode2 = Uri.decode(str.substring(iIndexOf2 + 1).replace('+', ' '));
                        strDecode = strDecode3;
                    }
                    if (map.containsKey(strDecode)) {
                        break;
                    }
                    map.put(strDecode, strDecode2);
                    return map;
                }
                if (iIndexOf2 < 0 || iIndexOf2 > iIndexOf) {
                    String strDecode4 = Uri.decode(str.substring(i, iIndexOf).replace('+', ' '));
                    if (!map.containsKey(strDecode4)) {
                        map.put(strDecode4, "");
                    }
                } else {
                    String strDecode5 = Uri.decode(str.substring(i, iIndexOf2).replace('+', ' '));
                    String strDecode6 = Uri.decode(str.substring(iIndexOf2 + 1, iIndexOf).replace('+', ' '));
                    if (!map.containsKey(strDecode5)) {
                        map.put(strDecode5, strDecode6);
                    }
                }
                i = iIndexOf + 1;
            }
        }
        return map;
    }

    public static Map<com.google.zxing.e, Object> parseDecodeHints(Intent intent) {
        Bundle extras = intent.getExtras();
        if (extras == null || extras.isEmpty()) {
            return null;
        }
        EnumMap enumMap = new EnumMap(com.google.zxing.e.class);
        for (com.google.zxing.e eVar : com.google.zxing.e.values()) {
            if (eVar != com.google.zxing.e.CHARACTER_SET && eVar != com.google.zxing.e.NEED_RESULT_POINT_CALLBACK && eVar != com.google.zxing.e.POSSIBLE_FORMATS) {
                String strName = eVar.name();
                if (extras.containsKey(strName)) {
                    if (eVar.getValueType().equals(Void.class)) {
                        enumMap.put(eVar, Boolean.TRUE);
                    } else {
                        Object obj = extras.get(strName);
                        if (eVar.getValueType().isInstance(obj)) {
                            enumMap.put(eVar, obj);
                        } else {
                            LogInstrumentation.w(TAG, "Ignoring hint " + eVar + " because it is not assignable from " + obj);
                        }
                    }
                }
            }
        }
        LogInstrumentation.i(TAG, "Hints from the Intent: " + enumMap);
        return enumMap;
    }
}
