package com.disney.wdpro.sag.checkout.ext;

import com.disney.wdpro.fnb.commons.util.y;
import com.disney.wdpro.payments.models.enums.CardTypeEnum;
import com.disney.wdpro.payments.models.enums.IssuerNameEnum;
import com.disney.wdpro.paymentsui.model.BasicCardDetails;
import com.disney.wdpro.sag.checkout.model.StoredValueCard;
import com.disney.wdpro.sag.data.datasource.database.orders.OrderPaymentMethod;
import com.disney.wdpro.sag.data.model.PaymentMethod;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0004\u001a\u00020\u0005*\u00020\u0006\u001a&\u0010\u0007\u001a\u00020\b*\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\t2\u0010\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\t\u001a&\u0010\u000b\u001a\u00020\b*\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\t2\u0010\u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\t\u001a\u0014\u0010\r\u001a\u00020\u000e*\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\t\u001a&\u0010\u000f\u001a\u00020\b*\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\t2\u0010\u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\t\u001a\u0014\u0010\u0010\u001a\u00020\u000e*\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\t\u001a\f\u0010\u0011\u001a\u00020\u000e*\u0004\u0018\u00010\u0006\u001a&\u0010\u0012\u001a\u00020\b*\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\t2\u0010\u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\t\u001a\u0014\u0010\u0014\u001a\u00020\u000e*\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\t\u001a\f\u0010\u0015\u001a\u00020\u000e*\u0004\u0018\u00010\u0006\u001a(\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\t*\b\u0012\u0004\u0012\u00020\u00170\t2\u0010\u0010\u0018\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\t\u001a\u0016\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\t*\b\u0012\u0004\u0012\u00020\u00060\t\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"PRODUCT_NAME_DISNEY_VISA", "", "PRODUCT_NAME_REWARDS_CARD", "PRODUCT_NAME_GIFT_CARD", "toStoredValueCard", "Lcom/disney/wdpro/sag/checkout/model/StoredValueCard;", "Lcom/disney/wdpro/paymentsui/model/BasicCardDetails;", "eligiblePaymentMethodChanged", "", "", "updatedPaymentList", "eligiblePaymentMethodCountChanged", "basicCardDetailsList", "countEligiblePaymentMethods", "", "cardProductNameChanged", "cardProductNameHash", "cardProductNameHashCode", "paymentListEquals", "cardDetails", "paymentListHashCode", "cardHashCode", "orderAndCompletePaymentMethods", "Lcom/disney/wdpro/sag/data/model/PaymentMethod;", "basicCardDetailsListSorted", "toOrderPaymentMethods", "Lcom/disney/wdpro/sag/data/datasource/database/orders/OrderPaymentMethod;", "scan-and-go-lib_release"}, k = ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPaymentExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaymentExt.kt\ncom/disney/wdpro/sag/checkout/ext/PaymentExtKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,151:1\n1788#2,4:152\n1869#2,2:157\n1563#2:159\n1634#2,3:160\n1#3:156\n*S KotlinDebug\n*F\n+ 1 PaymentExt.kt\ncom/disney/wdpro/sag/checkout/ext/PaymentExtKt\n*L\n45#1:152,4\n120#1:157,2\n141#1:159\n141#1:160,3\n*E\n"})
public final class PaymentExtKt {

    @NotNull
    private static final String PRODUCT_NAME_DISNEY_VISA = "DISNEY_VISA";

    @NotNull
    private static final String PRODUCT_NAME_GIFT_CARD = "GIFT_CARD";

    @NotNull
    private static final String PRODUCT_NAME_REWARDS_CARD = "REWARDS_CARD";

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
                if (!Intrinsics.areEqual(basicCardDetails != null ? basicCardDetails.getCardProductName() : null, PRODUCT_NAME_DISNEY_VISA)) {
                    if (!Intrinsics.areEqual(basicCardDetails != null ? basicCardDetails.getCardProductName() : null, PRODUCT_NAME_REWARDS_CARD)) {
                        if (Intrinsics.areEqual(basicCardDetails != null ? basicCardDetails.getCardProductName() : null, PRODUCT_NAME_GIFT_CARD)) {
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
        return eligiblePaymentMethodCountChanged(list, list2) || cardProductNameChanged(list, list2);
    }

    public static final boolean eligiblePaymentMethodCountChanged(@Nullable List<BasicCardDetails> list, @Nullable List<BasicCardDetails> list2) {
        return countEligiblePaymentMethods(list) != countEligiblePaymentMethods(list2);
    }

    @NotNull
    public static final List<PaymentMethod> orderAndCompletePaymentMethods(@NotNull List<PaymentMethod> list, @Nullable List<BasicCardDetails> list2) {
        Object next;
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        if (list2 != null) {
            for (BasicCardDetails basicCardDetails : list2) {
                if (basicCardDetails != null) {
                    Iterator<T> it = list.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!Intrinsics.areEqual(y.j(((PaymentMethod) next).getCardNumber()), y.j(basicCardDetails.getMaskedCardNumber())));
                    PaymentMethod paymentMethod = (PaymentMethod) next;
                    if (paymentMethod != null) {
                        paymentMethod.setStored(basicCardDetails.isStoredCard());
                        arrayList.add(paymentMethod);
                    }
                }
            }
        }
        return arrayList;
    }

    public static final boolean paymentListEquals(@Nullable List<BasicCardDetails> list, @Nullable List<BasicCardDetails> list2) {
        if (list != null) {
            paymentListHashCode(list);
        }
        if (list2 != null) {
            paymentListHashCode(list2);
        }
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

    @NotNull
    public static final List<OrderPaymentMethod> toOrderPaymentMethods(@NotNull List<BasicCardDetails> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<BasicCardDetails> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (BasicCardDetails basicCardDetails : list2) {
            arrayList.add(new OrderPaymentMethod(basicCardDetails.getCardProductName(), basicCardDetails.getMaskedCardNumber(), basicCardDetails.getCardType().toString(), basicCardDetails.getIssuer(), (float) basicCardDetails.getAppliedAmount(), Boolean.valueOf(basicCardDetails.isStoredCard())));
        }
        return arrayList;
    }

    @NotNull
    public static final StoredValueCard toStoredValueCard(@NotNull BasicCardDetails basicCardDetails) {
        Intrinsics.checkNotNullParameter(basicCardDetails, "<this>");
        return new StoredValueCard(basicCardDetails.getMaskedCardNumber(), basicCardDetails.getCardType(), (float) basicCardDetails.getBalance(), RangesKt.coerceAtLeast(((float) basicCardDetails.getBalance()) - ((float) basicCardDetails.getAppliedAmount()), 0.0f), (float) basicCardDetails.getAppliedAmount());
    }
}
