package com.disney.wdpro.dine.mvvm.modify.confirm.resource;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&J\b\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u0003H&J\b\u0010\u000b\u001a\u00020\u0003H&J\u0012\u0010\f\u001a\u0004\u0018\u00010\u00032\u0006\u0010\r\u001a\u00020\u0003H&¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/confirm/resource/ModifyConfirmResourceWrapper;", "", "getFormattedCreditCardNumber", "", "cardNumber", "getPrimaryContactText", "getEmailText", "getPhoneNumberText", "getModifyServicesErrorTitle", "getModifyServicesErrorMessage", "getConnectionErrorMessage", "getPendedOrAlreadyBookedErrorMessage", "getFormattedPhoneNumber", "phoneNumber", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ModifyConfirmResourceWrapper {
    @NotNull
    String getConnectionErrorMessage();

    @NotNull
    String getEmailText();

    @Nullable
    String getFormattedCreditCardNumber(@Nullable String cardNumber);

    @Nullable
    String getFormattedPhoneNumber(@NotNull String phoneNumber);

    @NotNull
    String getModifyServicesErrorMessage();

    @NotNull
    String getModifyServicesErrorTitle();

    @NotNull
    String getPendedOrAlreadyBookedErrorMessage();

    @NotNull
    String getPhoneNumberText();

    @NotNull
    String getPrimaryContactText();
}
