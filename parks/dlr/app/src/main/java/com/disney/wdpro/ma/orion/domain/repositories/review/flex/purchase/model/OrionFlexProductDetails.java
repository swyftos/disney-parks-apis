package com.disney.wdpro.ma.orion.domain.repositories.review.flex.purchase.model;

import com.disney.wdpro.ma.orion.domain.repositories.payment.OrionOneClickConfiguration;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\t\u0010\u0018\u001a\u00020\tHÆ\u0003JG\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/review/flex/purchase/model/OrionFlexProductDetails;", "", "displayPricePer", "", "displayTotalPrice", "eligibleGuestIds", "", "ineligibleGuestIds", "orionOneClickConfiguration", "Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionOneClickConfiguration;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;Ljava/util/Set;Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionOneClickConfiguration;)V", "getDisplayPricePer", "()Ljava/lang/String;", "getDisplayTotalPrice", "getEligibleGuestIds", "()Ljava/util/Set;", "getIneligibleGuestIds", "getOrionOneClickConfiguration", "()Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionOneClickConfiguration;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionFlexProductDetails {

    @NotNull
    private final String displayPricePer;

    @NotNull
    private final String displayTotalPrice;

    @NotNull
    private final Set<String> eligibleGuestIds;

    @NotNull
    private final Set<String> ineligibleGuestIds;

    @NotNull
    private final OrionOneClickConfiguration orionOneClickConfiguration;

    public OrionFlexProductDetails(@NotNull String str, @NotNull String str2, @NotNull Set<String> set, @NotNull Set<String> set2, @NotNull OrionOneClickConfiguration orionOneClickConfiguration) {
        Intrinsics.checkNotNullParameter(str, "displayPricePer");
        Intrinsics.checkNotNullParameter(str2, "displayTotalPrice");
        Intrinsics.checkNotNullParameter(set, "eligibleGuestIds");
        Intrinsics.checkNotNullParameter(set2, "ineligibleGuestIds");
        Intrinsics.checkNotNullParameter(orionOneClickConfiguration, "orionOneClickConfiguration");
        this.displayPricePer = str;
        this.displayTotalPrice = str2;
        this.eligibleGuestIds = set;
        this.ineligibleGuestIds = set2;
        this.orionOneClickConfiguration = orionOneClickConfiguration;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionFlexProductDetails copy$default(OrionFlexProductDetails orionFlexProductDetails, String str, String str2, Set set, Set set2, OrionOneClickConfiguration orionOneClickConfiguration, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionFlexProductDetails.displayPricePer;
        }
        if ((i & 2) != 0) {
            str2 = orionFlexProductDetails.displayTotalPrice;
        }
        if ((i & 4) != 0) {
            set = orionFlexProductDetails.eligibleGuestIds;
        }
        if ((i & 8) != 0) {
            set2 = orionFlexProductDetails.ineligibleGuestIds;
        }
        if ((i & 16) != 0) {
            orionOneClickConfiguration = orionFlexProductDetails.orionOneClickConfiguration;
        }
        OrionOneClickConfiguration orionOneClickConfiguration2 = orionOneClickConfiguration;
        Set set3 = set;
        return orionFlexProductDetails.copy(str, str2, set3, set2, orionOneClickConfiguration2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDisplayPricePer() {
        return this.displayPricePer;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDisplayTotalPrice() {
        return this.displayTotalPrice;
    }

    @NotNull
    public final Set<String> component3() {
        return this.eligibleGuestIds;
    }

    @NotNull
    public final Set<String> component4() {
        return this.ineligibleGuestIds;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final OrionOneClickConfiguration getOrionOneClickConfiguration() {
        return this.orionOneClickConfiguration;
    }

    @NotNull
    public final OrionFlexProductDetails copy(@NotNull String displayPricePer, @NotNull String displayTotalPrice, @NotNull Set<String> eligibleGuestIds, @NotNull Set<String> ineligibleGuestIds, @NotNull OrionOneClickConfiguration orionOneClickConfiguration) {
        Intrinsics.checkNotNullParameter(displayPricePer, "displayPricePer");
        Intrinsics.checkNotNullParameter(displayTotalPrice, "displayTotalPrice");
        Intrinsics.checkNotNullParameter(eligibleGuestIds, "eligibleGuestIds");
        Intrinsics.checkNotNullParameter(ineligibleGuestIds, "ineligibleGuestIds");
        Intrinsics.checkNotNullParameter(orionOneClickConfiguration, "orionOneClickConfiguration");
        return new OrionFlexProductDetails(displayPricePer, displayTotalPrice, eligibleGuestIds, ineligibleGuestIds, orionOneClickConfiguration);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionFlexProductDetails)) {
            return false;
        }
        OrionFlexProductDetails orionFlexProductDetails = (OrionFlexProductDetails) other;
        return Intrinsics.areEqual(this.displayPricePer, orionFlexProductDetails.displayPricePer) && Intrinsics.areEqual(this.displayTotalPrice, orionFlexProductDetails.displayTotalPrice) && Intrinsics.areEqual(this.eligibleGuestIds, orionFlexProductDetails.eligibleGuestIds) && Intrinsics.areEqual(this.ineligibleGuestIds, orionFlexProductDetails.ineligibleGuestIds) && Intrinsics.areEqual(this.orionOneClickConfiguration, orionFlexProductDetails.orionOneClickConfiguration);
    }

    @NotNull
    public final String getDisplayPricePer() {
        return this.displayPricePer;
    }

    @NotNull
    public final String getDisplayTotalPrice() {
        return this.displayTotalPrice;
    }

    @NotNull
    public final Set<String> getEligibleGuestIds() {
        return this.eligibleGuestIds;
    }

    @NotNull
    public final Set<String> getIneligibleGuestIds() {
        return this.ineligibleGuestIds;
    }

    @NotNull
    public final OrionOneClickConfiguration getOrionOneClickConfiguration() {
        return this.orionOneClickConfiguration;
    }

    public int hashCode() {
        return (((((((this.displayPricePer.hashCode() * 31) + this.displayTotalPrice.hashCode()) * 31) + this.eligibleGuestIds.hashCode()) * 31) + this.ineligibleGuestIds.hashCode()) * 31) + this.orionOneClickConfiguration.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionFlexProductDetails(displayPricePer=" + this.displayPricePer + ", displayTotalPrice=" + this.displayTotalPrice + ", eligibleGuestIds=" + this.eligibleGuestIds + ", ineligibleGuestIds=" + this.ineligibleGuestIds + ", orionOneClickConfiguration=" + this.orionOneClickConfiguration + ")";
    }
}
