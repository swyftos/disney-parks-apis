package oy;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.payments.models.m;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: oy.a, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u001d\u0010\u0016¨\u0006\u001e"}, d2 = {"Loy/a;", "", "", "processed", "Lcom/disney/wdpro/payments/models/m;", "processedCards", "", "error", "canRetry", "<init>", "(ZLcom/disney/wdpro/payments/models/m;Ljava/lang/Throwable;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "a", "()Z", "Lcom/disney/wdpro/payments/models/m;", "b", "()Lcom/disney/wdpro/payments/models/m;", "Ljava/lang/Throwable;", "getError", "()Ljava/lang/Throwable;", "getCanRetry", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CardsProcessedResponse {
    private final boolean canRetry;
    private final Throwable error;
    private final boolean processed;
    private final m processedCards;

    public CardsProcessedResponse(boolean z, m mVar, Throwable th, boolean z2) {
        this.processed = z;
        this.processedCards = mVar;
        this.error = th;
        this.canRetry = z2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getProcessed() {
        return this.processed;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final m getProcessedCards() {
        return this.processedCards;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CardsProcessedResponse)) {
            return false;
        }
        CardsProcessedResponse cardsProcessedResponse = (CardsProcessedResponse) other;
        return this.processed == cardsProcessedResponse.processed && Intrinsics.areEqual(this.processedCards, cardsProcessedResponse.processedCards) && Intrinsics.areEqual(this.error, cardsProcessedResponse.error) && this.canRetry == cardsProcessedResponse.canRetry;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.processed) * 31;
        m mVar = this.processedCards;
        int iHashCode2 = (iHashCode + (mVar == null ? 0 : mVar.hashCode())) * 31;
        Throwable th = this.error;
        return ((iHashCode2 + (th != null ? th.hashCode() : 0)) * 31) + Boolean.hashCode(this.canRetry);
    }

    public String toString() {
        return "CardsProcessedResponse(processed=" + this.processed + ", processedCards=" + this.processedCards + ", error=" + this.error + ", canRetry=" + this.canRetry + ")";
    }
}
