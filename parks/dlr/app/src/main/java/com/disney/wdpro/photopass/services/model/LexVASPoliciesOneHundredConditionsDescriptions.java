package com.disney.wdpro.photopass.services.model;

import com.google.ar.core.ImageMetadata;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/photopass/services/model/LexVASPoliciesOneHundredConditionsDescriptions;", "", "disneyMemoryProductMobileDescription", "Lcom/disney/wdpro/photopass/services/model/LexVASPoliciesConditionsDescriptionsTerms;", "<init>", "(Lcom/disney/wdpro/photopass/services/model/LexVASPoliciesConditionsDescriptionsTerms;)V", "getDisneyMemoryProductMobileDescription", "()Lcom/disney/wdpro/photopass/services/model/LexVASPoliciesConditionsDescriptionsTerms;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class LexVASPoliciesOneHundredConditionsDescriptions {

    @SerializedName("pro_mobile.description")
    @NotNull
    private final LexVASPoliciesConditionsDescriptionsTerms disneyMemoryProductMobileDescription;

    public LexVASPoliciesOneHundredConditionsDescriptions(@NotNull LexVASPoliciesConditionsDescriptionsTerms lexVASPoliciesConditionsDescriptionsTerms) {
        Intrinsics.checkNotNullParameter(lexVASPoliciesConditionsDescriptionsTerms, "disneyMemoryProductMobileDescription");
        this.disneyMemoryProductMobileDescription = lexVASPoliciesConditionsDescriptionsTerms;
    }

    public static /* synthetic */ LexVASPoliciesOneHundredConditionsDescriptions copy$default(LexVASPoliciesOneHundredConditionsDescriptions lexVASPoliciesOneHundredConditionsDescriptions, LexVASPoliciesConditionsDescriptionsTerms lexVASPoliciesConditionsDescriptionsTerms, int i, Object obj) {
        if ((i & 1) != 0) {
            lexVASPoliciesConditionsDescriptionsTerms = lexVASPoliciesOneHundredConditionsDescriptions.disneyMemoryProductMobileDescription;
        }
        return lexVASPoliciesOneHundredConditionsDescriptions.copy(lexVASPoliciesConditionsDescriptionsTerms);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LexVASPoliciesConditionsDescriptionsTerms getDisneyMemoryProductMobileDescription() {
        return this.disneyMemoryProductMobileDescription;
    }

    @NotNull
    public final LexVASPoliciesOneHundredConditionsDescriptions copy(@NotNull LexVASPoliciesConditionsDescriptionsTerms disneyMemoryProductMobileDescription) {
        Intrinsics.checkNotNullParameter(disneyMemoryProductMobileDescription, "disneyMemoryProductMobileDescription");
        return new LexVASPoliciesOneHundredConditionsDescriptions(disneyMemoryProductMobileDescription);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof LexVASPoliciesOneHundredConditionsDescriptions) && Intrinsics.areEqual(this.disneyMemoryProductMobileDescription, ((LexVASPoliciesOneHundredConditionsDescriptions) other).disneyMemoryProductMobileDescription);
    }

    @NotNull
    public final LexVASPoliciesConditionsDescriptionsTerms getDisneyMemoryProductMobileDescription() {
        return this.disneyMemoryProductMobileDescription;
    }

    public int hashCode() {
        return this.disneyMemoryProductMobileDescription.hashCode();
    }

    @NotNull
    public String toString() {
        return "LexVASPoliciesOneHundredConditionsDescriptions(disneyMemoryProductMobileDescription=" + this.disneyMemoryProductMobileDescription + ")";
    }
}
