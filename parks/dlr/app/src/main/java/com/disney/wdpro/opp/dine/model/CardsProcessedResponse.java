package com.disney.wdpro.opp.dine.model;

import com.disney.wdpro.payments.models.ProcessedCards;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0012\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J5\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/opp/dine/model/CardsProcessedResponse;", "", "processed", "", "processedCards", "Lcom/disney/wdpro/payments/models/ProcessedCards;", "error", "", "canRetry", "<init>", "(ZLcom/disney/wdpro/payments/models/ProcessedCards;Ljava/lang/Throwable;Z)V", "getProcessed", "()Z", "getProcessedCards", "()Lcom/disney/wdpro/payments/models/ProcessedCards;", "getError", "()Ljava/lang/Throwable;", "getCanRetry", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CardsProcessedResponse {
    public static final int $stable = 8;
    private final boolean canRetry;

    @Nullable
    private final Throwable error;
    private final boolean processed;

    @Nullable
    private final ProcessedCards processedCards;

    public CardsProcessedResponse(boolean z, @Nullable ProcessedCards processedCards, @Nullable Throwable th, boolean z2) {
        this.processed = z;
        this.processedCards = processedCards;
        this.error = th;
        this.canRetry = z2;
    }

    public static /* synthetic */ CardsProcessedResponse copy$default(CardsProcessedResponse cardsProcessedResponse, boolean z, ProcessedCards processedCards, Throwable th, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = cardsProcessedResponse.processed;
        }
        if ((i & 2) != 0) {
            processedCards = cardsProcessedResponse.processedCards;
        }
        if ((i & 4) != 0) {
            th = cardsProcessedResponse.error;
        }
        if ((i & 8) != 0) {
            z2 = cardsProcessedResponse.canRetry;
        }
        return cardsProcessedResponse.copy(z, processedCards, th, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getProcessed() {
        return this.processed;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ProcessedCards getProcessedCards() {
        return this.processedCards;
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
    public final CardsProcessedResponse copy(boolean processed, @Nullable ProcessedCards processedCards, @Nullable Throwable error, boolean canRetry) {
        return new CardsProcessedResponse(processed, processedCards, error, canRetry);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CardsProcessedResponse)) {
            return false;
        }
        CardsProcessedResponse cardsProcessedResponse = (CardsProcessedResponse) other;
        return this.processed == cardsProcessedResponse.processed && Intrinsics.areEqual(this.processedCards, cardsProcessedResponse.processedCards) && Intrinsics.areEqual(this.error, cardsProcessedResponse.error) && this.canRetry == cardsProcessedResponse.canRetry;
    }

    public final boolean getCanRetry() {
        return this.canRetry;
    }

    @Nullable
    public final Throwable getError() {
        return this.error;
    }

    public final boolean getProcessed() {
        return this.processed;
    }

    @Nullable
    public final ProcessedCards getProcessedCards() {
        return this.processedCards;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.processed) * 31;
        ProcessedCards processedCards = this.processedCards;
        int iHashCode2 = (iHashCode + (processedCards == null ? 0 : processedCards.hashCode())) * 31;
        Throwable th = this.error;
        return ((iHashCode2 + (th != null ? th.hashCode() : 0)) * 31) + Boolean.hashCode(this.canRetry);
    }

    @NotNull
    public String toString() {
        return "CardsProcessedResponse(processed=" + this.processed + ", processedCards=" + this.processedCards + ", error=" + this.error + ", canRetry=" + this.canRetry + ")";
    }
}
