package com.disney.wdpro.photopass.services.model;

import com.google.ar.core.ImageMetadata;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/photopass/services/model/DPLConsentEntitlements;", "", "hasArPlusEntitlement", "", "hasArPlusConsent", "arAffiliations", "", "Lcom/disney/wdpro/photopass/services/model/ARAffilliation;", "<init>", "(ZZLjava/util/List;)V", "getHasArPlusEntitlement", "()Z", "getHasArPlusConsent", "getArAffiliations", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class DPLConsentEntitlements {

    @NotNull
    private final List<ARAffilliation> arAffiliations;
    private final boolean hasArPlusConsent;
    private final boolean hasArPlusEntitlement;

    public DPLConsentEntitlements(boolean z, boolean z2, @NotNull List<ARAffilliation> list) {
        Intrinsics.checkNotNullParameter(list, "arAffiliations");
        this.hasArPlusEntitlement = z;
        this.hasArPlusConsent = z2;
        this.arAffiliations = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DPLConsentEntitlements copy$default(DPLConsentEntitlements dPLConsentEntitlements, boolean z, boolean z2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            z = dPLConsentEntitlements.hasArPlusEntitlement;
        }
        if ((i & 2) != 0) {
            z2 = dPLConsentEntitlements.hasArPlusConsent;
        }
        if ((i & 4) != 0) {
            list = dPLConsentEntitlements.arAffiliations;
        }
        return dPLConsentEntitlements.copy(z, z2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getHasArPlusEntitlement() {
        return this.hasArPlusEntitlement;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getHasArPlusConsent() {
        return this.hasArPlusConsent;
    }

    @NotNull
    public final List<ARAffilliation> component3() {
        return this.arAffiliations;
    }

    @NotNull
    public final DPLConsentEntitlements copy(boolean hasArPlusEntitlement, boolean hasArPlusConsent, @NotNull List<ARAffilliation> arAffiliations) {
        Intrinsics.checkNotNullParameter(arAffiliations, "arAffiliations");
        return new DPLConsentEntitlements(hasArPlusEntitlement, hasArPlusConsent, arAffiliations);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DPLConsentEntitlements)) {
            return false;
        }
        DPLConsentEntitlements dPLConsentEntitlements = (DPLConsentEntitlements) other;
        return this.hasArPlusEntitlement == dPLConsentEntitlements.hasArPlusEntitlement && this.hasArPlusConsent == dPLConsentEntitlements.hasArPlusConsent && Intrinsics.areEqual(this.arAffiliations, dPLConsentEntitlements.arAffiliations);
    }

    @NotNull
    public final List<ARAffilliation> getArAffiliations() {
        return this.arAffiliations;
    }

    public final boolean getHasArPlusConsent() {
        return this.hasArPlusConsent;
    }

    public final boolean getHasArPlusEntitlement() {
        return this.hasArPlusEntitlement;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.hasArPlusEntitlement) * 31) + Boolean.hashCode(this.hasArPlusConsent)) * 31) + this.arAffiliations.hashCode();
    }

    @NotNull
    public String toString() {
        return "DPLConsentEntitlements(hasArPlusEntitlement=" + this.hasArPlusEntitlement + ", hasArPlusConsent=" + this.hasArPlusConsent + ", arAffiliations=" + this.arAffiliations + ")";
    }
}
