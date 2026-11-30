package com.disney.wdpro.ma.orion.domain.repositories.tipboard.model;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u0003HÆ\u0003J'\u0010\f\u001a\u00020\u00002\u001c\b\u0002\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0004HÖ\u0001R%\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/AllOrionParkEligibilityGuests;", "", "parkIdToGuests", "", "", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkEligibilityGuest;", "<init>", "(Ljava/util/Map;)V", "getParkIdToGuests", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AllOrionParkEligibilityGuests {

    @NotNull
    private final Map<String, List<OrionParkEligibilityGuest>> parkIdToGuests;

    /* JADX WARN: Multi-variable type inference failed */
    public AllOrionParkEligibilityGuests(@NotNull Map<String, ? extends List<OrionParkEligibilityGuest>> map) {
        Intrinsics.checkNotNullParameter(map, "parkIdToGuests");
        this.parkIdToGuests = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AllOrionParkEligibilityGuests copy$default(AllOrionParkEligibilityGuests allOrionParkEligibilityGuests, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            map = allOrionParkEligibilityGuests.parkIdToGuests;
        }
        return allOrionParkEligibilityGuests.copy(map);
    }

    @NotNull
    public final Map<String, List<OrionParkEligibilityGuest>> component1() {
        return this.parkIdToGuests;
    }

    @NotNull
    public final AllOrionParkEligibilityGuests copy(@NotNull Map<String, ? extends List<OrionParkEligibilityGuest>> parkIdToGuests) {
        Intrinsics.checkNotNullParameter(parkIdToGuests, "parkIdToGuests");
        return new AllOrionParkEligibilityGuests(parkIdToGuests);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof AllOrionParkEligibilityGuests) && Intrinsics.areEqual(this.parkIdToGuests, ((AllOrionParkEligibilityGuests) other).parkIdToGuests);
    }

    @NotNull
    public final Map<String, List<OrionParkEligibilityGuest>> getParkIdToGuests() {
        return this.parkIdToGuests;
    }

    public int hashCode() {
        return this.parkIdToGuests.hashCode();
    }

    @NotNull
    public String toString() {
        return "AllOrionParkEligibilityGuests(parkIdToGuests=" + this.parkIdToGuests + ")";
    }
}
