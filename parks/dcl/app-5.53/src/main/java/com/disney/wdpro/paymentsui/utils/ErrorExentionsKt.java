package com.disney.wdpro.paymentsui.utils;

import android.content.Context;
import com.disney.wdpro.R;
import com.disney.wdpro.payments.models.BaseCardDetails;
import com.disney.wdpro.payments.models.ProcessedCards;
import com.disney.wdpro.payments.models.SubContent.ContentCopyData;
import com.disney.wdpro.payments.models.enums.IssuerNameEnum;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.paymentsui.model.DpayDeclineError;
import com.disney.wdpro.paymentsui.model.DpaySystemError;
import com.disney.wdpro.paymentsui.viewmodel.CreditCardEntryViewModel;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModel;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ErrorExentions.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001aI\u0010\u000b\u001a\n\u0018\u00010\u0000j\u0004\u0018\u0001`\u0001*\u00060\u0000j\u0002`\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\f\u001a1\u0010\r\u001a\n\u0018\u00010\u0000j\u0004\u0018\u0001`\u0001*\u00060\u0000j\u0002`\u00012\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\r\u0010\u000e\u001a\u0019\u0010\u0013\u001a\u00020\u0012*\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Ljava/lang/Error;", "Lkotlin/Error;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/payments/models/ProcessedCards;", "processedCards", "", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "displayCards", "", "error", "getDeclinedCardError", "(Ljava/lang/Error;Landroid/content/Context;Lcom/disney/wdpro/payments/models/ProcessedCards;Ljava/util/List;Ljava/lang/Throwable;)Ljava/lang/Error;", "getSuggestedErrorMessage", "(Ljava/lang/Error;Lcom/disney/wdpro/payments/models/ProcessedCards;Ljava/lang/Throwable;)Ljava/lang/Error;", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "Lcom/disney/wdpro/paymentsui/viewmodel/CreditCardEntryViewModel;", "creditCardEntryViewModel", "", "isCardInWalletOrOrder", "(Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;Lcom/disney/wdpro/paymentsui/viewmodel/CreditCardEntryViewModel;)Z", "dpay-ui_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class ErrorExentionsKt {
    public static final Error getDeclinedCardError(Error error, Context context, ProcessedCards processedCards, List<DisplayCard> displayCards, Throwable th) {
        Unit unit;
        String str;
        String string;
        String str2;
        String string2;
        String str3;
        String string3;
        Intrinsics.checkNotNullParameter(error, "<this>");
        Intrinsics.checkNotNullParameter(displayCards, "displayCards");
        if (processedCards != null) {
            Map<String, BaseCardDetails> declined = processedCards.getDeclined();
            Intrinsics.checkNotNullExpressionValue(declined, "processedCards.declined");
            for (Map.Entry<String, BaseCardDetails> entry : declined.entrySet()) {
                for (DisplayCard displayCard : displayCards) {
                    if (Intrinsics.areEqual(entry.getKey(), displayCard.getDetails().getCardToken())) {
                        String strValueOf = String.valueOf(displayCard.getIssuer());
                        if (Intrinsics.areEqual(strValueOf, IssuerNameEnum.GC.name())) {
                            if (context == null || (string3 = context.getString(R.string.payment_sv_decline_banner_error)) == null) {
                                str3 = null;
                            } else {
                                str3 = String.format(string3, Arrays.copyOf(new Object[]{"Disney Gift Card"}, 1));
                                Intrinsics.checkNotNullExpressionValue(str3, "format(this, *args)");
                            }
                            return new DpayDeclineError(str3, null);
                        }
                        if (Intrinsics.areEqual(strValueOf, IssuerNameEnum.SV.name())) {
                            if (context == null || (string2 = context.getString(R.string.payment_sv_decline_banner_error)) == null) {
                                str2 = null;
                            } else {
                                str2 = String.format(string2, Arrays.copyOf(new Object[]{"Disney Rewards Redemption Card"}, 1));
                                Intrinsics.checkNotNullExpressionValue(str2, "format(this, *args)");
                            }
                            return new DpayDeclineError(str2, null);
                        }
                        if (context == null || (string = context.getString(R.string.payment_sv_decline_banner_error)) == null) {
                            str = null;
                        } else {
                            str = String.format(string, Arrays.copyOf(new Object[]{"Credit Card"}, 1));
                            Intrinsics.checkNotNullExpressionValue(str, "format(this, *args)");
                        }
                        return new DpayDeclineError(str, null);
                    }
                }
            }
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            return new DpaySystemError(context != null ? context.getString(R.string.payment_system_banner_error) : null, th);
        }
        return new DpaySystemError(context != null ? context.getString(R.string.payment_system_banner_error) : null, th);
    }

    public static final Error getSuggestedErrorMessage(Error error, ProcessedCards processedCards, Throwable th) {
        Intrinsics.checkNotNullParameter(error, "<this>");
        if (processedCards == null) {
            return null;
        }
        ContentCopyData contentCopyData = CardValidator.INSTANCE.getContentCopyData();
        String suggestedErrorKey = processedCards.getSuggestedErrorKey();
        Intrinsics.checkNotNullExpressionValue(suggestedErrorKey, "it.suggestedErrorKey");
        return new DpaySystemError(ContentCopyHelperKt.getSuggestedError(contentCopyData, suggestedErrorKey), th);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0033  */
    public static final boolean isCardInWalletOrOrder(PaymentViewModel paymentViewModel, CreditCardEntryViewModel creditCardEntryViewModel) {
        List list;
        List mutableList;
        List mutableList2;
        Intrinsics.checkNotNullParameter(paymentViewModel, "<this>");
        Intrinsics.checkNotNullParameter(creditCardEntryViewModel, "creditCardEntryViewModel");
        List list2 = (List) paymentViewModel.getDisplayCreditCards().getValue();
        if (list2 != null && (mutableList2 = CollectionsKt.toMutableList((Collection) list2)) != null) {
            String cardToken = creditCardEntryViewModel.getPaymentCard().getCardToken();
            if (cardToken == null) {
                cardToken = "";
            }
            if (!CardHelperKt.isCardInList(mutableList2, cardToken)) {
                list = (List) paymentViewModel.getWalletCards().getValue();
                return list == null ? false : false;
            }
        } else {
            list = (List) paymentViewModel.getWalletCards().getValue();
            if (list == null && (mutableList = CollectionsKt.toMutableList((Collection) list)) != null) {
                String cardToken2 = creditCardEntryViewModel.getPaymentCard().getCardToken();
                if (!CardHelperKt.isCardInList(mutableList, cardToken2 != null ? cardToken2 : "")) {
                    return false;
                }
            }
        }
        return true;
    }
}
