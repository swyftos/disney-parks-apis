package com.salesforce.android.smi.network.data.domain.prechat.termsAndConditions;

import android.text.SpannableString;
import android.text.style.URLSpan;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x4.f;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\f\u0010\t\u001a\u0004\u0018\u00010\n*\u00020\u000b\u001a(\u0010\f\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000e0\r2\u0006\u0010\u000f\u001a\u00020\u0004H\u0007\u001a(\u0010\u0010\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000e0\r2\u0006\u0010\u000f\u001a\u00020\u0004H\u0007\u001a2\u0010\u0011\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u00042\u001e\u0010\u0012\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000e0\rH\u0007\"\u0016\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"logger", "Ljava/util/logging/Logger;", "kotlin.jvm.PlatformType", "TERMS_AND_CONDITIONS_REGEX", "", "TERMS_AND_CONDITIONS_KEY_DELIMITER_START", "TERMS_AND_CONDITIONS_KEY_DELIMITER_END", "TERMS_AND_CONDITIONS_URL_DELIMITER_START", "TERMS_AND_CONDITIONS_URL_DELIMITER_END", "createSpannableString", "Landroid/text/SpannableString;", "Lcom/salesforce/android/smi/network/data/domain/prechat/termsAndConditions/TermsAndConditions;", "parseTermsAndConditions", "", "Lkotlin/Pair;", "label", "parseUrlsOnly", "parseFormattedLabel", "map", "data_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTermsAndConditionsUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TermsAndConditionsUtil.kt\ncom/salesforce/android/smi/network/data/domain/prechat/termsAndConditions/TermsAndConditionsUtilKt\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,107:1\n216#2,2:108\n*S KotlinDebug\n*F\n+ 1 TermsAndConditionsUtil.kt\ncom/salesforce/android/smi/network/data/domain/prechat/termsAndConditions/TermsAndConditionsUtilKt\n*L\n102#1:108,2\n*E\n"})
public final class TermsAndConditionsUtilKt {

    @NotNull
    private static final String TERMS_AND_CONDITIONS_KEY_DELIMITER_END = "]";

    @NotNull
    private static final String TERMS_AND_CONDITIONS_KEY_DELIMITER_START = "[";

    @NotNull
    private static final String TERMS_AND_CONDITIONS_REGEX = "\\[(.*?)\\]\\((.*?)\\)";

    @NotNull
    private static final String TERMS_AND_CONDITIONS_URL_DELIMITER_END = ")";

    @NotNull
    private static final String TERMS_AND_CONDITIONS_URL_DELIMITER_START = "(";
    private static final Logger logger = Logger.getLogger("TermsAndConditionsUtil");

    @Nullable
    public static final SpannableString createSpannableString(@NotNull TermsAndConditions termsAndConditions) {
        Intrinsics.checkNotNullParameter(termsAndConditions, "<this>");
        String label = termsAndConditions.getLabel();
        if (label == null) {
            return null;
        }
        Map<String, Pair<String, String>> termsAndConditions2 = parseTermsAndConditions(label);
        String formattedLabel = parseFormattedLabel(label, termsAndConditions2);
        Map mapPlus = MapsKt.plus(termsAndConditions2, parseUrlsOnly(formattedLabel));
        SpannableString spannableString = new SpannableString(formattedLabel);
        for (Pair pair : mapPlus.values()) {
            final String str = (String) pair.getSecond();
            URLSpan uRLSpan = new URLSpan(str) { // from class: com.salesforce.android.smi.network.data.domain.prechat.termsAndConditions.TermsAndConditionsUtilKt$createSpannableString$1$urlSpan$1
            };
            int iIndexOf$default = StringsKt.indexOf$default(formattedLabel, (String) pair.getFirst(), 0, false, 6, (Object) null);
            if (iIndexOf$default != -1) {
                spannableString.setSpan(uRLSpan, iIndexOf$default, ((String) pair.getFirst()).length() + iIndexOf$default, 33);
            }
        }
        return spannableString;
    }

    @NotNull
    public static final String parseFormattedLabel(@Nullable String str, @NotNull Map<String, Pair<String, String>> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        if (str == null) {
            str = "";
        }
        String strReplace$default = str;
        for (Map.Entry<String, Pair<String, String>> entry : map.entrySet()) {
            strReplace$default = StringsKt.replace$default(strReplace$default, entry.getKey(), (String) entry.getValue().getFirst(), false, 4, (Object) null);
        }
        return strReplace$default;
    }

    @NotNull
    public static final Map<String, Pair<String, String>> parseTermsAndConditions(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "label");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            Matcher matcher = Pattern.compile(TERMS_AND_CONDITIONS_REGEX).matcher(str);
            while (matcher.find()) {
                String strGroup = matcher.group();
                Intrinsics.checkNotNullExpressionValue(strGroup, "group(...)");
                String string = StringsKt.trim(StringsKt.substringBefore$default(StringsKt.substringAfter$default(strGroup, TERMS_AND_CONDITIONS_URL_DELIMITER_START, (String) null, 2, (Object) null), TERMS_AND_CONDITIONS_URL_DELIMITER_END, (String) null, 2, (Object) null)).toString();
                if (f.c.matcher(string).matches()) {
                    String strGroup2 = matcher.group();
                    String strGroup3 = matcher.group();
                    Intrinsics.checkNotNullExpressionValue(strGroup3, "group(...)");
                    linkedHashMap.put(strGroup2, new Pair(StringsKt.substringBefore$default(StringsKt.substringAfter$default(strGroup3, TERMS_AND_CONDITIONS_KEY_DELIMITER_START, (String) null, 2, (Object) null), TERMS_AND_CONDITIONS_KEY_DELIMITER_END, (String) null, 2, (Object) null), string));
                }
            }
            return linkedHashMap;
        } catch (Exception unused) {
            logger.log(Level.WARNING, "Error parsing terms and conditions from label: " + str + ".");
            return linkedHashMap;
        }
    }

    @NotNull
    public static final Map<String, Pair<String, String>> parseUrlsOnly(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "label");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            Matcher matcher = f.c.matcher(str);
            while (matcher.find()) {
                linkedHashMap.put(matcher.group(), new Pair(matcher.group(), matcher.group()));
            }
            return linkedHashMap;
        } catch (Exception unused) {
            logger.log(Level.WARNING, "Error parsing web url from label: " + str + ".");
            return linkedHashMap;
        }
    }
}
