package com.disney.wdpro.paymentsui.utils;

import android.widget.LinearLayout;
import com.disney.wdpro.park.r;
import com.disney.wdpro.payments.models.CardDetails;
import com.disney.wdpro.payments.models.CardToken;
import com.disney.wdpro.payments.models.enums.CardTypeEnum;
import com.disney.wdpro.payments.models.enums.IssuerNameEnum;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.paymentsui.view.StoredValueSummaryView;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModel;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000J\n\u0000\n\u0002\u0010\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001a\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u0005\u001a\u001a\u0010\u0000\u001a\u00020\u0006*\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u0007\u001a \u0010\b\u001a\u00020\t*\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\f\u001a\u00020\r\u001a \u0010\u000e\u001a\u00020\t*\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\f\u001a\u00020\r\u001a \u0010\u000f\u001a\u00020\t*\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\f\u001a\u00020\r\u001a\n\u0010\u0010\u001a\u00020\u0011*\u00020\u0012\u001a\n\u0010\u0010\u001a\u00020\t*\u00020\u0013\u001a\n\u0010\u0010\u001a\u00020\t*\u00020\u0003\u001a\u001a\u0010\u0014\u001a\u00020\u0011*\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0003\u001a\n\u0010\u0018\u001a\u00020\u0011*\u00020\u0016¨\u0006\u0019"}, d2 = {"howManyOfWhatType", "", "", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", r.DLR_ENTITY_TYPE_KEY, "Lcom/disney/wdpro/payments/models/enums/IssuerNameEnum;", "", "Lcom/disney/wdpro/payments/models/enums/CardTypeEnum;", "hasNotExceededMaxNumberOfSVCards", "", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "cardList", "cardCount", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel$CardCount;", "hasNotExceededMaxNumberOfGifCards", "hasNotExceededMaxNumberOfRewardsCards", "isDvicCard", "", "Lcom/disney/wdpro/payments/models/CardToken;", "Lcom/disney/wdpro/payments/models/CardDetails;", "disableViewIfCardsCannotBeUsed", "view", "Lcom/disney/wdpro/paymentsui/view/StoredValueSummaryView;", "card", "disableViewAndChildren", "dpay-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDisplayCardExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DisplayCardExtensions.kt\ncom/disney/wdpro/paymentsui/utils/DisplayCardExtensionsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,85:1\n1#2:86\n774#3:87\n865#3,2:88\n774#3:90\n865#3,2:91\n774#3:93\n865#3,2:94\n774#3:96\n865#3,2:97\n774#3:99\n865#3,2:100\n*S KotlinDebug\n*F\n+ 1 DisplayCardExtensions.kt\ncom/disney/wdpro/paymentsui/utils/DisplayCardExtensionsKt\n*L\n17#1:87\n17#1:88,2\n21#1:90\n21#1:91,2\n25#1:93\n25#1:94,2\n33#1:96\n33#1:97,2\n40#1:99\n40#1:100,2\n*E\n"})
public final class DisplayCardExtensionsKt {
    public static final void disableViewAndChildren(@NotNull StoredValueSummaryView storedValueSummaryView) {
        Intrinsics.checkNotNullParameter(storedValueSummaryView, "<this>");
        storedValueSummaryView.setEnabled(false);
        LinearLayout linearLayout = storedValueSummaryView.getBinding().cardSummaryLayout;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "cardSummaryLayout");
        DpayLayoutExtensionsKt.disableAllChildren$default(linearLayout, false, false, 2, (Object) null);
    }

    public static final void disableViewIfCardsCannotBeUsed(@NotNull PaymentViewModel paymentViewModel, @NotNull StoredValueSummaryView storedValueSummaryView, @NotNull DisplayCard displayCard) {
        Intrinsics.checkNotNullParameter(paymentViewModel, "<this>");
        Intrinsics.checkNotNullParameter(storedValueSummaryView, "view");
        Intrinsics.checkNotNullParameter(displayCard, "card");
        if (PaymentViewModelKt.shouldRestrictMixOfStoredValue(paymentViewModel)) {
            disableViewAndChildren(storedValueSummaryView);
            return;
        }
        if (displayCard.getIssuer() == IssuerNameEnum.GC && !PaymentViewModelKt.canAddMoreGiftCards(paymentViewModel)) {
            disableViewAndChildren(storedValueSummaryView);
            return;
        }
        if (displayCard.getIssuer() == IssuerNameEnum.SV && !PaymentViewModelKt.canAddMoreRewardsCards(paymentViewModel)) {
            disableViewAndChildren(storedValueSummaryView);
            return;
        }
        if (DoubleExtensionsKt.isNotPositive((Double) paymentViewModel.remainingAmountToPay().getValue())) {
            disableViewAndChildren(storedValueSummaryView);
            return;
        }
        double orderAmount = paymentViewModel.getOrderAmount();
        Double svTotalApplied$dpay_ui_release = paymentViewModel.getSvTotalApplied$dpay_ui_release();
        if (DoubleExtensionsKt.isNotPositive(Double.valueOf(DoubleExtensionsKt.round(orderAmount - (svTotalApplied$dpay_ui_release != null ? svTotalApplied$dpay_ui_release.doubleValue() : 0.0d), 2)))) {
            disableViewAndChildren(storedValueSummaryView);
        }
    }

    public static final boolean hasNotExceededMaxNumberOfGifCards(@NotNull PaymentViewModel paymentViewModel, @NotNull List<DisplayCard> list, @NotNull PaymentViewModel.Companion companion) {
        Intrinsics.checkNotNullParameter(paymentViewModel, "<this>");
        Intrinsics.checkNotNullParameter(list, "cardList");
        Intrinsics.checkNotNullParameter(companion, "cardCount");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!DoubleExtensionsKt.isNotPositive(Double.valueOf(((DisplayCard) obj).getAppliedAmount()))) {
                arrayList.add(obj);
            }
        }
        Double d = (Double) paymentViewModel.remainingAmountToPay().getValue();
        return d != null && (DoubleExtensionsKt.isNotPositive(Double.valueOf(d.doubleValue())) ^ true) && companion.getSvTotal() > arrayList.size() && companion.getGift() > howManyOfWhatType(arrayList, IssuerNameEnum.GC);
    }

    public static final boolean hasNotExceededMaxNumberOfRewardsCards(@NotNull PaymentViewModel paymentViewModel, @NotNull List<DisplayCard> list, @NotNull PaymentViewModel.Companion companion) {
        Intrinsics.checkNotNullParameter(paymentViewModel, "<this>");
        Intrinsics.checkNotNullParameter(list, "cardList");
        Intrinsics.checkNotNullParameter(companion, "cardCount");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!DoubleExtensionsKt.isNotPositive(Double.valueOf(((DisplayCard) obj).getAppliedAmount()))) {
                arrayList.add(obj);
            }
        }
        Double d = (Double) paymentViewModel.remainingAmountToPay().getValue();
        return d != null && (DoubleExtensionsKt.isNotPositive(Double.valueOf(d.doubleValue())) ^ true) && companion.getSvTotal() > arrayList.size() && companion.getRewards() > howManyOfWhatType(arrayList, IssuerNameEnum.SV);
    }

    public static final boolean hasNotExceededMaxNumberOfSVCards(@NotNull PaymentViewModel paymentViewModel, @NotNull List<DisplayCard> list, @NotNull PaymentViewModel.Companion companion) {
        Intrinsics.checkNotNullParameter(paymentViewModel, "<this>");
        Intrinsics.checkNotNullParameter(list, "cardList");
        Intrinsics.checkNotNullParameter(companion, "cardCount");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!DoubleExtensionsKt.isNotPositive(Double.valueOf(((DisplayCard) obj).getAppliedAmount()))) {
                arrayList.add(obj);
            }
        }
        Double d = (Double) paymentViewModel.remainingAmountToPay().getValue();
        if (d == null || !(!DoubleExtensionsKt.isNotPositive(Double.valueOf(d.doubleValue()))) || companion.getSvTotal() <= arrayList.size()) {
            return false;
        }
        return companion.getGift() > howManyOfWhatType(arrayList, IssuerNameEnum.GC) || companion.getRewards() > howManyOfWhatType(arrayList, IssuerNameEnum.SV);
    }

    public static final int howManyOfWhatType(@Nullable List<DisplayCard> list, @NotNull IssuerNameEnum issuerNameEnum) {
        Intrinsics.checkNotNullParameter(issuerNameEnum, r.DLR_ENTITY_TYPE_KEY);
        if (list == null) {
            return 0;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            DisplayCard displayCard = (DisplayCard) obj;
            if (displayCard.getIssuer() == issuerNameEnum && !DoubleExtensionsKt.isNotPositive(Double.valueOf(displayCard.getAppliedAmount()))) {
                arrayList.add(obj);
            }
        }
        return arrayList.size();
    }

    public static final void isDvicCard(@NotNull CardToken cardToken) {
        Intrinsics.checkNotNullParameter(cardToken, "<this>");
        cardToken.getType();
        CardTypeEnum cardTypeEnum = CardTypeEnum.CREDIT_CARD;
    }

    public static final boolean isDvicCard(@NotNull CardDetails cardDetails) {
        Intrinsics.checkNotNullParameter(cardDetails, "<this>");
        return cardDetails.getType() == CardTypeEnum.DVIC;
    }

    public static final boolean isDvicCard(@NotNull DisplayCard displayCard) {
        Intrinsics.checkNotNullParameter(displayCard, "<this>");
        return isDvicCard(displayCard.getDetails());
    }

    @NotNull
    public static final String howManyOfWhatType(@Nullable List<DisplayCard> list, @NotNull CardTypeEnum cardTypeEnum) {
        int size;
        Intrinsics.checkNotNullParameter(cardTypeEnum, r.DLR_ENTITY_TYPE_KEY);
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                DisplayCard displayCard = (DisplayCard) obj;
                if (displayCard.getDetails().getType() == cardTypeEnum && !DoubleExtensionsKt.isNotPositive(Double.valueOf(displayCard.getAppliedAmount()))) {
                    arrayList.add(obj);
                }
            }
            size = arrayList.size();
        } else {
            size = 0;
        }
        return String.valueOf(size);
    }
}
