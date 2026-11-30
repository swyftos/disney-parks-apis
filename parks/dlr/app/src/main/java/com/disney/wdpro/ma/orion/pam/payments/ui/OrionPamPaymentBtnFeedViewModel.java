package com.disney.wdpro.ma.orion.pam.payments.ui;

import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.ma.support.core.data.MAConsumeOnceEvent;
import com.disney.wdpro.payments.models.ProcessedCards;
import com.disney.wdpro.paymentsui.model.BasicCardDetails;
import com.disney.wdpro.paymentsui.utils.DpayHighTrustError;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.p2;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import zm0.d0;
import zm0.i;
import zm0.s0;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u0001:\u000267B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\b\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u00028\u00000\u00052\u0006\u0010\u0006\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\u0003J%\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\n2\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012¢\u0006\u0004\b\u0015\u0010\u0016J1\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\f2\u0006\u0010\u001a\u001a\u00020\n¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\n¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010\"\u001a\u00020\u00072\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\u0007¢\u0006\u0004\b$\u0010\u0003R \u0010'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0%0\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R#\u0010*\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0%0)8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R \u0010/\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020.0%0\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010(R#\u00100\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020.0%0)8\u0006¢\u0006\f\n\u0004\b0\u0010+\u001a\u0004\b1\u0010-R\u001e\u00102\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00104\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105¨\u00068"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentBtnFeedViewModel;", "Landroidx/lifecycle/r1;", "<init>", "()V", "T", "Lzm0/d0;", "value", "", "emitInViewModelScope", "(Lzm0/d0;Ljava/lang/Object;)V", "", "loaded", "", "throwable", "sessionLoadResult", "(ZLjava/lang/Throwable;)V", "onSavedBillingAddress", "ready", "", "Lcom/disney/wdpro/paymentsui/model/BasicCardDetails;", "cards", "onReadyToProcessResult", "(ZLjava/util/List;)V", "processed", "Lcom/disney/wdpro/payments/models/ProcessedCards;", "error", "canRetry", "onCardsProcessed", "(ZLcom/disney/wdpro/payments/models/ProcessedCards;Ljava/lang/Throwable;Z)V", "compact", "isViewCompact", "(Z)V", "", "header", "updatePaymentHeader", "(Ljava/lang/String;)V", "restartDPaySession", "Lcom/disney/wdpro/ma/support/core/data/MAConsumeOnceEvent;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentBtnFeedViewModel$PaymentBtnEvent;", "_paymentEventsFlow", "Lzm0/d0;", "Lzm0/i;", "paymentEventsFlow", "Lzm0/i;", "getPaymentEventsFlow", "()Lzm0/i;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentBtnFeedViewModel$PaymentCallbackEvent;", "_paymentCallbacksFlow", "paymentCallbacksFlow", "getPaymentCallbacksFlow", "lastKnownCards", "Ljava/util/List;", "lastKnownReadyState", "Ljava/lang/Boolean;", "PaymentBtnEvent", "PaymentCallbackEvent", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionPamPaymentBtnFeedViewModel extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final d0<MAConsumeOnceEvent<PaymentCallbackEvent>> _paymentCallbacksFlow;

    @NotNull
    private final d0<MAConsumeOnceEvent<PaymentBtnEvent>> _paymentEventsFlow;

    @Nullable
    private List<BasicCardDetails> lastKnownCards;

    @Nullable
    private Boolean lastKnownReadyState;

    @NotNull
    private final i<MAConsumeOnceEvent<PaymentCallbackEvent>> paymentCallbacksFlow;

    @NotNull
    private final i<MAConsumeOnceEvent<PaymentBtnEvent>> paymentEventsFlow;

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\f\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentBtnFeedViewModel$PaymentBtnEvent;", "", "<init>", "()V", "InitialState", "SessionLoaded", "SessionLoadingError", "ReadyToProcessCards", "NoCardsOnFile", "InvalidCards", "GuestReadyToPay", "CardsProcessed", "CardsProcessingFailure", "IsViewCompact", "UpdatePaymentHeader", "SavedBillingAddress", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentBtnFeedViewModel$PaymentBtnEvent$CardsProcessed;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentBtnFeedViewModel$PaymentBtnEvent$CardsProcessingFailure;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentBtnFeedViewModel$PaymentBtnEvent$GuestReadyToPay;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentBtnFeedViewModel$PaymentBtnEvent$InitialState;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentBtnFeedViewModel$PaymentBtnEvent$InvalidCards;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentBtnFeedViewModel$PaymentBtnEvent$IsViewCompact;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentBtnFeedViewModel$PaymentBtnEvent$NoCardsOnFile;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentBtnFeedViewModel$PaymentBtnEvent$ReadyToProcessCards;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentBtnFeedViewModel$PaymentBtnEvent$SavedBillingAddress;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentBtnFeedViewModel$PaymentBtnEvent$SessionLoaded;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentBtnFeedViewModel$PaymentBtnEvent$SessionLoadingError;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentBtnFeedViewModel$PaymentBtnEvent$UpdatePaymentHeader;", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class PaymentBtnEvent {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentBtnFeedViewModel$PaymentBtnEvent$CardsProcessed;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentBtnFeedViewModel$PaymentBtnEvent;", "cards", "Lcom/disney/wdpro/payments/models/ProcessedCards;", "<init>", "(Lcom/disney/wdpro/payments/models/ProcessedCards;)V", "getCards", "()Lcom/disney/wdpro/payments/models/ProcessedCards;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class CardsProcessed extends PaymentBtnEvent {
            public static final int $stable = 8;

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

        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0012B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentBtnFeedViewModel$PaymentBtnEvent$CardsProcessingFailure;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentBtnFeedViewModel$PaymentBtnEvent;", "failureType", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentBtnFeedViewModel$PaymentBtnEvent$CardsProcessingFailure$FailureType;", "<init>", "(Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentBtnFeedViewModel$PaymentBtnEvent$CardsProcessingFailure$FailureType;)V", "getFailureType", "()Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentBtnFeedViewModel$PaymentBtnEvent$CardsProcessingFailure$FailureType;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "FailureType", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class CardsProcessingFailure extends PaymentBtnEvent {
            public static final int $stable = 0;

            @NotNull
            private final FailureType failureType;

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentBtnFeedViewModel$PaymentBtnEvent$CardsProcessingFailure$FailureType;", "", "<init>", "(Ljava/lang/String;I)V", "DECLINED", "HIGH_TRUST", "OTHER", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentBtnFeedViewModel$PaymentBtnEvent$GuestReadyToPay;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentBtnFeedViewModel$PaymentBtnEvent;", "<init>", "()V", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class GuestReadyToPay extends PaymentBtnEvent {
            public static final int $stable = 0;

            @NotNull
            public static final GuestReadyToPay INSTANCE = new GuestReadyToPay();

            private GuestReadyToPay() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentBtnFeedViewModel$PaymentBtnEvent$InitialState;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentBtnFeedViewModel$PaymentBtnEvent;", "<init>", "()V", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class InitialState extends PaymentBtnEvent {
            public static final int $stable = 0;

            @NotNull
            public static final InitialState INSTANCE = new InitialState();

            private InitialState() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentBtnFeedViewModel$PaymentBtnEvent$InvalidCards;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentBtnFeedViewModel$PaymentBtnEvent;", "<init>", "()V", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class InvalidCards extends PaymentBtnEvent {
            public static final int $stable = 0;

            @NotNull
            public static final InvalidCards INSTANCE = new InvalidCards();

            private InvalidCards() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentBtnFeedViewModel$PaymentBtnEvent$IsViewCompact;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentBtnFeedViewModel$PaymentBtnEvent;", "compact", "", "<init>", "(Z)V", "getCompact", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class IsViewCompact extends PaymentBtnEvent {
            public static final int $stable = 0;
            private final boolean compact;

            public IsViewCompact(boolean z) {
                super(null);
                this.compact = z;
            }

            public static /* synthetic */ IsViewCompact copy$default(IsViewCompact isViewCompact, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    z = isViewCompact.compact;
                }
                return isViewCompact.copy(z);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final boolean getCompact() {
                return this.compact;
            }

            @NotNull
            public final IsViewCompact copy(boolean compact) {
                return new IsViewCompact(compact);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof IsViewCompact) && this.compact == ((IsViewCompact) other).compact;
            }

            public final boolean getCompact() {
                return this.compact;
            }

            public int hashCode() {
                return Boolean.hashCode(this.compact);
            }

            @NotNull
            public String toString() {
                return "IsViewCompact(compact=" + this.compact + ")";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentBtnFeedViewModel$PaymentBtnEvent$NoCardsOnFile;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentBtnFeedViewModel$PaymentBtnEvent;", "<init>", "()V", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class NoCardsOnFile extends PaymentBtnEvent {
            public static final int $stable = 0;

            @NotNull
            public static final NoCardsOnFile INSTANCE = new NoCardsOnFile();

            private NoCardsOnFile() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentBtnFeedViewModel$PaymentBtnEvent$ReadyToProcessCards;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentBtnFeedViewModel$PaymentBtnEvent;", "cards", "", "Lcom/disney/wdpro/paymentsui/model/BasicCardDetails;", "<init>", "(Ljava/util/List;)V", "getCards", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ReadyToProcessCards extends PaymentBtnEvent {
            public static final int $stable = 8;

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

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentBtnFeedViewModel$PaymentBtnEvent$SavedBillingAddress;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentBtnFeedViewModel$PaymentBtnEvent;", "<init>", "()V", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class SavedBillingAddress extends PaymentBtnEvent {
            public static final int $stable = 0;

            @NotNull
            public static final SavedBillingAddress INSTANCE = new SavedBillingAddress();

            private SavedBillingAddress() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentBtnFeedViewModel$PaymentBtnEvent$SessionLoaded;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentBtnFeedViewModel$PaymentBtnEvent;", "<init>", "()V", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class SessionLoaded extends PaymentBtnEvent {
            public static final int $stable = 0;

            @NotNull
            public static final SessionLoaded INSTANCE = new SessionLoaded();

            private SessionLoaded() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentBtnFeedViewModel$PaymentBtnEvent$SessionLoadingError;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentBtnFeedViewModel$PaymentBtnEvent;", "throwable", "", "<init>", "(Ljava/lang/Throwable;)V", "getThrowable", "()Ljava/lang/Throwable;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class SessionLoadingError extends PaymentBtnEvent {
            public static final int $stable = 8;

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

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentBtnFeedViewModel$PaymentBtnEvent$UpdatePaymentHeader;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentBtnFeedViewModel$PaymentBtnEvent;", "header", "", "<init>", "(Ljava/lang/String;)V", "getHeader", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class UpdatePaymentHeader extends PaymentBtnEvent {
            public static final int $stable = 0;

            @NotNull
            private final String header;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public UpdatePaymentHeader(@NotNull String str) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "header");
                this.header = str;
            }

            public static /* synthetic */ UpdatePaymentHeader copy$default(UpdatePaymentHeader updatePaymentHeader, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = updatePaymentHeader.header;
                }
                return updatePaymentHeader.copy(str);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getHeader() {
                return this.header;
            }

            @NotNull
            public final UpdatePaymentHeader copy(@NotNull String header) {
                Intrinsics.checkNotNullParameter(header, "header");
                return new UpdatePaymentHeader(header);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof UpdatePaymentHeader) && Intrinsics.areEqual(this.header, ((UpdatePaymentHeader) other).header);
            }

            @NotNull
            public final String getHeader() {
                return this.header;
            }

            public int hashCode() {
                return this.header.hashCode();
            }

            @NotNull
            public String toString() {
                return "UpdatePaymentHeader(header=" + this.header + ")";
            }
        }

        public /* synthetic */ PaymentBtnEvent(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private PaymentBtnEvent() {
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentBtnFeedViewModel$PaymentCallbackEvent;", "", "<init>", "()V", "InitialPaymentState", "RestartFlow", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentBtnFeedViewModel$PaymentCallbackEvent$InitialPaymentState;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentBtnFeedViewModel$PaymentCallbackEvent$RestartFlow;", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class PaymentCallbackEvent {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentBtnFeedViewModel$PaymentCallbackEvent$InitialPaymentState;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentBtnFeedViewModel$PaymentCallbackEvent;", "<init>", "()V", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class InitialPaymentState extends PaymentCallbackEvent {
            public static final int $stable = 0;

            @NotNull
            public static final InitialPaymentState INSTANCE = new InitialPaymentState();

            private InitialPaymentState() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentBtnFeedViewModel$PaymentCallbackEvent$RestartFlow;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentBtnFeedViewModel$PaymentCallbackEvent;", "<init>", "()V", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class RestartFlow extends PaymentCallbackEvent {
            public static final int $stable = 0;

            @NotNull
            public static final RestartFlow INSTANCE = new RestartFlow();

            private RestartFlow() {
                super(null);
            }
        }

        public /* synthetic */ PaymentCallbackEvent(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private PaymentCallbackEvent() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.pam.payments.ui.OrionPamPaymentBtnFeedViewModel$emitInViewModelScope$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.pam.payments.ui.OrionPamPaymentBtnFeedViewModel$emitInViewModelScope$1", f = "OrionPamPaymentBtnFeedViewModel.kt", i = {}, l = {169}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ d0<T> $this_emitInViewModelScope;
        final /* synthetic */ T $value;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.pam.payments.ui.OrionPamPaymentBtnFeedViewModel$emitInViewModelScope$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.ma.orion.pam.payments.ui.OrionPamPaymentBtnFeedViewModel$emitInViewModelScope$1$1", f = "OrionPamPaymentBtnFeedViewModel.kt", i = {}, l = {170}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C00121 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ d0<T> $this_emitInViewModelScope;
            final /* synthetic */ T $value;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00121(d0<T> d0Var, T t, Continuation<? super C00121> continuation) {
                super(2, continuation);
                this.$this_emitInViewModelScope = d0Var;
                this.$value = t;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00121(this.$this_emitInViewModelScope, this.$value, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    d0<T> d0Var = this.$this_emitInViewModelScope;
                    T t = this.$value;
                    this.label = 1;
                    if (d0Var.emit(t, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(d0<T> d0Var, T t, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$this_emitInViewModelScope = d0Var;
            this.$value = t;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$this_emitInViewModelScope, this.$value, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                p2 p2VarC = g1.c();
                C00121 c00121 = new C00121(this.$this_emitInViewModelScope, this.$value, null);
                this.label = 1;
                if (kotlinx.coroutines.i.g(p2VarC, c00121, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public OrionPamPaymentBtnFeedViewModel() {
        d0<MAConsumeOnceEvent<PaymentBtnEvent>> d0VarA = s0.a(new MAConsumeOnceEvent(PaymentBtnEvent.InitialState.INSTANCE));
        this._paymentEventsFlow = d0VarA;
        this.paymentEventsFlow = d0VarA;
        d0<MAConsumeOnceEvent<PaymentCallbackEvent>> d0VarA2 = s0.a(new MAConsumeOnceEvent(PaymentCallbackEvent.InitialPaymentState.INSTANCE));
        this._paymentCallbacksFlow = d0VarA2;
        this.paymentCallbacksFlow = d0VarA2;
    }

    private final <T> void emitInViewModelScope(d0<T> d0Var, T t) {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass1(d0Var, t, null), 3, (Object) null);
    }

    @NotNull
    public final i<MAConsumeOnceEvent<PaymentCallbackEvent>> getPaymentCallbacksFlow() {
        return this.paymentCallbacksFlow;
    }

    @NotNull
    public final i<MAConsumeOnceEvent<PaymentBtnEvent>> getPaymentEventsFlow() {
        return this.paymentEventsFlow;
    }

    public final void isViewCompact(boolean compact) {
        emitInViewModelScope(this._paymentEventsFlow, new MAConsumeOnceEvent(new PaymentBtnEvent.IsViewCompact(compact)));
    }

    public final void onCardsProcessed(boolean processed, @Nullable ProcessedCards cards, @Nullable Throwable error, boolean canRetry) {
        PaymentBtnEvent.CardsProcessingFailure.FailureType failureType;
        Objects.toString(cards);
        Objects.toString(error);
        if (processed && cards != null) {
            emitInViewModelScope(this._paymentEventsFlow, new MAConsumeOnceEvent(new PaymentBtnEvent.CardsProcessed(cards)));
            return;
        }
        Map declined = cards != null ? cards.getDeclined() : null;
        if (declined == null || declined.isEmpty()) {
            failureType = error instanceof DpayHighTrustError ? PaymentBtnEvent.CardsProcessingFailure.FailureType.HIGH_TRUST : PaymentBtnEvent.CardsProcessingFailure.FailureType.OTHER;
        } else {
            failureType = PaymentBtnEvent.CardsProcessingFailure.FailureType.DECLINED;
        }
        emitInViewModelScope(this._paymentEventsFlow, new MAConsumeOnceEvent(new PaymentBtnEvent.CardsProcessingFailure(failureType)));
    }

    public final void onReadyToProcessResult(boolean ready, @Nullable List<BasicCardDetails> cards) {
        MAConsumeOnceEvent mAConsumeOnceEvent;
        List<BasicCardDetails> list;
        if (Intrinsics.areEqual(Boolean.valueOf(ready), this.lastKnownReadyState) && Intrinsics.areEqual(cards, this.lastKnownCards)) {
            return;
        }
        this.lastKnownCards = cards;
        this.lastKnownReadyState = Boolean.valueOf(ready);
        Objects.toString(cards);
        d0<MAConsumeOnceEvent<PaymentBtnEvent>> d0Var = this._paymentEventsFlow;
        if (!ready || (list = cards) == null || list.isEmpty()) {
            List<BasicCardDetails> list2 = cards;
            mAConsumeOnceEvent = (list2 == null || list2.isEmpty()) ? new MAConsumeOnceEvent(PaymentBtnEvent.NoCardsOnFile.INSTANCE) : new MAConsumeOnceEvent(PaymentBtnEvent.InvalidCards.INSTANCE);
        } else {
            mAConsumeOnceEvent = new MAConsumeOnceEvent(new PaymentBtnEvent.ReadyToProcessCards(cards));
        }
        emitInViewModelScope(d0Var, mAConsumeOnceEvent);
    }

    public final void onSavedBillingAddress() {
        emitInViewModelScope(this._paymentEventsFlow, new MAConsumeOnceEvent(PaymentBtnEvent.SavedBillingAddress.INSTANCE));
    }

    public final void restartDPaySession() {
        emitInViewModelScope(this._paymentCallbacksFlow, new MAConsumeOnceEvent(PaymentCallbackEvent.RestartFlow.INSTANCE));
    }

    public final void sessionLoadResult(boolean loaded, @Nullable Throwable throwable) {
        Objects.toString(throwable);
        if (loaded) {
            emitInViewModelScope(this._paymentEventsFlow, new MAConsumeOnceEvent(PaymentBtnEvent.SessionLoaded.INSTANCE));
        } else {
            emitInViewModelScope(this._paymentEventsFlow, new MAConsumeOnceEvent(new PaymentBtnEvent.SessionLoadingError(new Exception(throwable))));
        }
    }

    public final void updatePaymentHeader(@NotNull String header) {
        Intrinsics.checkNotNullParameter(header, "header");
        emitInViewModelScope(this._paymentEventsFlow, new MAConsumeOnceEvent(new PaymentBtnEvent.UpdatePaymentHeader(header)));
    }
}
