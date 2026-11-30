package com.disney.wdpro.ma.orion.services.ea.models.response;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0011B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/FailedItinerary;", "", "reason", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/FailedItinerary$Reason;", "<init>", "(Lcom/disney/wdpro/ma/orion/services/ea/models/response/FailedItinerary$Reason;)V", "getReason", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/FailedItinerary$Reason;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Reason", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class FailedItinerary {

    @Nullable
    private final Reason reason;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/FailedItinerary$Reason;", "", "<init>", "(Ljava/lang/String;I)V", "PARTIAL_ITINERARY", "UNKNOWN", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Reason {
        PARTIAL_ITINERARY,
        UNKNOWN;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<Reason> getEntries() {
            return $ENTRIES;
        }
    }

    public FailedItinerary(@Nullable Reason reason) {
        this.reason = reason;
    }

    public static /* synthetic */ FailedItinerary copy$default(FailedItinerary failedItinerary, Reason reason, int i, Object obj) {
        if ((i & 1) != 0) {
            reason = failedItinerary.reason;
        }
        return failedItinerary.copy(reason);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Reason getReason() {
        return this.reason;
    }

    @NotNull
    public final FailedItinerary copy(@Nullable Reason reason) {
        return new FailedItinerary(reason);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof FailedItinerary) && this.reason == ((FailedItinerary) other).reason;
    }

    @Nullable
    public final Reason getReason() {
        return this.reason;
    }

    public int hashCode() {
        Reason reason = this.reason;
        if (reason == null) {
            return 0;
        }
        return reason.hashCode();
    }

    @NotNull
    public String toString() {
        return "FailedItinerary(reason=" + this.reason + ")";
    }
}
