package com.disney.wdpro.opp.dine.data.services.arrival.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB/\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J7\u0010\u0012\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ArrivalWindowFacility;", "Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ArrivalWindowFacilityBase;", "availableWindows", "", "Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ArrivalWindowOffer;", "unavailableWindows", "totalAvailableArrivalWindow", "", "<init>", "(Ljava/util/List;Ljava/util/List;I)V", "getAvailableWindows", "()Ljava/util/List;", "getUnavailableWindows", "getTotalAvailableArrivalWindow", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ArrivalWindowFacility extends ArrivalWindowFacilityBase {
    private static final long serialVersionUID = 1;

    @Nullable
    private final List<ArrivalWindowOffer> availableWindows;
    private final int totalAvailableArrivalWindow;

    @Nullable
    private final List<ArrivalWindowOffer> unavailableWindows;
    public static final int $stable = 8;

    public ArrivalWindowFacility(@Nullable List<ArrivalWindowOffer> list, @Nullable List<ArrivalWindowOffer> list2, int i) {
        this.availableWindows = list;
        this.unavailableWindows = list2;
        this.totalAvailableArrivalWindow = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ArrivalWindowFacility copy$default(ArrivalWindowFacility arrivalWindowFacility, List list, List list2, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = arrivalWindowFacility.availableWindows;
        }
        if ((i2 & 2) != 0) {
            list2 = arrivalWindowFacility.unavailableWindows;
        }
        if ((i2 & 4) != 0) {
            i = arrivalWindowFacility.totalAvailableArrivalWindow;
        }
        return arrivalWindowFacility.copy(list, list2, i);
    }

    @Nullable
    public final List<ArrivalWindowOffer> component1() {
        return this.availableWindows;
    }

    @Nullable
    public final List<ArrivalWindowOffer> component2() {
        return this.unavailableWindows;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getTotalAvailableArrivalWindow() {
        return this.totalAvailableArrivalWindow;
    }

    @NotNull
    public final ArrivalWindowFacility copy(@Nullable List<ArrivalWindowOffer> availableWindows, @Nullable List<ArrivalWindowOffer> unavailableWindows, int totalAvailableArrivalWindow) {
        return new ArrivalWindowFacility(availableWindows, unavailableWindows, totalAvailableArrivalWindow);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ArrivalWindowFacility)) {
            return false;
        }
        ArrivalWindowFacility arrivalWindowFacility = (ArrivalWindowFacility) other;
        return Intrinsics.areEqual(this.availableWindows, arrivalWindowFacility.availableWindows) && Intrinsics.areEqual(this.unavailableWindows, arrivalWindowFacility.unavailableWindows) && this.totalAvailableArrivalWindow == arrivalWindowFacility.totalAvailableArrivalWindow;
    }

    @Nullable
    public final List<ArrivalWindowOffer> getAvailableWindows() {
        return this.availableWindows;
    }

    public final int getTotalAvailableArrivalWindow() {
        return this.totalAvailableArrivalWindow;
    }

    @Nullable
    public final List<ArrivalWindowOffer> getUnavailableWindows() {
        return this.unavailableWindows;
    }

    public int hashCode() {
        List<ArrivalWindowOffer> list = this.availableWindows;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<ArrivalWindowOffer> list2 = this.unavailableWindows;
        return ((iHashCode + (list2 != null ? list2.hashCode() : 0)) * 31) + Integer.hashCode(this.totalAvailableArrivalWindow);
    }

    @NotNull
    public String toString() {
        return "ArrivalWindowFacility(availableWindows=" + this.availableWindows + ", unavailableWindows=" + this.unavailableWindows + ", totalAvailableArrivalWindow=" + this.totalAvailableArrivalWindow + ")";
    }
}
