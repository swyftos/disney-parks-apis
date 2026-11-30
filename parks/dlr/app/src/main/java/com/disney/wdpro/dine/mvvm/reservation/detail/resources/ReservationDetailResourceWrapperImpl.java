package com.disney.wdpro.dine.mvvm.reservation.detail.resources;

import android.content.Context;
import com.disney.wdpro.commercecheckout.util.StringUtils;
import com.disney.wdpro.dine.couchbase.CBDineDetailConstants;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.support.accessibility.d;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u001a\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0007H\u0016J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\u0007H\u0016J\b\u0010\u000e\u001a\u00020\u0007H\u0016J\b\u0010\u000f\u001a\u00020\u0007H\u0016J\b\u0010\u0010\u001a\u00020\u0007H\u0016J\b\u0010\u0011\u001a\u00020\u0007H\u0016J\b\u0010\u0012\u001a\u00020\fH\u0016J\u0010\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0007H\u0016J \u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0007H\u0016J\u001a\u0010\u0019\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u001b\u001a\u00020\u0007H\u0016J\b\u0010\u001c\u001a\u00020\u0007H\u0016J\b\u0010\u001d\u001a\u00020\u0007H\u0016J\b\u0010\u001e\u001a\u00020\u0007H\u0016J\u0010\u0010\u001f\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u0007H\u0016J\u0010\u0010!\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\fH\u0016J\b\u0010#\u001a\u00020\u0007H\u0016J\u0010\u0010$\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/detail/resources/ReservationDetailResourceWrapperImpl;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/resources/ReservationDetailResourceWrapper;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getFormattedFullName", "", "firstName", "lastName", "getFakeGuestName", "index", "", "getDetailsExpandableHeaderText", "getNoInfoFoundMessage", "getPriceRangeFacetTitle", "getCuisineTypeFacetTitle", "getExperienceTypeFacetTitle", "getLoaderMargin", "getGuestMessage", "formattedFullName", "getAccessibilityPrice", "priceRangeLabel", "priceMeter", "priceDescription", "getAccessibilityConfirmationNumber", "confirmationNumber", CBDineDetailConstants.CONFIRMATION_NUMBER_ACCESSIBILITY, "getAddOnExpandableHeaderTitle", "getReservationPaymentHeaderTitle", "getTotalPaymentHeading", "getDineDayNameWithSeparator", "dayName", "getDiningPartyHeading", "partyMemberSize", "getCakeImageContentDescription", "getLearnMoreButtonContentDescription", "destinationCode", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nReservationDetailResourceWrapperImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReservationDetailResourceWrapperImpl.kt\ncom/disney/wdpro/dine/mvvm/reservation/detail/resources/ReservationDetailResourceWrapperImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,77:1\n1#2:78\n*E\n"})
public final class ReservationDetailResourceWrapperImpl implements ReservationDetailResourceWrapper {

    @NotNull
    private final Context context;

