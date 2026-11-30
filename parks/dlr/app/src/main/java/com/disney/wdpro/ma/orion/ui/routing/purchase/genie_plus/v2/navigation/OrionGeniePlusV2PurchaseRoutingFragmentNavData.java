package com.disney.wdpro.ma.orion.ui.routing.purchase.genie_plus.v2.navigation;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import java.time.LocalDate;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003J\t\u0010\u001a\u001a\u00020\nHÆ\u0003JG\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0006\u0010\u001c\u001a\u00020\u001dJ\u0013\u0010\u001e\u001a\u00020\n2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\u001dHÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001J\u0016\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u001dR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006("}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/routing/purchase/genie_plus/v2/navigation/OrionGeniePlusV2PurchaseRoutingFragmentNavData;", "Landroid/os/Parcelable;", OrionDeepLinkConstants.ORDER_ID_KEY, "", "date", "Ljava/time/LocalDate;", OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, "onboardedIds", "", "cameFromIntroScreen", "", "<init>", "(Ljava/lang/String;Ljava/time/LocalDate;Ljava/lang/String;Ljava/util/List;Z)V", "getOrderId", "()Ljava/lang/String;", "getDate", "()Ljava/time/LocalDate;", "getCompletionDeepLink", "getOnboardedIds", "()Ljava/util/List;", "getCameFromIntroScreen", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionGeniePlusV2PurchaseRoutingFragmentNavData implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<OrionGeniePlusV2PurchaseRoutingFragmentNavData> CREATOR = new Creator();
    private final boolean cameFromIntroScreen;

    @Nullable
    private final String completionDeepLink;

    @Nullable
    private final LocalDate date;

    @NotNull
    private final List<String> onboardedIds;

    @Nullable
    private final String orderId;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OrionGeniePlusV2PurchaseRoutingFragmentNavData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionGeniePlusV2PurchaseRoutingFragmentNavData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new OrionGeniePlusV2PurchaseRoutingFragmentNavData(parcel.readString(), (LocalDate) parcel.readSerializable(), parcel.readString(), parcel.createStringArrayList(), parcel.readInt() != 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionGeniePlusV2PurchaseRoutingFragmentNavData[] newArray(int i) {
            return new OrionGeniePlusV2PurchaseRoutingFragmentNavData[i];
        }
    }

    public OrionGeniePlusV2PurchaseRoutingFragmentNavData(@Nullable String str, @Nullable LocalDate localDate, @Nullable String str2, @NotNull List<String> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "onboardedIds");
        this.orderId = str;
        this.date = localDate;
        this.completionDeepLink = str2;
        this.onboardedIds = list;
        this.cameFromIntroScreen = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionGeniePlusV2PurchaseRoutingFragmentNavData copy$default(OrionGeniePlusV2PurchaseRoutingFragmentNavData orionGeniePlusV2PurchaseRoutingFragmentNavData, String str, LocalDate localDate, String str2, List list, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionGeniePlusV2PurchaseRoutingFragmentNavData.orderId;
        }
        if ((i & 2) != 0) {
            localDate = orionGeniePlusV2PurchaseRoutingFragmentNavData.date;
        }
        if ((i & 4) != 0) {
            str2 = orionGeniePlusV2PurchaseRoutingFragmentNavData.completionDeepLink;
        }
        if ((i & 8) != 0) {
            list = orionGeniePlusV2PurchaseRoutingFragmentNavData.onboardedIds;
        }
        if ((i & 16) != 0) {
            z = orionGeniePlusV2PurchaseRoutingFragmentNavData.cameFromIntroScreen;
        }
        boolean z2 = z;
        String str3 = str2;
        return orionGeniePlusV2PurchaseRoutingFragmentNavData.copy(str, localDate, str3, list, z2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LocalDate getDate() {
        return this.date;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCompletionDeepLink() {
        return this.completionDeepLink;
    }

    @NotNull
    public final List<String> component4() {
        return this.onboardedIds;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getCameFromIntroScreen() {
        return this.cameFromIntroScreen;
    }

    @NotNull
    public final OrionGeniePlusV2PurchaseRoutingFragmentNavData copy(@Nullable String orderId, @Nullable LocalDate date, @Nullable String completionDeepLink, @NotNull List<String> onboardedIds, boolean cameFromIntroScreen) {
        Intrinsics.checkNotNullParameter(onboardedIds, "onboardedIds");
        return new OrionGeniePlusV2PurchaseRoutingFragmentNavData(orderId, date, completionDeepLink, onboardedIds, cameFromIntroScreen);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionGeniePlusV2PurchaseRoutingFragmentNavData)) {
            return false;
        }
        OrionGeniePlusV2PurchaseRoutingFragmentNavData orionGeniePlusV2PurchaseRoutingFragmentNavData = (OrionGeniePlusV2PurchaseRoutingFragmentNavData) other;
        return Intrinsics.areEqual(this.orderId, orionGeniePlusV2PurchaseRoutingFragmentNavData.orderId) && Intrinsics.areEqual(this.date, orionGeniePlusV2PurchaseRoutingFragmentNavData.date) && Intrinsics.areEqual(this.completionDeepLink, orionGeniePlusV2PurchaseRoutingFragmentNavData.completionDeepLink) && Intrinsics.areEqual(this.onboardedIds, orionGeniePlusV2PurchaseRoutingFragmentNavData.onboardedIds) && this.cameFromIntroScreen == orionGeniePlusV2PurchaseRoutingFragmentNavData.cameFromIntroScreen;
    }

    public final boolean getCameFromIntroScreen() {
        return this.cameFromIntroScreen;
    }

    @Nullable
    public final String getCompletionDeepLink() {
        return this.completionDeepLink;
    }

    @Nullable
    public final LocalDate getDate() {
        return this.date;
    }

    @NotNull
    public final List<String> getOnboardedIds() {
        return this.onboardedIds;
    }

    @Nullable
    public final String getOrderId() {
        return this.orderId;
    }

    public int hashCode() {
        String str = this.orderId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        LocalDate localDate = this.date;
        int iHashCode2 = (iHashCode + (localDate == null ? 0 : localDate.hashCode())) * 31;
        String str2 = this.completionDeepLink;
        return ((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.onboardedIds.hashCode()) * 31) + Boolean.hashCode(this.cameFromIntroScreen);
    }

    @NotNull
    public String toString() {
        return "OrionGeniePlusV2PurchaseRoutingFragmentNavData(orderId=" + this.orderId + ", date=" + this.date + ", completionDeepLink=" + this.completionDeepLink + ", onboardedIds=" + this.onboardedIds + ", cameFromIntroScreen=" + this.cameFromIntroScreen + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.orderId);
        dest.writeSerializable(this.date);
        dest.writeString(this.completionDeepLink);
        dest.writeStringList(this.onboardedIds);
        dest.writeInt(this.cameFromIntroScreen ? 1 : 0);
    }
}
