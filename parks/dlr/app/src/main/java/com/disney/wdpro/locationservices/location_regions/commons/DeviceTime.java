package com.disney.wdpro.locationservices.location_regions.commons;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\n\u001a\u00020\tJ\u0006\u0010\u000b\u001a\u00020\tJ\u000e\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u000f\u001a\u00020\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/commons/DeviceTime;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "locale", "Ljava/util/Locale;", "deviceTimeZone", "Ljava/util/TimeZone;", "<init>", "(Ljava/util/Locale;Ljava/util/TimeZone;)V", "getServiceYearDayMonthFormatter", "Ljava/text/SimpleDateFormat;", "getServiceDateTimeUTCFormatter", "getServiceDayInWeekDateTimeUTCFormatter", "createFormatter", "pattern", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "getTime", "Ljava/util/Date;", "Companion", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDeviceTime.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeviceTime.kt\ncom/disney/wdpro/locationservices/location_regions/commons/DeviceTime\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,53:1\n1#2:54\n*E\n"})
public final class DeviceTime {

    @NotNull
    private static final String SERVICE_DATE_TIME_UTC = "yyyy-MM-dd'T'HH:mm:ss'Z'";

    @NotNull
    private static final String SERVICE_DAY_IN_WEEK_DATE_TIME_UTC = "EEE, dd MMM yyyy hh:mm:ss Z";

    @NotNull
    private static final String SERVICE_YEAR_DAY_MONTH = "yyyy-MM-dd";

    @NotNull
    private final TimeZone deviceTimeZone;

    @NotNull
    private final Locale locale;

    @Inject
    public DeviceTime(@NotNull Locale locale, @NotNull TimeZone timeZone) {
        Intrinsics.checkNotNullParameter(locale, "locale");
        Intrinsics.checkNotNullParameter(timeZone, "deviceTimeZone");
        this.locale = locale;
        this.deviceTimeZone = timeZone;
    }

    @NotNull
    public final SimpleDateFormat createFormatter(@NotNull String pattern) {
        Intrinsics.checkNotNullParameter(pattern, "pattern");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern, this.locale);
        simpleDateFormat.setTimeZone(this.deviceTimeZone);
        return simpleDateFormat;
    }

    @NotNull
    public final SimpleDateFormat getServiceDateTimeUTCFormatter() {
        return createFormatter(SERVICE_DATE_TIME_UTC);
    }

    @NotNull
    public final SimpleDateFormat getServiceDayInWeekDateTimeUTCFormatter() {
        return createFormatter(SERVICE_DAY_IN_WEEK_DATE_TIME_UTC);
    }

    @NotNull
    public final SimpleDateFormat getServiceYearDayMonthFormatter() {
        return createFormatter(SERVICE_YEAR_DAY_MONTH);
    }

    @NotNull
    public final Date getTime() {
        Date time = Calendar.getInstance(this.deviceTimeZone).getTime();
        Intrinsics.checkNotNullExpressionValue(time, "getTime(...)");
        return time;
    }
}
