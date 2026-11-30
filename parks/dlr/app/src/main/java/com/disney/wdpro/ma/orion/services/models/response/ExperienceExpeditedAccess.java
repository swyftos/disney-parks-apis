package com.disney.wdpro.ma.orion.services.models.response;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0014J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0011J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u000bHÆ\u0003JV\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0002\u0010!J\u0013\u0010\"\u001a\u00020\u00052\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0015\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0017\u0010\u0011R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006'"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/models/response/ExperienceExpeditedAccess;", "", "productId", "", "available", "", "price", "", "displayPrice", "preexistingPlan", "nextAvailableOffer", "Lcom/disney/wdpro/ma/orion/services/models/response/ExperienceExpeditedAccessNextAvailableOffer;", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/Boolean;Lcom/disney/wdpro/ma/orion/services/models/response/ExperienceExpeditedAccessNextAvailableOffer;)V", "getProductId", "()Ljava/lang/String;", "getAvailable", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getPrice", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getDisplayPrice", "getPreexistingPlan", "getNextAvailableOffer", "()Lcom/disney/wdpro/ma/orion/services/models/response/ExperienceExpeditedAccessNextAvailableOffer;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/Boolean;Lcom/disney/wdpro/ma/orion/services/models/response/ExperienceExpeditedAccessNextAvailableOffer;)Lcom/disney/wdpro/ma/orion/services/models/response/ExperienceExpeditedAccess;", "equals", "other", "hashCode", "", "toString", "orion-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ExperienceExpeditedAccess {

    @Nullable
    private final Boolean available;

    @Nullable
    private final String displayPrice;

    @Nullable
    private final ExperienceExpeditedAccessNextAvailableOffer nextAvailableOffer;

    @Nullable
    private final Boolean preexistingPlan;

    @Nullable
    private final Float price;

    @Nullable
    private final String productId;

    public ExperienceExpeditedAccess(@Nullable String str, @Nullable Boolean bool, @Nullable Float f, @Nullable String str2, @Nullable Boolean bool2, @Nullable ExperienceExpeditedAccessNextAvailableOffer experienceExpeditedAccessNextAvailableOffer) {
        this.productId = str;
        this.available = bool;
        this.price = f;
        this.displayPrice = str2;
        this.preexistingPlan = bool2;
        this.nextAvailableOffer = experienceExpeditedAccessNextAvailableOffer;
    }

    public static /* synthetic */ ExperienceExpeditedAccess copy$default(ExperienceExpeditedAccess experienceExpeditedAccess, String str, Boolean bool, Float f, String str2, Boolean bool2, ExperienceExpeditedAccessNextAvailableOffer experienceExpeditedAccessNextAvailableOffer, int i, Object obj) {
        if ((i & 1) != 0) {
            str = experienceExpeditedAccess.productId;
        }
        if ((i & 2) != 0) {
            bool = experienceExpeditedAccess.available;
        }
        if ((i & 4) != 0) {
            f = experienceExpeditedAccess.price;
        }
        if ((i & 8) != 0) {
            str2 = experienceExpeditedAccess.displayPrice;
        }
        if ((i & 16) != 0) {
            bool2 = experienceExpeditedAccess.preexistingPlan;
        }
        if ((i & 32) != 0) {
            experienceExpeditedAccessNextAvailableOffer = experienceExpeditedAccess.nextAvailableOffer;
        }
        Boolean bool3 = bool2;
        ExperienceExpeditedAccessNextAvailableOffer experienceExpeditedAccessNextAvailableOffer2 = experienceExpeditedAccessNextAvailableOffer;
        return experienceExpeditedAccess.copy(str, bool, f, str2, bool3, experienceExpeditedAccessNextAvailableOffer2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getAvailable() {
        return this.available;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Float getPrice() {
        return this.price;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDisplayPrice() {
        return this.displayPrice;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getPreexistingPlan() {
        return this.preexistingPlan;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final ExperienceExpeditedAccessNextAvailableOffer getNextAvailableOffer() {
        return this.nextAvailableOffer;
    }

    @NotNull
    public final ExperienceExpeditedAccess copy(@Nullable String productId, @Nullable Boolean available, @Nullable Float price, @Nullable String displayPrice, @Nullable Boolean preexistingPlan, @Nullable ExperienceExpeditedAccessNextAvailableOffer nextAvailableOffer) {
        return new ExperienceExpeditedAccess(productId, available, price, displayPrice, preexistingPlan, nextAvailableOffer);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExperienceExpeditedAccess)) {
            return false;
        }
        ExperienceExpeditedAccess experienceExpeditedAccess = (ExperienceExpeditedAccess) other;
        return Intrinsics.areEqual(this.productId, experienceExpeditedAccess.productId) && Intrinsics.areEqual(this.available, experienceExpeditedAccess.available) && Intrinsics.areEqual(this.price, experienceExpeditedAccess.price) && Intrinsics.areEqual(this.displayPrice, experienceExpeditedAccess.displayPrice) && Intrinsics.areEqual(this.preexistingPlan, experienceExpeditedAccess.preexistingPlan) && Intrinsics.areEqual(this.nextAvailableOffer, experienceExpeditedAccess.nextAvailableOffer);
    }

    @Nullable
    public final Boolean getAvailable() {
        return this.available;
    }

    @Nullable
    public final String getDisplayPrice() {
        return this.displayPrice;
    }

    @Nullable
    public final ExperienceExpeditedAccessNextAvailableOffer getNextAvailableOffer() {
        return this.nextAvailableOffer;
    }

    @Nullable
    public final Boolean getPreexistingPlan() {
        return this.preexistingPlan;
    }

    @Nullable
    public final Float getPrice() {
        return this.price;
    }

    @Nullable
    public final String getProductId() {
        return this.productId;
    }

    public int hashCode() {
        String str = this.productId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.available;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Float f = this.price;
        int iHashCode3 = (iHashCode2 + (f == null ? 0 : f.hashCode())) * 31;
        String str2 = this.displayPrice;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool2 = this.preexistingPlan;
        int iHashCode5 = (iHashCode4 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        ExperienceExpeditedAccessNextAvailableOffer experienceExpeditedAccessNextAvailableOffer = this.nextAvailableOffer;
        return iHashCode5 + (experienceExpeditedAccessNextAvailableOffer != null ? experienceExpeditedAccessNextAvailableOffer.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ExperienceExpeditedAccess(productId=" + this.productId + ", available=" + this.available + ", price=" + this.price + ", displayPrice=" + this.displayPrice + ", preexistingPlan=" + this.preexistingPlan + ", nextAvailableOffer=" + this.nextAvailableOffer + ")";
    }
}
