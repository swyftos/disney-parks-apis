package com.disney.wdpro.eservices_ui.olci.data;

import com.coroutines.MMEConstants;
import com.disney.wdpro.facility.model.ResortConfigurationModel;
import com.disney.wdpro.payments.models.ProcessedCards;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEvent;
import com.disney.wdpro.paymentsui.model.BasicCardDetails;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import oo0.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import po0.c0;
import po0.h0;
import po0.j0;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0010B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/PaymentManagerImpl;", "Lcom/disney/wdpro/eservices_ui/olci/data/PaymentManager;", "<init>", "()V", "Lcom/disney/wdpro/eservices_ui/olci/data/PaymentManagerImpl$PaymentEvent;", "paymentEvent", "", "sendEvent", "(Lcom/disney/wdpro/eservices_ui/olci/data/PaymentManagerImpl$PaymentEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lpo0/c0;", "_paymentEvents", "Lpo0/c0;", "Lpo0/h0;", "getPaymentEvents", "()Lpo0/h0;", "paymentEvents", "PaymentEvent", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PaymentManagerImpl implements PaymentManager {
    public static final int $stable = 8;

    @NotNull
    private final c0<PaymentEvent> _paymentEvents = j0.b(0, 0, (a) null, 7, (Object) null);

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/PaymentManagerImpl$PaymentEvent;", "", "<init>", "()V", "OnSessionLoaded", "OnError", "OnCardsProcessed", "OnReadyToProcess", "OnUserEvent", "NotFragmentFoundError", "Lcom/disney/wdpro/eservices_ui/olci/data/PaymentManagerImpl$PaymentEvent$NotFragmentFoundError;", "Lcom/disney/wdpro/eservices_ui/olci/data/PaymentManagerImpl$PaymentEvent$OnCardsProcessed;", "Lcom/disney/wdpro/eservices_ui/olci/data/PaymentManagerImpl$PaymentEvent$OnError;", "Lcom/disney/wdpro/eservices_ui/olci/data/PaymentManagerImpl$PaymentEvent$OnReadyToProcess;", "Lcom/disney/wdpro/eservices_ui/olci/data/PaymentManagerImpl$PaymentEvent$OnSessionLoaded;", "Lcom/disney/wdpro/eservices_ui/olci/data/PaymentManagerImpl$PaymentEvent$OnUserEvent;", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class PaymentEvent {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/PaymentManagerImpl$PaymentEvent$NotFragmentFoundError;", "Lcom/disney/wdpro/eservices_ui/olci/data/PaymentManagerImpl$PaymentEvent;", "<init>", "()V", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class NotFragmentFoundError extends PaymentEvent {
            public static final int $stable = 0;

            @NotNull
            public static final NotFragmentFoundError INSTANCE = new NotFragmentFoundError();

            private NotFragmentFoundError() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J5\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/PaymentManagerImpl$PaymentEvent$OnCardsProcessed;", "Lcom/disney/wdpro/eservices_ui/olci/data/PaymentManagerImpl$PaymentEvent;", "processed", "", "cards", "Lcom/disney/wdpro/payments/models/ProcessedCards;", ResortConfigurationModel.ERROR_KEY, "", "canRetry", "<init>", "(ZLcom/disney/wdpro/payments/models/ProcessedCards;Ljava/lang/Throwable;Z)V", "getProcessed", "()Z", "getCards", "()Lcom/disney/wdpro/payments/models/ProcessedCards;", "getError", "()Ljava/lang/Throwable;", "getCanRetry", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "", "toString", "", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class OnCardsProcessed extends PaymentEvent {
            public static final int $stable = 8;
            private final boolean canRetry;

            @Nullable
            private final ProcessedCards cards;

            @Nullable
            private final Throwable error;
            private final boolean processed;

            public OnCardsProcessed(boolean z, @Nullable ProcessedCards processedCards, @Nullable Throwable th, boolean z2) {
                super(null);
                this.processed = z;
                this.cards = processedCards;
                this.error = th;
                this.canRetry = z2;
            }

            public static /* synthetic */ OnCardsProcessed copy$default(OnCardsProcessed onCardsProcessed, boolean z, ProcessedCards processedCards, Throwable th, boolean z2, int i, Object obj) {
                if ((i & 1) != 0) {
                    z = onCardsProcessed.processed;
                }
                if ((i & 2) != 0) {
                    processedCards = onCardsProcessed.cards;
                }
                if ((i & 4) != 0) {
                    th = onCardsProcessed.error;
                }
                if ((i & 8) != 0) {
                    z2 = onCardsProcessed.canRetry;
                }
                return onCardsProcessed.copy(z, processedCards, th, z2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final boolean getProcessed() {
                return this.processed;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final ProcessedCards getCards() {
                return this.cards;
            }

            @Nullable
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final Throwable getError() {
                return this.error;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final boolean getCanRetry() {
                return this.canRetry;
            }

            @NotNull
            public final OnCardsProcessed copy(boolean processed, @Nullable ProcessedCards cards, @Nullable Throwable error, boolean canRetry) {
                return new OnCardsProcessed(processed, cards, error, canRetry);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof OnCardsProcessed)) {
                    return false;
                }
                OnCardsProcessed onCardsProcessed = (OnCardsProcessed) other;
                return this.processed == onCardsProcessed.processed && Intrinsics.areEqual(this.cards, onCardsProcessed.cards) && Intrinsics.areEqual(this.error, onCardsProcessed.error) && this.canRetry == onCardsProcessed.canRetry;
            }

            public final boolean getCanRetry() {
                return this.canRetry;
            }

            @Nullable
            public final ProcessedCards getCards() {
                return this.cards;
            }

            @Nullable
            public final Throwable getError() {
                return this.error;
            }

            public final boolean getProcessed() {
                return this.processed;
            }

            public int hashCode() {
                int iHashCode = Boolean.hashCode(this.processed) * 31;
                ProcessedCards processedCards = this.cards;
                int iHashCode2 = (iHashCode + (processedCards == null ? 0 : processedCards.hashCode())) * 31;
                Throwable th = this.error;
                return ((iHashCode2 + (th != null ? th.hashCode() : 0)) * 31) + Boolean.hashCode(this.canRetry);
            }

            @NotNull
            public String toString() {
                return "OnCardsProcessed(processed=" + this.processed + ", cards=" + this.cards + ", error=" + this.error + ", canRetry=" + this.canRetry + ")";
            }
        }

        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/PaymentManagerImpl$PaymentEvent$OnError;", "Lcom/disney/wdpro/eservices_ui/olci/data/PaymentManagerImpl$PaymentEvent;", "title", "", "subtitle", ResortConfigurationModel.ERROR_KEY, "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getError", "()Ljava/lang/Throwable;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class OnError extends PaymentEvent {
            public static final int $stable = 8;

            @Nullable
            private final Throwable error;

            @NotNull
            private final String subtitle;

            @NotNull
            private final String title;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OnError(@NotNull String str, @NotNull String str2, @Nullable Throwable th) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "title");
                Intrinsics.checkNotNullParameter(str2, "subtitle");
                this.title = str;
                this.subtitle = str2;
                this.error = th;
            }

            public static /* synthetic */ OnError copy$default(OnError onError, String str, String str2, Throwable th, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = onError.title;
                }
                if ((i & 2) != 0) {
                    str2 = onError.subtitle;
                }
                if ((i & 4) != 0) {
                    th = onError.error;
                }
                return onError.copy(str, str2, th);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getTitle() {
                return this.title;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getSubtitle() {
                return this.subtitle;
            }

            @Nullable
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final Throwable getError() {
                return this.error;
            }

            @NotNull
            public final OnError copy(@NotNull String title, @NotNull String subtitle, @Nullable Throwable error) {
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(subtitle, "subtitle");
                return new OnError(title, subtitle, error);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof OnError)) {
                    return false;
                }
                OnError onError = (OnError) other;
                return Intrinsics.areEqual(this.title, onError.title) && Intrinsics.areEqual(this.subtitle, onError.subtitle) && Intrinsics.areEqual(this.error, onError.error);
            }

            @Nullable
            public final Throwable getError() {
                return this.error;
            }

            @NotNull
            public final String getSubtitle() {
                return this.subtitle;
            }

            @NotNull
            public final String getTitle() {
                return this.title;
            }

            public int hashCode() {
                int iHashCode = ((this.title.hashCode() * 31) + this.subtitle.hashCode()) * 31;
                Throwable th = this.error;
                return iHashCode + (th == null ? 0 : th.hashCode());
            }

            @NotNull
            public String toString() {
                return "OnError(title=" + this.title + ", subtitle=" + this.subtitle + ", error=" + this.error + ")";
            }
        }

        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/PaymentManagerImpl$PaymentEvent$OnReadyToProcess;", "Lcom/disney/wdpro/eservices_ui/olci/data/PaymentManagerImpl$PaymentEvent;", "ready", "", "cards", "", "Lcom/disney/wdpro/paymentsui/model/BasicCardDetails;", "<init>", "(ZLjava/util/List;)V", "getReady", "()Z", "getCards", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class OnReadyToProcess extends PaymentEvent {
            public static final int $stable = 8;

            @Nullable
            private final List<BasicCardDetails> cards;
            private final boolean ready;

            public OnReadyToProcess(boolean z, @Nullable List<BasicCardDetails> list) {
                super(null);
                this.ready = z;
                this.cards = list;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ OnReadyToProcess copy$default(OnReadyToProcess onReadyToProcess, boolean z, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    z = onReadyToProcess.ready;
                }
                if ((i & 2) != 0) {
                    list = onReadyToProcess.cards;
                }
                return onReadyToProcess.copy(z, list);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final boolean getReady() {
                return this.ready;
            }

            @Nullable
            public final List<BasicCardDetails> component2() {
                return this.cards;
            }

            @NotNull
            public final OnReadyToProcess copy(boolean ready, @Nullable List<BasicCardDetails> cards) {
                return new OnReadyToProcess(ready, cards);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof OnReadyToProcess)) {
                    return false;
                }
                OnReadyToProcess onReadyToProcess = (OnReadyToProcess) other;
                return this.ready == onReadyToProcess.ready && Intrinsics.areEqual(this.cards, onReadyToProcess.cards);
            }

            @Nullable
            public final List<BasicCardDetails> getCards() {
                return this.cards;
            }

            public final boolean getReady() {
                return this.ready;
            }

            public int hashCode() {
                int iHashCode = Boolean.hashCode(this.ready) * 31;
                List<BasicCardDetails> list = this.cards;
                return iHashCode + (list == null ? 0 : list.hashCode());
            }

            @NotNull
            public String toString() {
                return "OnReadyToProcess(ready=" + this.ready + ", cards=" + this.cards + ")";
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/PaymentManagerImpl$PaymentEvent$OnSessionLoaded;", "Lcom/disney/wdpro/eservices_ui/olci/data/PaymentManagerImpl$PaymentEvent;", "loaded", "", ResortConfigurationModel.ERROR_KEY, "", "<init>", "(ZLjava/lang/Throwable;)V", "getLoaded", "()Z", "getError", "()Ljava/lang/Throwable;", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class OnSessionLoaded extends PaymentEvent {
            public static final int $stable = 8;

            @Nullable
            private final Throwable error;
            private final boolean loaded;

            public OnSessionLoaded(boolean z, @Nullable Throwable th) {
                super(null);
                this.loaded = z;
                this.error = th;
            }

            public static /* synthetic */ OnSessionLoaded copy$default(OnSessionLoaded onSessionLoaded, boolean z, Throwable th, int i, Object obj) {
                if ((i & 1) != 0) {
                    z = onSessionLoaded.loaded;
                }
                if ((i & 2) != 0) {
                    th = onSessionLoaded.error;
                }
                return onSessionLoaded.copy(z, th);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final boolean getLoaded() {
                return this.loaded;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final Throwable getError() {
                return this.error;
            }

            @NotNull
            public final OnSessionLoaded copy(boolean loaded, @Nullable Throwable error) {
                return new OnSessionLoaded(loaded, error);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof OnSessionLoaded)) {
                    return false;
                }
                OnSessionLoaded onSessionLoaded = (OnSessionLoaded) other;
                return this.loaded == onSessionLoaded.loaded && Intrinsics.areEqual(this.error, onSessionLoaded.error);
            }

            @Nullable
            public final Throwable getError() {
                return this.error;
            }

            public final boolean getLoaded() {
                return this.loaded;
            }

            public int hashCode() {
                int iHashCode = Boolean.hashCode(this.loaded) * 31;
                Throwable th = this.error;
                return iHashCode + (th == null ? 0 : th.hashCode());
            }

            @NotNull
            public String toString() {
                return "OnSessionLoaded(loaded=" + this.loaded + ", error=" + this.error + ")";
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/PaymentManagerImpl$PaymentEvent$OnUserEvent;", "Lcom/disney/wdpro/eservices_ui/olci/data/PaymentManagerImpl$PaymentEvent;", MMEConstants.CUSTOM_INFO_LOG, "Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;", "<init>", "(Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;)V", "getEvent", "()Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class OnUserEvent extends PaymentEvent {
            public static final int $stable = 0;

            @NotNull
            private final PaymentsAnalyticsEvent event;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OnUserEvent(@NotNull PaymentsAnalyticsEvent paymentsAnalyticsEvent) {
                super(null);
                Intrinsics.checkNotNullParameter(paymentsAnalyticsEvent, MMEConstants.CUSTOM_INFO_LOG);
                this.event = paymentsAnalyticsEvent;
            }

            public static /* synthetic */ OnUserEvent copy$default(OnUserEvent onUserEvent, PaymentsAnalyticsEvent paymentsAnalyticsEvent, int i, Object obj) {
                if ((i & 1) != 0) {
                    paymentsAnalyticsEvent = onUserEvent.event;
                }
                return onUserEvent.copy(paymentsAnalyticsEvent);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final PaymentsAnalyticsEvent getEvent() {
                return this.event;
            }

            @NotNull
            public final OnUserEvent copy(@NotNull PaymentsAnalyticsEvent event) {
                Intrinsics.checkNotNullParameter(event, MMEConstants.CUSTOM_INFO_LOG);
                return new OnUserEvent(event);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof OnUserEvent) && this.event == ((OnUserEvent) other).event;
            }

            @NotNull
            public final PaymentsAnalyticsEvent getEvent() {
                return this.event;
            }

            public int hashCode() {
                return this.event.hashCode();
            }

            @NotNull
            public String toString() {
                return "OnUserEvent(event=" + this.event + ")";
            }
        }

        public /* synthetic */ PaymentEvent(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private PaymentEvent() {
        }
    }

    @Inject
    public PaymentManagerImpl() {
    }

    @Override // com.disney.wdpro.eservices_ui.olci.data.PaymentManager
    @NotNull
    public h0<PaymentEvent> getPaymentEvents() {
        return this._paymentEvents;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.data.PaymentManager
    @Nullable
    public Object sendEvent(@NotNull PaymentEvent paymentEvent, @NotNull Continuation<? super Unit> continuation) {
        Object objEmit = this._paymentEvents.emit(paymentEvent, continuation);
        return objEmit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
    }
}
