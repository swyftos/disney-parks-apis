package com.disney.wdpro.ma.detail.services.models;

import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSLabelInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/detail/services/models/SingleEntitlementResponse;", "", "entitlement", "Lcom/disney/wdpro/ma/detail/services/models/Entitlement;", "<init>", "(Lcom/disney/wdpro/ma/detail/services/models/Entitlement;)V", "getEntitlement", "()Lcom/disney/wdpro/ma/detail/services/models/Entitlement;", "component1", "copy", "equals", "", MADetailCMSLabelInfo.OTHER, "hashCode", "", "toString", "", "ma-detail-services_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final /* data */ class SingleEntitlementResponse {

    @Nullable
    private final Entitlement entitlement;

    public SingleEntitlementResponse(@Nullable Entitlement entitlement) {
        this.entitlement = entitlement;
    }

    public static /* synthetic */ SingleEntitlementResponse copy$default(SingleEntitlementResponse singleEntitlementResponse, Entitlement entitlement, int i, Object obj) {
        if ((i & 1) != 0) {
            entitlement = singleEntitlementResponse.entitlement;
        }
        return singleEntitlementResponse.copy(entitlement);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Entitlement getEntitlement() {
        return this.entitlement;
    }

    @NotNull
    public final SingleEntitlementResponse copy(@Nullable Entitlement entitlement) {
        return new SingleEntitlementResponse(entitlement);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof SingleEntitlementResponse) && Intrinsics.areEqual(this.entitlement, ((SingleEntitlementResponse) other).entitlement);
    }

    @Nullable
    public final Entitlement getEntitlement() {
        return this.entitlement;
    }

    public int hashCode() {
        Entitlement entitlement = this.entitlement;
        if (entitlement == null) {
            return 0;
        }
        return entitlement.hashCode();
    }

    @NotNull
    public String toString() {
        return "SingleEntitlementResponse(entitlement=" + this.entitlement + ")";
    }
}
