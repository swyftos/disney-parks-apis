package com.disney.wdpro.tangram.util.data;

import com.google.gson.JsonElement;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eJ(\u0010\u0010\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u000eJB\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00122\u0016\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\u00122\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u000eR\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/tangram/util/data/RouteUtil;", "", "<init>", "()V", "paramsRegex", "Lkotlin/text/Regex;", "getParamsRegex", "()Lkotlin/text/Regex;", "paramsRegex$delegate", "Lkotlin/Lazy;", "fillPathParam", "", "path", "dataMap", "", "Lcom/google/gson/JsonElement;", "fillPathParamByStringMap", "fillPathMap", "", "targetMap", "sourceMap", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RouteUtil {
    public static final RouteUtil INSTANCE = new RouteUtil();

    /* JADX INFO: renamed from: paramsRegex$delegate, reason: from kotlin metadata */
    private static final Lazy paramsRegex = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.tangram.util.data.RouteUtil$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: invoke */
        public final Object mo3339invoke() {
            return RouteUtil.paramsRegex_delegate$lambda$0();
        }
    });

    private RouteUtil() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String fillPathParam$lambda$1(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getValue().length() < 3) {
            return null;
        }
        String strSubstring = it.getValue().substring(1, it.getValue().length() - 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String fillPathParamByStringMap$lambda$2(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getValue().length() < 3) {
            return null;
        }
        String strSubstring = it.getValue().substring(1, it.getValue().length() - 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    private final Regex getParamsRegex() {
        return (Regex) paramsRegex.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Regex paramsRegex_delegate$lambda$0() {
        return new Regex("\\{\\w+?\\}");
    }

    public final Map<String, String> fillPathMap(Map<String, String> targetMap, Map<String, String> sourceMap) {
        Intrinsics.checkNotNullParameter(sourceMap, "sourceMap");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (targetMap != null && !targetMap.containsKey("page_name")) {
            String str = sourceMap.get("rootPageName");
            if (str == null) {
                str = "";
            }
            targetMap.put("page_name", str);
        }
        if (targetMap != null && !targetMap.containsKey("screen_type")) {
            String str2 = sourceMap.get("rootScreenType");
            if (str2 == null) {
                str2 = "";
            }
            targetMap.put("screen_type", str2);
        }
        if (targetMap != null) {
            for (Map.Entry<String, String> entry : targetMap.entrySet()) {
                String key = entry.getKey();
                String strFillPathParamByStringMap = INSTANCE.fillPathParamByStringMap(entry.getValue(), sourceMap);
                if (strFillPathParamByStringMap == null) {
                    strFillPathParamByStringMap = "";
                }
                linkedHashMap.put(key, strFillPathParamByStringMap);
            }
        }
        return linkedHashMap;
    }

    public final String fillPathParam(String path, Map<String, ? extends JsonElement> dataMap) {
        if (path == null || path.length() == 0) {
            return null;
        }
        if (getParamsRegex().containsMatchIn(path)) {
            if (dataMap == null || dataMap.isEmpty()) {
                return null;
            }
            int i = 0;
            List list = SequencesKt.toList(SequencesKt.filterNotNull(SequencesKt.map(Regex.findAll$default(getParamsRegex(), path, 0, 2, null), new Function1() { // from class: com.disney.wdpro.tangram.util.data.RouteUtil$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return RouteUtil.fillPathParam$lambda$1((MatchResult) obj);
                }
            })));
            List listSplit$default = Regex.split$default(getParamsRegex(), path, 0, 2, null);
            if (listSplit$default.size() - list.size() > 1) {
                return null;
            }
            StringBuilder sb = new StringBuilder();
            int progressionLastElement = ProgressionUtilKt.getProgressionLastElement(0, listSplit$default.size() - 1, 2);
            if (progressionLastElement >= 0) {
                while (true) {
                    sb.append((String) listSplit$default.get(i));
                    String str = (String) list.get(i / 2);
                    JsonElement jsonElement = dataMap.get(str);
                    if (jsonElement == null || jsonElement.isJsonArray()) {
                        sb.append("{" + str + "}");
                    } else {
                        String asString = jsonElement.getAsString();
                        if (asString == null) {
                            asString = "null";
                        }
                        sb.append(asString);
                    }
                    int i2 = i + 1;
                    if (i2 < listSplit$default.size()) {
                        sb.append((String) listSplit$default.get(i2));
                    }
                    if (i == progressionLastElement) {
                        break;
                    }
                    i += 2;
                }
            }
            path = sb.toString();
        }
        return URLDecoder.decode(path, StandardCharsets.UTF_8.name());
    }

    public final String fillPathParamByStringMap(String path, Map<String, String> dataMap) {
        Intrinsics.checkNotNullParameter(dataMap, "dataMap");
        if (path == null || path.length() == 0) {
            return null;
        }
        if (getParamsRegex().containsMatchIn(path)) {
            if (dataMap.isEmpty()) {
                return null;
            }
            int i = 0;
            List list = SequencesKt.toList(SequencesKt.filterNotNull(SequencesKt.map(Regex.findAll$default(getParamsRegex(), path, 0, 2, null), new Function1() { // from class: com.disney.wdpro.tangram.util.data.RouteUtil$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return RouteUtil.fillPathParamByStringMap$lambda$2((MatchResult) obj);
                }
            })));
            List listSplit$default = Regex.split$default(getParamsRegex(), path, 0, 2, null);
            if (listSplit$default.size() - list.size() > 1) {
                return null;
            }
            StringBuilder sb = new StringBuilder();
            int progressionLastElement = ProgressionUtilKt.getProgressionLastElement(0, listSplit$default.size() - 1, 2);
            if (progressionLastElement >= 0) {
                while (true) {
                    sb.append((String) listSplit$default.get(i));
                    String str = dataMap.get((String) list.get(i / 2));
                    if (str == null) {
                        str = "null";
                    }
                    sb.append(str);
                    int i2 = i + 1;
                    if (i2 < listSplit$default.size()) {
                        sb.append((String) listSplit$default.get(i2));
                    }
                    if (i == progressionLastElement) {
                        break;
                    }
                    i += 2;
                }
            }
            path = sb.toString();
        }
        return URLDecoder.decode(path, StandardCharsets.UTF_8.name());
    }
}
