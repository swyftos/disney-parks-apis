package com.disney.wdpro.eservices_ui.commons.utils;

import android.content.Context;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.eservices_ui.commons.R;
import com.disney.wdpro.eservices_ui.commons.dto.Constants;
import com.disney.wdpro.eservices_ui.commons.localization.GlueTextUtilKt;
import com.disney.wdpro.service.model.resort.ResortItem;
import java.io.IOException;
import java.io.Serializable;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import t4.g;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b$\b\u0017\u0018\u0000 p2\u00020\u0001:\u0001pB\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0012¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0012¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0011\u001a\u00020\u00102\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0012¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0013\u001a\u0004\u0018\u00010\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0012¢\u0006\u0004\b\u0013\u0010\u000fJ\u0017\u0010\u0014\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u000fJ\u001b\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0015\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000e\u0010\u0016J\u001b\u0010\u0018\u001a\u0004\u0018\u00010\r2\b\u0010\u0017\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010\u001a\u001a\u0004\u0018\u00010\r2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ%\u0010\u001c\u001a\u0004\u0018\u00010\r2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u001c\u0010\u001bJ\u001b\u0010\u001d\u001a\u0004\u0018\u00010\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u001d\u0010\u0019J\u001b\u0010\u001e\u001a\u0004\u0018\u00010\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u001e\u0010\u0019J\u001f\u0010!\u001a\u0004\u0018\u00010\r2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u000b0\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u001b\u0010#\u001a\u0004\u0018\u00010\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b#\u0010\u000fJ#\u0010'\u001a\u00020&2\b\u0010$\u001a\u0004\u0018\u00010\u000b2\b\u0010%\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b'\u0010(J\u0019\u0010*\u001a\u00020&2\b\u0010)\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b*\u0010+J\u0019\u0010*\u001a\u00020&2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b*\u0010,J\u0019\u0010-\u001a\u00020&2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b-\u0010,J\u0019\u00100\u001a\u00020/2\b\u0010.\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b0\u00101J\u0019\u00102\u001a\u00020/2\b\u0010.\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b2\u00101J\u0019\u00104\u001a\u00020&2\b\u00103\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b4\u0010,J\u001b\u00105\u001a\u0004\u0018\u00010\r2\b\u0010\u0017\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b5\u0010\u0019J#\u00108\u001a\u00020/2\b\u00106\u001a\u0004\u0018\u00010\u000b2\b\u00107\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b8\u00109J\u0017\u0010<\u001a\u00020/2\u0006\u0010;\u001a\u00020:H\u0016¢\u0006\u0004\b<\u0010=J\u0019\u0010?\u001a\u00020/2\b\u0010>\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b?\u00101J\u0017\u0010?\u001a\u00020/2\u0006\u0010@\u001a\u00020:H\u0016¢\u0006\u0004\b?\u0010=J\u0017\u0010A\u001a\u00020/2\u0006\u0010@\u001a\u00020:H\u0016¢\u0006\u0004\bA\u0010=J\u0017\u0010C\u001a\u00020/2\u0006\u0010B\u001a\u00020\u0010H\u0016¢\u0006\u0004\bC\u0010DJ\u0019\u0010E\u001a\u00020/2\b\u0010@\u001a\u0004\u0018\u00010:H\u0016¢\u0006\u0004\bE\u0010=J!\u0010H\u001a\u00020/2\u0006\u0010F\u001a\u00020\u000b2\b\u0010G\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\bH\u00109J\u0017\u0010I\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\bI\u0010\u000fJ\u0019\u0010J\u001a\u00020\r2\b\u0010$\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\bJ\u0010\u000fJ!\u0010K\u001a\u00020\r2\u0006\u0010$\u001a\u00020\u000b2\b\u0010%\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\bK\u0010LJ\u0019\u0010N\u001a\u00020M2\b\u0010$\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\bN\u0010OJ\u0017\u0010P\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\bP\u0010\u000fJ\u0017\u0010Q\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\bQ\u0010\u000fJ\u0017\u0010R\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\bR\u0010\u000fJ\u0017\u0010S\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\bS\u0010\u000fJ\u0017\u0010T\u001a\u00020/2\u0006\u0010@\u001a\u00020:H\u0016¢\u0006\u0004\bT\u0010=J\u0019\u0010U\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\bU\u0010VJ\u0017\u0010X\u001a\u00020/2\u0006\u0010W\u001a\u00020MH\u0016¢\u0006\u0004\bX\u0010YJ\u0017\u0010Z\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020&H\u0016¢\u0006\u0004\bZ\u0010[J\u0017\u0010\\\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020&H\u0016¢\u0006\u0004\b\\\u0010[J\u0017\u0010]\u001a\u00020/2\u0006\u0010\u0005\u001a\u00020\rH\u0016¢\u0006\u0004\b]\u0010^J\u0017\u0010_\u001a\u00020/2\u0006\u0010\u0005\u001a\u00020\rH\u0016¢\u0006\u0004\b_\u0010^J\u0019\u0010a\u001a\u00020/2\b\u0010`\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\ba\u0010bJ#\u0010c\u001a\u00020/2\b\u0010>\u001a\u0004\u0018\u00010\u000b2\b\u0010%\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\bc\u00109J\u001b\u0010d\u001a\u0004\u0018\u00010\r2\b\u0010;\u001a\u0004\u0018\u00010:H\u0016¢\u0006\u0004\bd\u0010eR\u0014\u0010\u0003\u001a\u00020\u00028\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010fR\u0014\u0010\u0005\u001a\u00020\u00048\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010gR\u0014\u0010j\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bh\u0010iR\u0014\u0010m\u001a\u00020&8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bk\u0010lR\u0014\u0010o\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bn\u0010i¨\u0006q"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;", "Ljava/io/Serializable;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/commons/x;", "time", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/commons/x;)V", "Ljava/util/Locale;", "displayConfigurationLocale", "()Ljava/util/Locale;", "Ljava/util/Date;", "date", "", "getOlciFormattedDate", "(Ljava/util/Date;)Ljava/lang/String;", "Ljava/util/Calendar;", "getCalendar", "(Ljava/util/Date;)Ljava/util/Calendar;", "getDateAsString", "getFormattedDate", "formattedDate", "(Ljava/lang/String;)Ljava/util/Date;", "timeToConvert", "convertToAMPMFormat", "(Ljava/lang/String;)Ljava/lang/String;", "convertFromExpectedFormatToServerFormat", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "convertFromAmPmToServerFormat", "convertFromServerToAmPmFormat", "convertFromServerTimeToAmPmFormat", "", "list", "getOlciFormattedEarliestDate", "(Ljava/util/List;)Ljava/lang/String;", "getAnalyticsFormattedDate", "startDate", "endDate", "", "getDifferenceInDays", "(Ljava/util/Date;Ljava/util/Date;)J", "timestamp", "getDifferenceInDaysFromToday", "(Ljava/lang/Long;)J", "(Ljava/util/Date;)J", "getDifferenceInDaysToToday", "reservationEndDate", "", "isInTheLastTwoDaysOfReservation", "(Ljava/util/Date;)Z", "isInTheLastDaysOfReservation", "reservationStartDate", "daysUntil", "convertToTwentyFourHoursFormat", "startDateTime", "endDateTime", "isOnGoingReservation", "(Ljava/util/Date;Ljava/util/Date;)Z", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "resortItem", "isOnGoingReservationToLocale", "(Lcom/disney/wdpro/service/model/resort/ResortItem;)Z", "arrivalDate", "isFirstDayOfReservation", "reservation", "isFutureDayOfReservation", "keyEndDate", "isKeyExpired", "(Ljava/util/Calendar;)Z", "isExpiredReservation", "date1", "date2", "isSameDay", "getLastUpdatedFormattedDate", "calculateDaysToReservationStart", "calculateDaysLeftForReservation", "(Ljava/util/Date;Ljava/util/Date;)Ljava/lang/String;", "", "calculateBookingWindow", "(Ljava/util/Date;)I", "getTransactionFormattedDate", "getHeaderFormattedDate", "getServerFormattedDate", "getServerFormattedDateWithTimeZone", "isExpiredFolioCharges", "getDateWithZeroHours", "(Ljava/util/Date;)Ljava/util/Date;", "hour", "isCurrentTimeEqualOrLaterThan", "(I)Z", "getEndDateTimeOfReservation", "(J)Ljava/util/Date;", "getEndDateTimeAlarmOfReservation", "isLatestAvailableArrivalTime", "(Ljava/lang/String;)Z", "isEarliestAvailableArrivalTime", "scannedTime", "isLobbyCheckInValid", "(Ljava/lang/Long;)Z", "isTodayOrOnGoingReservation", "getFormattedDates", "(Lcom/disney/wdpro/service/model/resort/ResortItem;)Ljava/lang/String;", "Landroid/content/Context;", "Lcom/disney/wdpro/commons/x;", "getCurrentTimeInAMPMOlciFormat", "()Ljava/lang/String;", "currentTimeInAMPMOlciFormat", "getCurrentTimeInTimestampFormat", "()J", "currentTimeInTimestampFormat", "getLastUpdatedDate", "lastUpdatedDate", "Companion", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDateTimeUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DateTimeUtils.kt\ncom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,681:1\n37#2,2:682\n1#3:684\n*S KotlinDebug\n*F\n+ 1 DateTimeUtils.kt\ncom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils\n*L\n64#1:682,2\n*E\n"})
public class DateTimeUtils implements Serializable {

