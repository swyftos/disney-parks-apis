package com.disney.wdpro.dine.util.resource;

import com.disney.wdpro.dine.util.DineCrashHelper;
import java.util.Calendar;
import java.util.Date;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J(\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003H&J(\u0010\b\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003H&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\f\u001a\u00020\rH&¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/dine/util/resource/DineDateTimeResourceWrapper;", "", "getFormattedTimeBasedOnSystemSettings", "", "calendar", "Ljava/util/Calendar;", DineCrashHelper.DINE_RESERVATION_DATE, "Ljava/util/Date;", "getDateDayFormattedName", "todayLabel", "tomorrowLabel", "getShortMonthCalendar", "getSystemCurrentTimeMillis", "", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface DineDateTimeResourceWrapper {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ String getDateDayFormattedName$default(DineDateTimeResourceWrapper dineDateTimeResourceWrapper, Calendar calendar, String str, String str2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getDateDayFormattedName");
        }
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        return dineDateTimeResourceWrapper.getDateDayFormattedName(calendar, str, str2);
    }

    @NotNull
    String getDateDayFormattedName(@NotNull Calendar calendar, @Nullable String todayLabel, @Nullable String tomorrowLabel);

    @NotNull
    String getDateDayFormattedName(@NotNull Date date, @Nullable String todayLabel, @Nullable String tomorrowLabel);

    @NotNull
    String getFormattedTimeBasedOnSystemSettings(@NotNull Calendar calendar);

    @NotNull
    String getFormattedTimeBasedOnSystemSettings(@NotNull Date date);

    @NotNull
    String getShortMonthCalendar(@NotNull Calendar calendar);

    long getSystemCurrentTimeMillis();

    static /* synthetic */ String getDateDayFormattedName$default(DineDateTimeResourceWrapper dineDateTimeResourceWrapper, Date date, String str, String str2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getDateDayFormattedName");
        }
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        return dineDateTimeResourceWrapper.getDateDayFormattedName(date, str, str2);
    }
}
