package com.disney.wdpro.ma.orion.ui.experiences.navigation;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.orion.ui.booking.flex.OrionFlexBookingFlowConfig;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B9\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\nHÆ\u0003JE\u0010\u001b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0006\u0010\u001c\u001a\u00020\u001dJ\u0013\u0010\u001e\u001a\u00020\u00072\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\u001dHÖ\u0001J\t\u0010\"\u001a\u00020\u0004HÖ\u0001J\u0016\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u001dR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006("}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/navigation/NavigateToGeniePurchaseData;", "Landroid/os/Parcelable;", "onboardedIds", "", "", OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, OrionDeepLinkConstants.HAS_SEEN_INTRO_KEY, "", OrionDeepLinkConstants.SHOW_CLOSE_ICON_KEY, "flexFlowConfig", "Lcom/disney/wdpro/ma/orion/ui/booking/flex/OrionFlexBookingFlowConfig;", "<init>", "(Ljava/util/List;Ljava/lang/String;ZZLcom/disney/wdpro/ma/orion/ui/booking/flex/OrionFlexBookingFlowConfig;)V", "getOnboardedIds", "()Ljava/util/List;", "getCompletionDeepLink", "()Ljava/lang/String;", "getHasSeenIntro", "()Z", "getShowCloseIcon", "getFlexFlowConfig", "()Lcom/disney/wdpro/ma/orion/ui/booking/flex/OrionFlexBookingFlowConfig;", "component1", "component2", "component3", "component4", "component5", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class NavigateToGeniePurchaseData implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<NavigateToGeniePurchaseData> CREATOR = new Creator();

    @Nullable
    private final String completionDeepLink;

    @Nullable
    private final OrionFlexBookingFlowConfig flexFlowConfig;
    private final boolean hasSeenIntro;

    @NotNull
    private final List<String> onboardedIds;
    private final boolean showCloseIcon;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<NavigateToGeniePurchaseData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final NavigateToGeniePurchaseData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            String string = parcel.readString();
            boolean z = false;
            if (parcel.readInt() != 0) {
                z = true;
            }
            return new NavigateToGeniePurchaseData(arrayListCreateStringArrayList, string, z, parcel.readInt() != 0, parcel.readInt() == 0 ? null : OrionFlexBookingFlowConfig.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final NavigateToGeniePurchaseData[] newArray(int i) {
            return new NavigateToGeniePurchaseData[i];
        }
    }

    public NavigateToGeniePurchaseData(@NotNull List<String> list, @Nullable String str, boolean z, boolean z2, @Nullable OrionFlexBookingFlowConfig orionFlexBookingFlowConfig) {
        Intrinsics.checkNotNullParameter(list, "onboardedIds");
        this.onboardedIds = list;
        this.completionDeepLink = str;
        this.hasSeenIntro = z;
        this.showCloseIcon = z2;
        this.flexFlowConfig = orionFlexBookingFlowConfig;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NavigateToGeniePurchaseData copy$default(NavigateToGeniePurchaseData navigateToGeniePurchaseData, List list, String str, boolean z, boolean z2, OrionFlexBookingFlowConfig orionFlexBookingFlowConfig, int i, Object obj) {
        if ((i & 1) != 0) {
            list = navigateToGeniePurchaseData.onboardedIds;
        }
        if ((i & 2) != 0) {
            str = navigateToGeniePurchaseData.completionDeepLink;
        }
        if ((i & 4) != 0) {
            z = navigateToGeniePurchaseData.hasSeenIntro;
        }
        if ((i & 8) != 0) {
            z2 = navigateToGeniePurchaseData.showCloseIcon;
        }
        if ((i & 16) != 0) {
            orionFlexBookingFlowConfig = navigateToGeniePurchaseData.flexFlowConfig;
        }
        OrionFlexBookingFlowConfig orionFlexBookingFlowConfig2 = orionFlexBookingFlowConfig;
        boolean z3 = z;
        return navigateToGeniePurchaseData.copy(list, str, z3, z2, orionFlexBookingFlowConfig2);
    }

    @NotNull
    public final List<String> component1() {
        return this.onboardedIds;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCompletionDeepLink() {
        return this.completionDeepLink;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getHasSeenIntro() {
        return this.hasSeenIntro;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getShowCloseIcon() {
        return this.showCloseIcon;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final OrionFlexBookingFlowConfig getFlexFlowConfig() {
        return this.flexFlowConfig;
    }

    @NotNull
    public final NavigateToGeniePurchaseData copy(@NotNull List<String> onboardedIds, @Nullable String completionDeepLink, boolean hasSeenIntro, boolean showCloseIcon, @Nullable OrionFlexBookingFlowConfig flexFlowConfig) {
        Intrinsics.checkNotNullParameter(onboardedIds, "onboardedIds");
        return new NavigateToGeniePurchaseData(onboardedIds, completionDeepLink, hasSeenIntro, showCloseIcon, flexFlowConfig);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NavigateToGeniePurchaseData)) {
            return false;
        }
        NavigateToGeniePurchaseData navigateToGeniePurchaseData = (NavigateToGeniePurchaseData) other;
        return Intrinsics.areEqual(this.onboardedIds, navigateToGeniePurchaseData.onboardedIds) && Intrinsics.areEqual(this.completionDeepLink, navigateToGeniePurchaseData.completionDeepLink) && this.hasSeenIntro == navigateToGeniePurchaseData.hasSeenIntro && this.showCloseIcon == navigateToGeniePurchaseData.showCloseIcon && Intrinsics.areEqual(this.flexFlowConfig, navigateToGeniePurchaseData.flexFlowConfig);
    }

    @Nullable
    public final String getCompletionDeepLink() {
        return this.completionDeepLink;
    }

    @Nullable
    public final OrionFlexBookingFlowConfig getFlexFlowConfig() {
        return this.flexFlowConfig;
    }

    public final boolean getHasSeenIntro() {
        return this.hasSeenIntro;
    }

    @NotNull
    public final List<String> getOnboardedIds() {
        return this.onboardedIds;
    }

    public final boolean getShowCloseIcon() {
        return this.showCloseIcon;
    }

    public int hashCode() {
        int iHashCode = this.onboardedIds.hashCode() * 31;
        String str = this.completionDeepLink;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.hasSeenIntro)) * 31) + Boolean.hashCode(this.showCloseIcon)) * 31;
        OrionFlexBookingFlowConfig orionFlexBookingFlowConfig = this.flexFlowConfig;
        return iHashCode2 + (orionFlexBookingFlowConfig != null ? orionFlexBookingFlowConfig.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "NavigateToGeniePurchaseData(onboardedIds=" + this.onboardedIds + ", completionDeepLink=" + this.completionDeepLink + ", hasSeenIntro=" + this.hasSeenIntro + ", showCloseIcon=" + this.showCloseIcon + ", flexFlowConfig=" + this.flexFlowConfig + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeStringList(this.onboardedIds);
        dest.writeString(this.completionDeepLink);
        dest.writeInt(this.hasSeenIntro ? 1 : 0);
        dest.writeInt(this.showCloseIcon ? 1 : 0);
        OrionFlexBookingFlowConfig orionFlexBookingFlowConfig = this.flexFlowConfig;
        if (orionFlexBookingFlowConfig == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            orionFlexBookingFlowConfig.writeToParcel(dest, flags);
        }
    }
}
