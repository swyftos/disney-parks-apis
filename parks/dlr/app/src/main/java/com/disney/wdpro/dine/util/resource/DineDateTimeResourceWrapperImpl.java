package com.disney.wdpro.dine.util.resource;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.dine.mvvm.common.model.TimeExtensionsUtil;
import com.disney.wdpro.dine.util.DineCrashHelper;
import java.util.Calendar;
import java.util.Date;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000b\u0010\u000fJ+\u0010\u0012\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J+\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0012\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\fJ\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/dine/util/resource/DineDateTimeResourceWrapperImpl;", "Lcom/disney/wdpro/dine/util/resource/DineDateTimeResourceWrapper;", "Lcom/disney/wdpro/dine/util/resource/DineDateTimeResourceContextWrapper;", "contextWrapper", "Lcom/disney/wdpro/commons/x;", DineCrashHelper.DINE_RESERVATION_TIME, "<init>", "(Lcom/disney/wdpro/dine/util/resource/DineDateTimeResourceContextWrapper;Lcom/disney/wdpro/commons/x;)V", "Ljava/util/Calendar;", "calendar", "", "getFormattedTimeBasedOnSystemSettings", "(Ljava/util/Calendar;)Ljava/lang/String;", "Ljava/util/Date;", DineCrashHelper.DINE_RESERVATION_DATE, "(Ljava/util/Date;)Ljava/lang/String;", "todayLabel", "tomorrowLabel", "getDateDayFormattedName", "(Ljava/util/Calendar;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "(Ljava/util/Date;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "getShortMonthCalendar", "", "getSystemCurrentTimeMillis", "()J", "Lcom/disney/wdpro/dine/util/resource/DineDateTimeResourceContextWrapper;", "Lcom/disney/wdpro/commons/x;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDineDateTimeResourceWrapperImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DineDateTimeResourceWrapperImpl.kt\ncom/disney/wdpro/dine/util/resource/DineDateTimeResourceWrapperImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,41:1\n1#2:42\n*E\n"})
public final class DineDateTimeResourceWrapperImpl implements DineDateTimeResourceWrapper {

    @NotNull
    private final DineDateTimeResourceContextWrapper contextWrapper;

    @NotNull
    private final x time;

    @Inject
    public DineDateTimeResourceWrapperImpl(@NotNull DineDateTimeResourceContextWrapper dineDateTimeResourceContextWrapper, @NotNull x xVar) {
        Intrinsics.checkNotNullParameter(dineDateTimeResourceContextWrapper, "contextWrapper");
        Intrinsics.checkNotNullParameter(xVar, DineCrashHelper.DINE_RESERVATION_TIME);
        this.contextWrapper = dineDateTimeResourceContextWrapper;
        this.time = xVar;
    }

    @Override // com.disney.wdpro.dine.util.resource.DineDateTimeResourceWrapper
    @NotNull
    public String getDateDayFormattedName(@NotNull Calendar calendar, @Nullable String todayLabel, @Nullable String tomorrowLabel) {
        Intrinsics.checkNotNullParameter(calendar, "calendar");
        if (this.time.L(calendar.getTimeInMillis())) {
            return todayLabel == null ? this.contextWrapper.getTodayDayNameString() : todayLabel;
        }
        if (TimeExtensionsUtil.isTomorrow(this.time, calendar)) {
            return tomorrowLabel == null ? this.contextWrapper.getTomorrowDayNameString() : tomorrowLabel;
        }
        return TimeExtensionsUtil.formatShortDayNameCalendar(this.time, calendar);
    }

    @Override // com.disney.wdpro.dine.util.resource.DineDateTimeResourceWrapper
    @NotNull
    public String getFormattedTimeBasedOnSystemSettings(@NotNull Calendar calendar) {
        Intrinsics.checkNotNullParameter(calendar, "calendar");
        return this.contextWrapper.is24HourFormat() ? TimeExtensionsUtil.format24HourTimeCalendar(this.time, calendar) : TimeExtensionsUtil.formatShortTimeCalendar(this.time, calendar);
    }

    @Override // com.disney.wdpro.dine.util.resource.DineDateTimeResourceWrapper
    @NotNull
    public String getShortMonthCalendar(@NotNull Calendar calendar) {
        Intrinsics.checkNotNullParameter(calendar, "calendar");
        return TimeExtensionsUtil.formatShortMonthCalendar(this.time, calendar);
    }

    @Override // com.disney.wdpro.dine.util.resource.DineDateTimeResourceWrapper
    public long getSystemCurrentTimeMillis() {
        return System.currentTimeMillis();
    }

    @Override // com.disney.wdpro.dine.util.resource.DineDateTimeResourceWrapper
    @NotNull
    public String getDateDayFormattedName(@NotNull Date date, @Nullable String todayLabel, @Nullable String tomorrowLabel) {
        Intrinsics.checkNotNullParameter(date, DineCrashHelper.DINE_RESERVATION_DATE);
        Calendar calendarI = this.time.i();
        calendarI.setTime(date);
        Intrinsics.checkNotNullExpressionValue(calendarI, "apply(...)");
        return getDateDayFormattedName(calendarI, todayLabel, tomorrowLabel);
    }

    @Override // com.disney.wdpro.dine.util.resource.DineDateTimeResourceWrapper
    @NotNull
    public String getFormattedTimeBasedOnSystemSettings(@NotNull Date date) {
        Intrinsics.checkNotNullParameter(date, DineCrashHelper.DINE_RESERVATION_DATE);
        Calendar calendarI = this.time.i();
        calendarI.setTime(date);
        Intrinsics.checkNotNullExpressionValue(calendarI, "apply(...)");
        return getFormattedTimeBasedOnSystemSettings(calendarI);
    }
}
