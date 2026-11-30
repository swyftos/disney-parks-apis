package com.disney.wdpro.ma.orion.services.ea.models.response;

import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0017B!\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/EligibleDatesResponse;", "", "eligibleDates", "", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/EligibleDate;", "mode", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/EligibleDatesResponse$Mode;", "<init>", "(Ljava/util/List;Lcom/disney/wdpro/ma/orion/services/ea/models/response/EligibleDatesResponse$Mode;)V", "getEligibleDates", "()Ljava/util/List;", "getMode", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/EligibleDatesResponse$Mode;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Mode", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class EligibleDatesResponse {

    @Nullable
    private final List<EligibleDate> eligibleDates;

    @Nullable
    private final Mode mode;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/EligibleDatesResponse$Mode;", "", "<init>", "(Ljava/lang/String;I)V", "TODAY_ONLY", "DATE_PRIOR", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Mode {
        TODAY_ONLY,
        DATE_PRIOR;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<Mode> getEntries() {
            return $ENTRIES;
        }
    }

    public EligibleDatesResponse(@Nullable List<EligibleDate> list, @Nullable Mode mode) {
        this.eligibleDates = list;
        this.mode = mode;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EligibleDatesResponse copy$default(EligibleDatesResponse eligibleDatesResponse, List list, Mode mode, int i, Object obj) {
        if ((i & 1) != 0) {
            list = eligibleDatesResponse.eligibleDates;
        }
        if ((i & 2) != 0) {
            mode = eligibleDatesResponse.mode;
        }
        return eligibleDatesResponse.copy(list, mode);
    }

    @Nullable
    public final List<EligibleDate> component1() {
        return this.eligibleDates;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Mode getMode() {
        return this.mode;
    }

    @NotNull
    public final EligibleDatesResponse copy(@Nullable List<EligibleDate> eligibleDates, @Nullable Mode mode) {
        return new EligibleDatesResponse(eligibleDates, mode);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EligibleDatesResponse)) {
            return false;
        }
        EligibleDatesResponse eligibleDatesResponse = (EligibleDatesResponse) other;
        return Intrinsics.areEqual(this.eligibleDates, eligibleDatesResponse.eligibleDates) && this.mode == eligibleDatesResponse.mode;
    }

    @Nullable
    public final List<EligibleDate> getEligibleDates() {
        return this.eligibleDates;
    }

    @Nullable
    public final Mode getMode() {
        return this.mode;
    }

    public int hashCode() {
        List<EligibleDate> list = this.eligibleDates;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Mode mode = this.mode;
        return iHashCode + (mode != null ? mode.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "EligibleDatesResponse(eligibleDates=" + this.eligibleDates + ", mode=" + this.mode + ")";
    }
}
