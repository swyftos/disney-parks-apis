package com.disney.wdpro.fnb.commons.util;

import android.location.Location;
import android.text.Html;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.UnderlineSpan;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.fnb.commons.geolocation.model.Coordinates;
import com.disney.wdpro.friendsservices.utils.Constants;
import java.text.Normalizer;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.text.CharsKt;
import p000kotlin.text.Regex;
import p000kotlin.text.RegexOption;
import p000kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a\u0013\u0010\u0001\u001a\u00020\u0000*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0011\u0010\u0003\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0002\u001a\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0000*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0004\u0010\u0002\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a!\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\b*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u0015\u0010\r\u001a\u0004\u0018\u00010\f*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u0013\u0010\u000f\u001a\u00020\u0000*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u000f\u0010\u0002\u001a\u001b\u0010\u0012\u001a\u00020\u0011*\u0004\u0018\u00010\u00002\u0006\u0010\u0010\u001a\u00020\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0013\u0010\u0015\u001a\u00020\u0014*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0015\u0010\u0018\u001a\u0004\u0018\u00010\u0017*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a%\u0010\u001e\u001a\u00020\u001d*\u0004\u0018\u00010\u00002\u0006\u0010\u001a\u001a\u00020\u00112\b\b\u0002\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u0013\u0010 \u001a\u00020\u001d*\u0004\u0018\u00010\u0000¢\u0006\u0004\b \u0010!\u001a!\u0010$\u001a\u00020\u0000*\u0004\u0018\u00010\u00002\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00000\"¢\u0006\u0004\b$\u0010%\u001a\u0013\u0010&\u001a\u00020\u001b*\u0004\u0018\u00010\u0000¢\u0006\u0004\b&\u0010'\u001a\u0011\u0010(\u001a\u00020\u0005*\u00020\u0000¢\u0006\u0004\b(\u0010\u0007\"\u0014\u0010)\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b)\u0010*\"\u0014\u0010+\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b+\u0010*\"\u0014\u0010,\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b,\u0010*¨\u0006-"}, d2 = {"", "e", "(Ljava/lang/String;)Ljava/lang/String;", "j", "c", "Landroid/text/Spanned;", "l", "(Ljava/lang/String;)Landroid/text/Spanned;", "Lkotlin/Pair;", "", "k", "(Ljava/lang/String;)Lkotlin/Pair;", "Lcom/disney/wdpro/fnb/commons/geolocation/model/Coordinates;", "h", "(Ljava/lang/String;)Lcom/disney/wdpro/fnb/commons/geolocation/model/Coordinates;", "i", "default", "", "n", "(Ljava/lang/String;Ljava/lang/String;)I", "Lcom/disney/wdpro/facility/model/Facility$FacilityDataType;", "d", "(Ljava/lang/String;)Lcom/disney/wdpro/facility/model/Facility$FacilityDataType;", "Landroid/location/Location;", "a", "(Ljava/lang/String;)Landroid/location/Location;", "size", "", "underline", "Landroid/text/SpannableString;", "b", "(Ljava/lang/String;IZ)Landroid/text/SpannableString;", "o", "(Ljava/lang/String;)Landroid/text/SpannableString;", "Lkotlin/Function0;", "defaultValue", "f", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Ljava/lang/String;", "g", "(Ljava/lang/String;)Z", "m", "REGEX_IN_COMBINING_DIACRITICAL_MARKS", "Ljava/lang/String;", "EMPTY_SPACE", "GIF_EXT", "android-fnb-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@JvmName(name = "StringUtils")
@SourceDebugExtension({"SMAP\nStringExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StringExt.kt\ncom/disney/wdpro/fnb/commons/util/StringUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,195:1\n1#2:196\n*E\n"})
public final class y {

    @NotNull
    private static final String EMPTY_SPACE = "";

    @NotNull
    private static final String GIF_EXT = ".gif";

    @NotNull
    private static final String REGEX_IN_COMBINING_DIACRITICAL_MARKS = "[\\p{InCombiningDiacriticalMarks}]";

    @Nullable
    public static final Location a(@Nullable String str) {
        Pair<Double, Double> pairK = k(str);
        if (pairK == null) {
            return null;
        }
        Location location = new Location("gps");
        location.setLatitude(((Number) pairK.getFirst()).doubleValue());
        location.setLongitude(((Number) pairK.getSecond()).doubleValue());
        return location;
    }

    @NotNull
    public static final SpannableString b(@Nullable String str, int i, boolean z) {
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new AbsoluteSizeSpan(i, true), 0, spannableString.length(), 18);
        if (!z) {
            return spannableString;
        }
        SpannableString spannableString2 = new SpannableString(spannableString);
        spannableString2.setSpan(new UnderlineSpan(), 0, spannableString2.length(), 18);
        return spannableString2;
    }

    @Nullable
    public static final String c(@Nullable String str) {
        String strValueOf;
        if (str == null) {
            return null;
        }
        if (str.length() <= 0) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        char cCharAt = str.charAt(0);
        if (Character.isLowerCase(cCharAt)) {
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            strValueOf = CharsKt.titlecase(cCharAt, locale);
        } else {
            strValueOf = String.valueOf(cCharAt);
        }
        sb.append((Object) strValueOf);
        String strSubstring = str.substring(1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        sb.append(strSubstring);
        return sb.toString();
    }

    @NotNull
    public static final Facility.FacilityDataType d(@Nullable String str) {
        Facility.FacilityDataType facilityDataType = null;
        List listSplit$default = str != null ? StringsKt.split$default((CharSequence) str, new String[]{"="}, false, 0, 6, (Object) null) : null;
        List list = listSplit$default;
        if (list == null || list.isEmpty() || listSplit$default.size() < 2) {
            return Facility.FacilityDataType.UNKNOWN;
        }
        for (Facility.FacilityDataType facilityDataType2 : Facility.FacilityDataType.values()) {
            if (Intrinsics.areEqual(facilityDataType2.getType(), listSplit$default.get(1))) {
                facilityDataType = facilityDataType2;
                break;
            }
        }
        return facilityDataType == null ? Facility.FacilityDataType.UNKNOWN : facilityDataType;
    }

    @NotNull
    public static final String e(@Nullable String str) {
        List listSplit$default;
        String str2 = (str == null || (listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{Constants.SEMICOLON_STRING}, false, 0, 6, (Object) null)) == null) ? null : (String) CollectionsKt.firstOrNull(listSplit$default);
        return str2 == null ? "" : str2;
    }

    @NotNull
    public static final String f(@Nullable String str, @NotNull Function0<String> function0) {
        Intrinsics.checkNotNullParameter(function0, "defaultValue");
        return (str == null || StringsKt.isBlank(str)) ? (String) function0.invoke() : str;
    }

    public static final boolean g(@Nullable String str) {
        return (str == null || StringsKt.isBlank(str) || str == null || !StringsKt.contains$default((CharSequence) str, (CharSequence) GIF_EXT, false, 2, (Object) null)) ? false : true;
    }

    @Nullable
    public static final Coordinates h(@Nullable String str) {
        Pair<Double, Double> pairK = k(str);
        if (pairK != null) {
            return new Coordinates(((Number) pairK.getFirst()).doubleValue(), ((Number) pairK.getSecond()).doubleValue());
        }
        return null;
    }

    @NotNull
    public static final String i(@Nullable String str) {
        if (str != null) {
            Regex regex = new Regex(REGEX_IN_COMBINING_DIACRITICAL_MARKS, RegexOption.IGNORE_CASE);
            String strNormalize = Normalizer.normalize(str, Normalizer.Form.NFD);
            Intrinsics.checkNotNullExpressionValue(strNormalize, "normalize(...)");
            String strReplace = regex.replace(strNormalize, "");
            if (strReplace != null) {
                return strReplace;
            }
        }
        return "";
    }

    @NotNull
    public static final String j(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return StringsKt.replace$default(str, com.disney.wdpro.family_and_friends_ui.util.Constants.WHITE_SPACE_STRING, "", false, 4, (Object) null);
    }

    @Nullable
    public static final Pair<Double, Double> k(@Nullable String str) {
        Pair<Double, Double> pair;
        if (str == null) {
            return null;
        }
        List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{","}, false, 0, 6, (Object) null);
        try {
            pair = !listSplit$default.isEmpty() ? new Pair<>(Double.valueOf(Double.parseDouble((String) listSplit$default.get(0))), Double.valueOf(Double.parseDouble((String) listSplit$default.get(1)))) : null;
        } catch (IndexOutOfBoundsException | NumberFormatException unused) {
        }
        if (pair == null) {
            return null;
        }
        return pair;
    }

    @NotNull
    public static final Spanned l(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Spanned spannedFromHtml = Html.fromHtml(str, 0);
        Intrinsics.checkNotNullExpressionValue(spannedFromHtml, "fromHtml(...)");
        CharSequence charSequenceTrim = StringsKt.trim(spannedFromHtml);
        Intrinsics.checkNotNull(charSequenceTrim, "null cannot be cast to non-null type android.text.Spanned");
        return (Spanned) charSequenceTrim;
    }

    @NotNull
    public static final Spanned m(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            Spanned spannedFromHtml = Html.fromHtml(str, 63);
            Intrinsics.checkNotNull(spannedFromHtml);
            return spannedFromHtml;
        } catch (Exception unused) {
            return new SpannableString(str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:6:0x000f  */
    public static final int n(@Nullable String str, @NotNull String str2) {
        long j;
        Intrinsics.checkNotNullParameter(str2, "default");
        if (str != null) {
            try {
                try {
                    if (str.length() == 0) {
                        str = str2;
                    }
                    j = Long.parseLong(str, 16);
                } catch (Exception unused) {
                    j = 0;
                }
            } catch (Exception unused2) {
                j = Long.parseLong(str2, 16);
            }
        } else {
            str = str2;
            j = Long.parseLong(str, 16);
        }
        return (int) j;
    }

    @NotNull
    public static final SpannableString o(@Nullable String str) {
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new UnderlineSpan(), 0, spannableString.length(), 18);
        return spannableString;
    }
}
