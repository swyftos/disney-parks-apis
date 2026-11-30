package com.disney.wdpro.ma.das.services.format;

import android.content.Context;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.support.time.DateTimeFormatterPatterns;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB!\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001d\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001fR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010$\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lcom/disney/wdpro/ma/das/services/format/DasDisplayDateTimeFormatter;", _UrlKt.FRAGMENT_ENCODE_SET, "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/i18n/a;", "disneyLocale", "Lcom/disney/wdpro/ma/das/services/format/DasHourMinutePatternProvider;", "hourMinutePatterns", "<init>", "(Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/commons/i18n/a;Lcom/disney/wdpro/ma/das/services/format/DasHourMinutePatternProvider;)V", "Landroid/content/Context;", "context", "(Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/commons/i18n/a;Landroid/content/Context;)V", "Ljava/text/DateFormat;", "shortTimeFormat", "()Ljava/text/DateFormat;", "mediumDateFormat", "Ljava/time/LocalDateTime;", "localDateTime", "Ljava/util/Date;", "toDate", "(Ljava/time/LocalDateTime;)Ljava/util/Date;", _UrlKt.FRAGMENT_ENCODE_SET, "formatTime", "(Ljava/time/LocalDateTime;)Ljava/lang/String;", "Ljava/time/LocalDate;", "localDate", "formatDate", "(Ljava/time/LocalDate;)Ljava/lang/String;", "formatValidOnDate", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/ma/das/services/format/DasHourMinutePatternProvider;", "Ljava/util/Locale;", "displayLocale", "Ljava/util/Locale;", _UrlKt.FRAGMENT_ENCODE_SET, "isEnglish", "Z", "ma-das-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DasDisplayDateTimeFormatter {

    @NotNull
    private final Locale displayLocale;

    @NotNull
    private final DasHourMinutePatternProvider hourMinutePatterns;
    private final boolean isEnglish;

    @NotNull
    private final x time;

    public DasDisplayDateTimeFormatter(@NotNull x xVar, @NotNull com.disney.wdpro.commons.i18n.a aVar, @NotNull DasHourMinutePatternProvider dasHourMinutePatternProvider) {
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(aVar, "disneyLocale");
        Intrinsics.checkNotNullParameter(dasHourMinutePatternProvider, "hourMinutePatterns");
        this.time = xVar;
        this.hourMinutePatterns = dasHourMinutePatternProvider;
        Locale displayLocale$default = DisneyLocaleDisplayLocaleKt.toDisplayLocale$default(aVar, null, 1, null);
        this.displayLocale = displayLocale$default;
        this.isEnglish = Intrinsics.areEqual(displayLocale$default.getLanguage(), Locale.ENGLISH.getLanguage());
    }

    private final DateFormat mediumDateFormat() {
        DateFormat dateInstance = DateFormat.getDateInstance(2, this.displayLocale);
        dateInstance.setTimeZone(this.time.F());
        Intrinsics.checkNotNullExpressionValue(dateInstance, "apply(...)");
        return dateInstance;
    }

    private final DateFormat shortTimeFormat() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(this.hourMinutePatterns.hourMinutePattern(this.displayLocale), this.displayLocale);
        simpleDateFormat.setTimeZone(this.time.F());
        return simpleDateFormat;
    }

    private final Date toDate(LocalDateTime localDateTime) {
        Date dateFrom = Date.from(localDateTime.atZone(this.time.F().toZoneId()).toInstant());
        Intrinsics.checkNotNullExpressionValue(dateFrom, "from(...)");
        return dateFrom;
    }

    @NotNull
    public final String formatDate(@NotNull LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "localDate");
        if (this.isEnglish) {
            String str = localDate.format(DateTimeFormatterPatterns.INSTANCE.getMonthLongDayYearPattern());
            Intrinsics.checkNotNull(str);
            return str;
        }
        DateFormat dateFormatMediumDateFormat = mediumDateFormat();
        LocalDateTime localDateTimeAtStartOfDay = localDate.atStartOfDay();
        Intrinsics.checkNotNullExpressionValue(localDateTimeAtStartOfDay, "atStartOfDay(...)");
        String str2 = dateFormatMediumDateFormat.format(toDate(localDateTimeAtStartOfDay));
        Intrinsics.checkNotNull(str2);
        return str2;
    }

    @NotNull
    public final String formatTime(@NotNull LocalDateTime localDateTime) {
        Intrinsics.checkNotNullParameter(localDateTime, "localDateTime");
        String str = shortTimeFormat().format(toDate(localDateTime));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @NotNull
    public final String formatValidOnDate(@NotNull LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "localDate");
        if (!this.isEnglish) {
            return formatDate(localDate);
        }
        String str = localDate.format(DateTimeFormatter.ofPattern("d MMM yyyy", this.displayLocale));
        Intrinsics.checkNotNull(str);
        return str;
    }

    public /* synthetic */ DasDisplayDateTimeFormatter(x xVar, com.disney.wdpro.commons.i18n.a aVar, DasHourMinutePatternProvider dasHourMinutePatternProvider, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(xVar, aVar, (i & 4) != 0 ? LocaleHourCycleHourMinutePatterns.INSTANCE : dasHourMinutePatternProvider);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Inject
    public DasDisplayDateTimeFormatter(@NotNull x xVar, @NotNull com.disney.wdpro.commons.i18n.a aVar, @NotNull Context context) {
        this(xVar, aVar, new DeviceClockHourMinutePatterns(context));
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(aVar, "disneyLocale");
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
