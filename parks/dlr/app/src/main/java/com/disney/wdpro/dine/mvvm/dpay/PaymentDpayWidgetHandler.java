package com.disney.wdpro.dine.mvvm.dpay;

import com.disney.wdpro.payments.models.ProcessedCards;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEvent;
import com.disney.wdpro.paymentsui.model.BasicCardDetails;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bJ\"\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aJ\u0018\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u00142\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aJ\u000e\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR$\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006!"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/dpay/PaymentDpayWidgetHandler;", "", "<init>", "()V", "listener", "Lcom/disney/wdpro/dine/mvvm/dpay/PaymentDpayWidgetHandler$PaymentWidgetListener;", "getListener", "()Lcom/disney/wdpro/dine/mvvm/dpay/PaymentDpayWidgetHandler$PaymentWidgetListener;", "setListener", "(Lcom/disney/wdpro/dine/mvvm/dpay/PaymentDpayWidgetHandler$PaymentWidgetListener;)V", "basicCardDetailsList", "", "Lcom/disney/wdpro/paymentsui/model/BasicCardDetails;", "getBasicCardDetailsList", "()Ljava/util/List;", "setBasicCardDetailsList", "(Ljava/util/List;)V", "onReadyToProcess", "", "ready", "", "onCardsProcessed", "processed", "processedCards", "Lcom/disney/wdpro/payments/models/ProcessedCards;", "throwable", "", "onSessionLoaded", "loaded", "onUserEvent", "event", "Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;", "PaymentWidgetListener", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PaymentDpayWidgetHandler {

    @Nullable
    private List<BasicCardDetails> basicCardDetailsList;

    @Nullable
    private PaymentWidgetListener listener;

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H&J$\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH&J\u001a\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u000eH&J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0013H&¨\u0006\u0014À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/dpay/PaymentDpayWidgetHandler$PaymentWidgetListener;", "", "onReadyToProcess", "", "ready", "", "basicCardDetailsList", "", "Lcom/disney/wdpro/paymentsui/model/BasicCardDetails;", "onCardsProcessed", "processed", "processedCards", "Lcom/disney/wdpro/payments/models/ProcessedCards;", "throwable", "", "onSessionLoaded", "loaded", "onUserEvent", "event", "Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface PaymentWidgetListener {
        void onCardsProcessed(boolean processed, @Nullable ProcessedCards processedCards, @Nullable Throwable throwable);

        void onReadyToProcess(boolean ready, @Nullable List<BasicCardDetails> basicCardDetailsList);

        void onSessionLoaded(boolean loaded, @Nullable Throwable throwable);

        void onUserEvent(@NotNull PaymentsAnalyticsEvent event);
    }

    @Nullable
    public final List<BasicCardDetails> getBasicCardDetailsList() {
        return this.basicCardDetailsList;
    }

    @Nullable
    public final PaymentWidgetListener getListener() {
        return this.listener;
    }

    public final void onCardsProcessed(boolean processed, @Nullable ProcessedCards processedCards, @Nullable Throwable throwable) {
        PaymentWidgetListener paymentWidgetListener = this.listener;
        if (paymentWidgetListener != null) {
            paymentWidgetListener.onCardsProcessed(processed, processedCards, throwable);
        }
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

    public final void setBasicCardDetailsList(@Nullable List<BasicCardDetails> list) {
        this.basicCardDetailsList = list;
    }

    public final void setListener(@Nullable PaymentWidgetListener paymentWidgetListener) {
        this.listener = paymentWidgetListener;
    }
}
