package com.disney.wdpro.service.util;

import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.service.business.APIConstants;
import java.text.FieldPosition;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\b\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0007J\u0014\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\u0005H\u0007J\u0014\u0010\r\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0007J\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u0005J\u001f\u0010\u0010\u001a\u0004\u0018\u00010\u00052\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0012H\u0007¢\u0006\u0002\u0010\u0013R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/service/util/StringUtils;", "", "<init>", "()V", "UNITED_KINGDOM_CODE", "", "GREAT_BRITAIN_CODE", "DATE_FORMAT", "formatDate", APIConstants.UrlParams.DATE, "Ljava/util/Date;", "parseDate", "dateString", "formatDate2", "getCalendarFromStringDate", "Ljava/util/Calendar;", "arrayToCSV", "input", "", "([Ljava/lang/String;)Ljava/lang/String;", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStringUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StringUtils.kt\ncom/disney/wdpro/service/util/StringUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,111:1\n1#2:112\n*E\n"})
public final class StringUtils {

    @NotNull
    private static final String DATE_FORMAT = "yyyy-MM-dd";

    @NotNull
    public static final String GREAT_BRITAIN_CODE = "GB";

    @NotNull
    public static final StringUtils INSTANCE = new StringUtils();

    @NotNull
    public static final String UNITED_KINGDOM_CODE = "UK";

    private StringUtils() {
    }

    @JvmStatic
    @Nullable
    public static final String arrayToCSV(@Nullable String[] input) {
        if (input == null || input.length == 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (String str : input) {
            sb.append(str);
            sb.append(",");
        }
        return sb.deleteCharAt(sb.length() - 1).toString();
    }

    @JvmStatic
    @NotNull
    public static final String formatDate(@Nullable Date date) {
        final Locale locale = Locale.getDefault();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(locale) { // from class: com.disney.wdpro.service.util.StringUtils$formatDate$dateFormat$1
            @Override // java.text.SimpleDateFormat, java.text.DateFormat
            public StringBuffer format(Date date2, StringBuffer toAppendTo, FieldPosition pos) {
                Intrinsics.checkNotNullParameter(date2, APIConstants.UrlParams.DATE);
                Intrinsics.checkNotNullParameter(toAppendTo, "toAppendTo");
                Intrinsics.checkNotNullParameter(pos, "pos");
                StringBuffer stringBuffer = super.format(date2, toAppendTo, pos);
                StringBuffer stringBufferInsert = stringBuffer.insert(stringBuffer.length() - 2, ScanAndGoConstantsKt.COLON_CHAR);
                Intrinsics.checkNotNullExpressionValue(stringBufferInsert, "insert(...)");
                return stringBufferInsert;
            }
        };
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("EST"));
        String str = simpleDateFormat.format(date);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @JvmStatic
    @Nullable
    public static final String formatDate2(@Nullable Date date) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("EST"));
        if (date != null) {
            return simpleDateFormat.format(date);
        }
        return null;
    }

    @JvmStatic
    @Nullable
    public static final Date parseDate(@Nullable String dateString) {
        try {
            return new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US).parse(dateString);
        } catch (ParseException unused) {
            return null;
        }
    }

    @Nullable
    public final Calendar getCalendarFromStringDate(@Nullable String dateString) {
        if (dateString != null && dateString.length() != 0) {
            Calendar calendar = Calendar.getInstance();
            try {
                calendar.setTimeInMillis(new SimpleDateFormat("yyyy-MM-dd", Locale.US).parse(dateString).getTime());
                return calendar;
            } catch (ParseException unused) {
            }
        }
        return null;
    }
}
