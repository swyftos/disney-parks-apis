package com.disney.wdpro.opp.dine.launcher;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\u0014\u001a\u00020\u0015J\u0013\u0010\u0016\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0015HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\u0016\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0015R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000b¨\u0006!"}, d2 = {"Lcom/disney/wdpro/opp/dine/launcher/BuyFlowLauncherRecommendArrivalWindowWrapper;", "Landroid/os/Parcelable;", "recommendedArrivalWindowSelected", "", "dismissFlowFromRecommendArrivalWindow", "navigateToRecommendArrivalWindow", "<init>", "(ZZZ)V", "getRecommendedArrivalWindowSelected", "()Z", "setRecommendedArrivalWindowSelected", "(Z)V", "getDismissFlowFromRecommendArrivalWindow", "setDismissFlowFromRecommendArrivalWindow", "getNavigateToRecommendArrivalWindow", "setNavigateToRecommendArrivalWindow", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class BuyFlowLauncherRecommendArrivalWindowWrapper implements Parcelable {
    private boolean dismissFlowFromRecommendArrivalWindow;
    private boolean navigateToRecommendArrivalWindow;
    private boolean recommendedArrivalWindowSelected;

    @NotNull
    public static final Parcelable.Creator<BuyFlowLauncherRecommendArrivalWindowWrapper> CREATOR = new Creator();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<BuyFlowLauncherRecommendArrivalWindowWrapper> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BuyFlowLauncherRecommendArrivalWindowWrapper createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new BuyFlowLauncherRecommendArrivalWindowWrapper(parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt() != 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BuyFlowLauncherRecommendArrivalWindowWrapper[] newArray(int i) {
            return new BuyFlowLauncherRecommendArrivalWindowWrapper[i];
        }
    }

    public BuyFlowLauncherRecommendArrivalWindowWrapper() {
        this(false, false, false, 7, null);
    }

    public static /* synthetic */ BuyFlowLauncherRecommendArrivalWindowWrapper copy$default(BuyFlowLauncherRecommendArrivalWindowWrapper buyFlowLauncherRecommendArrivalWindowWrapper, boolean z, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 1) != 0) {
            z = buyFlowLauncherRecommendArrivalWindowWrapper.recommendedArrivalWindowSelected;
        }
        if ((i & 2) != 0) {
            z2 = buyFlowLauncherRecommendArrivalWindowWrapper.dismissFlowFromRecommendArrivalWindow;
        }
        if ((i & 4) != 0) {
            z3 = buyFlowLauncherRecommendArrivalWindowWrapper.navigateToRecommendArrivalWindow;
        }
        return buyFlowLauncherRecommendArrivalWindowWrapper.copy(z, z2, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getRecommendedArrivalWindowSelected() {
        return this.recommendedArrivalWindowSelected;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getDismissFlowFromRecommendArrivalWindow() {
        return this.dismissFlowFromRecommendArrivalWindow;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getNavigateToRecommendArrivalWindow() {
        return this.navigateToRecommendArrivalWindow;
    }

    @NotNull
    public final BuyFlowLauncherRecommendArrivalWindowWrapper copy(boolean recommendedArrivalWindowSelected, boolean dismissFlowFromRecommendArrivalWindow, boolean navigateToRecommendArrivalWindow) {
        return new BuyFlowLauncherRecommendArrivalWindowWrapper(recommendedArrivalWindowSelected, dismissFlowFromRecommendArrivalWindow, navigateToRecommendArrivalWindow);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BuyFlowLauncherRecommendArrivalWindowWrapper)) {
            return false;
        }
        BuyFlowLauncherRecommendArrivalWindowWrapper buyFlowLauncherRecommendArrivalWindowWrapper = (BuyFlowLauncherRecommendArrivalWindowWrapper) other;
        return this.recommendedArrivalWindowSelected == buyFlowLauncherRecommendArrivalWindowWrapper.recommendedArrivalWindowSelected && this.dismissFlowFromRecommendArrivalWindow == buyFlowLauncherRecommendArrivalWindowWrapper.dismissFlowFromRecommendArrivalWindow && this.navigateToRecommendArrivalWindow == buyFlowLauncherRecommendArrivalWindowWrapper.navigateToRecommendArrivalWindow;
    }

    public final boolean getDismissFlowFromRecommendArrivalWindow() {
        return this.dismissFlowFromRecommendArrivalWindow;
    }

    public final boolean getNavigateToRecommendArrivalWindow() {
        return this.navigateToRecommendArrivalWindow;
    }

    public final boolean getRecommendedArrivalWindowSelected() {
        return this.recommendedArrivalWindowSelected;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.recommendedArrivalWindowSelected) * 31) + Boolean.hashCode(this.dismissFlowFromRecommendArrivalWindow)) * 31) + Boolean.hashCode(this.navigateToRecommendArrivalWindow);
    }

    public final void setDismissFlowFromRecommendArrivalWindow(boolean z) {
        this.dismissFlowFromRecommendArrivalWindow = z;
    }

    public final void setNavigateToRecommendArrivalWindow(boolean z) {
        this.navigateToRecommendArrivalWindow = z;
    }

    public final void setRecommendedArrivalWindowSelected(boolean z) {
        this.recommendedArrivalWindowSelected = z;
    }

    @NotNull
    public String toString() {
        return "BuyFlowLauncherRecommendArrivalWindowWrapper(recommendedArrivalWindowSelected=" + this.recommendedArrivalWindowSelected + ", dismissFlowFromRecommendArrivalWindow=" + this.dismissFlowFromRecommendArrivalWindow + ", navigateToRecommendArrivalWindow=" + this.navigateToRecommendArrivalWindow + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.recommendedArrivalWindowSelected ? 1 : 0);
        dest.writeInt(this.dismissFlowFromRecommendArrivalWindow ? 1 : 0);
        dest.writeInt(this.navigateToRecommendArrivalWindow ? 1 : 0);
    }

    public BuyFlowLauncherRecommendArrivalWindowWrapper(boolean z, boolean z2, boolean z3) {
        this.recommendedArrivalWindowSelected = z;
        this.dismissFlowFromRecommendArrivalWindow = z2;
        this.navigateToRecommendArrivalWindow = z3;
    }

    public /* synthetic */ BuyFlowLauncherRecommendArrivalWindowWrapper(boolean z, boolean z2, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? false : z3);
    }
}
