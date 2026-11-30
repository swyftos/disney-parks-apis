package com.disney.wdpro.dine.mvvm.modify.search.resources;

import com.disney.wdpro.dine.model.DineAvailabilityPresenter;
import com.disney.wdpro.dine.model.DineTime;
import com.disney.wdpro.dine.util.DineCrashHelper;
import java.util.Date;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0014\u0010\u0004\u001a\u00020\u00032\n\u0010\u0005\u001a\u00060\u0006R\u00020\u0007H&J \u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH&J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH&J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH&J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH&J\b\u0010\u0012\u001a\u00020\u0003H&J\b\u0010\u0013\u001a\u00020\u0003H&J\b\u0010\u0014\u001a\u00020\u0003H&J\b\u0010\u0015\u001a\u00020\u0003H&J\b\u0010\u0016\u001a\u00020\u0003H&J\b\u0010\u0017\u001a\u00020\u0003H&J\b\u0010\u0018\u001a\u00020\u0003H&J\u0010\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH&J\b\u0010\u001a\u001a\u00020\u0003H&J\b\u0010\u001b\u001a\u00020\u0003H&J\b\u0010\u001c\u001a\u00020\u0003H&J\u0010\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\nH&¨\u0006\u001fÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/search/resources/ModifyResources;", "", "getTimesNotAvailableMessage", "", "getDineAvailabilityOfferTimeFormatted", "dineAvailabilityOffer", "Lcom/disney/wdpro/dine/model/DineAvailabilityPresenter$Offer;", "Lcom/disney/wdpro/dine/model/DineAvailabilityPresenter;", "getDineAvailabilityLoadingMessage", "partySize", "", "dineTime", "Lcom/disney/wdpro/dine/model/DineTime;", DineCrashHelper.DINE_SEARCH_SELECTED_DATE, "Ljava/util/Date;", "getDineAvailabilityWarningNoAvailable", "getDineAvailabilityNoAvailableTimesMessage", "getDineAvailabilityNoAvailabilityErrorMessage", "getDineNoScheduleErrorMessage", "getTitleForTimePicker", "getTitlePartySize", "getTitleForAvailableCard", "getPartySizeTooLargeErrorMessage", "getBannerServiceErrorTitle", "getBannerServiceErrorMessage", "getFormattedDineTimeLabel", "getMealPeriodRuleWarningMessage", "getTimeFrameRuleWarningMessage", "getWarningPrefixMessage", "getSearchAvailabilityMessage", "maxDays", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ModifyResources {
    @NotNull
    String getBannerServiceErrorMessage();

    @NotNull
    String getBannerServiceErrorTitle();

    @NotNull
    String getDineAvailabilityLoadingMessage(int partySize, @NotNull DineTime dineTime, @NotNull Date selectedDate);

    @NotNull
    String getDineAvailabilityNoAvailabilityErrorMessage(@NotNull DineTime dineTime);

    @NotNull
    String getDineAvailabilityNoAvailableTimesMessage(@NotNull DineTime dineTime);

    @NotNull
    String getDineAvailabilityOfferTimeFormatted(@NotNull DineAvailabilityPresenter.Offer dineAvailabilityOffer);

    @NotNull
    String getDineAvailabilityWarningNoAvailable(@NotNull DineTime dineTime);

    @NotNull
    String getDineNoScheduleErrorMessage();

    @NotNull
    String getFormattedDineTimeLabel(@NotNull DineTime dineTime);

    @NotNull
    String getMealPeriodRuleWarningMessage();

    @NotNull
    String getPartySizeTooLargeErrorMessage();

    @NotNull
    String getSearchAvailabilityMessage(int maxDays);

    @NotNull
    String getTimeFrameRuleWarningMessage();

    @NotNull
    String getTimesNotAvailableMessage();

    @NotNull
    String getTitleForAvailableCard();

    @NotNull
    String getTitleForTimePicker();

    @NotNull
    String getTitlePartySize();

    @NotNull
    String getWarningPrefixMessage();
}