    @NotNull
    private static final String AM_PM_TIME_FORMAT = "h:mm a";

    @NotNull
    private static final String ANALYTICS_DATE_FORMAT = "MM/dd/yyyy";

    @NotNull
    private static final String ARRIVAL_DATE_FORMAT = "MMM d, yyyy h:mm a";
    private static final int CALENDAR_TWELVE_PM_HOURS = 12;
    private static final int CALENDAR_TWELVE_PM_MINUTES = 0;
    private static final int CALENDAR_TWELVE_PM_SECONDS = 0;

    @NotNull
    private static final String CDC_RESERVATION_FORMATTER = "EEE MMM dd HH:mm:ss z yyyy";
    public static final char DELIMITER = '|';

    @NotNull
    private static final String DESIRED_DATE_FORMAT = "MMM d, yyyy";

    @NotNull
    private static final String DESIRED_OLCI_DATE_FORMAT = "MMMM d, yyyy";

    @NotNull
    public static final String END_TIME = "11:59 PM";
    private static final int END_TIME_ALARM_RESERVATION_MINUTE = 30;

    @NotNull
    private static final String EXPECTED_DATE_FORMAT = "MMM d, yyyy HH:mm:ss";

    @NotNull
    private static final String EXPECTED_TIME_FORMAT = "HH:mm:ss";
    private static final int FOLIO_EXPIRATION_HOUR = 23;
    private static final int FOLIO_EXPIRATION_MINUTES_SECONDS = 59;

