package com.disney.wdpro.ma.orion.ui.pricing_segments.adapter.delegates.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.orion.ui.navigation.purchase.genie_plus.OrionGeniePlusPurchaseNavigationScreenAction;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pricing_segments/adapter/delegates/models/MAPricingSegmentsSectionPurchaseNavData;", "Landroid/os/Parcelable;", "sectionData", "Lcom/disney/wdpro/ma/orion/ui/pricing_segments/adapter/delegates/models/MAPricingSegmentsSectionData;", "action", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/OrionGeniePlusPurchaseNavigationScreenAction$PartySelectedWithoutGeniePlusAction;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/pricing_segments/adapter/delegates/models/MAPricingSegmentsSectionData;Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/OrionGeniePlusPurchaseNavigationScreenAction$PartySelectedWithoutGeniePlusAction;)V", "getSectionData", "()Lcom/disney/wdpro/ma/orion/ui/pricing_segments/adapter/delegates/models/MAPricingSegmentsSectionData;", "getAction", "()Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/OrionGeniePlusPurchaseNavigationScreenAction$PartySelectedWithoutGeniePlusAction;", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MAPricingSegmentsSectionPurchaseNavData implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<MAPricingSegmentsSectionPurchaseNavData> CREATOR = new Creator();

    @NotNull
    private final OrionGeniePlusPurchaseNavigationScreenAction.PartySelectedWithoutGeniePlusAction action;

    @NotNull
    private final MAPricingSegmentsSectionData sectionData;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<MAPricingSegmentsSectionPurchaseNavData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MAPricingSegmentsSectionPurchaseNavData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new MAPricingSegmentsSectionPurchaseNavData(MAPricingSegmentsSectionData.CREATOR.createFromParcel(parcel), OrionGeniePlusPurchaseNavigationScreenAction.PartySelectedWithoutGeniePlusAction.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MAPricingSegmentsSectionPurchaseNavData[] newArray(int i) {
            return new MAPricingSegmentsSectionPurchaseNavData[i];
        }
    }

    public MAPricingSegmentsSectionPurchaseNavData(@NotNull MAPricingSegmentsSectionData mAPricingSegmentsSectionData, @NotNull OrionGeniePlusPurchaseNavigationScreenAction.PartySelectedWithoutGeniePlusAction partySelectedWithoutGeniePlusAction) {
        Intrinsics.checkNotNullParameter(mAPricingSegmentsSectionData, "sectionData");
        Intrinsics.checkNotNullParameter(partySelectedWithoutGeniePlusAction, "action");
        this.sectionData = mAPricingSegmentsSectionData;
        this.action = partySelectedWithoutGeniePlusAction;
    }

    public static /* synthetic */ MAPricingSegmentsSectionPurchaseNavData copy$default(MAPricingSegmentsSectionPurchaseNavData mAPricingSegmentsSectionPurchaseNavData, MAPricingSegmentsSectionData mAPricingSegmentsSectionData, OrionGeniePlusPurchaseNavigationScreenAction.PartySelectedWithoutGeniePlusAction partySelectedWithoutGeniePlusAction, int i, Object obj) {
        if ((i & 1) != 0) {
            mAPricingSegmentsSectionData = mAPricingSegmentsSectionPurchaseNavData.sectionData;
        }
        if ((i & 2) != 0) {
            partySelectedWithoutGeniePlusAction = mAPricingSegmentsSectionPurchaseNavData.action;
        }
        return mAPricingSegmentsSectionPurchaseNavData.copy(mAPricingSegmentsSectionData, partySelectedWithoutGeniePlusAction);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MAPricingSegmentsSectionData getSectionData() {
        return this.sectionData;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final OrionGeniePlusPurchaseNavigationScreenAction.PartySelectedWithoutGeniePlusAction getAction() {
        return this.action;
    }

    @NotNull
    public final MAPricingSegmentsSectionPurchaseNavData copy(@NotNull MAPricingSegmentsSectionData sectionData, @NotNull OrionGeniePlusPurchaseNavigationScreenAction.PartySelectedWithoutGeniePlusAction action) {
        Intrinsics.checkNotNullParameter(sectionData, "sectionData");
        Intrinsics.checkNotNullParameter(action, "action");
        return new MAPricingSegmentsSectionPurchaseNavData(sectionData, action);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MAPricingSegmentsSectionPurchaseNavData)) {
            return false;
        }
        MAPricingSegmentsSectionPurchaseNavData mAPricingSegmentsSectionPurchaseNavData = (MAPricingSegmentsSectionPurchaseNavData) other;
        return Intrinsics.areEqual(this.sectionData, mAPricingSegmentsSectionPurchaseNavData.sectionData) && Intrinsics.areEqual(this.action, mAPricingSegmentsSectionPurchaseNavData.action);
    }

    @NotNull
    public final OrionGeniePlusPurchaseNavigationScreenAction.PartySelectedWithoutGeniePlusAction getAction() {
        return this.action;
    }

    @NotNull
    public final MAPricingSegmentsSectionData getSectionData() {
        return this.sectionData;
    }

    public int hashCode() {
        return (this.sectionData.hashCode() * 31) + this.action.hashCode();
    }

    @NotNull
    public String toString() {
        return "MAPricingSegmentsSectionPurchaseNavData(sectionData=" + this.sectionData + ", action=" + this.action + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        this.sectionData.writeToParcel(dest, flags);
        this.action.writeToParcel(dest, flags);
    }
}
