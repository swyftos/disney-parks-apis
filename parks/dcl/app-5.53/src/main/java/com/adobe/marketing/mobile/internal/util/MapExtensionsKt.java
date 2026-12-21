package com.adobe.marketing.mobile.internal.util;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: MapExtensions.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u001c\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u001c\u0010\u0000\u001a\u00020\u00012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0004\u001a\u00020\u0001H\u0002\u001a\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u00012\b\u0010\u0006\u001a\u0004\u0018\u00010\u00012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001H\u0002\u001a2\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\n0\t*\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\n0\t2\b\b\u0002\u0010\u000b\u001a\u00020\u0001H\u0000\u001a1\u0010\f\u001a\u00020\r*\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\n0\t2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000fH\u0000¢\u0006\u0002\u0010\u0010\u001a\u000e\u0010\u0011\u001a\u00020\u0012*\u0004\u0018\u00010\nH\u0002\u001a\u001a\u0010\u0013\u001a\u00020\u0001*\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\n0\tH\u0000\u001a\u001a\u0010\u0014\u001a\u00020\u0001*\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\n0\tH\u0000¨\u0006\u0015"}, d2 = {"join", "", "elements", "", "delimiter", "serializeKeyValuePair", "key", "value", "flattening", "", "", "prefix", "fnv1a32", "", "masks", "", "(Ljava/util/Map;[Ljava/lang/String;)J", "isNullOrEmptyString", "", "prettify", "serializeToQueryString", "core_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nMapExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MapExtensions.kt\ncom/adobe/marketing/mobile/internal/util/MapExtensionsKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,149:1\n13579#2,2:150\n215#3,2:152\n215#3,2:154\n*S KotlinDebug\n*F\n+ 1 MapExtensions.kt\ncom/adobe/marketing/mobile/internal/util/MapExtensionsKt\n*L\n30#1:150,2\n36#1:152,2\n60#1:154,2\n*E\n"})
public final class MapExtensionsKt {
    public static /* synthetic */ long fnv1a32$default(Map map, String[] strArr, int i, Object obj) {
        if ((i & 1) != 0) {
            strArr = null;
        }
        return fnv1a32(map, strArr);
    }

    public static final /* synthetic */ long fnv1a32(Map map, String[] strArr) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Unit unit = null;
        Map mapFlattening$default = flattening$default(map, null, 1, null);
        StringBuilder sb = new StringBuilder();
        if (strArr != null && strArr.length == 0) {
            strArr = null;
        }
        if (strArr != null) {
            for (Comparable comparable : ArraysKt.sortedArray(strArr)) {
                String str = (String) comparable;
                if (str.length() > 0 && !isNullOrEmptyString(mapFlattening$default.get(str))) {
                    sb.append(str);
                    sb.append(":");
                    sb.append(String.valueOf(mapFlattening$default.get(str)));
                }
            }
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            for (Map.Entry entry : MapsKt.toSortedMap(mapFlattening$default).entrySet()) {
                if (!isNullOrEmptyString(entry.getValue())) {
                    sb.append((String) entry.getKey());
                    sb.append(":");
                    sb.append(String.valueOf(entry.getValue()));
                }
            }
        }
        return StringExtensionsKt.fnv1a32(sb.toString());
    }

    public static /* synthetic */ Map flattening$default(Map map, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        return flattening(map, str);
    }

    public static final /* synthetic */ Map flattening(Map map, String str) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(str, "prefix");
        if (str.length() > 0) {
            str = str + '.';
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            String str2 = str + ((String) entry.getKey());
            Object value = entry.getValue();
            if (value instanceof Map) {
                Map map2 = (Map) value;
                if (SetExtensionsKt.isAllString(map2.keySet())) {
                    linkedHashMap.putAll(flattening(map2, str2));
                }
            }
            linkedHashMap.put(str2, value);
        }
        return linkedHashMap;
    }

    public static final /* synthetic */ String serializeToQueryString(Map map) {
        String strUrlEncode;
        Intrinsics.checkNotNullParameter(map, "<this>");
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            String strUrlEncode2 = UrlEncoder.urlEncode(str);
            if (strUrlEncode2 != null) {
                if (value instanceof List) {
                    strUrlEncode = UrlEncoder.urlEncode(join((Iterable) value, ","));
                } else {
                    strUrlEncode = UrlEncoder.urlEncode(value != null ? value.toString() : null);
                }
                String strSerializeKeyValuePair = serializeKeyValuePair(strUrlEncode2, strUrlEncode);
                if (strSerializeKeyValuePair != null) {
                    sb.append(strSerializeKeyValuePair);
                }
            }
        }
        if (sb.length() > 0) {
            return sb.substring(1).toString();
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "builder.toString()");
        return string;
    }

    public static final String prettify(Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        try {
            String string = JSONObjectInstrumentation.toString(new JSONObject(map), 4);
            Intrinsics.checkNotNullExpressionValue(string, "{\n        JSONObject(this).toString(4)\n    }");
            return string;
        } catch (Exception unused) {
            return map.toString();
        }
    }

    private static final String serializeKeyValuePair(String str, String str2) {
        if (str == null || StringsKt.isBlank(str) || str2 == null) {
            return null;
        }
        return '&' + str + '=' + str2;
    }

    private static final String join(Iterable<?> iterable, String str) {
        return CollectionsKt.joinToString$default(iterable, str, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    private static final boolean isNullOrEmptyString(Object obj) {
        if (obj != null) {
            return (obj instanceof String) && ((CharSequence) obj).length() == 0;
        }
        return true;
    }
}
