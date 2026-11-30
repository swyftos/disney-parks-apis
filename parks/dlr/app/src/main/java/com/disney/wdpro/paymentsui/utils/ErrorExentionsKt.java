package com.disney.wdpro.paymentsui.utils;

import android.content.Context;
import com.disney.wdpro.payments.models.BaseCardDetails;
import com.disney.wdpro.payments.models.ProcessedCards;
import com.disney.wdpro.payments.models.SubContent.ContentCopyData;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEventKt;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.paymentsui.model.DpayDeclineError;
import com.disney.wdpro.paymentsui.model.DpaySystemError;
import com.disney.wdpro.paymentsui.viewmodel.CreditCardEntryViewModel;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModel;
import com.disney.wdpro.paymentsui.viewmodel.StoredValueEntryViewModel;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000B\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aB\u0010\u0000\u001a\n\u0018\u00010\u0001j\u0004\u0018\u0001`\u0002*\u00060\u0001j\u0002`\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u001a*\u0010\f\u001a\n\u0018\u00010\u0001j\u0004\u0018\u0001`\u0002*\u00060\u0001j\u0002`\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u001a\u0012\u0010\r\u001a\u00020\u000e*\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011\u001a\u0012\u0010\r\u001a\u00020\u000e*\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0013\u001a\u0012\u0010\u0014\u001a\u00020\u000e*\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0013¨\u0006\u0015"}, d2 = {"getDeclinedCardError", "Ljava/lang/Error;", "Lkotlin/Error;", "context", "Landroid/content/Context;", "processedCards", "Lcom/disney/wdpro/payments/models/ProcessedCards;", "displayCards", "", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "error", "", "getSuggestedErrorMessage", "isCardInWalletOrOrder", "", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "creditCardEntryViewModel", "Lcom/disney/wdpro/paymentsui/viewmodel/CreditCardEntryViewModel;", "storedValueEntryViewModel", "Lcom/disney/wdpro/paymentsui/viewmodel/StoredValueEntryViewModel;", "isCardNicknameInWalletOrOrder", "dpay-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nErrorExentions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ErrorExentions.kt\ncom/disney/wdpro/paymentsui/utils/ErrorExentionsKt\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,72:1\n216#2:73\n217#2:76\n1869#3,2:74\n*S KotlinDebug\n*F\n+ 1 ErrorExentions.kt\ncom/disney/wdpro/paymentsui/utils/ErrorExentionsKt\n*L\n16#1:73\n16#1:76\n17#1:74,2\n*E\n"})
public final class ErrorExentionsKt {
    @Nullable
    public static final Error getDeclinedCardError(@NotNull Error error, @Nullable Context context, @Nullable ProcessedCards processedCards, @NotNull List<DisplayCard> list, @Nullable Throwable th) {
        Intrinsics.checkNotNullParameter(error, "<this>");
        Intrinsics.checkNotNullParameter(list, "displayCards");
        if (processedCards == null) {
            return new DpaySystemError(context != null ? PaymentCopyTextKt.paymentCopy(context, "payment_system_banner_error") : null, th);
        }
        Map<String, BaseCardDetails> declined = processedCards.getDeclined();
        Intrinsics.checkNotNullExpressionValue(declined, "getDeclined(...)");
        for (Map.Entry<String, BaseCardDetails> entry : declined.entrySet()) {
            for (DisplayCard displayCard : list) {
                if (Intrinsics.areEqual(entry.getKey(), displayCard.getDetails().getCardToken())) {
                    String strValueOf = String.valueOf(displayCard.getIssuer());
                    if (Intrinsics.areEqual(strValueOf, PaymentsAnalyticsEventKt.GC_PAYMENT_TYPE)) {
                        return new DpayDeclineError(context != null ? PaymentCopyTextKt.paymentCopy(context, "payment_sv_decline_banner_error", "Disney Gift Card") : null, null);
                    }
                    if (Intrinsics.areEqual(strValueOf, "SV")) {
                        return new DpayDeclineError(context != null ? PaymentCopyTextKt.paymentCopy(context, "payment_sv_decline_banner_error", "Disney Rewards Redemption Card") : null, null);
                    }
                    return new DpayDeclineError(context != null ? PaymentCopyTextKt.paymentCopy(context, "payment_sv_decline_banner_error", "Credit Card") : null, null);
                }
            }
        }
        return new DpaySystemError(context != null ? PaymentCopyTextKt.paymentCopy(context, "payment_system_banner_error") : null, th);
    }