    @Inject
    public ReservationDetailResourceWrapperImpl(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // com.disney.wdpro.dine.mvvm.reservation.detail.resources.ReservationDetailResourceWrapper
    @NotNull
    public String getAccessibilityConfirmationNumber(@Nullable String confirmationNumber, @NotNull String confirmationNumberAccessibility) {
        Intrinsics.checkNotNullParameter(confirmationNumberAccessibility, CBDineDetailConstants.CONFIRMATION_NUMBER_ACCESSIBILITY);
        if (confirmationNumber == null) {
            return "";
        }
        char[] charArray = confirmationNumber.toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
        String strJoinToString$default = ArraysKt.joinToString$default(charArray, StringUtils.COMMA_SPACE_DELIMITER, confirmationNumberAccessibility + StringUtils.COMMA_SPACE_DELIMITER, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 60, (Object) null);
        return strJoinToString$default == null ? "" : strJoinToString$default;
    }

    @Override // com.disney.wdpro.dine.mvvm.reservation.detail.resources.ReservationDetailResourceWrapper
    @NotNull
    public String getAccessibilityPrice(@NotNull String priceRangeLabel, @NotNull String priceMeter, @NotNull String priceDescription) {
        Intrinsics.checkNotNullParameter(priceRangeLabel, "priceRangeLabel");
        Intrinsics.checkNotNullParameter(priceMeter, "priceMeter");
        Intrinsics.checkNotNullParameter(priceDescription, "priceDescription");
        d dVar = new d(this.context);
        dVar.m(priceRangeLabel);
        dVar.m(com.disney.wdpro.facilityui.adapters.d.e(this.context, priceMeter));
        dVar.f(priceDescription);
        String string = dVar.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.reservation.detail.resources.ReservationDetailResourceWrapper
    @NotNull
    public String getAddOnExpandableHeaderTitle() {
        String string = this.context.getString(R.string.dine_add_on_expandable_header_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.reservation.detail.resources.ReservationDetailResourceWrapper
    @NotNull
    public String getCakeImageContentDescription() {
        String string = this.context.getString(R.string.dine_accessibility_cake_image_text);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.reservation.detail.resources.ReservationDetailResourceWrapper
    @NotNull
    public String getCuisineTypeFacetTitle() {
        String string = this.context.getString(R.string.facet_category_cuisine_type);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.reservation.detail.resources.ReservationDetailResourceWrapper
    @NotNull
    public String getDetailsExpandableHeaderText() {
        String string = this.context.getString(R.string.dine_reservation_details_norgy_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.reservation.detail.resources.ReservationDetailResourceWrapper
    @NotNull
    public String getDineDayNameWithSeparator(@NotNull String dayName) {
        Intrinsics.checkNotNullParameter(dayName, "dayName");
        String string = this.context.getString(R.string.dine_day_name_with_separator, dayName);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.reservation.detail.resources.ReservationDetailResourceWrapper
    @NotNull
    public String getDiningPartyHeading(int partyMemberSize) {
        String string = this.context.getString(R.string.dining_party, Integer.valueOf(partyMemberSize));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.reservation.detail.resources.ReservationDetailResourceWrapper
    @NotNull
    public String getExperienceTypeFacetTitle() {
        String string = this.context.getString(R.string.facet_category_experience_type);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.reservation.detail.resources.ReservationDetailResourceWrapper
    @NotNull
    public String getFakeGuestName(int index) {
        String string = this.context.getString(R.string.dine_ui_fake_guest_name, String.valueOf(index));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.reservation.detail.resources.ReservationDetailResourceWrapper
    @NotNull
    public String getFormattedFullName(@Nullable String firstName, @Nullable String lastName) {
        String string = this.context.getString(R.string.dine_guest_full_name_placeholder, firstName, lastName);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.reservation.detail.resources.ReservationDetailResourceWrapper
    @NotNull
    public String getGuestMessage(@NotNull String formattedFullName) {
        Intrinsics.checkNotNullParameter(formattedFullName, "formattedFullName");
        String string = this.context.getString(R.string.dine_reservation_details_guest_msg, formattedFullName);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.reservation.detail.resources.ReservationDetailResourceWrapper
    @NotNull
    public String getLearnMoreButtonContentDescription(@NotNull String destinationCode) {
        Intrinsics.checkNotNullParameter(destinationCode, "destinationCode");
        String string = this.context.getString(R.string.dine_accessibility_learn_more_button_text, destinationCode);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.reservation.detail.resources.ReservationDetailResourceWrapper
    public int getLoaderMargin() {
        return this.context.getResources().getDimensionPixelSize(R.dimen.dine_view_binder_loader_margin);
    }

    @Override // com.disney.wdpro.dine.mvvm.reservation.detail.resources.ReservationDetailResourceWrapper
    @NotNull
    public String getNoInfoFoundMessage() {
        String string = this.context.getString(R.string.dine_no_info_found);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.reservation.detail.resources.ReservationDetailResourceWrapper
    @NotNull
    public String getPriceRangeFacetTitle() {
        String string = this.context.getString(R.string.facet_category_price_range_type);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.reservation.detail.resources.ReservationDetailResourceWrapper
    @NotNull
    public String getReservationPaymentHeaderTitle() {
        String string = this.context.getString(R.string.dine_reservation_payment);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.reservation.detail.resources.ReservationDetailResourceWrapper
    @NotNull
    public String getTotalPaymentHeading() {
        String string = this.context.getString(R.string.dine_total_payment);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
