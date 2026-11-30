package com.disney.wdpro.photopass.services.model;

import com.google.ar.core.ImageMetadata;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/photopass/services/model/LexVASPolicies;", "", "disneyMemoryProductMobilePolicy", "Lcom/disney/wdpro/photopass/services/model/LexVASPoliciesOneHundredConditions;", "onlineTicketTermsAndConditionsMuralOfMemoriesMobile", "Lcom/disney/wdpro/photopass/services/model/LexVASPoliciesConditions;", "<init>", "(Lcom/disney/wdpro/photopass/services/model/LexVASPoliciesOneHundredConditions;Lcom/disney/wdpro/photopass/services/model/LexVASPoliciesConditions;)V", "getDisneyMemoryProductMobilePolicy", "()Lcom/disney/wdpro/photopass/services/model/LexVASPoliciesOneHundredConditions;", "getOnlineTicketTermsAndConditionsMuralOfMemoriesMobile", "()Lcom/disney/wdpro/photopass/services/model/LexVASPoliciesConditions;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class LexVASPolicies {

    @SerializedName("100-disney-memory-product-mobile")
    @NotNull
    private final LexVASPoliciesOneHundredConditions disneyMemoryProductMobilePolicy;

    @SerializedName("online-ticket-terms-and-conditions-mural-of-memories-mobile")
    @NotNull
    private final LexVASPoliciesConditions onlineTicketTermsAndConditionsMuralOfMemoriesMobile;

    public LexVASPolicies(@NotNull LexVASPoliciesOneHundredConditions lexVASPoliciesOneHundredConditions, @NotNull LexVASPoliciesConditions lexVASPoliciesConditions) {
        Intrinsics.checkNotNullParameter(lexVASPoliciesOneHundredConditions, "disneyMemoryProductMobilePolicy");
        Intrinsics.checkNotNullParameter(lexVASPoliciesConditions, "onlineTicketTermsAndConditionsMuralOfMemoriesMobile");
        this.disneyMemoryProductMobilePolicy = lexVASPoliciesOneHundredConditions;
        this.onlineTicketTermsAndConditionsMuralOfMemoriesMobile = lexVASPoliciesConditions;
    }

    public static /* synthetic */ LexVASPolicies copy$default(LexVASPolicies lexVASPolicies, LexVASPoliciesOneHundredConditions lexVASPoliciesOneHundredConditions, LexVASPoliciesConditions lexVASPoliciesConditions, int i, Object obj) {
        if ((i & 1) != 0) {
            lexVASPoliciesOneHundredConditions = lexVASPolicies.disneyMemoryProductMobilePolicy;
        }
        if ((i & 2) != 0) {
            lexVASPoliciesConditions = lexVASPolicies.onlineTicketTermsAndConditionsMuralOfMemoriesMobile;
        }
        return lexVASPolicies.copy(lexVASPoliciesOneHundredConditions, lexVASPoliciesConditions);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LexVASPoliciesOneHundredConditions getDisneyMemoryProductMobilePolicy() {
        return this.disneyMemoryProductMobilePolicy;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LexVASPoliciesConditions getOnlineTicketTermsAndConditionsMuralOfMemoriesMobile() {
        return this.onlineTicketTermsAndConditionsMuralOfMemoriesMobile;
    }

    @NotNull
    public final LexVASPolicies copy(@NotNull LexVASPoliciesOneHundredConditions disneyMemoryProductMobilePolicy, @NotNull LexVASPoliciesConditions onlineTicketTermsAndConditionsMuralOfMemoriesMobile) {
        Intrinsics.checkNotNullParameter(disneyMemoryProductMobilePolicy, "disneyMemoryProductMobilePolicy");
        Intrinsics.checkNotNullParameter(onlineTicketTermsAndConditionsMuralOfMemoriesMobile, "onlineTicketTermsAndConditionsMuralOfMemoriesMobile");
        return new LexVASPolicies(disneyMemoryProductMobilePolicy, onlineTicketTermsAndConditionsMuralOfMemoriesMobile);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LexVASPolicies)) {
            return false;
        }
        LexVASPolicies lexVASPolicies = (LexVASPolicies) other;
        return Intrinsics.areEqual(this.disneyMemoryProductMobilePolicy, lexVASPolicies.disneyMemoryProductMobilePolicy) && Intrinsics.areEqual(this.onlineTicketTermsAndConditionsMuralOfMemoriesMobile, lexVASPolicies.onlineTicketTermsAndConditionsMuralOfMemoriesMobile);
    }

    @NotNull
    public final LexVASPoliciesOneHundredConditions getDisneyMemoryProductMobilePolicy() {
        return this.disneyMemoryProductMobilePolicy;
    }

    @NotNull
    public final LexVASPoliciesConditions getOnlineTicketTermsAndConditionsMuralOfMemoriesMobile() {
        return this.onlineTicketTermsAndConditionsMuralOfMemoriesMobile;
    }

    public int hashCode() {
        return (this.disneyMemoryProductMobilePolicy.hashCode() * 31) + this.onlineTicketTermsAndConditionsMuralOfMemoriesMobile.hashCode();
    }

    @NotNull
    public String toString() {
        return "LexVASPolicies(disneyMemoryProductMobilePolicy=" + this.disneyMemoryProductMobilePolicy + ", onlineTicketTermsAndConditionsMuralOfMemoriesMobile=" + this.onlineTicketTermsAndConditionsMuralOfMemoriesMobile + ")";
    }
}
