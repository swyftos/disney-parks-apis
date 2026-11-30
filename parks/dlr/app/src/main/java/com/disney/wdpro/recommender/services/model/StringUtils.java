package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.support.core.extensions.StringExtensionsKt;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\u001a\u0011\u0010\u0001\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0011\u0010\u0003\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0002\u001a\u0011\u0010\u0004\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0002\u001a\u0011\u0010\u0005\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0002\u001a#\u0010\b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0011\u0010\n\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\n\u0010\u0002\u001a\u0011\u0010\u000b\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u000b\u0010\u0002\u001a%\u0010\u000f\u001a\u00020\u0000*\u00020\u00002\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000f\u0010\u0010\u001aC\u0010\u000f\u001a\u00020\u0000*\u00020\u00002\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\r0\f2\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0014\u001a\u00020\u0000¢\u0006\u0004\b\u000f\u0010\u0015\u001a\u001b\u0010\u0017\u001a\u00020\u0000*\u00020\u00002\b\u0010\u0016\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0017\u0010\u0018\"\u0014\u0010\u0019\u001a\u00020\u00008\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a\"\u0014\u0010\u001b\u001a\u00020\u00008\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001b\u0010\u001a\"\u0014\u0010\u001c\u001a\u00020\u00008\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001c\u0010\u001a\"\u0014\u0010\u001d\u001a\u00020\u00008\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001d\u0010\u001a\"\u0014\u0010\u001e\u001a\u00020\u00008\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001e\u0010\u001a\"\u0014\u0010\u001f\u001a\u00020\u00008\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001f\u0010\u001a\"\u0014\u0010 \u001a\u00020\u00008\u0006X\u0086T¢\u0006\u0006\n\u0004\b \u0010\u001a\"\u0014\u0010!\u001a\u00020\u00008\u0006X\u0086T¢\u0006\u0006\n\u0004\b!\u0010\u001a¨\u0006\""}, d2 = {"", "verifyAgeString", "(Ljava/lang/String;)Ljava/lang/String;", "ensureFacilityIdFormatThemePark", "entityType", "entityId", "suffix", "separator", "appendWithSeparator", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "ensureColorFormat", "removeSpaces", "", "", "replacements", "getThemedString", "(Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "openingToken", "closingToken", "(Ljava/lang/String;Ljava/util/Map;Lcom/disney/wdpro/analytics/o;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "onboardingActivityType", "getRACardType", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "STRING_ZERO", "Ljava/lang/String;", "STRING_ONE", "STRING_TRUE", "STRING_FALSE", "OPENING_TOKEN", "CLOSING_TOKEN", "LEFT_BRACE", "RIGHT_BRACE", "recommender-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@JvmName(name = "StringUtils")
@SourceDebugExtension({"SMAP\nStringExtension.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StringExtension.kt\ncom/disney/wdpro/recommender/core/utils/StringUtils\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,99:1\n216#2,2:100\n216#2,2:102\n*S KotlinDebug\n*F\n+ 1 StringExtension.kt\ncom/disney/wdpro/recommender/core/utils/StringUtils\n*L\n66#1:100,2\n81#1:102,2\n*E\n"})
public final class StringUtils {

    @NotNull
    public static final String CLOSING_TOKEN = "]";

    @NotNull
    public static final String LEFT_BRACE = "{";

    @NotNull
    public static final String OPENING_TOKEN = "[";

    @NotNull
    public static final String RIGHT_BRACE = "}";

    @NotNull
    public static final String STRING_FALSE = "false";

    @NotNull
    public static final String STRING_ONE = "1";

    @NotNull
    public static final String STRING_TRUE = "true";

    @NotNull
    public static final String STRING_ZERO = "0";

    @NotNull
    public static final String appendWithSeparator(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(str2, "suffix");
        Intrinsics.checkNotNullParameter(str3, "separator");
        if (StringsKt.isBlank(str)) {
            str3 = "";
        }
        return StringExtensionsKt.appendIfNotPresent(str, str3 + str2);
    }

    public static /* synthetic */ String appendWithSeparator$default(String str, String str2, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str3 = RecommenderConstants.COMMA;
        }
        return appendWithSeparator(str, str2, str3);
    }

    @NotNull
    public static final String ensureColorFormat(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (StringsKt.startsWith$default(str, RecommenderConstants.HASH_TAG, false, 2, (Object) null)) {
            return str;
        }
        return RecommenderConstants.HASH_TAG + str;
    }

    @NotNull
    public static final String ensureFacilityIdFormatThemePark(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (str.length() <= 0 || StringsKt.endsWith$default(str, RecommenderConstants.THEME_PARK_FACILITY_SUFFIX, false, 2, (Object) null)) {
            return str;
        }
        return str + RecommenderConstants.THEME_PARK_FACILITY_SUFFIX;
    }

    @NotNull
    public static final String entityId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return StringsKt.substringBefore$default(str, ";entityType=", (String) null, 2, (Object) null);
    }

    @NotNull
    public static final String entityType(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return StringsKt.substringAfter$default(str, ";entityType=", (String) null, 2, (Object) null);
    }

    @NotNull
    public static final String getRACardType(@NotNull String str, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (str2 == null || str2.length() == 0) {
            return str;
        }
        return str + RecommenderConstants.POINT + str2;
    }

    @NotNull
    public static final String getThemedString(@NotNull String str, @NotNull Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(map, "replacements");
        String strReplace$default = str;
        for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
            strReplace$default = StringsKt.replace$default(strReplace$default, "[" + ((Object) entry.getKey()) + "]", entry.getValue().toString(), false, 4, (Object) null);
        }
        return strReplace$default;
    }

    public static /* synthetic */ String getThemedString$default(String str, Map map, o oVar, String str2, String str3, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = "[";
        }
        if ((i & 8) != 0) {
            str3 = "]";
        }
        return getThemedString(str, map, oVar, str2, str3);
    }

    @NotNull
    public static final String removeSpaces(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return StringsKt.replace$default(str, RecommenderConstants.SPACE, "", false, 4, (Object) null);
    }

    @NotNull
    public static final String verifyAgeString(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return StringsKt.isBlank(str) ? STRING_ZERO : str;
    }

    @NotNull
    public static final String getThemedString(@NotNull String str, @NotNull Map<String, ? extends Object> map, @NotNull o oVar, @NotNull String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(map, "replacements");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(str2, "openingToken");
        Intrinsics.checkNotNullParameter(str3, "closingToken");
        try {
            String strReplace$default = str;
            for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                strReplace$default = StringsKt.replace$default(strReplace$default, str2 + ((Object) entry.getKey()) + str3, String.valueOf(entry.getValue()), false, 4, (Object) null);
            }
            return strReplace$default;
        } catch (Exception e) {
            oVar.recordHandledException(e);
            return "";
        }
    }
}
