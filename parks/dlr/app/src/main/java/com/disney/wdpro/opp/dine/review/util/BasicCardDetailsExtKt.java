package com.disney.wdpro.opp.dine.review.util;

import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.payments.models.enums.CardTypeEnum;
import com.disney.wdpro.payments.models.enums.IssuerNameEnum;
import com.disney.wdpro.paymentsui.model.BasicCardDetails;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\u001a*\u0010\u0004\u001a\u00020\u00052\u0010\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u00072\u0010\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007\u001a&\u0010\n\u001a\u00020\u0005*\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u00072\u0010\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007\u001a\u0014\u0010\f\u001a\u00020\r*\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007\u001a&\u0010\u000e\u001a\u00020\u0005*\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u00072\u0010\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007\u001a\u0014\u0010\u000f\u001a\u00020\r*\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007\u001a\f\u0010\u0010\u001a\u00020\r*\u0004\u0018\u00010\b\u001a&\u0010\u0011\u001a\u00020\u0005*\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u00072\u0010\u0010\u0012\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007\u001a\u0014\u0010\u0013\u001a\u00020\r*\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007\u001a\f\u0010\u0014\u001a\u00020\r*\u0004\u0018\u00010\b\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {BasicCardDetailsExtKt.DISNEY_VISA, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, BasicCardDetailsExtKt.REWARDS_CARD, BasicCardDetailsExtKt.GIFT_CARD, "shouldCallOrderTotal", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "currentPaymentList", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/paymentsui/model/BasicCardDetails;", "updatedPaymentList", "eligiblePaymentMethodChanged", "basicCardDetailsList", "countEligiblePaymentMethods", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "cardProductNameChanged", "cardProductNameHash", "cardProductNameHashCode", "paymentListEquals", "cardDetails", "paymentListHashCode", "cardHashCode", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBasicCardDetailsExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicCardDetailsExt.kt\ncom/disney/wdpro/opp/dine/review/util/BasicCardDetailsExtKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,99:1\n1788#2,4:100\n1#3:104\n*S KotlinDebug\n*F\n+ 1 BasicCardDetailsExt.kt\ncom/disney/wdpro/opp/dine/review/util/BasicCardDetailsExtKt\n*L\n34#1:100,4\n*E\n"})
public final class BasicCardDetailsExtKt {

    @NotNull
    private static final String DISNEY_VISA = "DISNEY_VISA";

    @NotNull
    private static final String GIFT_CARD = "GIFT_CARD";

    @NotNull
    private static final String REWARDS_CARD = "REWARDS_CARD";

    public static final int cardHashCode(@Nullable BasicCardDetails basicCardDetails) {
        IssuerNameEnum issuer;
        CardTypeEnum cardType;
        return Objects.hash(basicCardDetails != null ? basicCardDetails.getMaskedCardNumber() : null, basicCardDetails != null ? basicCardDetails.getCardHolderName() : null, basicCardDetails != null ? basicCardDetails.getExpirationDate() : null, (basicCardDetails == null || (cardType = basicCardDetails.getCardType()) == null) ? null : cardType.value(), (basicCardDetails == null || (issuer = basicCardDetails.getIssuer()) == null) ? null : issuer.value(), basicCardDetails != null ? basicCardDetails.getCardProductName() : null);
    }

    public static final boolean cardProductNameChanged(@Nullable List<BasicCardDetails> list, @Nullable List<BasicCardDetails> list2) {
        return (countEligiblePaymentMethods(list) == 0 || countEligiblePaymentMethods(list2) == 0 || cardProductNameHash(list) == cardProductNameHash(list2)) ? false : true;
    }

    public static final int cardProductNameHash(@Nullable List<BasicCardDetails> list) {
        if (list == null) {
            return 0;
        }
        int iCardProductNameHashCode = 0;
        for (BasicCardDetails basicCardDetails : list) {
            iCardProductNameHashCode += basicCardDetails != null ? cardProductNameHashCode(basicCardDetails) : 0;
        }
        return iCardProductNameHashCode;
    }

    public static final int cardProductNameHashCode(@Nullable BasicCardDetails basicCardDetails) {
        return Objects.hash(basicCardDetails != null ? basicCardDetails.getCardProductName() : null);
    }

    public static final int countEligiblePaymentMethods(@Nullable List<BasicCardDetails> list) {
        int i = 0;
        if (list != null) {
            List<BasicCardDetails> list2 = list;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                return 0;
            }
            for (BasicCardDetails basicCardDetails : list2) {
                if (!Intrinsics.areEqual(basicCardDetails != null ? basicCardDetails.getCardProductName() : null, DISNEY_VISA)) {
                    if (!Intrinsics.areEqual(basicCardDetails != null ? basicCardDetails.getCardProductName() : null, REWARDS_CARD)) {
                        if (Intrinsics.areEqual(basicCardDetails != null ? basicCardDetails.getCardProductName() : null, GIFT_CARD)) {
                        }
                    }
                }
                i++;
                if (i < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        return i;
    }

    public static final boolean eligiblePaymentMethodChanged(@Nullable List<BasicCardDetails> list, @Nullable List<BasicCardDetails> list2) {
        return countEligiblePaymentMethods(list) != countEligiblePaymentMethods(list2);
    }

    public static final boolean paymentListEquals(@Nullable List<BasicCardDetails> list, @Nullable List<BasicCardDetails> list2) {
        return Intrinsics.areEqual(list != null ? Integer.valueOf(paymentListHashCode(list)) : null, list2 != null ? Integer.valueOf(paymentListHashCode(list2)) : null);
    }

    public static final int paymentListHashCode(@Nullable List<BasicCardDetails> list) {
        if (list == null) {
            return 0;
        }
        int iCardHashCode = 0;
        for (BasicCardDetails basicCardDetails : list) {
            iCardHashCode += basicCardDetails != null ? cardHashCode(basicCardDetails) : 0;
        }
        return iCardHashCode;
    }

    public static final boolean shouldCallOrderTotal(@Nullable List<BasicCardDetails> list, @Nullable List<BasicCardDetails> list2) {
        return eligiblePaymentMethodChanged(list, list2) || cardProductNameChanged(list, list2);
    }
}
