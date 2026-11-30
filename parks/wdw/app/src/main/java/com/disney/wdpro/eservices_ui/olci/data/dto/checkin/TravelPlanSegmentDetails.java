package com.disney.wdpro.eservices_ui.olci.data.dto.checkin;

import com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.SelfEncodeViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001B=\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0015J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0015JD\u0010\u001f\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010 J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0006HÖ\u0001R\"\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u000e¢\u0006\u0010\n\u0002\u0010\u0018\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001e\u0010\t\u001a\u0004\u0018\u00010\bX\u0096\u000e¢\u0006\u0010\n\u0002\u0010\u0018\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017¨\u0006'"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/TravelPlanSegmentDetails;", "", "accommodation", "", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/Accommodation;", SelfEncodeViewModel.ENCODE_STATUS, "", "travelPlanId", "", "travelPlanSegmentId", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;)V", "getAccommodation", "()Ljava/util/List;", "setAccommodation", "(Ljava/util/List;)V", "getStatus", "()Ljava/lang/String;", "setStatus", "(Ljava/lang/String;)V", "getTravelPlanId", "()Ljava/lang/Long;", "setTravelPlanId", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getTravelPlanSegmentId", "setTravelPlanSegmentId", "component1", "component2", "component3", "component4", "copy", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;)Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/TravelPlanSegmentDetails;", "equals", "", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class TravelPlanSegmentDetails {
    public static final int $stable = 8;

    @Nullable
    private List<? extends Accommodation> accommodation;

    @Nullable
    private String status;

    @Nullable
    private Long travelPlanId;

    @Nullable
    private Long travelPlanSegmentId;

    public TravelPlanSegmentDetails() {
        this(null, null, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TravelPlanSegmentDetails copy$default(TravelPlanSegmentDetails travelPlanSegmentDetails, List list, String str, Long l, Long l2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            list = travelPlanSegmentDetails.getAccommodation();
        }
        if ((i & 2) != 0) {
            str = travelPlanSegmentDetails.getStatus();
        }
        if ((i & 4) != 0) {
            l = travelPlanSegmentDetails.getTravelPlanId();
        }
        if ((i & 8) != 0) {
            l2 = travelPlanSegmentDetails.getTravelPlanSegmentId();
        }
        return travelPlanSegmentDetails.copy(list, str, l, l2);
    }

    @Nullable
    public final List<Accommodation> component1() {
        return getAccommodation();
    }

    @Nullable
    public final String component2() {
        return getStatus();
    }

    @Nullable
    public final Long component3() {
        return getTravelPlanId();
    }

    @Nullable
    public final Long component4() {
        return getTravelPlanSegmentId();
    }

    @NotNull
    public final TravelPlanSegmentDetails copy(@Nullable List<? extends Accommodation> accommodation, @Nullable String status, @Nullable Long travelPlanId, @Nullable Long travelPlanSegmentId) {
        return new TravelPlanSegmentDetails(accommodation, status, travelPlanId, travelPlanSegmentId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TravelPlanSegmentDetails)) {
            return false;
        }
        TravelPlanSegmentDetails travelPlanSegmentDetails = (TravelPlanSegmentDetails) other;
        return Intrinsics.areEqual(getAccommodation(), travelPlanSegmentDetails.getAccommodation()) && Intrinsics.areEqual(getStatus(), travelPlanSegmentDetails.getStatus()) && Intrinsics.areEqual(getTravelPlanId(), travelPlanSegmentDetails.getTravelPlanId()) && Intrinsics.areEqual(getTravelPlanSegmentId(), travelPlanSegmentDetails.getTravelPlanSegmentId());
    }

    @Nullable
    public List<Accommodation> getAccommodation() {
        return this.accommodation;
    }

    @Nullable
    public String getStatus() {
        return this.status;
    }

    @Nullable
    public Long getTravelPlanId() {
        return this.travelPlanId;
    }

    @Nullable
    public Long getTravelPlanSegmentId() {
        return this.travelPlanSegmentId;
    }

    public int hashCode() {
        return ((((((getAccommodation() == null ? 0 : getAccommodation().hashCode()) * 31) + (getStatus() == null ? 0 : getStatus().hashCode())) * 31) + (getTravelPlanId() == null ? 0 : getTravelPlanId().hashCode())) * 31) + (getTravelPlanSegmentId() != null ? getTravelPlanSegmentId().hashCode() : 0);
    }

    public void setAccommodation(@Nullable List<? extends Accommodation> list) {
        this.accommodation = list;
    }

    public void setStatus(@Nullable String str) {
        this.status = str;
    }

    public void setTravelPlanId(@Nullable Long l) {
        this.travelPlanId = l;
    }

    public void setTravelPlanSegmentId(@Nullable Long l) {
        this.travelPlanSegmentId = l;
    }

    @NotNull
    public String toString() {
        return "TravelPlanSegmentDetails(accommodation=" + getAccommodation() + ", status=" + getStatus() + ", travelPlanId=" + getTravelPlanId() + ", travelPlanSegmentId=" + getTravelPlanSegmentId() + ")";
    }

    public TravelPlanSegmentDetails(@Nullable List<? extends Accommodation> list, @Nullable String str, @Nullable Long l, @Nullable Long l2) {
        this.accommodation = list;
        this.status = str;
        this.travelPlanId = l;
        this.travelPlanSegmentId = l2;
    }

    public /* synthetic */ TravelPlanSegmentDetails(List list, String str, Long l, Long l2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list, (i & 2) != 0 ? null : str, (i & 4) != 0 ? 0L : l, (i & 8) != 0 ? 0L : l2);
    }
}
