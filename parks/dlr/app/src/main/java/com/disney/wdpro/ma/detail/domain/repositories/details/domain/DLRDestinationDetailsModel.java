package com.disney.wdpro.ma.detail.domain.repositories.details.domain;

import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSLabelInfo;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\t\u0010\r\u001a\u00020\u000eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/ma/detail/domain/repositories/details/domain/DLRDestinationDetailsModel;", "", "isRedeemable", "", "<init>", "(Z)V", "()Z", "component1", "copy", "equals", MADetailCMSLabelInfo.OTHER, "hashCode", "", "toString", "", "ma-detail-domain_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final /* data */ class DLRDestinationDetailsModel {
    private final boolean isRedeemable;

    public DLRDestinationDetailsModel(boolean z) {
        this.isRedeemable = z;
    }

    public static /* synthetic */ DLRDestinationDetailsModel copy$default(DLRDestinationDetailsModel dLRDestinationDetailsModel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = dLRDestinationDetailsModel.isRedeemable;
        }
        return dLRDestinationDetailsModel.copy(z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsRedeemable() {
        return this.isRedeemable;
    }

    @NotNull
    public final DLRDestinationDetailsModel copy(boolean isRedeemable) {
        return new DLRDestinationDetailsModel(isRedeemable);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DLRDestinationDetailsModel) && this.isRedeemable == ((DLRDestinationDetailsModel) other).isRedeemable;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isRedeemable);
    }

    public final boolean isRedeemable() {
        return this.isRedeemable;
    }

    @NotNull
    public String toString() {
        return "DLRDestinationDetailsModel(isRedeemable=" + this.isRedeemable + ")";
    }
}
