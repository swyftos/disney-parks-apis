package com.disney.wdpro.eservices_ui.olci.ui.screens.model;

import com.disney.wdpro.eservices_ui.olci.data.dto.content.ArrivalTimeDetailCopies;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.ArrivalTimeRange;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/ArrivalTimeData;", "", "timeSlots", "", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ArrivalTimeRange;", "copies", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ArrivalTimeDetailCopies;", "<init>", "(Ljava/util/List;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ArrivalTimeDetailCopies;)V", "getTimeSlots", "()Ljava/util/List;", "getCopies", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ArrivalTimeDetailCopies;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ArrivalTimeData {
    public static final int $stable = 8;

    @Nullable
    private final ArrivalTimeDetailCopies copies;

    @NotNull
    private final List<ArrivalTimeRange> timeSlots;

    public ArrivalTimeData(@NotNull List<ArrivalTimeRange> list, @Nullable ArrivalTimeDetailCopies arrivalTimeDetailCopies) {
        Intrinsics.checkNotNullParameter(list, "timeSlots");
        this.timeSlots = list;
        this.copies = arrivalTimeDetailCopies;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ArrivalTimeData copy$default(ArrivalTimeData arrivalTimeData, List list, ArrivalTimeDetailCopies arrivalTimeDetailCopies, int i, Object obj) {
        if ((i & 1) != 0) {
            list = arrivalTimeData.timeSlots;
        }
        if ((i & 2) != 0) {
            arrivalTimeDetailCopies = arrivalTimeData.copies;
        }
        return arrivalTimeData.copy(list, arrivalTimeDetailCopies);
    }

    @NotNull
    public final List<ArrivalTimeRange> component1() {
        return this.timeSlots;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ArrivalTimeDetailCopies getCopies() {
        return this.copies;
    }

    @NotNull
    public final ArrivalTimeData copy(@NotNull List<ArrivalTimeRange> timeSlots, @Nullable ArrivalTimeDetailCopies copies) {
        Intrinsics.checkNotNullParameter(timeSlots, "timeSlots");
        return new ArrivalTimeData(timeSlots, copies);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ArrivalTimeData)) {
            return false;
        }
        ArrivalTimeData arrivalTimeData = (ArrivalTimeData) other;
        return Intrinsics.areEqual(this.timeSlots, arrivalTimeData.timeSlots) && Intrinsics.areEqual(this.copies, arrivalTimeData.copies);
    }

    @Nullable
    public final ArrivalTimeDetailCopies getCopies() {
        return this.copies;
    }

    @NotNull
    public final List<ArrivalTimeRange> getTimeSlots() {
        return this.timeSlots;
    }

    public int hashCode() {
        int iHashCode = this.timeSlots.hashCode() * 31;
        ArrivalTimeDetailCopies arrivalTimeDetailCopies = this.copies;
        return iHashCode + (arrivalTimeDetailCopies == null ? 0 : arrivalTimeDetailCopies.hashCode());
    }

    @NotNull
    public String toString() {
        return "ArrivalTimeData(timeSlots=" + this.timeSlots + ", copies=" + this.copies + ")";
    }
}
