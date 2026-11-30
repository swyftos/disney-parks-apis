package com.disney.wdpro.commercecheckout.util;

import com.disney.wdpro.commercecheckout.ui.mvp.presenters.helper.CreditCardInfoHelper;
import com.disney.wdpro.paymentsui.utils.CardValidator;
import com.disney.wdpro.service.model.Card;
import com.disney.wdpro.service.model.payment.CardPaymentMethod;
import com.disney.wdpro.service.util.CreditCardUtils;
import com.google.common.base.o;
import com.google.common.base.s;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005H\u0007J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0007H\u0002J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0007J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000eH\u0007J\u0012\u0010\u0012\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000eH\u0007¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/commercecheckout/util/CardPaymentMethodUtils;", "", "<init>", "()V", "findPaymentMethodForCard", "Lcom/disney/wdpro/service/model/payment/CardPaymentMethod;", "selectedCard", "Lcom/disney/wdpro/service/model/Card;", "paymentMethod", "areSameCards", "", "firstCard", "secondCard", "getCardImageFromCardType", "", "creditCardType", "Lcom/disney/wdpro/service/util/CreditCardUtils$CreditCardType;", "cardSubType", "getCardNameFromCardType", "commerce-checkout-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CardPaymentMethodUtils {

    @NotNull
    public static final CardPaymentMethodUtils INSTANCE = new CardPaymentMethodUtils();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CreditCardUtils.CreditCardType.values().length];
            try {
                iArr[CreditCardUtils.CreditCardType.VISA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CreditCardUtils.CreditCardType.VISA_DISNEY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CreditCardUtils.CreditCardType.MASTERCARD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CreditCardUtils.CreditCardType.DISCOVER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[CreditCardUtils.CreditCardType.AMERICAN_EXPRESS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[CreditCardUtils.CreditCardType.DINERS_CLUB.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[CreditCardUtils.CreditCardType.JCB.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private CardPaymentMethodUtils() {
    }

    private final boolean areSameCards(Card firstCard, Card secondCard) {
        if (firstCard == secondCard) {
            return true;
        }
        CreditCardUtils.CreditCardType.Companion companion = CreditCardUtils.CreditCardType.Companion;
        CreditCardUtils.CreditCardType fromName = companion.getFromName(firstCard.getCardType());
        if (fromName == null) {
            fromName = companion.getFromShortName(firstCard.getCardType());
        }
        CreditCardUtils.CreditCardType fromName2 = companion.getFromName(secondCard.getCardType());
        if (fromName2 == null) {
            fromName2 = companion.getFromShortName(secondCard.getCardType());
        }
        return o.a(firstCard.getBillingAddress(), secondCard.getBillingAddress()) && o.a(firstCard.getCardNumber(), secondCard.getCardNumber()) && o.a(firstCard.getCardHolderName(), secondCard.getCardHolderName()) && o.a(firstCard.getPaymentMethodType(), secondCard.getPaymentMethodType()) && o.a(fromName, fromName2);
    }

    @JvmStatic
    @Nullable
    public static final CardPaymentMethod findPaymentMethodForCard(@NotNull Card selectedCard, @NotNull CardPaymentMethod paymentMethod) {
        Intrinsics.checkNotNullParameter(selectedCard, "selectedCard");
        Intrinsics.checkNotNullParameter(paymentMethod, "paymentMethod");
        s.s(selectedCard);
        s.s(paymentMethod);
        if (INSTANCE.areSameCards(selectedCard, paymentMethod.getCard())) {
            return paymentMethod;
        }
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @JvmStatic
    @NotNull
    public static final String getCardImageFromCardType(@Nullable CreditCardUtils.CreditCardType creditCardType) throws NoWhenBranchMatchedException {
        if (creditCardType == null) {
            return "";
        }
        try {
            switch (WhenMappings.$EnumSwitchMapping$0[creditCardType.ordinal()]) {
                case 1:
                    Object obj = CardValidator.INSTANCE.getCardImages("m").get("vis");
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                    return (String) obj;
                case 2:
                    Object obj2 = CardValidator.INSTANCE.getCardImages("m").get("dvis");
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
                    return (String) obj2;
                case 3:
                    Object obj3 = CardValidator.INSTANCE.getCardImages("m").get("mas");
                    Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.String");
                    return (String) obj3;
                case 4:
                    Object obj4 = CardValidator.INSTANCE.getCardImages("m").get("dnn");
                    Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.String");
                    return (String) obj4;
                case RecyclerViewConstants.SELECTED_TICKET_PRICE_PER_COUNT /* 5 */:
                    Object obj5 = CardValidator.INSTANCE.getCardImages("m").get("amx");
                    Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type kotlin.String");
                    return (String) obj5;
                case RecyclerViewConstants.PRICE_CHANGE_DESCRIPTION_ITEM /* 6 */:
                    Object obj6 = CardValidator.INSTANCE.getCardImages("m").get("din");
                    Intrinsics.checkNotNull(obj6, "null cannot be cast to non-null type kotlin.String");
                    return (String) obj6;
                case RecyclerViewConstants.PRICE_CHANGE_ITEM /* 7 */:
                    Object obj7 = CardValidator.INSTANCE.getCardImages("m").get("jcb");
                    Intrinsics.checkNotNull(obj7, "null cannot be cast to non-null type kotlin.String");
                    return (String) obj7;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        } catch (Exception unused) {
            return "";
        }
    }

    @JvmStatic
    @NotNull
    public static final String getCardNameFromCardType(@Nullable String cardSubType) {
        if (cardSubType != null) {
            try {
                if (Intrinsics.areEqual(cardSubType, "AMX")) {
                    return CreditCardUtils.CreditCardType.AMERICAN_EXPRESS.getName();
                }
                if (Intrinsics.areEqual(cardSubType, "MAS")) {
                    return CreditCardUtils.CreditCardType.MASTERCARD.getName();
                }
                if (Intrinsics.areEqual(cardSubType, "DNN")) {
                    return CreditCardUtils.CreditCardType.DISCOVER.getName();
                }
                if (Intrinsics.areEqual(cardSubType, "DIN")) {
                    return CreditCardUtils.CreditCardType.DINERS_CLUB.getName();
                }
                if (Intrinsics.areEqual(cardSubType, "JCB")) {
                    return CreditCardUtils.CreditCardType.JCB.getName();
                }
                if (Intrinsics.areEqual(cardSubType, "CUP")) {
                    return "China Union Pay";
                }
                CreditCardUtils.CreditCardType creditCardType = CreditCardUtils.CreditCardType.VISA;
                if (Intrinsics.areEqual(cardSubType, creditCardType.getShortName())) {
                    return creditCardType.getName();
                }
                CreditCardUtils.CreditCardType creditCardType2 = CreditCardUtils.CreditCardType.VISA_DISNEY;
                if (Intrinsics.areEqual(cardSubType, creditCardType2.getShortName())) {
                    return creditCardType2.getName();
                }
                CreditCardUtils.CreditCardType creditCardType3 = CreditCardUtils.CreditCardType.MASTERCARD;
                if (Intrinsics.areEqual(cardSubType, creditCardType3.getShortName())) {
                    return creditCardType3.getName();
                }
                CreditCardUtils.CreditCardType creditCardType4 = CreditCardUtils.CreditCardType.DISCOVER;
                if (Intrinsics.areEqual(cardSubType, creditCardType4.getShortName())) {
                    return creditCardType4.getName();
                }
                CreditCardUtils.CreditCardType creditCardType5 = CreditCardUtils.CreditCardType.AMERICAN_EXPRESS;
                if (Intrinsics.areEqual(cardSubType, creditCardType5.getShortName())) {
                    return creditCardType5.getName();
                }
                CreditCardUtils.CreditCardType creditCardType6 = CreditCardUtils.CreditCardType.DINERS_CLUB;
                if (Intrinsics.areEqual(cardSubType, creditCardType6.getShortName())) {
                    return creditCardType6.getName();
                }
                CreditCardUtils.CreditCardType creditCardType7 = CreditCardUtils.CreditCardType.JCB;
                if (Intrinsics.areEqual(cardSubType, creditCardType7.getShortName())) {
                    return creditCardType7.getName();
                }
                if (Intrinsics.areEqual(cardSubType, "AMEX")) {
                    return creditCardType5.getName();
                }
                if (Intrinsics.areEqual(cardSubType, "DINERS_CLUB")) {
                    return creditCardType6.getName();
                }
                if (Intrinsics.areEqual(cardSubType, CreditCardInfoHelper.BOOKING_SERVICE_DISNEY_VISA_CARD_SUBTYPE)) {
                    return "Disney Visa";
                }
            } catch (Exception unused) {
            }
        }
        return "";
    }

    @JvmStatic
    @NotNull
    public static final String getCardImageFromCardType(@Nullable String cardSubType) {
        if (cardSubType != null) {
            try {
                if (Intrinsics.areEqual(cardSubType, "AMX")) {
                    Object obj = CardValidator.INSTANCE.getCardImages("m").get("amx");
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                    return (String) obj;
                }
                if (Intrinsics.areEqual(cardSubType, "MAS")) {
                    Object obj2 = CardValidator.INSTANCE.getCardImages("m").get("mas");
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
                    return (String) obj2;
                }
                if (Intrinsics.areEqual(cardSubType, "DNN")) {
                    Object obj3 = CardValidator.INSTANCE.getCardImages("m").get("dnn");
                    Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.String");
                    return (String) obj3;
                }
                if (Intrinsics.areEqual(cardSubType, "DIN")) {
                    Object obj4 = CardValidator.INSTANCE.getCardImages("m").get("din");
                    Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.String");
                    return (String) obj4;
                }
                if (Intrinsics.areEqual(cardSubType, "JCB")) {
                    Object obj5 = CardValidator.INSTANCE.getCardImages("m").get("jcb");
                    Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type kotlin.String");
                    return (String) obj5;
                }
                if (Intrinsics.areEqual(cardSubType, "CUP")) {
                    Object obj6 = CardValidator.INSTANCE.getCardImages("m").get("cup");
                    Intrinsics.checkNotNull(obj6, "null cannot be cast to non-null type kotlin.String");
                    return (String) obj6;
                }
                if (Intrinsics.areEqual(cardSubType, CreditCardUtils.CreditCardType.VISA.getShortName())) {
                    Object obj7 = CardValidator.INSTANCE.getCardImages("m").get("vis");
                    Intrinsics.checkNotNull(obj7, "null cannot be cast to non-null type kotlin.String");
                    return (String) obj7;
                }
                if (Intrinsics.areEqual(cardSubType, CreditCardUtils.CreditCardType.VISA_DISNEY.getShortName())) {
                    Object obj8 = CardValidator.INSTANCE.getCardImages("m").get("dvis");
                    Intrinsics.checkNotNull(obj8, "null cannot be cast to non-null type kotlin.String");
                    return (String) obj8;
                }
                if (Intrinsics.areEqual(cardSubType, CreditCardUtils.CreditCardType.MASTERCARD.getShortName())) {
                    Object obj9 = CardValidator.INSTANCE.getCardImages("m").get("mas");
                    Intrinsics.checkNotNull(obj9, "null cannot be cast to non-null type kotlin.String");
                    return (String) obj9;
                }
                if (Intrinsics.areEqual(cardSubType, CreditCardUtils.CreditCardType.DISCOVER.getShortName())) {
                    Object obj10 = CardValidator.INSTANCE.getCardImages("m").get("dnn");
                    Intrinsics.checkNotNull(obj10, "null cannot be cast to non-null type kotlin.String");
                    return (String) obj10;
                }
                if (Intrinsics.areEqual(cardSubType, CreditCardUtils.CreditCardType.AMERICAN_EXPRESS.getShortName())) {
                    Object obj11 = CardValidator.INSTANCE.getCardImages("m").get("amx");
                    Intrinsics.checkNotNull(obj11, "null cannot be cast to non-null type kotlin.String");
                    return (String) obj11;
                }
                if (Intrinsics.areEqual(cardSubType, CreditCardUtils.CreditCardType.DINERS_CLUB.getShortName())) {
                    Object obj12 = CardValidator.INSTANCE.getCardImages("m").get("din");
                    Intrinsics.checkNotNull(obj12, "null cannot be cast to non-null type kotlin.String");
                    return (String) obj12;
                }
                if (Intrinsics.areEqual(cardSubType, CreditCardUtils.CreditCardType.JCB.getShortName())) {
                    Object obj13 = CardValidator.INSTANCE.getCardImages("m").get("jcb");
                    Intrinsics.checkNotNull(obj13, "null cannot be cast to non-null type kotlin.String");
                    return (String) obj13;
                }
                if (Intrinsics.areEqual(cardSubType, "AMEX")) {
                    Object obj14 = CardValidator.INSTANCE.getCardImages("m").get("amx");
                    Intrinsics.checkNotNull(obj14, "null cannot be cast to non-null type kotlin.String");
                    return (String) obj14;
                }
                if (Intrinsics.areEqual(cardSubType, "DINERS_CLUB")) {
                    Object obj15 = CardValidator.INSTANCE.getCardImages("m").get("din");
                    Intrinsics.checkNotNull(obj15, "null cannot be cast to non-null type kotlin.String");
                    return (String) obj15;
                }
                if (Intrinsics.areEqual(cardSubType, CreditCardInfoHelper.BOOKING_SERVICE_DISNEY_VISA_CARD_SUBTYPE)) {
                    Object obj16 = CardValidator.INSTANCE.getCardImages("m").get("dvis");
                    Intrinsics.checkNotNull(obj16, "null cannot be cast to non-null type kotlin.String");
                    return (String) obj16;
                }
            } catch (Exception unused) {
            }
        }
        return "";
    }
}
