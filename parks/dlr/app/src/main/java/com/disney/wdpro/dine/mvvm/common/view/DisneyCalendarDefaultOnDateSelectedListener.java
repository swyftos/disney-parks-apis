package com.disney.wdpro.dine.mvvm.common.view;

import com.disney.wdpro.support.calendar.DisneyCalendarView;
import java.util.Calendar;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000b¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/view/DisneyCalendarDefaultOnDateSelectedListener;", "Lcom/disney/wdpro/support/calendar/DisneyCalendarView$e;", "Ljava/util/Calendar;", "calendar", "Ln70/c;", "calendarCategoryInformation", "", "onDateSelected", "(Ljava/util/Calendar;Ln70/c;)Z", "", "onNonSelectableDateTapped", "()V", "onSelectionCleared", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface DisneyCalendarDefaultOnDateSelectedListener extends DisneyCalendarView.e {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static boolean onDateSelected(@NotNull DisneyCalendarDefaultOnDateSelectedListener disneyCalendarDefaultOnDateSelectedListener, @Nullable Calendar calendar, @Nullable n70.c cVar) {
            return DisneyCalendarDefaultOnDateSelectedListener.super.onDateSelected(calendar, cVar);
        }

        @Deprecated
        public static void onNonSelectableDateTapped(@NotNull DisneyCalendarDefaultOnDateSelectedListener disneyCalendarDefaultOnDateSelectedListener) {
            DisneyCalendarDefaultOnDateSelectedListener.super.onNonSelectableDateTapped();
        }

        @Deprecated
        public static void onSelectionCleared(@NotNull DisneyCalendarDefaultOnDateSelectedListener disneyCalendarDefaultOnDateSelectedListener) {
            DisneyCalendarDefaultOnDateSelectedListener.super.onSelectionCleared();
        }
    }

    default boolean onDateSelected(@Nullable Calendar calendar, @Nullable n70.c calendarCategoryInformation) {
        return true;
    }

    default void onNonSelectableDateTapped() {
    }

    default void onSelectionCleared() {
    }
}
