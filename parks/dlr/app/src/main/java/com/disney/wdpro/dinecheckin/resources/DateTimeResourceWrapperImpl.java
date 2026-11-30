package com.disney.wdpro.dinecheckin.resources;

import com.disney.wdpro.commons.monitor.TimeExtKt;
import com.disney.wdpro.commons.x;
import java.util.Calendar;
import java.util.Date;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u000e\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0013\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0014\u0010\u000fJ\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/dinecheckin/resources/DateTimeResourceWrapperImpl;", "Lcom/disney/wdpro/dinecheckin/resources/DateTimeResourceWrapper;", "Lcom/disney/wdpro/dinecheckin/resources/DateTimeResourceContextWrapper;", "contextWrapper", "Lcom/disney/wdpro/commons/x;", "time", "<init>", "(Lcom/disney/wdpro/dinecheckin/resources/DateTimeResourceContextWrapper;Lcom/disney/wdpro/commons/x;)V", "", "getTodayDayNameString", "()Ljava/lang/String;", "getTomorrowDayNameString", "Ljava/util/Calendar;", "calendar", "getFormattedTimeBasedOnSystemSettings", "(Ljava/util/Calendar;)Ljava/lang/String;", "Ljava/util/Date;", "date", "(Ljava/util/Date;)Ljava/lang/String;", "getDateDayFormattedName", "getShortMonthCalendar", "", "getSystemCurrentTimeMillis", "()J", "Lcom/disney/wdpro/dinecheckin/resources/DateTimeResourceContextWrapper;", "Lcom/disney/wdpro/commons/x;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDateTimeResourceWrapperImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DateTimeResourceWrapperImpl.kt\ncom/disney/wdpro/dinecheckin/resources/DateTimeResourceWrapperImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,46:1\n1#2:47\n*E\n"})
public final class DateTimeResourceWrapperImpl implements DateTimeResourceWrapper {
    public static final int $stable = 8;

    @NotNull
    private final DateTimeResourceContextWrapper contextWrapper;

    @NotNull
    private final x time;

    @Inject
    public DateTimeResourceWrapperImpl(@NotNull DateTimeResourceContextWrapper dateTimeResourceContextWrapper, @NotNull x xVar) {
        Intrinsics.checkNotNullParameter(dateTimeResourceContextWrapper, "contextWrapper");
        Intrinsics.checkNotNullParameter(xVar, "time");
        this.contextWrapper = dateTimeResourceContextWrapper;
        this.time = xVar;
    }

    @Override // com.disney.wdpro.dinecheckin.resources.DateTimeResourceWrapper
    @NotNull
    public String getDateDayFormattedName(@NotNull Calendar calendar) {
        Intrinsics.checkNotNullParameter(calendar, "calendar");
        if (this.time.L(calendar.getTimeInMillis())) {
            return getTodayDayNameString();
        }
        return TimeExtKt.isTomorrow(this.time, calendar) ? getTomorrowDayNameString() : TimeExtKt.formatShortDayNameCalendar(this.time, calendar);
    }

    @Override // com.disney.wdpro.dinecheckin.resources.DateTimeResourceWrapper
    @NotNull
    public String getFormattedTimeBasedOnSystemSettings(@NotNull Calendar calendar) {
        Intrinsics.checkNotNullParameter(calendar, "calendar");
        return this.contextWrapper.is24HourFormat() ? TimeExtKt.format24HourTimeCalendar(this.time, calendar) : TimeExtKt.formatShortTimeCalendar(this.time, calendar);
    }

    @Override // com.disney.wdpro.dinecheckin.resources.DateTimeResourceWrapper
    @NotNull
    public String getShortMonthCalendar(@NotNull Calendar calendar) {
        Intrinsics.checkNotNullParameter(calendar, "calendar");
        return TimeExtKt.formatShortMonthCalendar(this.time, calendar);
    }

    @Override // com.disney.wdpro.dinecheckin.resources.DateTimeResourceWrapper
    public long getSystemCurrentTimeMillis() {
        return System.currentTimeMillis();
    }

    @Override // com.disney.wdpro.dinecheckin.resources.DateTimeResourceWrapper
    @NotNull
    public String getTodayDayNameString() {
        return this.contextWrapper.getTodayDayNameString();
    }

    @Override // com.disney.wdpro.dinecheckin.resources.DateTimeResourceWrapper
    @NotNull
    public String getTomorrowDayNameString() {
        return this.contextWrapper.getTomorrowDayNameString();
    }

    @Override // com.disney.wdpro.dinecheckin.resources.DateTimeResourceWrapper
    @NotNull
    public String getDateDayFormattedName(@NotNull Date date) {
        Intrinsics.checkNotNullParameter(date, "date");
        Calendar calendarI = this.time.i();
        calendarI.setTime(date);
        Intrinsics.checkNotNullExpressionValue(calendarI, "apply(...)");
        return getDateDayFormattedName(calendarI);
    }

    @Override // com.disney.wdpro.dinecheckin.resources.DateTimeResourceWrapper
    @NotNull
    public String getFormattedTimeBasedOnSystemSettings(@NotNull Date date) {
        Intrinsics.checkNotNullParameter(date, "date");
        Calendar calendarI = this.time.i();
        calendarI.setTime(date);
        Intrinsics.checkNotNullExpressionValue(calendarI, "apply(...)");
        return getFormattedTimeBasedOnSystemSettings(calendarI);
    }
}
