package com.disney.wdpro.ma.orion.ui.party.cancel.navigation;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionProductType;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/cancel/navigation/OrionCancelPartyNavData;", "Landroid/os/Parcelable;", OrionDeepLinkConstants.PLAN_ID_KEY, "", ServicesConstants.PRODUCT_TYPE, "Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;)V", "getPlanId", "()Ljava/lang/String;", "getProductType", "()Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionCancelPartyNavData implements Parcelable {
    public static final int $stable = 0;

    @NotNull
    public static final Parcelable.Creator<OrionCancelPartyNavData> CREATOR = new Creator();

    @NotNull
    private final String planId;

    @NotNull
    private final OrionProductType productType;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OrionCancelPartyNavData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionCancelPartyNavData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new OrionCancelPartyNavData(parcel.readString(), OrionProductType.valueOf(parcel.readString()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionCancelPartyNavData[] newArray(int i) {
            return new OrionCancelPartyNavData[i];
        }
    }

    public OrionCancelPartyNavData(@NotNull String str, @NotNull OrionProductType orionProductType) {
        Intrinsics.checkNotNullParameter(str, OrionDeepLinkConstants.PLAN_ID_KEY);
        Intrinsics.checkNotNullParameter(orionProductType, ServicesConstants.PRODUCT_TYPE);
        this.planId = str;
        this.productType = orionProductType;
    }

    public static /* synthetic */ OrionCancelPartyNavData copy$default(OrionCancelPartyNavData orionCancelPartyNavData, String str, OrionProductType orionProductType, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionCancelPartyNavData.planId;
        }
        if ((i & 2) != 0) {
            orionProductType = orionCancelPartyNavData.productType;
        }
        return orionCancelPartyNavData.copy(str, orionProductType);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPlanId() {
        return this.planId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final OrionProductType getProductType() {
        return this.productType;
    }

    @NotNull
    public final OrionCancelPartyNavData copy(@NotNull String planId, @NotNull OrionProductType productType) {
        Intrinsics.checkNotNullParameter(planId, OrionDeepLinkConstants.PLAN_ID_KEY);
        Intrinsics.checkNotNullParameter(productType, ServicesConstants.PRODUCT_TYPE);
        return new OrionCancelPartyNavData(planId, productType);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionCancelPartyNavData)) {
            return false;
        }
        OrionCancelPartyNavData orionCancelPartyNavData = (OrionCancelPartyNavData) other;
        return Intrinsics.areEqual(this.planId, orionCancelPartyNavData.planId) && this.productType == orionCancelPartyNavData.productType;
    }

    @NotNull
    public final String getPlanId() {
        return this.planId;
    }

    @NotNull
    public final OrionProductType getProductType() {
        return this.productType;
    }

    public int hashCode() {
        return (this.planId.hashCode() * 31) + this.productType.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionCancelPartyNavData(planId=" + this.planId + ", productType=" + this.productType + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.planId);
        dest.writeString(this.productType.name());
    }
}
