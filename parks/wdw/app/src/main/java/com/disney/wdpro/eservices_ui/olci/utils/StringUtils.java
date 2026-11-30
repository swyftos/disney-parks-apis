package com.disney.wdpro.eservices_ui.olci.utils;

import com.disney.wdpro.eservices_ui.resort.self_encode.utils.SelfEncodeAnalyticsUtils;
import java.text.SimpleDateFormat;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005H\u0007J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005J\u0016\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0005J\f\u0010\u0019\u001a\u0004\u0018\u00010\u0005*\u00020\u0005J\n\u0010\u001a\u001a\u00020\u0005*\u00020\u001bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/utils/StringUtils;", "", "<init>", "()V", "INCOMPLETE_FOUR", "", "INCOMPLETE_THREE", "INCOMPLETE_FOUR_PM", "INCOMPLETE_THREE_PM", "ROUND_FOUR", "ROUND_THREE", "AFTER_MIDNIGHT_HOUR", "AFTER_MIDNIGHT_HOUR_AM", "AFTER_MIDNIGHT", "WILD_CARD_STRING", "TIME_PARSER", "Ljava/text/SimpleDateFormat;", "TIME_FORMATTER", "decapitalizeArrivalTimeString", "arrival", "arrivalTimeLabel", "time", "formatStaticString", "staticText", "value", "toUSPhoneNumber", "toEnglishWord", "", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class StringUtils {
    public static final int $stable;

    @NotNull
    private static final String AFTER_MIDNIGHT = "After Midnight";

    @NotNull
    private static final String AFTER_MIDNIGHT_HOUR = "23:59:00";

    @NotNull
    private static final String AFTER_MIDNIGHT_HOUR_AM = "11:59 AM";

    @NotNull
    private static final String INCOMPLETE_FOUR = "15:59:00";

    @NotNull
    private static final String INCOMPLETE_FOUR_PM = "3:59 PM";

    @NotNull
    private static final String INCOMPLETE_THREE = "14:59:00";

    @NotNull
    private static final String INCOMPLETE_THREE_PM = "2:59 PM";

    @NotNull
    public static final StringUtils INSTANCE = new StringUtils();

    @NotNull
    private static final String ROUND_FOUR = "Before 4:00 PM";

    @NotNull
    private static final String ROUND_THREE = "Before 3:00 PM";

    @NotNull
    private static final SimpleDateFormat TIME_FORMATTER;

    @NotNull
    private static final SimpleDateFormat TIME_PARSER;

    @NotNull
    private static final String WILD_CARD_STRING = "%@";

    static {
        Locale locale = Locale.US;
        TIME_PARSER = new SimpleDateFormat("HH:mm:ss", locale);
        TIME_FORMATTER = new SimpleDateFormat("hh:mm a", locale);
        $stable = 8;
    }

    private StringUtils() {
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    @JvmStatic
    @NotNull
    public static final String decapitalizeArrivalTimeString(@Nullable String arrival) {
        String lowerCase;
        String strSubstring = null;
        if (arrival != null) {
            String strSubstring2 = arrival.substring(0, arrival.length() - 2);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            if (strSubstring2 != null) {
                lowerCase = strSubstring2.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
        } else {
            lowerCase = null;
        }
        if (arrival != null) {
            strSubstring = arrival.substring(arrival.length() - 2, arrival.length());
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        }
        return lowerCase + strSubstring;
    }

    @Nullable
    public final String arrivalTimeLabel(@Nullable String time) {
        if (time == null) {
            return null;
        }
        if (time.contentEquals(INCOMPLETE_FOUR) || time.contentEquals(INCOMPLETE_FOUR_PM)) {
            return ROUND_FOUR;
        }
        if (time.contentEquals(AFTER_MIDNIGHT_HOUR) || time.contentEquals(AFTER_MIDNIGHT_HOUR_AM)) {
            return AFTER_MIDNIGHT;
        }
        if (time.contentEquals(INCOMPLETE_THREE) || time.contentEquals(INCOMPLETE_THREE_PM)) {
            return ROUND_THREE;
        }
        if (!StringsKt.contains(time, "AM", true) && !StringsKt.contains(time, "PM", true)) {
            try {
                return TIME_FORMATTER.format(TIME_PARSER.parse(time));
            } catch (Exception unused) {
            }
        }
        return time;
    }

    @NotNull
    public final String formatStaticString(@NotNull String staticText, @NotNull String value) {
        Intrinsics.checkNotNullParameter(staticText, "staticText");
        Intrinsics.checkNotNullParameter(value, "value");
        return StringsKt.replace$default(staticText, WILD_CARD_STRING, value, false, 4, (Object) null);
    }

    @NotNull
    public final String toEnglishWord(int i) {
        if (i != 1) {
            return i != 2 ? String.valueOf(i) : "Two";
        }
        return "One";
    }

    @Nullable
    public final String toUSPhoneNumber(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        MatchResult matchResultFind$default = Regex.find$default(new Regex("^(\\d{3})(\\d{3})(\\d{4})$"), new Regex("\\D").replace(str, ""), 0, 2, (Object) null);
        if (matchResultFind$default == null) {
            return null;
        }
        MatchResult.Destructured destructured = matchResultFind$default.getDestructured();
        return "(" + ((String) destructured.getMatch().getGroupValues().get(1)) + ") " + ((String) destructured.getMatch().getGroupValues().get(2)) + SelfEncodeAnalyticsUtils.DEFAULT_EMPTY_VALUE + ((String) destructured.getMatch().getGroupValues().get(3));
    }
}
