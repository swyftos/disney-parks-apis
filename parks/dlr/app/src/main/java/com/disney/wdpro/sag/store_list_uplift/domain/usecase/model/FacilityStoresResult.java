package com.disney.wdpro.sag.store_list_uplift.domain.usecase.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.store_list_uplift.domain.repository.model.MMCStore;
import com.disney.wdpro.sag.store_list_uplift.domain.repository.model.ParkLocation;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u0010J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J%\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/sag/store_list_uplift/domain/usecase/model/FacilityStoresResult;", "", "closestStore", "Lcom/disney/wdpro/sag/store_list_uplift/domain/repository/model/MMCStore;", "parkLocations", "", "Lcom/disney/wdpro/sag/store_list_uplift/domain/repository/model/ParkLocation;", "<init>", "(Lcom/disney/wdpro/sag/store_list_uplift/domain/repository/model/MMCStore;Ljava/util/List;)V", "getClosestStore", "()Lcom/disney/wdpro/sag/store_list_uplift/domain/repository/model/MMCStore;", "getParkLocations", "()Ljava/util/List;", "isEmpty", "", "countParks", "", "countStores", "component1", "component2", "copy", "equals", "other", "hashCode", "toString", "", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFacilityStoresResult.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FacilityStoresResult.kt\ncom/disney/wdpro/sag/store_list_uplift/domain/usecase/model/FacilityStoresResult\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,29:1\n1#2:30\n*E\n"})
public final /* data */ class FacilityStoresResult {
    public static final int $stable = 8;

    @Nullable
    private final MMCStore closestStore;

    @NotNull
    private final List<ParkLocation> parkLocations;

    public FacilityStoresResult(@Nullable MMCStore mMCStore, @NotNull List<ParkLocation> list) {
        Intrinsics.checkNotNullParameter(list, "parkLocations");
        this.closestStore = mMCStore;
        this.parkLocations = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FacilityStoresResult copy$default(FacilityStoresResult facilityStoresResult, MMCStore mMCStore, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            mMCStore = facilityStoresResult.closestStore;
        }
        if ((i & 2) != 0) {
            list = facilityStoresResult.parkLocations;
        }
        return facilityStoresResult.copy(mMCStore, list);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MMCStore getClosestStore() {
        return this.closestStore;
    }

    @NotNull
    public final List<ParkLocation> component2() {
        return this.parkLocations;
    }

    @NotNull
    public final FacilityStoresResult copy(@Nullable MMCStore closestStore, @NotNull List<ParkLocation> parkLocations) {
        Intrinsics.checkNotNullParameter(parkLocations, "parkLocations");
        return new FacilityStoresResult(closestStore, parkLocations);
    }

    public final int countParks() {
        return this.parkLocations.size();
    }

    public final int countStores() {
        Iterator<T> it = this.parkLocations.iterator();
        int size = 0;
        while (it.hasNext()) {
            size += ((ParkLocation) it.next()).getStores().size();
        }
        return size + (this.closestStore != null ? 1 : 0);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FacilityStoresResult)) {
            return false;
        }
        FacilityStoresResult facilityStoresResult = (FacilityStoresResult) other;
        return Intrinsics.areEqual(this.closestStore, facilityStoresResult.closestStore) && Intrinsics.areEqual(this.parkLocations, facilityStoresResult.parkLocations);
    }

    @Nullable
    public final MMCStore getClosestStore() {
        return this.closestStore;
    }

    @NotNull
    public final List<ParkLocation> getParkLocations() {
        return this.parkLocations;
    }

    public int hashCode() {
        MMCStore mMCStore = this.closestStore;
        return ((mMCStore == null ? 0 : mMCStore.hashCode()) * 31) + this.parkLocations.hashCode();
    }

    public final boolean isEmpty() {
        return this.closestStore == null && this.parkLocations.isEmpty();
    }

    @NotNull
    public String toString() {
        return "FacilityStoresResult(closestStore=" + this.closestStore + ", parkLocations=" + this.parkLocations + ")";
    }
}
