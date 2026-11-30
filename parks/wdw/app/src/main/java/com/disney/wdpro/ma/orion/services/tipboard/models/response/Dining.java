package com.disney.wdpro.ma.orion.services.tipboard.models.response;

import com.disney.wdpro.support.dialog.p;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001)BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\rHÆ\u0003JQ\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006*"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/Dining;", "", "id", "", p.TYPE, "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/Dining$Type;", "asset", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/RestaurantAsset;", "walkup", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/DineWalkupWaitlist;", "mobileOrder", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/DineMobileOrder;", "dine", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/DineNextAvailableReservation;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/Dining$Type;Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/RestaurantAsset;Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/DineWalkupWaitlist;Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/DineMobileOrder;Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/DineNextAvailableReservation;)V", "getId", "()Ljava/lang/String;", "getType", "()Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/Dining$Type;", "getAsset", "()Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/RestaurantAsset;", "getWalkup", "()Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/DineWalkupWaitlist;", "getMobileOrder", "()Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/DineMobileOrder;", "getDine", "()Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/DineNextAvailableReservation;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "Type", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Dining {

    @Nullable
    private final RestaurantAsset asset;

    @Nullable
    private final DineNextAvailableReservation dine;

    @Nullable
    private final String id;

    @Nullable
    private final DineMobileOrder mobileOrder;

    @Nullable
    private final Type type;

    @Nullable
    private final DineWalkupWaitlist walkup;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/Dining$Type;", "", "<init>", "(Ljava/lang/String;I)V", "ATTRACTION", "ENTERTAINMENT", "RESTAURANT", "PARK", "OTHER", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Type {
        ATTRACTION,
        ENTERTAINMENT,
        RESTAURANT,
        PARK,
        OTHER;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }
    }

    public Dining(@Nullable String str, @Nullable Type type, @Nullable RestaurantAsset restaurantAsset, @Nullable DineWalkupWaitlist dineWalkupWaitlist, @Nullable DineMobileOrder dineMobileOrder, @Nullable DineNextAvailableReservation dineNextAvailableReservation) {
        this.id = str;
        this.type = type;
        this.asset = restaurantAsset;
        this.walkup = dineWalkupWaitlist;
        this.mobileOrder = dineMobileOrder;
        this.dine = dineNextAvailableReservation;
    }

    public static /* synthetic */ Dining copy$default(Dining dining, String str, Type type, RestaurantAsset restaurantAsset, DineWalkupWaitlist dineWalkupWaitlist, DineMobileOrder dineMobileOrder, DineNextAvailableReservation dineNextAvailableReservation, int i, Object obj) {
        if ((i & 1) != 0) {
            str = dining.id;
        }
        if ((i & 2) != 0) {
            type = dining.type;
        }
        if ((i & 4) != 0) {
            restaurantAsset = dining.asset;
        }
        if ((i & 8) != 0) {
            dineWalkupWaitlist = dining.walkup;
        }
        if ((i & 16) != 0) {
            dineMobileOrder = dining.mobileOrder;
        }
        if ((i & 32) != 0) {
            dineNextAvailableReservation = dining.dine;
        }
        DineMobileOrder dineMobileOrder2 = dineMobileOrder;
        DineNextAvailableReservation dineNextAvailableReservation2 = dineNextAvailableReservation;
        return dining.copy(str, type, restaurantAsset, dineWalkupWaitlist, dineMobileOrder2, dineNextAvailableReservation2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Type getType() {
        return this.type;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final RestaurantAsset getAsset() {
        return this.asset;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final DineWalkupWaitlist getWalkup() {
        return this.walkup;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final DineMobileOrder getMobileOrder() {
        return this.mobileOrder;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final DineNextAvailableReservation getDine() {
        return this.dine;
    }

    @NotNull
    public final Dining copy(@Nullable String id, @Nullable Type type, @Nullable RestaurantAsset asset, @Nullable DineWalkupWaitlist walkup, @Nullable DineMobileOrder mobileOrder, @Nullable DineNextAvailableReservation dine) {
        return new Dining(id, type, asset, walkup, mobileOrder, dine);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Dining)) {
            return false;
        }
        Dining dining = (Dining) other;
        return Intrinsics.areEqual(this.id, dining.id) && this.type == dining.type && Intrinsics.areEqual(this.asset, dining.asset) && Intrinsics.areEqual(this.walkup, dining.walkup) && Intrinsics.areEqual(this.mobileOrder, dining.mobileOrder) && Intrinsics.areEqual(this.dine, dining.dine);
    }

    @Nullable
    public final RestaurantAsset getAsset() {
        return this.asset;
    }

    @Nullable
    public final DineNextAvailableReservation getDine() {
        return this.dine;
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final DineMobileOrder getMobileOrder() {
        return this.mobileOrder;
    }

    @Nullable
    public final Type getType() {
        return this.type;
    }

    @Nullable
    public final DineWalkupWaitlist getWalkup() {
        return this.walkup;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Type type = this.type;
        int iHashCode2 = (iHashCode + (type == null ? 0 : type.hashCode())) * 31;
        RestaurantAsset restaurantAsset = this.asset;
        int iHashCode3 = (iHashCode2 + (restaurantAsset == null ? 0 : restaurantAsset.hashCode())) * 31;
        DineWalkupWaitlist dineWalkupWaitlist = this.walkup;
        int iHashCode4 = (iHashCode3 + (dineWalkupWaitlist == null ? 0 : dineWalkupWaitlist.hashCode())) * 31;
        DineMobileOrder dineMobileOrder = this.mobileOrder;
        int iHashCode5 = (iHashCode4 + (dineMobileOrder == null ? 0 : dineMobileOrder.hashCode())) * 31;
        DineNextAvailableReservation dineNextAvailableReservation = this.dine;
        return iHashCode5 + (dineNextAvailableReservation != null ? dineNextAvailableReservation.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Dining(id=" + this.id + ", type=" + this.type + ", asset=" + this.asset + ", walkup=" + this.walkup + ", mobileOrder=" + this.mobileOrder + ", dine=" + this.dine + ")";
    }
}
