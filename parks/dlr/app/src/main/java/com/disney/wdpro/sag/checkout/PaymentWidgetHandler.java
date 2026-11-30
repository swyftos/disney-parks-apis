package com.disney.wdpro.sag.checkout;

import com.disney.wdpro.payments.models.ProcessedCards;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEvent;
import com.disney.wdpro.paymentsui.model.BasicCardDetails;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0001&B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0010\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007J\"\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012J\u0018\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012J\u000e\u0010\u0015\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0018J\u0010\u0010\u0019\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007J\u0010\u0010\u001a\u001a\u00020\n2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005J\u000e\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001dJ\"\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001d2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020!0 J \u0010\"\u001a\u00020\n2\u0006\u0010#\u001a\u00020!2\u0006\u0010$\u001a\u00020!2\b\u0010%\u001a\u0004\u0018\u00010\u0012R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/disney/wdpro/sag/checkout/PaymentWidgetHandler;", "", "<init>", "()V", "listener", "Lcom/disney/wdpro/sag/checkout/PaymentWidgetHandler$PaymentWidgetListener;", "basicCardDetailsList", "", "Lcom/disney/wdpro/paymentsui/model/BasicCardDetails;", "onReadyToProcess", "", "ready", "", "onCardsProcessed", "processed", "processedCards", "Lcom/disney/wdpro/payments/models/ProcessedCards;", "throwable", "", "onSessionLoaded", "loaded", "onCanModifyAmount", "onAppliedAmountChange", "card", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "getBasicCardDetailsList", "setListener", "onUserEvent", "event", "Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;", "trackAction", "contextMap", "", "", "onError", "title", "subtitle", "error", "PaymentWidgetListener", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class PaymentWidgetHandler {
    public static final int $stable = 8;

    @Nullable
    private List<BasicCardDetails> basicCardDetailsList;

    @Nullable
    private PaymentWidgetListener listener;

    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0010\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007H&J$\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH&J\u001a\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u000eH&J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0014H&J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0017H&J$\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00172\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001b0\u001aH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001cÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/sag/checkout/PaymentWidgetHandler$PaymentWidgetListener;", "", "onReadyToProcess", "", "ready", "", "basicCardDetailsList", "", "Lcom/disney/wdpro/paymentsui/model/BasicCardDetails;", "onCardsProcessed", "processed", "processedCards", "Lcom/disney/wdpro/payments/models/ProcessedCards;", "throwable", "", "onSessionLoaded", "loaded", "onCanModifyAmount", "onAppliedAmountChange", "card", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "onUserEvent", "event", "Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;", "trackAction", "contextMap", "", "", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public interface PaymentWidgetListener {
        void onAppliedAmountChange(@NotNull DisplayCard card);

        void onCanModifyAmount(boolean ready);

        void onCardsProcessed(boolean processed, @Nullable ProcessedCards processedCards, @Nullable Throwable throwable);

        void onReadyToProcess(boolean ready, @Nullable List<BasicCardDetails> basicCardDetailsList);

        void onSessionLoaded(boolean loaded, @Nullable Throwable throwable);

        void onUserEvent(@NotNull PaymentsAnalyticsEvent event);

        void trackAction(@NotNull PaymentsAnalyticsEvent event, @NotNull Map<String, String> contextMap);
    }

    @Nullable
    public final List<BasicCardDetails> getBasicCardDetailsList() {
        return this.basicCardDetailsList;
    }

    public final void onAppliedAmountChange(@NotNull DisplayCard card) {
        Intrinsics.checkNotNullParameter(card, "card");
        PaymentWidgetListener paymentWidgetListener = this.listener;
        if (paymentWidgetListener != null) {
            paymentWidgetListener.onAppliedAmountChange(card);
        }
    }

    public final void onCanModifyAmount(boolean ready) {
        PaymentWidgetListener paymentWidgetListener = this.listener;
        if (paymentWidgetListener != null) {
            paymentWidgetListener.onCanModifyAmount(ready);
        }
    }

    public final void onCardsProcessed(boolean processed, @Nullable ProcessedCards processedCards, @Nullable Throwable throwable) {
        PaymentWidgetListener paymentWidgetListener = this.listener;
        if (paymentWidgetListener != null) {
            paymentWidgetListener.onCardsProcessed(processed, processedCards, throwable);
        }
    }

    public final void onError(@NotNull String title, @NotNull String subtitle, @Nullable Throwable error) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
    }

    public final void onReadyToProcess(boolean ready, @Nullable List<BasicCardDetails> basicCardDetailsList) {
        PaymentWidgetListener paymentWidgetListener = this.listener;
        if (paymentWidgetListener != null) {
            paymentWidgetListener.onReadyToProcess(ready, basicCardDetailsList);
        }
        this.basicCardDetailsList = basicCardDetailsList;
    }

    public final void onSessionLoaded(boolean loaded, @Nullable Throwable throwable) {
        PaymentWidgetListener paymentWidgetListener = this.listener;
        if (paymentWidgetListener != null) {
            paymentWidgetListener.onSessionLoaded(loaded, throwable);
        }
    }

    public final void onUserEvent(@NotNull PaymentsAnalyticsEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        PaymentWidgetListener paymentWidgetListener = this.listener;
        if (paymentWidgetListener != null) {
            paymentWidgetListener.onUserEvent(event);
        }
    }

    public final void setListener(@Nullable PaymentWidgetListener listener) {
        this.listener = listener;
    }

    public final void trackAction(@NotNull PaymentsAnalyticsEvent event, @NotNull Map<String, String> contextMap) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(contextMap, "contextMap");
        PaymentWidgetListener paymentWidgetListener = this.listener;
        if (paymentWidgetListener != null) {
            paymentWidgetListener.trackAction(event, contextMap);
        }
    }
}
