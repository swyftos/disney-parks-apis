package com.disney.wdpro.dine.mvvm.common.flow.confirm;

import com.disney.wdpro.commercecheckout.CheckoutCouchbaseConstants;
import com.disney.wdpro.dine.util.DineCrashHelper;
import com.disney.wdpro.service.model.Card;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0019\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H&J\u0012\u0010\u0007\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\tH&J\u001c\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u0003H&J\b\u0010\r\u001a\u00020\u0005H&J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0003H&J\b\u0010\u0010\u001a\u00020\u0003H&J\b\u0010\u0011\u001a\u00020\u0003H&J\b\u0010\u0012\u001a\u00020\u0003H&J\b\u0010\u0013\u001a\u00020\u0003H&J\b\u0010\u0014\u001a\u00020\u0003H&J\b\u0010\u0015\u001a\u00020\u0003H&J\b\u0010\u0016\u001a\u00020\u0003H&J\b\u0010\u0017\u001a\u00020\u0003H&J>\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u00032\b\b\u0002\u0010\u001a\u001a\u00020\u00052\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0003H&J\b\u0010\u001e\u001a\u00020\u0003H&J\b\u0010\u001f\u001a\u00020\u0003H&J\u0010\u0010 \u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u0003H&¨\u0006\"À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/flow/confirm/ConfirmResourceWrapper;", "", "getDummyCreditCardNumber", "", "getCreditCardResourceIdByType", "", "cardType", "getCreditCardResourceId", "card", "Lcom/disney/wdpro/service/model/Card;", "getFormattedFullName", "firstName", "lastName", "getLoaderMargin", "getConflictItemMessage", "facilityName", "getTotalPaymentHeading", "getTotalPaymentDescription", "getTotalPaymentContentDescription", "getAdvancePaymentHeading", "getAdvancePaymentDescription", "getSubTotalLabel", "getTaxLabel", "getGratuityLabel", "getPersonTypeLabel", DineCrashHelper.DINE_RESERVATION_TYPE, "quantity", CheckoutCouchbaseConstants.ADULT_LABEL, CheckoutCouchbaseConstants.CHILD_LABEL, "infantLabel", "getWDWVisaLabel", "getDLRVisaLabel", "getDineDayNameWithSeparator", "dayName", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ConfirmResourceWrapper {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ String getPersonTypeLabel$default(ConfirmResourceWrapper confirmResourceWrapper, String str, int i, String str2, String str3, String str4, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getPersonTypeLabel");
        }
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return confirmResourceWrapper.getPersonTypeLabel(str, i, (i2 & 4) != 0 ? null : str2, (i2 & 8) != 0 ? null : str3, (i2 & 16) != 0 ? null : str4);
    }

    @NotNull
    String getAdvancePaymentDescription();

    @NotNull
    String getAdvancePaymentHeading();

    @NotNull
    String getConflictItemMessage(@NotNull String facilityName);

    int getCreditCardResourceId(@Nullable Card card);

    int getCreditCardResourceIdByType(@Nullable String cardType);

    @NotNull
    String getDLRVisaLabel();

    @NotNull
    String getDineDayNameWithSeparator(@NotNull String dayName);

    @NotNull
    String getDummyCreditCardNumber();

    @NotNull
    String getFormattedFullName(@Nullable String firstName, @Nullable String lastName);

    @NotNull
    String getGratuityLabel();

    int getLoaderMargin();

    @NotNull
    String getPersonTypeLabel(@NotNull String type, int quantity, @Nullable String adultLabel, @Nullable String childLabel, @Nullable String infantLabel);

    @NotNull
    String getSubTotalLabel();

    @NotNull
    String getTaxLabel();

    @NotNull
    String getTotalPaymentContentDescription();

    @NotNull
    String getTotalPaymentDescription();

    @NotNull
    String getTotalPaymentHeading();

    @NotNull
    String getWDWVisaLabel();
}
