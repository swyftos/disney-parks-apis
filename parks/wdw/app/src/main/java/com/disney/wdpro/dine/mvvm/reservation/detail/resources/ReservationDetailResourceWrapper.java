package com.disney.wdpro.dine.mvvm.reservation.detail.resources;

import com.disney.wdpro.dine.couchbase.CBDineDetailConstants;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u001a\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u0003H&J\b\u0010\u000b\u001a\u00020\u0003H&J\b\u0010\f\u001a\u00020\u0003H&J\b\u0010\r\u001a\u00020\u0003H&J\b\u0010\u000e\u001a\u00020\bH&J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0003H&J \u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0003H&J\u001a\u0010\u0015\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0017\u001a\u00020\u0003H&J\b\u0010\u0018\u001a\u00020\u0003H&J\b\u0010\u0019\u001a\u00020\u0003H&J\b\u0010\u001a\u001a\u00020\u0003H&J\u0010\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u0003H&J\u0010\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\bH&J\b\u0010\u001f\u001a\u00020\u0003H&J\u0010\u0010 \u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u0003H&¨\u0006\"À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/detail/resources/ReservationDetailResourceWrapper;", "", "getFormattedFullName", "", "firstName", "lastName", "getFakeGuestName", "index", "", "getDetailsExpandableHeaderText", "getNoInfoFoundMessage", "getPriceRangeFacetTitle", "getCuisineTypeFacetTitle", "getExperienceTypeFacetTitle", "getLoaderMargin", "getGuestMessage", "formattedFullName", "getAccessibilityPrice", "priceMeter", "priceDescription", "priceRangeDescriptionOrDefault", "getAccessibilityConfirmationNumber", CBDineDetailConstants.CONFIRMATION_NUMBER, CBDineDetailConstants.CONFIRMATION_NUMBER_ACCESSIBILITY, "getAddOnExpandableHeaderTitle", "getReservationPaymentHeaderTitle", "getTotalPaymentHeading", "getDineDayNameWithSeparator", "dayName", "getDiningPartyHeading", "partyMemberSize", "getCakeImageContentDescription", "getLearnMoreButtonContentDescription", "destinationCode", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ReservationDetailResourceWrapper {
    @NotNull
    String getAccessibilityConfirmationNumber(@Nullable String confirmationNumber, @NotNull String confirmationNumberAccessibility);

    @NotNull
    String getAccessibilityPrice(@NotNull String priceMeter, @NotNull String priceDescription, @NotNull String priceRangeDescriptionOrDefault);

    @NotNull
    String getAddOnExpandableHeaderTitle();

    @NotNull
    String getCakeImageContentDescription();

    @NotNull
    String getCuisineTypeFacetTitle();

    @NotNull
    String getDetailsExpandableHeaderText();

    @NotNull
    String getDineDayNameWithSeparator(@NotNull String dayName);

    @NotNull
    String getDiningPartyHeading(int partyMemberSize);

    @NotNull
    String getExperienceTypeFacetTitle();

    @NotNull
    String getFakeGuestName(int index);

    @NotNull
    String getFormattedFullName(@Nullable String firstName, @Nullable String lastName);

    @NotNull
    String getGuestMessage(@NotNull String formattedFullName);

    @NotNull
    String getLearnMoreButtonContentDescription(@NotNull String destinationCode);

    int getLoaderMargin();

    @NotNull
    String getNoInfoFoundMessage();

    @NotNull
    String getPriceRangeFacetTitle();

    @NotNull
    String getReservationPaymentHeaderTitle();

    @NotNull
    String getTotalPaymentHeading();
}
