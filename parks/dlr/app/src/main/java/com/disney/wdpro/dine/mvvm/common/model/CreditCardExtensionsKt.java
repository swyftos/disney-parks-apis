package com.disney.wdpro.dine.mvvm.common.model;

import com.disney.wdpro.commercecheckout.ui.mvp.presenters.helper.CreditCardInfoHelper;
import com.disney.wdpro.payments.models.enums.IssuerNameEnum;
import com.disney.wdpro.service.model.Card;
import com.disney.wdpro.service.util.CreditCardUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\f\u0010\u0003\u001a\u0004\u0018\u00010\u0004*\u00020\u0001\u001a\f\u0010\u0005\u001a\u0004\u0018\u00010\u0001*\u00020\u0004\u001a\f\u0010\u0006\u001a\u0004\u0018\u00010\u0001*\u00020\u0001¨\u0006\u0007"}, d2 = {"getFormattedExpirationYear", "", "Lcom/disney/wdpro/service/model/Card;", "getCreditCardFromShortNameFromService", "Lcom/disney/wdpro/service/util/CreditCardUtils$CreditCardType;", "getOverriddenNameFromShortNameFromService", "getCardNameFromIssuerName", "dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class CreditCardExtensionsKt {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CreditCardUtils.CreditCardType.values().length];
            try {
                iArr[CreditCardUtils.CreditCardType.MASTERCARD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CreditCardUtils.CreditCardType.VISA_DISNEY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Nullable
    public static final String getCardNameFromIssuerName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (Intrinsics.areEqual(str, IssuerNameEnum.AMX.value())) {
            return CreditCardUtils.CreditCardType.AMERICAN_EXPRESS.getName();
        }
        if (Intrinsics.areEqual(str, IssuerNameEnum.MAS.value())) {
            return getOverriddenNameFromShortNameFromService(CreditCardUtils.CreditCardType.MASTERCARD);
        }
        if (Intrinsics.areEqual(str, IssuerNameEnum.DNN.value())) {
            return CreditCardUtils.CreditCardType.DISCOVER.getName();
        }
        if (Intrinsics.areEqual(str, IssuerNameEnum.DIN.value())) {
            return CreditCardUtils.CreditCardType.DINERS_CLUB.getName();
        }
        if (Intrinsics.areEqual(str, IssuerNameEnum.JCB.value())) {
            return CreditCardUtils.CreditCardType.JCB.getName();
        }
        if (Intrinsics.areEqual(str, IssuerNameEnum.CUP.value())) {
            return "China Union Pay";
        }
        return null;
    }

    @Nullable
    public static final CreditCardUtils.CreditCardType getCreditCardFromShortNameFromService(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        int iHashCode = str.hashCode();
        if (iHashCode == -420007048) {
            if (str.equals("DINERS_CLUB")) {
                return CreditCardUtils.CreditCardType.DINERS_CLUB;
            }
            return null;
        }
        if (iHashCode == 2194) {
            if (str.equals(CreditCardInfoHelper.BOOKING_SERVICE_DISNEY_VISA_CARD_SUBTYPE)) {
                return CreditCardUtils.CreditCardType.VISA_DISNEY;
            }
            return null;
        }
        if (iHashCode == 2012639 && str.equals("AMEX")) {
            return CreditCardUtils.CreditCardType.AMERICAN_EXPRESS;
        }
        return null;
    }

    @NotNull
    public static final String getFormattedExpirationYear(@NotNull Card card) {
        Intrinsics.checkNotNullParameter(card, "<this>");
        String expirationYear = card.getExpirationYear();
        if (expirationYear == null || expirationYear.length() == 0) {
            return "";
        }
        String expirationYear2 = card.getExpirationYear();
        Intrinsics.checkNotNull(expirationYear2);
        return CreditCardUtils.ensureFourDigitYear(expirationYear2);
    }

    @Nullable
    public static final String getOverriddenNameFromShortNameFromService(@NotNull CreditCardUtils.CreditCardType creditCardType) {
        Intrinsics.checkNotNullParameter(creditCardType, "<this>");
        int i = WhenMappings.$EnumSwitchMapping$0[creditCardType.ordinal()];
        if (i != 1) {
            return i != 2 ? creditCardType.getName() : "Disney Visa";
        }
        return "Mastercard";
    }
}
