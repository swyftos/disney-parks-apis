package com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data;

import com.disney.wdpro.photopass.services.model.ARAffilliation;
import com.disney.wdpro.photopass.services.model.DPLConsentEntitlements;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0006\u0010\u0013\u001a\u00020\u0014J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\t\u0010\u0018\u001a\u00020\tHÆ\u0003J7\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u00032\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006 "}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/DPLConsentEntitlementsCache;", "", "hasArPlusEntitlement", "", "hasArPlusConsent", "arAffiliations", "", "Lcom/disney/wdpro/photopass/services/model/ARAffilliation;", "savedDateTimestamp", "", "<init>", "(ZZLjava/util/List;J)V", "getHasArPlusEntitlement", "()Z", "getHasArPlusConsent", "getArAffiliations", "()Ljava/util/List;", "getSavedDateTimestamp", "()J", "mapToDPLConsentEntitlement", "Lcom/disney/wdpro/photopass/services/model/DPLConsentEntitlements;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DPLConsentEntitlementsCache {
    public static final int $stable = 8;

    @NotNull
    private final List<ARAffilliation> arAffiliations;
    private final boolean hasArPlusConsent;
    private final boolean hasArPlusEntitlement;
    private final long savedDateTimestamp;

    public DPLConsentEntitlementsCache(boolean z, boolean z2, @NotNull List<ARAffilliation> list, long j) {
        Intrinsics.checkNotNullParameter(list, "arAffiliations");
        this.hasArPlusEntitlement = z;
        this.hasArPlusConsent = z2;
        this.arAffiliations = list;
        this.savedDateTimestamp = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DPLConsentEntitlementsCache copy$default(DPLConsentEntitlementsCache dPLConsentEntitlementsCache, boolean z, boolean z2, List list, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            z = dPLConsentEntitlementsCache.hasArPlusEntitlement;
        }
        if ((i & 2) != 0) {
            z2 = dPLConsentEntitlementsCache.hasArPlusConsent;
        }
        if ((i & 4) != 0) {
            list = dPLConsentEntitlementsCache.arAffiliations;
        }
        if ((i & 8) != 0) {
            j = dPLConsentEntitlementsCache.savedDateTimestamp;
        }
        List list2 = list;
        return dPLConsentEntitlementsCache.copy(z, z2, list2, j);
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

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getSavedDateTimestamp() {
        return this.savedDateTimestamp;
    }

    @NotNull
    public final DPLConsentEntitlementsCache copy(boolean hasArPlusEntitlement, boolean hasArPlusConsent, @NotNull List<ARAffilliation> arAffiliations, long savedDateTimestamp) {
        Intrinsics.checkNotNullParameter(arAffiliations, "arAffiliations");
        return new DPLConsentEntitlementsCache(hasArPlusEntitlement, hasArPlusConsent, arAffiliations, savedDateTimestamp);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DPLConsentEntitlementsCache)) {
            return false;
        }
        DPLConsentEntitlementsCache dPLConsentEntitlementsCache = (DPLConsentEntitlementsCache) other;
        return this.hasArPlusEntitlement == dPLConsentEntitlementsCache.hasArPlusEntitlement && this.hasArPlusConsent == dPLConsentEntitlementsCache.hasArPlusConsent && Intrinsics.areEqual(this.arAffiliations, dPLConsentEntitlementsCache.arAffiliations) && this.savedDateTimestamp == dPLConsentEntitlementsCache.savedDateTimestamp;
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

    public final long getSavedDateTimestamp() {
        return this.savedDateTimestamp;
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.hasArPlusEntitlement) * 31) + Boolean.hashCode(this.hasArPlusConsent)) * 31) + this.arAffiliations.hashCode()) * 31) + Long.hashCode(this.savedDateTimestamp);
    }

    @NotNull
    public final DPLConsentEntitlements mapToDPLConsentEntitlement() {
        return new DPLConsentEntitlements(this.hasArPlusEntitlement, this.hasArPlusConsent, this.arAffiliations);
    }

    @NotNull
    public String toString() {
        return "DPLConsentEntitlementsCache(hasArPlusEntitlement=" + this.hasArPlusEntitlement + ", hasArPlusConsent=" + this.hasArPlusConsent + ", arAffiliations=" + this.arAffiliations + ", savedDateTimestamp=" + this.savedDateTimestamp + ")";
    }
}
