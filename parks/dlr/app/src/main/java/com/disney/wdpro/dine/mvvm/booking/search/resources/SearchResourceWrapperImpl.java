package com.disney.wdpro.dine.mvvm.booking.search.resources;

import android.content.Context;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dine.model.DineTime;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.dine.util.DineConstants;
import com.disney.wdpro.dine.util.DineCrashHelper;
import com.disney.wdpro.dine.util.resource.DineDateTimeResourceWrapper;
import java.util.Calendar;
import java.util.Date;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.text.StringsKt;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ'\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001e\u001a\u00020\u00102\b\u0010\u001d\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u001e\u0010\u0016J\u000f\u0010\u001f\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0010H\u0016¢\u0006\u0004\b!\u0010 J\u000f\u0010\"\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\"\u0010 J\u000f\u0010#\u001a\u00020\u0010H\u0016¢\u0006\u0004\b#\u0010 J\u0017\u0010$\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b$\u0010\u0018J\u000f\u0010%\u001a\u00020\u0010H\u0016¢\u0006\u0004\b%\u0010 J!\u0010(\u001a\u00020\u00102\u0006\u0010'\u001a\u00020&2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0010H\u0016¢\u0006\u0004\b*\u0010 J\u000f\u0010+\u001a\u00020\u0010H\u0016¢\u0006\u0004\b+\u0010 J\u000f\u0010,\u001a\u00020\u0010H\u0016¢\u0006\u0004\b,\u0010 J\u000f\u0010-\u001a\u00020\u0010H\u0016¢\u0006\u0004\b-\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010.R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010/R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00100¨\u00061"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/search/resources/SearchResourceWrapperImpl;", "Lcom/disney/wdpro/dine/mvvm/booking/search/resources/SearchResourceWrapper;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/commons/x;", DineCrashHelper.DINE_RESERVATION_TIME, "Lcom/disney/wdpro/dine/util/resource/DineDateTimeResourceWrapper;", "dateTimeResourceWrapper", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/dine/util/resource/DineDateTimeResourceWrapper;)V", "", "partySize", "Lcom/disney/wdpro/dine/model/DineTime;", "dineTime", "Ljava/util/Calendar;", "calendar", "", "getAvailabilityLoaderMealPeriodMessage", "(ILcom/disney/wdpro/dine/model/DineTime;Ljava/util/Calendar;)Ljava/lang/String;", "getAvailabilityLoaderTimeIntervalMessage", "originalMessage", "getEllipsizedMessage", "(Ljava/lang/String;)Ljava/lang/String;", "getNoAvailabilityMealPeriodMessage", "(Lcom/disney/wdpro/dine/model/DineTime;)Ljava/lang/String;", "fromCalendar", "toCalendar", "getNoAvailabilityTimeIntervalMessage", "(Ljava/util/Calendar;Ljava/util/Calendar;)Ljava/lang/String;", "facilityId", "getNoSchedulesMessage", "getCalendarMainHeaderLabel", "()Ljava/lang/String;", "getOpenCalendarConfigName", "getClosedCalendarConfigName", "getSearchGenericError", "getFormattedDineTimeLabel", "getEmptyFilterMessage", "", "showAvailableTimesScreen", "getBookingSearchResultTitle", "(ZLjava/lang/String;)Ljava/lang/String;", "getBookingSearchTimeNow", "getNoRestaurantsAvailableTitle", "getNoRestaurantsAvailableMessage", "getNoRestaurantsAvailableButton", "Landroid/content/Context;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/dine/util/resource/DineDateTimeResourceWrapper;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SearchResourceWrapperImpl implements SearchResourceWrapper {

    @NotNull
    private final Context context;

    @NotNull
    private final DineDateTimeResourceWrapper dateTimeResourceWrapper;

    @NotNull
    private final x time;

    @Inject
    public SearchResourceWrapperImpl(@NotNull Context context, @NotNull x xVar, @NotNull DineDateTimeResourceWrapper dineDateTimeResourceWrapper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(xVar, DineCrashHelper.DINE_RESERVATION_TIME);
        Intrinsics.checkNotNullParameter(dineDateTimeResourceWrapper, "dateTimeResourceWrapper");
        this.context = context;
        this.time = xVar;
        this.dateTimeResourceWrapper = dineDateTimeResourceWrapper;
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.search.resources.SearchResourceWrapper
    @NotNull
    public String getAvailabilityLoaderMealPeriodMessage(int partySize, @NotNull DineTime dineTime, @NotNull Calendar calendar) {
        Intrinsics.checkNotNullParameter(dineTime, "dineTime");
        Intrinsics.checkNotNullParameter(calendar, "calendar");
        Context context = this.context;
        String string = context.getString(R.string.dine_booking_loader_facilities_mealperiod, dineTime.getFormattedTime(context, this.time), Integer.valueOf(partySize), this.time.s().format(calendar.getTime()));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.search.resources.SearchResourceWrapper
    @NotNull
    public String getAvailabilityLoaderTimeIntervalMessage(int partySize, @NotNull DineTime dineTime, @NotNull Calendar calendar) {
        Intrinsics.checkNotNullParameter(dineTime, "dineTime");
        Intrinsics.checkNotNullParameter(calendar, "calendar");
        Context context = this.context;
        String string = context.getString(R.string.dine_booking_loader_facilities_time, dineTime.getFormattedTime(context, this.time), Integer.valueOf(partySize), this.time.s().format(calendar.getTime()));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.search.resources.SearchResourceWrapper
    @NotNull
    public String getBookingSearchResultTitle(boolean showAvailableTimesScreen, @Nullable String facilityId) {
        if (showAvailableTimesScreen && facilityId != null && StringsKt.contains((CharSequence) facilityId, (CharSequence) DineConstants.DINING_EVENT_ENTITY_TYPE, true)) {
            String string = this.context.getString(R.string.dine_booking_search_result_title_for_dine_packages);
            Intrinsics.checkNotNull(string);
            return string;
        }
        String string2 = this.context.getString(R.string.dine_booking_search_result_title);
        Intrinsics.checkNotNull(string2);
        return string2;
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.search.resources.SearchResourceWrapper
    @NotNull
    public String getBookingSearchTimeNow() {
        String string = this.context.getString(R.string.dine_booking_search_time_now);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.search.resources.SearchResourceWrapper
    @NotNull
    public String getCalendarMainHeaderLabel() {
        String string = this.context.getString(R.string.calendar_select_a_date);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.search.resources.SearchResourceWrapper
    @NotNull
    public String getClosedCalendarConfigName() {
        String string = this.context.getString(R.string.dine_ui_closed_calendar_config_name);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.search.resources.SearchResourceWrapper
    @NotNull
    public String getEllipsizedMessage(@NotNull String originalMessage) {
        Intrinsics.checkNotNullParameter(originalMessage, "originalMessage");
        String string = this.context.getString(R.string.dine_booking_message_ellipsized, originalMessage);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.search.resources.SearchResourceWrapper
    @NotNull
    public String getEmptyFilterMessage() {
        String string = this.context.getString(R.string.dine_booking_filter_try_selecting_different);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.search.resources.SearchResourceWrapper
    @NotNull
    public String getFormattedDineTimeLabel(@NotNull DineTime dineTime) {
        Intrinsics.checkNotNullParameter(dineTime, "dineTime");
        String formattedTime = dineTime.getFormattedTime(this.context, this.time);
        Intrinsics.checkNotNullExpressionValue(formattedTime, "getFormattedTime(...)");
        return formattedTime;
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.search.resources.SearchResourceWrapper
    @NotNull
    public String getNoAvailabilityMealPeriodMessage(@NotNull DineTime dineTime) {
        Intrinsics.checkNotNullParameter(dineTime, "dineTime");
        Context context = this.context;
        String string = context.getString(R.string.dine_booking_search_meal_period_no_results, dineTime.getFormattedTime(context, this.time));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.search.resources.SearchResourceWrapper
    @NotNull
    public String getNoAvailabilityTimeIntervalMessage(@NotNull Calendar fromCalendar, @NotNull Calendar toCalendar) {
        Intrinsics.checkNotNullParameter(fromCalendar, "fromCalendar");
        Intrinsics.checkNotNullParameter(toCalendar, "toCalendar");
        Context context = this.context;
        int i = R.string.dine_booking_search_time_selection_no_results;
        DineDateTimeResourceWrapper dineDateTimeResourceWrapper = this.dateTimeResourceWrapper;
        Date time = fromCalendar.getTime();
        Intrinsics.checkNotNullExpressionValue(time, "getTime(...)");
        String formattedTimeBasedOnSystemSettings = dineDateTimeResourceWrapper.getFormattedTimeBasedOnSystemSettings(time);
        DineDateTimeResourceWrapper dineDateTimeResourceWrapper2 = this.dateTimeResourceWrapper;
        Date time2 = toCalendar.getTime();
        Intrinsics.checkNotNullExpressionValue(time2, "getTime(...)");
        String string = context.getString(i, formattedTimeBasedOnSystemSettings, dineDateTimeResourceWrapper2.getFormattedTimeBasedOnSystemSettings(time2));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.search.resources.SearchResourceWrapper
    @NotNull
    public String getNoRestaurantsAvailableButton() {
        String string = this.context.getString(R.string.dine_check_in_close);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.search.resources.SearchResourceWrapper
    @NotNull
    public String getNoRestaurantsAvailableMessage() {
        String string = this.context.getString(R.string.dine_check_in_no_restaurants_available_message);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.search.resources.SearchResourceWrapper
    @NotNull
    public String getNoRestaurantsAvailableTitle() {
        String string = this.context.getString(R.string.dine_check_in_no_restaurants_available_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.search.resources.SearchResourceWrapper
    @NotNull
    public String getNoSchedulesMessage(@Nullable String facilityId) {
        if (facilityId == null || !StringsKt.contains$default((CharSequence) facilityId, (CharSequence) DineConstants.RESTAURANT_ENTITY_TYPE, false, 2, (Object) null)) {
            String string = this.context.getString(R.string.dine_booking_search_no_schedule_event_or_show);
            Intrinsics.checkNotNull(string);
            return string;
        }
        String string2 = this.context.getString(R.string.dine_booking_search_no_schedule_dining);
        Intrinsics.checkNotNull(string2);
        return string2;
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.search.resources.SearchResourceWrapper
    @NotNull
    public String getOpenCalendarConfigName() {
        String string = this.context.getString(R.string.dine_ui_open_calendar_config_name);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.search.resources.SearchResourceWrapper
    @NotNull
    public String getSearchGenericError() {
        String string = this.context.getString(R.string.dine_booking_search_generic_error_message);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