    @NotNull
    private static final String HEADER_DATE_FULL = "EEEE, MMMM d";

    @NotNull
    private static final String HEADER_DATE_SUFFIX = "MMMM d";

    @NotNull
    private static final String LAST_UPDATED_DATE_FORMAT = "MMMM d '|' h:mm a";
    private static final int OLCI_QR_TIME_VALID = 30;
    private static final int RESERVATION_END_HOUR = 23;
    private static final int RESERVATION_END_MINUTES = 59;
    private static final int RESERVATION_END_SECONDS = 0;
    private static final int RESERVATION_EXPIRED_HOUR = 22;
    private static final int RESERVATION_EXPIRED_MINUTES_SECONDS = 59;

    @NotNull
    private static final String SERVER_TIME_FORMAT = "yyyy-MM-dd'T'HH:mm:ss";

    @NotNull
    private static final String SERVER_TIME_FORMAT_WITH_TIME_ZONE = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX";

    @NotNull
    public static final String START_TIME = "7:00 AM";
    private static final int VALID_DAYS_AFTER_CHECKOUT_DATE = 90;

    @NotNull
    private final Context context;

    @NotNull
    private final x time;

    @Inject
    public DateTimeUtils(@NotNull Context context, @NotNull x xVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(xVar, "time");
        this.context = context;
        this.time = xVar;
    }

