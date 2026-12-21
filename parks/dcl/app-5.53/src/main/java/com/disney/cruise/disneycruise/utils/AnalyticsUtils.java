package com.disney.cruise.disneycruise.utils;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AnalyticsUtils.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/cruise/disneycruise/utils/AnalyticsUtils;", "", "<init>", "()V", "Companion", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class AnalyticsUtils {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: AnalyticsUtils.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J8\u0010\u000b\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\fj\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`\r2\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000fJ&\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u000f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u000fJ\u000e\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/cruise/disneycruise/utils/AnalyticsUtils$Companion;", "", "<init>", "()V", "LINK_CATEGORY_WEB_KEY", "", "ENTITY_TYPE_WEB_KEY", "SELFSERVICE_INITIATED_WEB_KEY", "SELFSERVICE_TYPE_WEB_KEY", "SELFSERVICE_COMPLETED_WEB_KEY", "SELFSERVICE_CAMEL_CASE", "buildAnalyticsHashMap", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "hashMap", "", "transformCamelMapKeysToDotSeparated", "map", "camelToDotSeparated", "input", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @SourceDebugExtension({"SMAP\nAnalyticsUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnalyticsUtils.kt\ncom/disney/cruise/disneycruise/utils/AnalyticsUtils$Companion\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,54:1\n216#2,2:55\n*S KotlinDebug\n*F\n+ 1 AnalyticsUtils.kt\ncom/disney/cruise/disneycruise/utils/AnalyticsUtils$Companion\n*L\n20#1:55,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final HashMap<String, String> buildAnalyticsHashMap(Map<String, ? extends Object> hashMap) {
            Intrinsics.checkNotNullParameter(hashMap, "hashMap");
            HashMap<String, String> map = new HashMap<>();
            for (Map.Entry<String, ? extends Object> entry : hashMap.entrySet()) {
                map.put(entry.getKey(), String.valueOf(entry.getValue()));
            }
            return map;
        }

        public final Map<String, Object> transformCamelMapKeysToDotSeparated(Map<String, ? extends Object> map) {
            Intrinsics.checkNotNullParameter(map, "map");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            List listListOf = CollectionsKt.listOf(new String[]{"linkCategory", "entityType", "selfserviceInitiated", "selfserviceType", "selfserviceCompleted"});
            for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (StringsKt.contains(key, "selfService", false)) {
                    String lowerCase = "selfService".toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    key = StringsKt.replace$default(key, "selfService", lowerCase, false, 4, (Object) null);
                }
                if (listListOf.contains(key)) {
                    key = camelToDotSeparated(key);
                }
                linkedHashMap.put(key, value);
            }
            return linkedHashMap;
        }

        public final String camelToDotSeparated(String input) {
            Intrinsics.checkNotNullParameter(input, "input");
            String lowerCase = new Regex("([a-z])([A-Z])").replace(input, "$1.$2").toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return lowerCase;
        }
    }
}
