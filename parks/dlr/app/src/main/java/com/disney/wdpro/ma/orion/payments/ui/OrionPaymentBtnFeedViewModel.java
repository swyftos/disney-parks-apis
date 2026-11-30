package com.disney.wdpro.ma.orion.payments.ui;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import com.disney.wdpro.ma.support.analytics.slist.MAAnalyticsSList;
import com.disney.wdpro.ma.support.core.data.MAConsumeOnceEvent;
import com.disney.wdpro.payments.models.ProcessedCards;
import com.disney.wdpro.paymentsui.model.BasicCardDetails;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.paymentsui.utils.DpayHighTrustError;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0001%B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ%\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00042\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010J1\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0014\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aR \u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u001c0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR#\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u001c0 8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$¨\u0006&"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentBtnFeedViewModel;", "Landroidx/lifecycle/r1;", "<init>", "()V", MAAnalyticsSList.EMPTY, "loaded", MAAnalyticsSList.EMPTY, "throwable", MAAnalyticsSList.EMPTY, "sessionLoadResult", "(ZLjava/lang/Throwable;)V", "ready", MAAnalyticsSList.EMPTY, "Lcom/disney/wdpro/paymentsui/model/BasicCardDetails;", "cards", "onReadyToProcessResult", "(ZLjava/util/List;)V", "processed", "Lcom/disney/wdpro/payments/models/ProcessedCards;", "error", "canRetry", "onCardsProcessed", "(ZLcom/disney/wdpro/payments/models/ProcessedCards;Ljava/lang/Throwable;Z)V", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "card", "onPaymentBtnClicked", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;)V", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/ma/support/core/data/MAConsumeOnceEvent;", "Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentBtnFeedViewModel$PaymentBtnEvent;", "_paymentEventsLiveData", "Landroidx/lifecycle/r0;", "Landroidx/lifecycle/m0;", "paymentEventsLiveData", "Landroidx/lifecycle/m0;", "getPaymentEventsLiveData", "()Landroidx/lifecycle/m0;", "PaymentBtnEvent", "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionPaymentBtnFeedViewModel extends r1 {

    @NotNull
    private final r0<MAConsumeOnceEvent<PaymentBtnEvent>> _paymentEventsLiveData;

    @NotNull
    private final m0<MAConsumeOnceEvent<PaymentBtnEvent>> paymentEventsLiveData;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\b\u0004\u0005\u0006\u0007\b\t\n\u000bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\b\f\r\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentBtnFeedViewModel$PaymentBtnEvent;", MAAnalyticsSList.EMPTY, "<init>", "()V", "SessionLoaded", "SessionLoadingError", "ReadyToProcessCards", "NoCardsOnFile", "InvalidCards", "GuestReadyToPay", "CardsProcessed", "CardsProcessingFailure", "Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentBtnFeedViewModel$PaymentBtnEvent$CardsProcessed;", "Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentBtnFeedViewModel$PaymentBtnEvent$CardsProcessingFailure;", "Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentBtnFeedViewModel$PaymentBtnEvent$GuestReadyToPay;", "Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentBtnFeedViewModel$PaymentBtnEvent$InvalidCards;", "Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentBtnFeedViewModel$PaymentBtnEvent$NoCardsOnFile;", "Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentBtnFeedViewModel$PaymentBtnEvent$ReadyToProcessCards;", "Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentBtnFeedViewModel$PaymentBtnEvent$SessionLoaded;", "Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentBtnFeedViewModel$PaymentBtnEvent$SessionLoadingError;", "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class PaymentBtnEvent {

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentBtnFeedViewModel$PaymentBtnEvent$CardsProcessed;", "Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentBtnFeedViewModel$PaymentBtnEvent;", "cards", "Lcom/disney/wdpro/payments/models/ProcessedCards;", "<init>", "(Lcom/disney/wdpro/payments/models/ProcessedCards;)V", "getCards", "()Lcom/disney/wdpro/payments/models/ProcessedCards;", "component1", "copy", "equals", MAAnalyticsSList.EMPTY, "other", MAAnalyticsSList.EMPTY, "hashCode", MAAnalyticsSList.EMPTY, "toString", MAAnalyticsSList.EMPTY, "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class CardsProcessed extends PaymentBtnEvent {

            @NotNull
            private final ProcessedCards cards;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public CardsProcessed(@NotNull ProcessedCards processedCards) {
                super(null);
                Intrinsics.checkNotNullParameter(processedCards, "cards");
                this.cards = processedCards;
            }

            public static /* synthetic */ CardsProcessed copy$default(CardsProcessed cardsProcessed, ProcessedCards processedCards, int i, Object obj) {
                if ((i & 1) != 0) {
                    processedCards = cardsProcessed.cards;
                }
                return cardsProcessed.copy(processedCards);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final ProcessedCards getCards() {
                return this.cards;
            }

            @NotNull
            public final CardsProcessed copy(@NotNull ProcessedCards cards) {
                Intrinsics.checkNotNullParameter(cards, "cards");
                return new CardsProcessed(cards);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof CardsProcessed) && Intrinsics.areEqual(this.cards, ((CardsProcessed) other).cards);
            }

            @NotNull
            public final ProcessedCards getCards() {
                return this.cards;
            }

            public int hashCode() {
                return this.cards.hashCode();
            }

            @NotNull
            public String toString() {
                return "CardsProcessed(cards=" + this.cards + ")";
            }
        }

        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0012B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentBtnFeedViewModel$PaymentBtnEvent$CardsProcessingFailure;", "Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentBtnFeedViewModel$PaymentBtnEvent;", "failureType", "Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentBtnFeedViewModel$PaymentBtnEvent$CardsProcessingFailure$FailureType;", "<init>", "(Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentBtnFeedViewModel$PaymentBtnEvent$CardsProcessingFailure$FailureType;)V", "getFailureType", "()Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentBtnFeedViewModel$PaymentBtnEvent$CardsProcessingFailure$FailureType;", "component1", "copy", "equals", MAAnalyticsSList.EMPTY, "other", MAAnalyticsSList.EMPTY, "hashCode", MAAnalyticsSList.EMPTY, "toString", MAAnalyticsSList.EMPTY, "FailureType", "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class CardsProcessingFailure extends PaymentBtnEvent {

            @NotNull
            private final FailureType failureType;

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentBtnFeedViewModel$PaymentBtnEvent$CardsProcessingFailure$FailureType;", MAAnalyticsSList.EMPTY, "<init>", "(Ljava/lang/String;I)V", "DECLINED", "HIGH_TRUST", "OTHER", "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public enum FailureType {
                DECLINED,
                HIGH_TRUST,
                OTHER;

                private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

                @NotNull
                public static EnumEntries<FailureType> getEntries() {
                    return $ENTRIES;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public CardsProcessingFailure(@NotNull FailureType failureType) {
                super(null);
                Intrinsics.checkNotNullParameter(failureType, "failureType");
                this.failureType = failureType;
            }

            public static /* synthetic */ CardsProcessingFailure copy$default(CardsProcessingFailure cardsProcessingFailure, FailureType failureType, int i, Object obj) {
                if ((i & 1) != 0) {
                    failureType = cardsProcessingFailure.failureType;
                }
                return cardsProcessingFailure.copy(failureType);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final FailureType getFailureType() {
                return this.failureType;
            }

            @NotNull
            public final CardsProcessingFailure copy(@NotNull FailureType failureType) {
                Intrinsics.checkNotNullParameter(failureType, "failureType");
                return new CardsProcessingFailure(failureType);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof CardsProcessingFailure) && this.failureType == ((CardsProcessingFailure) other).failureType;
            }

            @NotNull
            public final FailureType getFailureType() {
                return this.failureType;
            }

            public int hashCode() {
                return this.failureType.hashCode();
            }

            @NotNull
            public String toString() {
                return "CardsProcessingFailure(failureType=" + this.failureType + ")";
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentBtnFeedViewModel$PaymentBtnEvent$GuestReadyToPay;", "Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentBtnFeedViewModel$PaymentBtnEvent;", "card", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "<init>", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;)V", "getCard", "()Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "component1", "copy", "equals", MAAnalyticsSList.EMPTY, "other", MAAnalyticsSList.EMPTY, "hashCode", MAAnalyticsSList.EMPTY, "toString", MAAnalyticsSList.EMPTY, "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class GuestReadyToPay extends PaymentBtnEvent {

            @NotNull
            private final DisplayCard card;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public GuestReadyToPay(@NotNull DisplayCard displayCard) {
                super(null);
                Intrinsics.checkNotNullParameter(displayCard, "card");
                this.card = displayCard;
            }

            public static /* synthetic */ GuestReadyToPay copy$default(GuestReadyToPay guestReadyToPay, DisplayCard displayCard, int i, Object obj) {
                if ((i & 1) != 0) {
                    displayCard = guestReadyToPay.card;
                }
                return guestReadyToPay.copy(displayCard);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final DisplayCard getCard() {
                return this.card;
            }

            @NotNull
            public final GuestReadyToPay copy(@NotNull DisplayCard card) {
                Intrinsics.checkNotNullParameter(card, "card");
                return new GuestReadyToPay(card);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof GuestReadyToPay) && Intrinsics.areEqual(this.card, ((GuestReadyToPay) other).card);
            }

            @NotNull
            public final DisplayCard getCard() {
                return this.card;
            }

            public int hashCode() {
                return this.card.hashCode();
            }

            @NotNull
            public String toString() {
                return "GuestReadyToPay(card=" + this.card + ")";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentBtnFeedViewModel$PaymentBtnEvent$InvalidCards;", "Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentBtnFeedViewModel$PaymentBtnEvent;", "<init>", "()V", "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class InvalidCards extends PaymentBtnEvent {

            @NotNull
            public static final InvalidCards INSTANCE = new InvalidCards();

            private InvalidCards() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentBtnFeedViewModel$PaymentBtnEvent$NoCardsOnFile;", "Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentBtnFeedViewModel$PaymentBtnEvent;", "<init>", "()V", "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class NoCardsOnFile extends PaymentBtnEvent {

            @NotNull
            public static final NoCardsOnFile INSTANCE = new NoCardsOnFile();

            private NoCardsOnFile() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentBtnFeedViewModel$PaymentBtnEvent$ReadyToProcessCards;", "Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentBtnFeedViewModel$PaymentBtnEvent;", "cards", MAAnalyticsSList.EMPTY, "Lcom/disney/wdpro/paymentsui/model/BasicCardDetails;", "<init>", "(Ljava/util/List;)V", "getCards", "()Ljava/util/List;", "component1", "copy", "equals", MAAnalyticsSList.EMPTY, "other", MAAnalyticsSList.EMPTY, "hashCode", MAAnalyticsSList.EMPTY, "toString", MAAnalyticsSList.EMPTY, "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ReadyToProcessCards extends PaymentBtnEvent {

            @NotNull
            private final List<BasicCardDetails> cards;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ReadyToProcessCards(@NotNull List<BasicCardDetails> list) {
                super(null);
                Intrinsics.checkNotNullParameter(list, "cards");
                this.cards = list;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ ReadyToProcessCards copy$default(ReadyToProcessCards readyToProcessCards, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = readyToProcessCards.cards;
                }
                return readyToProcessCards.copy(list);
            }

            @NotNull
            public final List<BasicCardDetails> component1() {
                return this.cards;
            }

            @NotNull
            public final ReadyToProcessCards copy(@NotNull List<BasicCardDetails> cards) {
                Intrinsics.checkNotNullParameter(cards, "cards");
                return new ReadyToProcessCards(cards);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ReadyToProcessCards) && Intrinsics.areEqual(this.cards, ((ReadyToProcessCards) other).cards);
            }

            @NotNull
            public final List<BasicCardDetails> getCards() {
                return this.cards;
            }

            public int hashCode() {
                return this.cards.hashCode();
            }

            @NotNull
            public String toString() {
                return "ReadyToProcessCards(cards=" + this.cards + ")";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentBtnFeedViewModel$PaymentBtnEvent$SessionLoaded;", "Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentBtnFeedViewModel$PaymentBtnEvent;", "<init>", "()V", "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class SessionLoaded extends PaymentBtnEvent {

            @NotNull
            public static final SessionLoaded INSTANCE = new SessionLoaded();

            private SessionLoaded() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentBtnFeedViewModel$PaymentBtnEvent$SessionLoadingError;", "Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentBtnFeedViewModel$PaymentBtnEvent;", "throwable", MAAnalyticsSList.EMPTY, "<init>", "(Ljava/lang/Throwable;)V", "getThrowable", "()Ljava/lang/Throwable;", "component1", "copy", "equals", MAAnalyticsSList.EMPTY, "other", MAAnalyticsSList.EMPTY, "hashCode", MAAnalyticsSList.EMPTY, "toString", MAAnalyticsSList.EMPTY, "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class SessionLoadingError extends PaymentBtnEvent {

            @NotNull
            private final Throwable throwable;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SessionLoadingError(@NotNull Throwable th) {
                super(null);
                Intrinsics.checkNotNullParameter(th, "throwable");
                this.throwable = th;
            }

            public static /* synthetic */ SessionLoadingError copy$default(SessionLoadingError sessionLoadingError, Throwable th, int i, Object obj) {
                if ((i & 1) != 0) {
                    th = sessionLoadingError.throwable;
                }
                return sessionLoadingError.copy(th);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Throwable getThrowable() {
                return this.throwable;
            }

            @NotNull
            public final SessionLoadingError copy(@NotNull Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                return new SessionLoadingError(throwable);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof SessionLoadingError) && Intrinsics.areEqual(this.throwable, ((SessionLoadingError) other).throwable);
            }

            @NotNull
            public final Throwable getThrowable() {
                return this.throwable;
            }

            public int hashCode() {
                return this.throwable.hashCode();
            }

            @NotNull
            public String toString() {
                return "SessionLoadingError(throwable=" + this.throwable + ")";
            }
        }

        public /* synthetic */ PaymentBtnEvent(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private PaymentBtnEvent() {
        }
    }

    @Inject
    public OrionPaymentBtnFeedViewModel() {
        r0<MAConsumeOnceEvent<PaymentBtnEvent>> r0Var = new r0<>();
        this._paymentEventsLiveData = r0Var;
        this.paymentEventsLiveData = r0Var;
    }

    @NotNull
    public final m0<MAConsumeOnceEvent<PaymentBtnEvent>> getPaymentEventsLiveData() {
        return this.paymentEventsLiveData;
    }

    public final void onCardsProcessed(boolean processed, @Nullable ProcessedCards cards, @Nullable Throwable error, boolean canRetry) {
        PaymentBtnEvent.CardsProcessingFailure.FailureType failureType;
        if (processed && cards != null) {
            this._paymentEventsLiveData.setValue(new MAConsumeOnceEvent(new PaymentBtnEvent.CardsProcessed(cards)));
            return;
        }
        Map declined = cards != null ? cards.getDeclined() : null;
        if (declined == null || declined.isEmpty()) {
            failureType = error instanceof DpayHighTrustError ? PaymentBtnEvent.CardsProcessingFailure.FailureType.HIGH_TRUST : PaymentBtnEvent.CardsProcessingFailure.FailureType.OTHER;
        } else {
            failureType = PaymentBtnEvent.CardsProcessingFailure.FailureType.DECLINED;
        }
        this._paymentEventsLiveData.setValue(new MAConsumeOnceEvent(new PaymentBtnEvent.CardsProcessingFailure(failureType)));
    }

    public final void onPaymentBtnClicked(@NotNull DisplayCard card) {
        Intrinsics.checkNotNullParameter(card, "card");
        this._paymentEventsLiveData.setValue(new MAConsumeOnceEvent(new PaymentBtnEvent.GuestReadyToPay(card)));
    }

    public final void onReadyToProcessResult(boolean ready, @Nullable List<BasicCardDetails> cards) {
        List<BasicCardDetails> list;
        List<BasicCardDetails> list2;
        Objects.toString(cards);
        if (ready && (list2 = cards) != null && !list2.isEmpty()) {
            this._paymentEventsLiveData.setValue(new MAConsumeOnceEvent(new PaymentBtnEvent.ReadyToProcessCards(cards)));
        } else if (ready && ((list = cards) == null || list.isEmpty())) {
            this._paymentEventsLiveData.setValue(new MAConsumeOnceEvent(PaymentBtnEvent.NoCardsOnFile.INSTANCE));
        } else {
            this._paymentEventsLiveData.setValue(new MAConsumeOnceEvent(PaymentBtnEvent.InvalidCards.INSTANCE));
        }
    }

    public final void sessionLoadResult(boolean loaded, @Nullable Throwable throwable) {
        if (loaded) {
            this._paymentEventsLiveData.setValue(new MAConsumeOnceEvent(PaymentBtnEvent.SessionLoaded.INSTANCE));
        } else {
            this._paymentEventsLiveData.setValue(new MAConsumeOnceEvent(new PaymentBtnEvent.SessionLoadingError(new Exception(throwable))));
        }
    }
}
