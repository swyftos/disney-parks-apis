package com.disney.wdpro.ma.orion.services.tipboard.models;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001fB/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J\t\u0010\u0018\u001a\u00020\bHÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012¨\u0006 "}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/RestaurantAsset;", "", "id", "", "name", "serviceType", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/RestaurantAsset$ServiceType;", "acceptingMobileOrders", "", "acceptingReservations", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/tipboard/models/RestaurantAsset$ServiceType;ZZ)V", "getId", "()Ljava/lang/String;", "getName", "getServiceType", "()Lcom/disney/wdpro/ma/orion/services/tipboard/models/RestaurantAsset$ServiceType;", "getAcceptingMobileOrders", "()Z", "getAcceptingReservations", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "ServiceType", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RestaurantAsset {
    private final boolean acceptingMobileOrders;
    private final boolean acceptingReservations;

    @NotNull
    private final String id;

    @NotNull
    private final String name;

    @NotNull
    private final ServiceType serviceType;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/RestaurantAsset$ServiceType;", "", "<init>", "(Ljava/lang/String;I)V", "QUICK_SERVICE", "TABLE_SERVICE", "OTHER", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    public RestaurantAsset(@NotNull String str, @NotNull String str2, @NotNull ServiceType serviceType, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "name");
        Intrinsics.checkNotNullParameter(serviceType, "serviceType");
        this.id = str;
        this.name = str2;
        this.serviceType = serviceType;
        this.acceptingMobileOrders = z;
        this.acceptingReservations = z2;
    }

    public static /* synthetic */ RestaurantAsset copy$default(RestaurantAsset restaurantAsset, String str, String str2, ServiceType serviceType, boolean z, boolean z2, int i, Object obj) {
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
            z = restaurantAsset.acceptingMobileOrders;
        }
        if ((i & 16) != 0) {
            z2 = restaurantAsset.acceptingReservations;
        }
        boolean z3 = z2;
        ServiceType serviceType2 = serviceType;
        return restaurantAsset.copy(str, str2, serviceType2, z, z3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ServiceType getServiceType() {
        return this.serviceType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getAcceptingMobileOrders() {
        return this.acceptingMobileOrders;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getAcceptingReservations() {
        return this.acceptingReservations;
    }

    @NotNull
    public final RestaurantAsset copy(@NotNull String id, @NotNull String name, @NotNull ServiceType serviceType, boolean acceptingMobileOrders, boolean acceptingReservations) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(serviceType, "serviceType");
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
        return Intrinsics.areEqual(this.id, restaurantAsset.id) && Intrinsics.areEqual(this.name, restaurantAsset.name) && this.serviceType == restaurantAsset.serviceType && this.acceptingMobileOrders == restaurantAsset.acceptingMobileOrders && this.acceptingReservations == restaurantAsset.acceptingReservations;
    }

    public final boolean getAcceptingMobileOrders() {
        return this.acceptingMobileOrders;
    }

    public final boolean getAcceptingReservations() {
        return this.acceptingReservations;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final ServiceType getServiceType() {
        return this.serviceType;
    }

    public int hashCode() {
        return (((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.serviceType.hashCode()) * 31) + Boolean.hashCode(this.acceptingMobileOrders)) * 31) + Boolean.hashCode(this.acceptingReservations);
    }

    @NotNull
    public String toString() {
        return "RestaurantAsset(id=" + this.id + ", name=" + this.name + ", serviceType=" + this.serviceType + ", acceptingMobileOrders=" + this.acceptingMobileOrders + ", acceptingReservations=" + this.acceptingReservations + ")";
    }
}