    private Locale displayConfigurationLocale() {
        Locale localeC = g.a(this.context.getResources().getConfiguration()).c(0);
        if (localeC != null) {
            return localeC;
        }
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        return locale;
    }

    private Calendar getCalendar(Date date) {
        Calendar calendarI = this.time.i();
        if (date == null) {
            date = new Date();
        }
        calendarI.setTime(date);
        calendarI.set(11, 12);
        calendarI.set(12, 0);
        calendarI.set(13, 0);
        Intrinsics.checkNotNull(calendarI);
        return calendarI;
    }

    private String getDateAsString(Date date) {
        if (date != null) {
            return getFormattedDate(date);
        }
        return null;
    }

    private String getOlciFormattedDate(Date date) {
        String str = new SimpleDateFormat(DESIRED_OLCI_DATE_FORMAT, Locale.ENGLISH).format(date);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public int calculateBookingWindow(@Nullable Date startDate) {
        Date dateW = this.time.w();
        Intrinsics.checkNotNullExpressionValue(dateW, "getNowTrimed(...)");
        if (isSameDay(dateW, startDate)) {
            return 0;
        }
        if (startDate == null || !startDate.before(this.time.w())) {
            x xVar = this.time;
            return xVar.f(xVar.w(), startDate);
        }
        x xVar2 = this.time;
        return xVar2.f(startDate, xVar2.w()) * (-1);
    }

    @NotNull
    public String calculateDaysLeftForReservation(@NotNull Date startDate, @Nullable Date endDate) throws IOException {
        int iF;
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        if (startDate.before(this.time.w())) {
            x xVar = this.time;
            iF = xVar.f(xVar.w(), endDate);
        } else {
            iF = this.time.f(startDate, endDate);
        }
        return iF >= 0 ? String.valueOf(iF) : Constants.EMAIL_COMMUNICATION_PREFERENCE;
    }

    @NotNull
    public String calculateDaysToReservationStart(@Nullable Date startDate) throws IOException {
        x xVar = this.time;
        int iF = xVar.f(xVar.w(), startDate);
        return iF >= 0 ? String.valueOf(iF) : Constants.EMAIL_COMMUNICATION_PREFERENCE;
    }

    @Nullable
    public String convertFromAmPmToServerFormat(@Nullable String date, @Nullable String time) throws ParseException {
        if (date == null || date.length() == 0 || time == null || time.length() == 0) {
            return null;
        }
        Locale locale = Locale.ENGLISH;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(ARRIVAL_DATE_FORMAT, locale);
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(SERVER_TIME_FORMAT, locale);
        Date date2 = simpleDateFormat.parse(date + " " + time);
        simpleDateFormat2.applyPattern(SERVER_TIME_FORMAT);
        if (date2 == null) {
            date2 = new Date();
        }
        return simpleDateFormat2.format(date2);
    }

    @Nullable
    public String convertFromExpectedFormatToServerFormat(@Nullable String date, @Nullable String time) throws ParseException, IllegalArgumentException {
        if (date == null || date.length() == 0 || time == null || time.length() == 0) {
            return null;
        }
        Locale locale = Locale.ENGLISH;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(EXPECTED_DATE_FORMAT, locale);
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(SERVER_TIME_FORMAT, locale);
        Date date2 = simpleDateFormat.parse(date + " " + time);
        simpleDateFormat2.applyPattern(SERVER_TIME_FORMAT);
        if (date2 == null) {
            date2 = new Date();
        }
        return simpleDateFormat2.format(date2);
    }

    @Nullable
    public String convertFromServerTimeToAmPmFormat(@Nullable String time) throws ParseException {
        if (time == null || time.length() == 0) {
            return null;
        }
        Locale locale = Locale.ENGLISH;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(EXPECTED_TIME_FORMAT, locale);
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(AM_PM_TIME_FORMAT, locale);
        Date date = simpleDateFormat.parse(time);
        simpleDateFormat2.applyPattern(AM_PM_TIME_FORMAT);
        if (date == null) {
            date = new Date();
        }
        return simpleDateFormat2.format(date);
    }

    @Nullable
    public String convertFromServerToAmPmFormat(@Nullable String time) throws ParseException {
        if (time == null || time.length() == 0) {
            return null;
        }
        Locale locale = Locale.ENGLISH;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(SERVER_TIME_FORMAT, locale);
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(AM_PM_TIME_FORMAT, locale);
        Date date = simpleDateFormat.parse(time);
        simpleDateFormat2.applyPattern(AM_PM_TIME_FORMAT);
        if (date == null) {
            date = new Date();
        }
        return simpleDateFormat2.format(date);
    }

    @Nullable
    public String convertToAMPMFormat(@Nullable String timeToConvert) throws ParseException {
        if (timeToConvert == null || timeToConvert.length() == 0) {
            return null;
        }
        SimpleDateFormat simpleDateFormatZ = this.time.z();
        SimpleDateFormat simpleDateFormatC = this.time.C();
        Date date = simpleDateFormatZ.parse(timeToConvert);
        if (date == null) {
            date = new Date();
        }
        return simpleDateFormatC.format(date);
    }

    @Nullable
    public String convertToTwentyFourHoursFormat(@Nullable String timeToConvert) throws ParseException {
        if (timeToConvert == null || timeToConvert.length() == 0) {
            return null;
        }
        Locale locale = Locale.ENGLISH;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(SERVER_TIME_FORMAT, locale);
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(EXPECTED_TIME_FORMAT, locale);
        Date date = simpleDateFormat.parse(timeToConvert);
        simpleDateFormat2.applyPattern(EXPECTED_TIME_FORMAT);
        if (date == null) {
            date = new Date();
        }
        return simpleDateFormat2.format(date);
    }

    public long daysUntil(@Nullable Date reservationStartDate) {
        x xVar = this.time;
        return xVar.f(xVar.w(), reservationStartDate);
    }

    @Nullable
    public String getAnalyticsFormattedDate(@Nullable Date date) {
        if (date != null) {
            return this.time.h(date, ANALYTICS_DATE_FORMAT);
        }
        return null;
    }

    @NotNull
    public String getCurrentTimeInAMPMOlciFormat() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(AM_PM_TIME_FORMAT, Locale.ENGLISH);
        Date dateV = x.v();
        simpleDateFormat.applyPattern(AM_PM_TIME_FORMAT);
        String str = simpleDateFormat.format(dateV);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public long getCurrentTimeInTimestampFormat() {
        return x.v().getTime();
    }

    @NotNull
    public Date getDateWithZeroHours(@Nullable Date date) {
        Date time = getCalendar(date).getTime();
        Intrinsics.checkNotNullExpressionValue(time, "getTime(...)");
        return time;
    }

    public long getDifferenceInDays(@Nullable Date startDate, @Nullable Date endDate) {
        if (startDate == null || endDate == null) {
            return 0L;
        }
        return this.time.f(startDate, endDate);
    }

    public long getDifferenceInDaysFromToday(@Nullable Long timestamp) {
        return getDifferenceInDays(new Date(timestamp != null ? timestamp.longValue() : 0L), x.v());
    }

    public long getDifferenceInDaysToToday(@Nullable Date date) {
        return getDifferenceInDays(x.v(), date);
    }

    @NotNull
    public Date getEndDateTimeAlarmOfReservation(long endDate) {
        Calendar calendarI = this.time.i();
        calendarI.setTimeInMillis(endDate);
        calendarI.add(5, 1);
        calendarI.add(12, 30);
        Date time = calendarI.getTime();
        Intrinsics.checkNotNullExpressionValue(time, "getTime(...)");
        return time;
    }

    @NotNull
    public Date getEndDateTimeOfReservation(long endDate) {
        Calendar calendarI = this.time.i();
        calendarI.setTimeInMillis(endDate);
        calendarI.set(11, 23);
        calendarI.set(12, 59);
        calendarI.set(13, 0);
        Date time = calendarI.getTime();
        Intrinsics.checkNotNullExpressionValue(time, "getTime(...)");
        return time;
    }

    @NotNull
    public String getFormattedDate(@NotNull Date date) {
        Intrinsics.checkNotNullParameter(date, "date");
        Locale localeDisplayConfigurationLocale = displayConfigurationLocale();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(DESIRED_DATE_FORMAT, localeDisplayConfigurationLocale);
        simpleDateFormat.setTimeZone(this.time.F());
        String str = simpleDateFormat.format(date);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        if (str.length() <= 0) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        sb.append((Object) CharsKt.titlecase(str.charAt(0), localeDisplayConfigurationLocale));
        String strSubstring = str.substring(1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        sb.append(strSubstring);
        return sb.toString();
    }

    @Nullable
    public String getFormattedDates(@Nullable ResortItem resortItem) {
        String dateAsString = getDateAsString(resortItem != null ? resortItem.getStartDateTime() : null);
        String dateAsString2 = getDateAsString(resortItem != null ? resortItem.getEndDateTime() : null);
        if (dateAsString == null || dateAsString2 == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(dateAsString);
        if (sb.length() > 0 && dateAsString2.length() > 0) {
            sb.append(" - ");
        }
        sb.append(dateAsString2);
        return sb.toString();
    }

    @NotNull
    public String getHeaderFormattedDate(@NotNull Date date) {
        Intrinsics.checkNotNullParameter(date, "date");
        Calendar.getInstance().setTime(date);
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        calendar2.add(5, -1);
        Date time = calendar.getTime();
        Intrinsics.checkNotNullExpressionValue(time, "getTime(...)");
        if (isSameDay(time, date)) {
            String string = this.context.getString(R.string.date_utils_today_prefix);
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(HEADER_DATE_SUFFIX, Locale.getDefault());
            simpleDateFormat.setTimeZone(this.time.F());
            Unit unit = Unit.INSTANCE;
            return GlueTextUtilKt.asEServicesGlueTextFormatted(string, simpleDateFormat.format(date));
        }
        Date time2 = calendar2.getTime();
        Intrinsics.checkNotNullExpressionValue(time2, "getTime(...)");
        if (isSameDay(time2, date)) {
            String string2 = this.context.getString(R.string.date_utils_yesterday_prefix);
            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(HEADER_DATE_SUFFIX, Locale.getDefault());
            simpleDateFormat2.setTimeZone(this.time.F());
            Unit unit2 = Unit.INSTANCE;
            return GlueTextUtilKt.asEServicesGlueTextFormatted(string2, simpleDateFormat2.format(date));
        }
        SimpleDateFormat simpleDateFormat3 = new SimpleDateFormat(HEADER_DATE_FULL, Locale.getDefault());
        simpleDateFormat3.setTimeZone(this.time.F());
        String str = simpleDateFormat3.format(date);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        if (str.length() <= 0) {
            return str;
        }
        char upperCase = Character.toUpperCase(str.charAt(0));
        String strSubstring = str.substring(1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return upperCase + strSubstring;
    }

    @NotNull
    public String getLastUpdatedDate() {
        String[] strArr = (String[]) StringsKt.split$default(getLastUpdatedFormattedDate(new Date()), new char[]{DELIMITER}, false, 0, 6, (Object) null).toArray(new String[0]);
        return GlueTextUtilKt.asEServicesGlueTextFormattedAndroid(this.context.getString(R.string.last_updated), Arrays.copyOf(strArr, strArr.length));
    }

    @NotNull
    public String getLastUpdatedFormattedDate(@NotNull Date date) {
        Intrinsics.checkNotNullParameter(date, "date");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(LAST_UPDATED_DATE_FORMAT, Locale.getDefault());
        simpleDateFormat.setTimeZone(TimeZone.getDefault());
        String str = simpleDateFormat.format(date);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        if (str.length() <= 0) {
            return str;
        }
        char upperCase = Character.toUpperCase(str.charAt(0));
        String strSubstring = str.substring(1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return upperCase + strSubstring;
    }

    @Nullable
    public String getOlciFormattedEarliestDate(@NotNull List<? extends Date> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (list.isEmpty()) {
            return null;
        }
        Date date = list.get(0);
        for (Date date2 : list) {
            if (date2.before(date)) {
                date = date2;
            }
        }
        return getOlciFormattedDate(date);
    }

    @NotNull
    public String getServerFormattedDate(@NotNull Date date) {
        Intrinsics.checkNotNullParameter(date, "date");
        String str = new SimpleDateFormat(SERVER_TIME_FORMAT, Locale.US).format(date);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @NotNull
    public String getServerFormattedDateWithTimeZone(@NotNull Date date) {
        Intrinsics.checkNotNullParameter(date, "date");
        String str = new SimpleDateFormat(SERVER_TIME_FORMAT_WITH_TIME_ZONE, Locale.US).format(date);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @NotNull
    public String getTransactionFormattedDate(@NotNull Date date) {
        Intrinsics.checkNotNullParameter(date, "date");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(AM_PM_TIME_FORMAT, Locale.getDefault());
        simpleDateFormat.setTimeZone(this.time.F());
        String str = simpleDateFormat.format(date);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public boolean isCurrentTimeEqualOrLaterThan(int hour) {
        Calendar calendarI = this.time.i();
        calendarI.setTime(this.time.j(System.currentTimeMillis()));
        return calendarI.get(11) >= hour;
    }

    public boolean isEarliestAvailableArrivalTime(@NotNull String time) {
        Intrinsics.checkNotNullParameter(time, "time");
        return StringsKt.equals(START_TIME, time, true);
    }

    public boolean isExpiredFolioCharges(@NotNull ResortItem reservation) {
        Intrinsics.checkNotNullParameter(reservation, "reservation");
        Calendar calendarI = this.time.i();
        calendarI.setTime(reservation.getEndDateTime());
        calendarI.add(5, VALID_DAYS_AFTER_CHECKOUT_DATE);
        calendarI.set(11, 23);
        calendarI.set(12, 59);
        calendarI.set(13, 59);
        return Calendar.getInstance().getTime().after(calendarI.getTime());
    }

    public boolean isExpiredReservation(@Nullable ResortItem reservation) {
        Date date;
        Calendar calendarI = this.time.i();
        if (reservation == null || (date = reservation.getEndDateTime()) == null) {
            date = new Date();
        }
        calendarI.setTime(date);
        calendarI.set(11, RESERVATION_EXPIRED_HOUR);
        calendarI.set(12, 59);
        calendarI.set(13, 59);
        return Calendar.getInstance().getTime().after(calendarI.getTime());
    }

    public boolean isFirstDayOfReservation(@Nullable Date arrivalDate) {
        return getDifferenceInDays(arrivalDate, Calendar.getInstance().getTime()) == 0;
    }

    public boolean isFutureDayOfReservation(@NotNull ResortItem reservation) {
        Intrinsics.checkNotNullParameter(reservation, "reservation");
        return getDifferenceInDays(reservation.getStartDateTime(), Calendar.getInstance().getTime()) > 0;
    }

    public boolean isInTheLastDaysOfReservation(@Nullable Date reservationEndDate) {
        return getDifferenceInDaysToToday(reservationEndDate) == 0;
    }

    public boolean isInTheLastTwoDaysOfReservation(@Nullable Date reservationEndDate) {
        long differenceInDaysToToday = getDifferenceInDaysToToday(reservationEndDate);
        return 0 <= differenceInDaysToToday && differenceInDaysToToday < 2;
    }

    public boolean isKeyExpired(@NotNull Calendar keyEndDate) {
        Intrinsics.checkNotNullParameter(keyEndDate, "keyEndDate");
        return Calendar.getInstance().getTime().after(keyEndDate.getTime());
    }

    public boolean isLatestAvailableArrivalTime(@NotNull String time) {
        Intrinsics.checkNotNullParameter(time, "time");
        return StringsKt.equals(END_TIME, time, true);
    }

    public boolean isLobbyCheckInValid(@Nullable Long scannedTime) {
        if (scannedTime != null) {
            Calendar calendarI = this.time.i();
            calendarI.setTimeInMillis(scannedTime.longValue());
            if (TimeUnit.MILLISECONDS.toMinutes(x.v().getTime() - calendarI.getTime().getTime()) <= 30) {
                return true;
            }
        }
        return false;
    }

    public boolean isOnGoingReservation(@Nullable Date startDateTime, @Nullable Date endDateTime) {
        Date time = Calendar.getInstance().getTime();
        return getDifferenceInDays(startDateTime, time) >= 0 && getDifferenceInDays(time, endDateTime) >= 0;
    }

    public boolean isOnGoingReservationToLocale(@NotNull ResortItem resortItem) {
        Intrinsics.checkNotNullParameter(resortItem, "resortItem");
        boolean zIsFirstDayOfReservation = isFirstDayOfReservation(resortItem);
        LocalDate localDate = Calendar.getInstance().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        DateTimeFormatter dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern(CDC_RESERVATION_FORMATTER, Locale.ENGLISH);
        Instant instant = Date.from(ZonedDateTime.parse(resortItem.getStartDateTime().toString(), dateTimeFormatterOfPattern).toInstant()).toInstant();
        ZoneOffset zoneOffset = ZoneOffset.UTC;
        return (localDate.isBefore(instant.atZone(zoneOffset).toLocalDate()) || localDate.isAfter(Date.from(ZonedDateTime.parse(resortItem.getEndDateTime().toString(), dateTimeFormatterOfPattern).toInstant()).toInstant().atZone(zoneOffset).toLocalDate()) || zIsFirstDayOfReservation) ? false : true;
    }

    public boolean isSameDay(@NotNull Date date1, @Nullable Date date2) {
        Intrinsics.checkNotNullParameter(date1, "date1");
        return getDifferenceInDays(date1, date2) == 0;
    }

    public boolean isTodayOrOnGoingReservation(@Nullable Date arrivalDate, @Nullable Date endDate) {
        return isFirstDayOfReservation(arrivalDate) || isOnGoingReservation(arrivalDate, endDate);
    }

    public long getDifferenceInDaysFromToday(@Nullable Date date) {
        return getDifferenceInDays(date, x.v());
    }

    @Nullable
    public Date getOlciFormattedDate(@Nullable String formattedDate) throws Exception {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(DESIRED_OLCI_DATE_FORMAT, Locale.ENGLISH);
        if (formattedDate == null) {
            formattedDate = "";
        }
        return simpleDateFormat.parse(formattedDate);
    }

    public boolean isFirstDayOfReservation(@NotNull ResortItem reservation) {
        Intrinsics.checkNotNullParameter(reservation, "reservation");
        return ChronoUnit.DAYS.between(Calendar.getInstance().toInstant().atZone(ZoneId.systemDefault()).toLocalDate(), Date.from(ZonedDateTime.parse(reservation.getStartDateTime().toString(), DateTimeFormatter.ofPattern(CDC_RESERVATION_FORMATTER, Locale.ENGLISH)).toInstant()).toInstant().atZone(ZoneOffset.UTC).toLocalDate()) == 0;
    }
}
