package com.disney.wdpro.dine.mvvm.booking.confirm.review.resource;

import android.content.Context;
import com.disney.wdpro.dine.ui.R;
import com.google.common.base.y;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\u0007H\u0016J\b\u0010\n\u001a\u00020\u0007H\u0016J\b\u0010\u000b\u001a\u00020\u0007H\u0016J\b\u0010\f\u001a\u00020\u0007H\u0016J \u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0007H\u0016J\u001a\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010\u0014\u001a\u00020\u0007H\u0016J\b\u0010\u0015\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/resource/BookingConfirmResourceWrapperImpl;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/resource/BookingConfirmResourceWrapper;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getServicesErrorTitle", "", "getServicesErrorMessage", "getConfirmGenericErrorTitle", "getConfirmGenericErrorMessage", "getConnectionErrorMessage", "getPendedOrAlreadyBookedErrorMessage", "getCreditCardEntryText", "cardNumber", "expirationMonth", "expirationYear", "getFormattedPhoneNumber", "internationalPrefix", "phoneNumber", "getSignLanguageAccessibilityInfo", "getWheelChairAccessibilityInfo", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BookingConfirmResourceWrapperImpl implements BookingConfirmResourceWrapper {

    @NotNull
    private final Context context;

    @Inject
    public BookingConfirmResourceWrapperImpl(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.confirm.review.resource.BookingConfirmResourceWrapper
    @NotNull
    public String getConfirmGenericErrorMessage() {
        String string = this.context.getString(R.string.booking_banner_error_message);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.confirm.review.resource.BookingConfirmResourceWrapper
    @NotNull
    public String getConfirmGenericErrorTitle() {
        String string = this.context.getString(R.string.booking_banner_error_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.confirm.review.resource.BookingConfirmResourceWrapper
    @NotNull
    public String getConnectionErrorMessage() {
        String string = this.context.getString(R.string.booking_banner_error_connection);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.confirm.review.resource.BookingConfirmResourceWrapper
    @NotNull
    public String getCreditCardEntryText(@NotNull String cardNumber, @NotNull String expirationMonth, @NotNull String expirationYear) {
        Intrinsics.checkNotNullParameter(cardNumber, "cardNumber");
        Intrinsics.checkNotNullParameter(expirationMonth, "expirationMonth");
        Intrinsics.checkNotNullParameter(expirationYear, "expirationYear");
        String string = this.context.getString(R.string.credit_card_entry, cardNumber, expirationMonth, expirationYear);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.confirm.review.resource.BookingConfirmResourceWrapper
    @NotNull
    public String getFormattedPhoneNumber(@NotNull String internationalPrefix, @Nullable String phoneNumber) {
        Intrinsics.checkNotNullParameter(internationalPrefix, "internationalPrefix");
        if (internationalPrefix.length() == 0 || y.b(phoneNumber)) {
            return phoneNumber == null ? "" : phoneNumber;
        }
        String string = this.context.getString(R.string.dine_formatted_international_phone_number, internationalPrefix, phoneNumber);
        Intrinsics.checkNotNull(string);
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.confirm.review.resource.BookingConfirmResourceWrapper
    @NotNull
    public String getPendedOrAlreadyBookedErrorMessage() {
        String string = this.context.getString(R.string.booking_banner_error_pended_or_already_booked);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.confirm.review.resource.BookingConfirmResourceWrapper
    @NotNull
    public String getServicesErrorMessage() {
        String string = this.context.getString(R.string.booking_banner_error_services);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.confirm.review.resource.BookingConfirmResourceWrapper
    @NotNull
    public String getServicesErrorTitle() {
        String string = this.context.getString(R.string.booking_banner_error_services_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.confirm.review.resource.BookingConfirmResourceWrapper
    @NotNull
    public String getSignLanguageAccessibilityInfo() {
        String string = this.context.getString(R.string.dine_booking_search_sign_language_note);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.confirm.review.resource.BookingConfirmResourceWrapper
    @NotNull
    public String getWheelChairAccessibilityInfo() {
        String string = this.context.getString(R.string.dine_booking_search_wheelchair_accessibility_note);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
