package com.disney.wdpro.ma.orion.services.tipboard.models.response;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001!B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0012JJ\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u001bJ\u0013\u0010\u001c\u001a\u00020\b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0014\u0010\u0012¨\u0006\""}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/RestaurantAsset;", "", "id", "", "name", "serviceType", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/RestaurantAsset$ServiceType;", "acceptingMobileOrders", "", "acceptingReservations", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/RestaurantAsset$ServiceType;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getId", "()Ljava/lang/String;", "getName", "getServiceType", "()Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/RestaurantAsset$ServiceType;", "getAcceptingMobileOrders", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getAcceptingReservations", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/RestaurantAsset$ServiceType;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/RestaurantAsset;", "equals", "other", "hashCode", "", "toString", "ServiceType", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RestaurantAsset {

    @Nullable
    private final Boolean acceptingMobileOrders;

    @Nullable
    private final Boolean acceptingReservations;

    @Nullable
    private final String id;

    @Nullable
    private final String name;

    @Nullable
    private final ServiceType serviceType;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/RestaurantAsset$ServiceType;", "", "<init>", "(Ljava/lang/String;I)V", "QUICK_SERVICE", "TABLE_SERVICE", "OTHER", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum ServiceType {
        QUICK_SERVICE,
        TABLE_SERVICE,
        OTHER;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<ServiceType> getEntries() {
            return $ENTRIES;
        }
    }

    public RestaurantAsset(@Nullable String str, @Nullable String str2, @Nullable ServiceType serviceType, @Nullable Boolean bool, @Nullable Boolean bool2) {
        this.id = str;
        this.name = str2;
        this.serviceType = serviceType;
        this.acceptingMobileOrders = bool;
        this.acceptingReservations = bool2;
    }

    public static /* synthetic */ RestaurantAsset copy$default(RestaurantAsset restaurantAsset, String str, String str2, ServiceType serviceType, Boolean bool, Boolean bool2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = restaurantAsset.id;
        }
        if ((i & 2) != 0) {
            str2 = restaurantAsset.name;
        }
        if ((i & 4) != 0) {
            serviceType = restaurantAsset.serviceType;
        }
        if ((i & 8) != 0) {
            bool = restaurantAsset.acceptingMobileOrders;
        }
        if ((i & 16) != 0) {
            bool2 = restaurantAsset.acceptingReservations;
        }
        Boolean bool3 = bool2;
        ServiceType serviceType2 = serviceType;
        return restaurantAsset.copy(str, str2, serviceType2, bool, bool3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ServiceType getServiceType() {
        return this.serviceType;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getAcceptingMobileOrders() {
        return this.acceptingMobileOrders;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getAcceptingReservations() {
        return this.acceptingReservations;
    }

    @NotNull
    public final RestaurantAsset copy(@Nullable String id, @Nullable String name, @Nullable ServiceType serviceType, @Nullable Boolean acceptingMobileOrders, @Nullable Boolean acceptingReservations) {
        return new RestaurantAsset(id, name, serviceType, acceptingMobileOrders, acceptingReservations);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RestaurantAsset)) {
            return false;
        }
        RestaurantAsset restaurantAsset = (RestaurantAsset) other;
        return Intrinsics.areEqual(this.id, restaurantAsset.id) && Intrinsics.areEqual(this.name, restaurantAsset.name) && this.serviceType == restaurantAsset.serviceType && Intrinsics.areEqual(this.acceptingMobileOrders, restaurantAsset.acceptingMobileOrders) && Intrinsics.areEqual(this.acceptingReservations, restaurantAsset.acceptingReservations);
    }

    @Nullable
    public final Boolean getAcceptingMobileOrders() {
        return this.acceptingMobileOrders;
    }

    @Nullable
    public final Boolean getAcceptingReservations() {
        return this.acceptingReservations;
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final ServiceType getServiceType() {
        return this.serviceType;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.name;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        ServiceType serviceType = this.serviceType;
        int iHashCode3 = (iHashCode2 + (serviceType == null ? 0 : serviceType.hashCode())) * 31;
        Boolean bool = this.acceptingMobileOrders;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.acceptingReservations;
        return iHashCode4 + (bool2 != null ? bool2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "RestaurantAsset(id=" + this.id + ", name=" + this.name + ", serviceType=" + this.serviceType + ", acceptingMobileOrders=" + this.acceptingMobileOrders + ", acceptingReservations=" + this.acceptingReservations + ")";
    }
}
