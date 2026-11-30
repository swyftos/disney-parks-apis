package com.disney.wdpro.dine.mvvm.booking.search.resources;

import com.disney.wdpro.dine.model.DineTime;
import java.util.Calendar;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J \u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0003H&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0018\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\tH&J\u0012\u0010\u0011\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003H&J\b\u0010\u0013\u001a\u00020\u0003H&J\b\u0010\u0014\u001a\u00020\u0003H&J\b\u0010\u0015\u001a\u00020\u0003H&J\b\u0010\u0016\u001a\u00020\u0003H&J\u0010\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\u0018\u001a\u00020\u0003H&J\u001e\u0010\u0019\u001a\u00020\u00032\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003H&J\b\u0010\u001c\u001a\u00020\u0003H&J\b\u0010\u001d\u001a\u00020\u0003H&J\b\u0010\u001e\u001a\u00020\u0003H&J\b\u0010\u001f\u001a\u00020\u0003H&¨\u0006 À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/search/resources/SearchResourceWrapper;", "", "getAvailabilityLoaderMealPeriodMessage", "", "partySize", "", "dineTime", "Lcom/disney/wdpro/dine/model/DineTime;", "calendar", "Ljava/util/Calendar;", "getAvailabilityLoaderTimeIntervalMessage", "getEllipsizedMessage", "originalMessage", "getNoAvailabilityMealPeriodMessage", "getNoAvailabilityTimeIntervalMessage", "fromCalendar", "toCalendar", "getNoSchedulesMessage", "facilityId", "getCalendarMainHeaderLabel", "getOpenCalendarConfigName", "getClosedCalendarConfigName", "getSearchGenericError", "getFormattedDineTimeLabel", "getEmptyFilterMessage", "getBookingSearchResultTitle", "showAvailableTimesScreen", "", "getBookingSearchTimeNow", "getNoRestaurantsAvailableTitle", "getNoRestaurantsAvailableMessage", "getNoRestaurantsAvailableButton", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface SearchResourceWrapper {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ String getBookingSearchResultTitle$default(SearchResourceWrapper searchResourceWrapper, boolean z, String str, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getBookingSearchResultTitle");
        }
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            str = null;
        }
        return searchResourceWrapper.getBookingSearchResultTitle(z, str);
    }

    @NotNull
    String getAvailabilityLoaderMealPeriodMessage(int partySize, @NotNull DineTime dineTime, @NotNull Calendar calendar);

    @NotNull
    String getAvailabilityLoaderTimeIntervalMessage(int partySize, @NotNull DineTime dineTime, @NotNull Calendar calendar);

    @NotNull
    String getBookingSearchResultTitle(boolean showAvailableTimesScreen, @Nullable String facilityId);

    @NotNull
    String getBookingSearchTimeNow();

    @NotNull
    String getCalendarMainHeaderLabel();

    @NotNull
    String getClosedCalendarConfigName();

    @NotNull
    String getEllipsizedMessage(@NotNull String originalMessage);

    @NotNull
    String getEmptyFilterMessage();

    @NotNull
    String getFormattedDineTimeLabel(@NotNull DineTime dineTime);

    @NotNull
    String getNoAvailabilityMealPeriodMessage(@NotNull DineTime dineTime);

    @NotNull
    String getNoAvailabilityTimeIntervalMessage(@NotNull Calendar fromCalendar, @NotNull Calendar toCalendar);

    @NotNull
    String getNoRestaurantsAvailableButton();

    @NotNull
    String getNoRestaurantsAvailableMessage();

    @NotNull
    String getNoRestaurantsAvailableTitle();

    @NotNull
    String getNoSchedulesMessage(@Nullable String facilityId);

    @NotNull
    String getOpenCalendarConfigName();

    @NotNull
    String getSearchGenericError();
}
