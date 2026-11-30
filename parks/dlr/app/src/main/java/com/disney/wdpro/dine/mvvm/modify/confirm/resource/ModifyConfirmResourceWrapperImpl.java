package com.disney.wdpro.dine.mvvm.modify.confirm.resource;

import android.content.Context;
import android.telephony.PhoneNumberUtils;
import com.disney.wdpro.dine.ui.R;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010\t\u001a\u00020\u0007H\u0016J\b\u0010\n\u001a\u00020\u0007H\u0016J\b\u0010\u000b\u001a\u00020\u0007H\u0016J\b\u0010\f\u001a\u00020\u0007H\u0016J\b\u0010\r\u001a\u00020\u0007H\u0016J\b\u0010\u000e\u001a\u00020\u0007H\u0016J\b\u0010\u000f\u001a\u00020\u0007H\u0016J\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0011\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/confirm/resource/ModifyConfirmResourceWrapperImpl;", "Lcom/disney/wdpro/dine/mvvm/modify/confirm/resource/ModifyConfirmResourceWrapper;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getFormattedCreditCardNumber", "", "cardNumber", "getPrimaryContactText", "getEmailText", "getPhoneNumberText", "getModifyServicesErrorTitle", "getModifyServicesErrorMessage", "getConnectionErrorMessage", "getPendedOrAlreadyBookedErrorMessage", "getFormattedPhoneNumber", "phoneNumber", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ModifyConfirmResourceWrapperImpl implements ModifyConfirmResourceWrapper {

    @NotNull
    private final Context context;

    @Inject
    public ModifyConfirmResourceWrapperImpl(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // com.disney.wdpro.dine.mvvm.modify.confirm.resource.ModifyConfirmResourceWrapper
    @NotNull
    public String getConnectionErrorMessage() {
        String string = this.context.getString(R.string.booking_banner_error_connection);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.modify.confirm.resource.ModifyConfirmResourceWrapper
    @NotNull
    public String getEmailText() {
        String string = this.context.getString(R.string.dine_email);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.modify.confirm.resource.ModifyConfirmResourceWrapper
    @Nullable
    public String getFormattedCreditCardNumber(@Nullable String cardNumber) {
        if (cardNumber == null || cardNumber.length() < 4) {
            return null;
        }
        String strSubstring = cardNumber.substring(cardNumber.length() - 4);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return this.context.getString(R.string.dine_credit_card_last_digits_format, strSubstring);
    }

    @Override // com.disney.wdpro.dine.mvvm.modify.confirm.resource.ModifyConfirmResourceWrapper
    @Nullable
    public String getFormattedPhoneNumber(@NotNull String phoneNumber) {
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        return PhoneNumberUtils.formatNumber(phoneNumber, Locale.getDefault().getCountry());
    }

    @Override // com.disney.wdpro.dine.mvvm.modify.confirm.resource.ModifyConfirmResourceWrapper
    @NotNull
    public String getModifyServicesErrorMessage() {
        String string = this.context.getString(R.string.dine_review_error_transactional_banner_message);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.modify.confirm.resource.ModifyConfirmResourceWrapper
    @NotNull
    public String getModifyServicesErrorTitle() {
        String string = this.context.getString(R.string.dine_error_service_banner_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.modify.confirm.resource.ModifyConfirmResourceWrapper
    @NotNull
    public String getPendedOrAlreadyBookedErrorMessage() {
        String string = this.context.getString(R.string.booking_banner_error_pended_or_already_booked);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.modify.confirm.resource.ModifyConfirmResourceWrapper
    @NotNull
    public String getPhoneNumberText() {
        String string = this.context.getString(R.string.dine_phone_number);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.modify.confirm.resource.ModifyConfirmResourceWrapper
    @NotNull
    public String getPrimaryContactText() {
        String string = this.context.getString(R.string.dine_primary_contact);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
