package com.disney.wdpro.dinecheckin.resources;

import java.util.Calendar;
import java.util.Date;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\f\u001a\u00020\rH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/dinecheckin/resources/DateTimeResourceWrapper;", "", "getTodayDayNameString", "", "getTomorrowDayNameString", "getFormattedTimeBasedOnSystemSettings", "calendar", "Ljava/util/Calendar;", "date", "Ljava/util/Date;", "getDateDayFormattedName", "getShortMonthCalendar", "getSystemCurrentTimeMillis", "", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface DateTimeResourceWrapper {
    @NotNull
    String getDateDayFormattedName(@NotNull Calendar calendar);

    @NotNull
    String getDateDayFormattedName(@NotNull Date date);

    @NotNull
    String getFormattedTimeBasedOnSystemSettings(@NotNull Calendar calendar);

    @NotNull
    String getFormattedTimeBasedOnSystemSettings(@NotNull Date date);

    @NotNull
    String getShortMonthCalendar(@NotNull Calendar calendar);

    long getSystemCurrentTimeMillis();

    @NotNull
    String getTodayDayNameString();

    @NotNull
    String getTomorrowDayNameString();
}