    @Nullable
    public static final Error getSuggestedErrorMessage(@NotNull Error error, @Nullable ProcessedCards processedCards, @Nullable Throwable th) {
        Intrinsics.checkNotNullParameter(error, "<this>");
        String suggestedError = null;
        if (processedCards == null) {
            return null;
        }
        ContentCopyData contentCopyData = CardValidator.INSTANCE.getContentCopyData();
        if (contentCopyData != null) {
            String suggestedErrorKey = processedCards.getSuggestedErrorKey();
            Intrinsics.checkNotNullExpressionValue(suggestedErrorKey, "getSuggestedErrorKey(...)");
            suggestedError = ContentCopyHelperKt.getSuggestedError(contentCopyData, suggestedErrorKey);
        }
        return new DpaySystemError(suggestedError, th);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0033  */
    public static final boolean isCardInWalletOrOrder(@NotNull PaymentViewModel paymentViewModel, @NotNull CreditCardEntryViewModel creditCardEntryViewModel) {
        List list;
        List mutableList;
        List mutableList2;
        Intrinsics.checkNotNullParameter(paymentViewModel, "<this>");
        Intrinsics.checkNotNullParameter(creditCardEntryViewModel, "creditCardEntryViewModel");
        List list2 = (List) paymentViewModel.getDisplayCreditCards().getValue();
        if (list2 == null || (mutableList2 = CollectionsKt.toMutableList(list2)) == null) {
            list = (List) paymentViewModel.getWalletCards().getValue();
            if (list == null && (mutableList = CollectionsKt.toMutableList(list)) != null) {
                String cardToken = creditCardEntryViewModel.getPaymentCard().getCardToken();
                if (!CardHelperKt.isCardInList(mutableList, cardToken != null ? cardToken : "")) {
                    return false;
                }
            }
        } else {
            String cardToken2 = creditCardEntryViewModel.getPaymentCard().getCardToken();
            if (cardToken2 == null) {
                cardToken2 = "";
            }
            if (!CardHelperKt.isCardInList(mutableList2, cardToken2)) {
                list = (List) paymentViewModel.getWalletCards().getValue();
                return list == null ? false : false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0029  */
    public static final boolean isCardNicknameInWalletOrOrder(@NotNull PaymentViewModel paymentViewModel, @NotNull StoredValueEntryViewModel storedValueEntryViewModel) {
        List list;
        List mutableList;
        List mutableList2;
        Intrinsics.checkNotNullParameter(paymentViewModel, "<this>");
        Intrinsics.checkNotNullParameter(storedValueEntryViewModel, "storedValueEntryViewModel");
        List<DisplayCard> storedValueCards = paymentViewModel.getStoredValueCards();
        if (storedValueCards == null || (mutableList2 = CollectionsKt.toMutableList(storedValueCards)) == null) {
            list = (List) paymentViewModel.getWalletCards().getValue();
            if (list == null && (mutableList = CollectionsKt.toMutableList(list)) != null) {
                String nickname = storedValueEntryViewModel.getNickname();
                if (!CardHelperKt.isCardNicknameInList(mutableList, nickname != null ? nickname : "")) {
                    return false;
                }
            }
        } else {
            String nickname2 = storedValueEntryViewModel.getNickname();
            if (nickname2 == null) {
                nickname2 = "";
            }
            if (!CardHelperKt.isCardNicknameInList(mutableList2, nickname2)) {
                list = (List) paymentViewModel.getWalletCards().getValue();
                return list == null ? false : false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0029  */
    public static final boolean isCardInWalletOrOrder(@NotNull PaymentViewModel paymentViewModel, @NotNull StoredValueEntryViewModel storedValueEntryViewModel) {
        List list;
        List mutableList;
        List mutableList2;
        Intrinsics.checkNotNullParameter(paymentViewModel, "<this>");
        Intrinsics.checkNotNullParameter(storedValueEntryViewModel, "storedValueEntryViewModel");
        List<DisplayCard> storedValueCards = paymentViewModel.getStoredValueCards();
        if (storedValueCards != null && (mutableList2 = CollectionsKt.toMutableList(storedValueCards)) != null) {
            String token = storedValueEntryViewModel.getToken();
            if (token == null) {
                token = "";
            }
            if (!CardHelperKt.isCardInList(mutableList2, token)) {
                list = (List) paymentViewModel.getWalletCards().getValue();
                return list == null ? false : false;
            }
        } else {
            list = (List) paymentViewModel.getWalletCards().getValue();
            if (list == null && (mutableList = CollectionsKt.toMutableList(list)) != null) {
                String token2 = storedValueEntryViewModel.getToken();
                if (!CardHelperKt.isCardInList(mutableList, token2 != null ? token2 : "")) {
                    return false;
                }
            }
        }
        return true;
    }
}
