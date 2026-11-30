package com.disney.wdpro.ma.orion.domain.repositories.tipboard.model;

import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\rHÆ\u0003Ja\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006+"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionDiningExperience;", "", "id", "", EADetailsManagerImpl.TYPE, "name", "facets", "imageUrl", "walkUp", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionDiningWalkUp;", "mobileOrder", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionDiningMobileOrder;", "dine", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionDiningReservation;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionDiningWalkUp;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionDiningMobileOrder;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionDiningReservation;)V", "getId", "()Ljava/lang/String;", "getType", "getName", "getFacets", "getImageUrl", "getWalkUp", "()Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionDiningWalkUp;", "getMobileOrder", "()Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionDiningMobileOrder;", "getDine", "()Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionDiningReservation;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionDiningExperience {

    @Nullable
    private final OrionDiningReservation dine;

    @NotNull
    private final String facets;

    @NotNull
    private final String id;

    @Nullable
    private final String imageUrl;

    @Nullable
    private final OrionDiningMobileOrder mobileOrder;

    @NotNull
    private final String name;

    @NotNull
    private final String type;

    @Nullable
    private final OrionDiningWalkUp walkUp;

    public OrionDiningExperience(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @Nullable String str5, @Nullable OrionDiningWalkUp orionDiningWalkUp, @Nullable OrionDiningMobileOrder orionDiningMobileOrder, @Nullable OrionDiningReservation orionDiningReservation) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, EADetailsManagerImpl.TYPE);
        Intrinsics.checkNotNullParameter(str3, "name");
        Intrinsics.checkNotNullParameter(str4, "facets");
        this.id = str;
        this.type = str2;
        this.name = str3;
        this.facets = str4;
        this.imageUrl = str5;
        this.walkUp = orionDiningWalkUp;
        this.mobileOrder = orionDiningMobileOrder;
        this.dine = orionDiningReservation;
    }

    public static /* synthetic */ OrionDiningExperience copy$default(OrionDiningExperience orionDiningExperience, String str, String str2, String str3, String str4, String str5, OrionDiningWalkUp orionDiningWalkUp, OrionDiningMobileOrder orionDiningMobileOrder, OrionDiningReservation orionDiningReservation, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionDiningExperience.id;
        }
        if ((i & 2) != 0) {
            str2 = orionDiningExperience.type;
        }
        if ((i & 4) != 0) {
            str3 = orionDiningExperience.name;
        }
        if ((i & 8) != 0) {
            str4 = orionDiningExperience.facets;
        }
        if ((i & 16) != 0) {
            str5 = orionDiningExperience.imageUrl;
        }
        if ((i & 32) != 0) {
            orionDiningWalkUp = orionDiningExperience.walkUp;
        }
        if ((i & 64) != 0) {
            orionDiningMobileOrder = orionDiningExperience.mobileOrder;
        }
        if ((i & 128) != 0) {
            orionDiningReservation = orionDiningExperience.dine;
        }
        OrionDiningMobileOrder orionDiningMobileOrder2 = orionDiningMobileOrder;
        OrionDiningReservation orionDiningReservation2 = orionDiningReservation;
        String str6 = str5;
        OrionDiningWalkUp orionDiningWalkUp2 = orionDiningWalkUp;
        return orionDiningExperience.copy(str, str2, str3, str4, str6, orionDiningWalkUp2, orionDiningMobileOrder2, orionDiningReservation2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getFacets() {
        return this.facets;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final OrionDiningWalkUp getWalkUp() {
        return this.walkUp;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final OrionDiningMobileOrder getMobileOrder() {
        return this.mobileOrder;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final OrionDiningReservation getDine() {
        return this.dine;
    }

    @NotNull
    public final OrionDiningExperience copy(@NotNull String id, @NotNull String type, @NotNull String name, @NotNull String facets, @Nullable String imageUrl, @Nullable OrionDiningWalkUp walkUp, @Nullable OrionDiningMobileOrder mobileOrder, @Nullable OrionDiningReservation dine) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(type, EADetailsManagerImpl.TYPE);
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(facets, "facets");
        return new OrionDiningExperience(id, type, name, facets, imageUrl, walkUp, mobileOrder, dine);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionDiningExperience)) {
            return false;
        }
        OrionDiningExperience orionDiningExperience = (OrionDiningExperience) other;
        return Intrinsics.areEqual(this.id, orionDiningExperience.id) && Intrinsics.areEqual(this.type, orionDiningExperience.type) && Intrinsics.areEqual(this.name, orionDiningExperience.name) && Intrinsics.areEqual(this.facets, orionDiningExperience.facets) && Intrinsics.areEqual(this.imageUrl, orionDiningExperience.imageUrl) && Intrinsics.areEqual(this.walkUp, orionDiningExperience.walkUp) && Intrinsics.areEqual(this.mobileOrder, orionDiningExperience.mobileOrder) && Intrinsics.areEqual(this.dine, orionDiningExperience.dine);
    }

    @Nullable
    public final OrionDiningReservation getDine() {
        return this.dine;
    }

    @NotNull
    public final String getFacets() {
        return this.facets;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final String getImageUrl() {
        return this.imageUrl;
    }

    @Nullable
    public final OrionDiningMobileOrder getMobileOrder() {
        return this.mobileOrder;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    @Nullable
    public final OrionDiningWalkUp getWalkUp() {
        return this.walkUp;
    }

    public int hashCode() {
        int iHashCode = ((((((this.id.hashCode() * 31) + this.type.hashCode()) * 31) + this.name.hashCode()) * 31) + this.facets.hashCode()) * 31;
        String str = this.imageUrl;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        OrionDiningWalkUp orionDiningWalkUp = this.walkUp;
        int iHashCode3 = (iHashCode2 + (orionDiningWalkUp == null ? 0 : orionDiningWalkUp.hashCode())) * 31;
        OrionDiningMobileOrder orionDiningMobileOrder = this.mobileOrder;
        int iHashCode4 = (iHashCode3 + (orionDiningMobileOrder == null ? 0 : orionDiningMobileOrder.hashCode())) * 31;
        OrionDiningReservation orionDiningReservation = this.dine;
        return iHashCode4 + (orionDiningReservation != null ? orionDiningReservation.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OrionDiningExperience(id=" + this.id + ", type=" + this.type + ", name=" + this.name + ", facets=" + this.facets + ", imageUrl=" + this.imageUrl + ", walkUp=" + this.walkUp + ", mobileOrder=" + this.mobileOrder + ", dine=" + this.dine + ")";
    }
}
