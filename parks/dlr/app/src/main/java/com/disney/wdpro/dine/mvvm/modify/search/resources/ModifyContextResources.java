package com.disney.wdpro.dine.mvvm.modify.search.resources;

import android.content.Context;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dine.model.DineAvailabilityPresenter;
import com.disney.wdpro.dine.model.DineTime;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.dine.util.DineCrashHelper;
import com.disney.wdpro.dine.util.TimeFormatUtility;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000e\u001a\u00020\b2\n\u0010\r\u001a\u00060\u000bR\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001a\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001b\u0010\u0019J\u000f\u0010\u001c\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001c\u0010\nJ\u000f\u0010\u001d\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001d\u0010\nJ\u000f\u0010\u001e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001e\u0010\nJ\u000f\u0010\u001f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001f\u0010\nJ\u000f\u0010 \u001a\u00020\bH\u0016¢\u0006\u0004\b \u0010\nJ\u000f\u0010!\u001a\u00020\bH\u0016¢\u0006\u0004\b!\u0010\nJ\u000f\u0010\"\u001a\u00020\bH\u0016¢\u0006\u0004\b\"\u0010\nJ\u0017\u0010#\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b#\u0010\u0019J\u000f\u0010$\u001a\u00020\bH\u0016¢\u0006\u0004\b$\u0010\nJ\u000f\u0010%\u001a\u00020\bH\u0016¢\u0006\u0004\b%\u0010\nJ\u000f\u0010&\u001a\u00020\bH\u0016¢\u0006\u0004\b&\u0010\nJ\u0017\u0010(\u001a\u00020\b2\u0006\u0010'\u001a\u00020\u0010H\u0016¢\u0006\u0004\b(\u0010)R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010*\u001a\u0004\b+\u0010,R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010-\u001a\u0004\b.\u0010/R\u001c\u00102\u001a\n 1*\u0004\u0018\u000100008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103¨\u00064"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/search/resources/ModifyContextResources;", "Lcom/disney/wdpro/dine/mvvm/modify/search/resources/ModifyResources;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/commons/x;", DineCrashHelper.DINE_RESERVATION_TIME, "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/commons/x;)V", "", "getTimesNotAvailableMessage", "()Ljava/lang/String;", "Lcom/disney/wdpro/dine/model/DineAvailabilityPresenter$Offer;", "Lcom/disney/wdpro/dine/model/DineAvailabilityPresenter;", "dineAvailabilityOffer", "getDineAvailabilityOfferTimeFormatted", "(Lcom/disney/wdpro/dine/model/DineAvailabilityPresenter$Offer;)Ljava/lang/String;", "", "partySize", "Lcom/disney/wdpro/dine/model/DineTime;", "dineTime", "Ljava/util/Date;", DineCrashHelper.DINE_SEARCH_SELECTED_DATE, "getDineAvailabilityLoadingMessage", "(ILcom/disney/wdpro/dine/model/DineTime;Ljava/util/Date;)Ljava/lang/String;", "getDineAvailabilityWarningNoAvailable", "(Lcom/disney/wdpro/dine/model/DineTime;)Ljava/lang/String;", "getDineAvailabilityNoAvailableTimesMessage", "getDineAvailabilityNoAvailabilityErrorMessage", "getDineNoScheduleErrorMessage", "getTitleForTimePicker", "getTitlePartySize", "getTitleForAvailableCard", "getPartySizeTooLargeErrorMessage", "getBannerServiceErrorTitle", "getBannerServiceErrorMessage", "getFormattedDineTimeLabel", "getMealPeriodRuleWarningMessage", "getTimeFrameRuleWarningMessage", "getWarningPrefixMessage", "maxDays", "getSearchAvailabilityMessage", "(I)Ljava/lang/String;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "Ljava/text/SimpleDateFormat;", "kotlin.jvm.PlatformType", "shortTimeFormatterSystemBased", "Ljava/text/SimpleDateFormat;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ModifyContextResources implements ModifyResources {

    @NotNull
    private final Context context;
    private final SimpleDateFormat shortTimeFormatterSystemBased;

    @NotNull
    private final x time;

    @Inject
    public ModifyContextResources(@NotNull Context context, @NotNull x xVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(xVar, DineCrashHelper.DINE_RESERVATION_TIME);
        this.context = context;
        this.time = xVar;
        this.shortTimeFormatterSystemBased = TimeFormatUtility.getShortTimeFormatterBasedOnSystemSettings(context, xVar);
    }

    @Override // com.disney.wdpro.dine.mvvm.modify.search.resources.ModifyResources
    @NotNull
    public String getBannerServiceErrorMessage() {
        String string = this.context.getString(R.string.dine_error_service_banner_message);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.modify.search.resources.ModifyResources
    @NotNull
    public String getBannerServiceErrorTitle() {
        String string = this.context.getString(R.string.dine_error_service_banner_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @Override // com.disney.wdpro.dine.mvvm.modify.search.resources.ModifyResources
    @NotNull
    public String getDineAvailabilityLoadingMessage(int partySize, @NotNull DineTime dineTime, @NotNull Date selectedDate) {
        Intrinsics.checkNotNullParameter(dineTime, "dineTime");
        Intrinsics.checkNotNullParameter(selectedDate, DineCrashHelper.DINE_SEARCH_SELECTED_DATE);
        String string = this.context.getString(R.string.dine_fetching_available_time_msg, Integer.valueOf(partySize), TimeFormatUtility.getShortTimeFormatterBasedOnSystemSettings(this.context, this.time).format(dineTime.getCalendarTime().getTime()), this.time.k().format(selectedDate));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.modify.search.resources.ModifyResources
    @NotNull
    public String getDineAvailabilityNoAvailabilityErrorMessage(@NotNull DineTime dineTime) {
        Intrinsics.checkNotNullParameter(dineTime, "dineTime");
        String string = this.context.getString(R.string.dine_error_no_availabilities, this.shortTimeFormatterSystemBased.format(dineTime.getCalendarTime().getTime()));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.modify.search.resources.ModifyResources
    @NotNull
    public String getDineAvailabilityNoAvailableTimesMessage(@NotNull DineTime dineTime) {
        Intrinsics.checkNotNullParameter(dineTime, "dineTime");
        String string = this.context.getString(R.string.dine_error_not_available_time_msg, this.shortTimeFormatterSystemBased.format(dineTime.getCalendarTime().getTime()));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.modify.search.resources.ModifyResources
    @NotNull
    public String getDineAvailabilityOfferTimeFormatted(@NotNull DineAvailabilityPresenter.Offer dineAvailabilityOffer) {
        Intrinsics.checkNotNullParameter(dineAvailabilityOffer, "dineAvailabilityOffer");
        String timeToShow = dineAvailabilityOffer.getTimeToShow(this.context, this.time);
        Intrinsics.checkNotNullExpressionValue(timeToShow, "getTimeToShow(...)");
        return timeToShow;
    }

    @Override // com.disney.wdpro.dine.mvvm.modify.search.resources.ModifyResources
    @NotNull
    public String getDineAvailabilityWarningNoAvailable(@NotNull DineTime dineTime) {
        Intrinsics.checkNotNullParameter(dineTime, "dineTime");
        String string = this.context.getString(R.string.dine_error_selected_time_no_available, this.shortTimeFormatterSystemBased.format(dineTime.getCalendarTime().getTime()));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.modify.search.resources.ModifyResources
    @NotNull
    public String getDineNoScheduleErrorMessage() {
        String string = this.context.getString(R.string.dine_error_no_schedules);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.modify.search.resources.ModifyResources
    @NotNull
    public String getFormattedDineTimeLabel(@NotNull DineTime dineTime) {
        Intrinsics.checkNotNullParameter(dineTime, "dineTime");
        String formattedTime = dineTime.getFormattedTime(this.context, this.time);
        Intrinsics.checkNotNullExpressionValue(formattedTime, "getFormattedTime(...)");
        return formattedTime;
    }

    @Override // com.disney.wdpro.dine.mvvm.modify.search.resources.ModifyResources
    @NotNull
    public String getMealPeriodRuleWarningMessage() {
        String string = this.context.getString(R.string.dine_modify_add_on_warning_meal_period_change_message);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.modify.search.resources.ModifyResources
    @NotNull
    public String getPartySizeTooLargeErrorMessage() {
        String string = this.context.getString(R.string.dine_error_no_availabilities_party_size_too_large);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.modify.search.resources.ModifyResources
    @NotNull
    public String getSearchAvailabilityMessage(int maxDays) {
        String string = this.context.getString(R.string.dine_booking_search_availability, Integer.valueOf(maxDays));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @NotNull
    public final x getTime() {
        return this.time;
    }

    @Override // com.disney.wdpro.dine.mvvm.modify.search.resources.ModifyResources
    @NotNull
    public String getTimeFrameRuleWarningMessage() {
        String string = this.context.getString(R.string.dine_modify_add_on_warning_time_frame_violation);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.modify.search.resources.ModifyResources
    @NotNull
    public String getTimesNotAvailableMessage() {
        String string = this.context.getString(R.string.dine_reservations_no_times_available_msg);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.modify.search.resources.ModifyResources
    @NotNull
    public String getTitleForAvailableCard() {
        String string = this.context.getString(R.string.dine_select_available_time);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.modify.search.resources.ModifyResources
    @NotNull
    public String getTitleForTimePicker() {
        String string = this.context.getString(R.string.dine_ui_pick_time);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.modify.search.resources.ModifyResources
    @NotNull
    public String getTitlePartySize() {
        String string = this.context.getString(R.string.dine_party_size);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.modify.search.resources.ModifyResources
    @NotNull
    public String getWarningPrefixMessage() {
        String string = this.context.getString(R.string.accessibility_alert_prefix);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
