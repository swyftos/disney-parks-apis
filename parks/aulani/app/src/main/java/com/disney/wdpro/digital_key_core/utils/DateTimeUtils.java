package com.disney.wdpro.digital_key_core.utils;

import android.content.Context;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.commons.deeplink.DeepLinkEEC;
import com.disney.wdpro.digital_key_core.domain.models.ResortReservation;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DateTimeUtils.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rJ\u001a\u0010\u000e\u001a\u00020\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\rJ\u000e\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\bJ\u000e\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019J\u000e\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001cR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/digital_key_core/utils/DateTimeUtils;", "", "context", "Landroid/content/Context;", DeepLinkEEC.TIME, "Lcom/disney/wdpro/commons/Time;", "(Landroid/content/Context;Lcom/disney/wdpro/commons/Time;)V", "currentTimeInTimestampFormat", "", "getCurrentTimeInTimestampFormat", "()J", "daysUntil", "reservationStartDate", "Ljava/util/Date;", "getDifferenceInDays", "startDate", "endDate", "getDifferenceInDaysFromToday", "timestamp", "getServerFormattedDate", "date", "", "isCurrentTimeEqualOrLaterThan", "", "hour", "", "isFirstDayOfReservation", "reservation", "Lcom/disney/wdpro/digital_key_core/domain/models/ResortReservation;", "Companion", "digital-key-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class DateTimeUtils {
    public static final String SERVER_TIME_FORMAT = "yyyy-MM-dd'T'HH:mm:ss";
    private final Context context;
    private final Time time;

    @Inject
    public DateTimeUtils(Context context, Time time) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(time, DeepLinkEEC.TIME);
        this.context = context;
        this.time = time;
    }

    public final long daysUntil(Date reservationStartDate) {
        Intrinsics.checkNotNullParameter(reservationStartDate, "reservationStartDate");
        Time time = this.time;
        return time.daysBetween(time.getNowTrimed(), reservationStartDate);
    }

    public final boolean isFirstDayOfReservation(ResortReservation reservation) {
        Intrinsics.checkNotNullParameter(reservation, "reservation");
        return getDifferenceInDays(reservation.getStartDateTime(), Calendar.getInstance().getTime()) == 0;
    }

    public final long getDifferenceInDays(Date startDate, Date endDate) {
        if (startDate == null || endDate == null) {
            return 0L;
        }
        return this.time.daysBetween(startDate, endDate);
    }

    public final long getDifferenceInDaysFromToday(long timestamp) {
        return getDifferenceInDays(new Date(timestamp), Time.getNow());
    }

    public final long getCurrentTimeInTimestampFormat() {
        return Time.getNow().getTime();
    }

    public final boolean isCurrentTimeEqualOrLaterThan(int hour) {
        Calendar calendar = this.time.getCalendar();
        calendar.setTime(this.time.getDate(System.currentTimeMillis()));
        return calendar.get(11) >= hour;
    }

    public final Date getServerFormattedDate(String date) {
        Intrinsics.checkNotNullParameter(date, "date");
        Date date2 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.US).parse(date);
        Intrinsics.checkNotNullExpressionValue(date2, "serverFormat.parse(date)");
        return date2;
    }
}
