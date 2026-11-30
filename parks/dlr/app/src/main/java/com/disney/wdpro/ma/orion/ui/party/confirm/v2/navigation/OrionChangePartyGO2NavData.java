package com.disney.wdpro.ma.orion.ui.party.confirm.v2.navigation;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0012¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001cJ\u0016\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010\u001cJ\u0010\u0010#\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b%\u0010&J\u0012\u0010'\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b'\u0010\u001cJ\u0010\u0010(\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b(\u0010&Jx\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u000f\u001a\u00020\fHÆ\u0001¢\u0006\u0004\b)\u0010*J\u0010\u0010+\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b+\u0010\u001cJ\u0010\u0010,\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b,\u0010\u0014J\u001a\u0010/\u001a\u00020\f2\b\u0010.\u001a\u0004\u0018\u00010-HÖ\u0003¢\u0006\u0004\b/\u00100R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00101\u001a\u0004\b2\u0010\u001cR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u00101\u001a\u0004\b3\u0010\u001cR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u00104\u001a\u0004\b5\u0010\u001fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u00106\u001a\u0004\b7\u0010!R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u00101\u001a\u0004\b8\u0010\u001cR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u00109\u001a\u0004\b:\u0010$R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010;\u001a\u0004\b<\u0010&R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u00101\u001a\u0004\b=\u0010\u001cR\u0017\u0010\u000f\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u000f\u0010;\u001a\u0004\b>\u0010&¨\u0006?"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/navigation/OrionChangePartyGO2NavData;", "Landroid/os/Parcelable;", "", "productId", OrionDeepLinkConstants.ORDER_ID_KEY, "", "onboardedIds", "Lcom/disney/wdpro/aligator/NavigationEntry$b;", "customAnimations", OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/navigation/ProductHeaderDataRaw;", "productHeaderDataRaw", "", "cameFromIntroScreen", "parkGuestPerPrice", "cameFromMultiProductScreen", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;Lcom/disney/wdpro/aligator/NavigationEntry$b;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/navigation/ProductHeaderDataRaw;ZLjava/lang/String;Z)V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/util/Set;", "component4", "()Lcom/disney/wdpro/aligator/NavigationEntry$b;", "component5", "component6", "()Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/navigation/ProductHeaderDataRaw;", "component7", "()Z", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;Lcom/disney/wdpro/aligator/NavigationEntry$b;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/navigation/ProductHeaderDataRaw;ZLjava/lang/String;Z)Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/navigation/OrionChangePartyGO2NavData;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getProductId", "getOrderId", "Ljava/util/Set;", "getOnboardedIds", "Lcom/disney/wdpro/aligator/NavigationEntry$b;", "getCustomAnimations", "getCompletionDeepLink", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/navigation/ProductHeaderDataRaw;", "getProductHeaderDataRaw", "Z", "getCameFromIntroScreen", "getParkGuestPerPrice", "getCameFromMultiProductScreen", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionChangePartyGO2NavData implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<OrionChangePartyGO2NavData> CREATOR = new Creator();
    private final boolean cameFromIntroScreen;
    private final boolean cameFromMultiProductScreen;

    @Nullable
    private final String completionDeepLink;

    @Nullable
    private final NavigationEntry.b customAnimations;

    @NotNull
    private final Set<String> onboardedIds;

    @Nullable
    private final String orderId;

    @Nullable
    private final String parkGuestPerPrice;

    @NotNull
    private final ProductHeaderDataRaw productHeaderDataRaw;

    @NotNull
    private final String productId;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OrionChangePartyGO2NavData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionChangePartyGO2NavData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            int i = parcel.readInt();
            LinkedHashSet linkedHashSet = new LinkedHashSet(i);
            for (int i2 = 0; i2 != i; i2++) {
                linkedHashSet.add(parcel.readString());
            }
            NavigationEntry.b serializable = parcel.readSerializable();
            String string3 = parcel.readString();
            ProductHeaderDataRaw productHeaderDataRawCreateFromParcel = ProductHeaderDataRaw.CREATOR.createFromParcel(parcel);
            boolean z = true;
            if (parcel.readInt() == 0) {
                z = false;
            }
            return new OrionChangePartyGO2NavData(string, string2, linkedHashSet, serializable, string3, productHeaderDataRawCreateFromParcel, z, parcel.readString(), parcel.readInt() != 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionChangePartyGO2NavData[] newArray(int i) {
            return new OrionChangePartyGO2NavData[i];
        }
    }

    public OrionChangePartyGO2NavData(@NotNull String str, @Nullable String str2, @NotNull Set<String> set, @Nullable NavigationEntry.b bVar, @Nullable String str3, @NotNull ProductHeaderDataRaw productHeaderDataRaw, boolean z, @Nullable String str4, boolean z2) {
        Intrinsics.checkNotNullParameter(str, "productId");
        Intrinsics.checkNotNullParameter(set, "onboardedIds");
        Intrinsics.checkNotNullParameter(productHeaderDataRaw, "productHeaderDataRaw");
        this.productId = str;
        this.orderId = str2;
        this.onboardedIds = set;
        this.customAnimations = bVar;
        this.completionDeepLink = str3;
        this.productHeaderDataRaw = productHeaderDataRaw;
        this.cameFromIntroScreen = z;
        this.parkGuestPerPrice = str4;
        this.cameFromMultiProductScreen = z2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionChangePartyGO2NavData copy$default(OrionChangePartyGO2NavData orionChangePartyGO2NavData, String str, String str2, Set set, NavigationEntry.b bVar, String str3, ProductHeaderDataRaw productHeaderDataRaw, boolean z, String str4, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionChangePartyGO2NavData.productId;
        }
        if ((i & 2) != 0) {
            str2 = orionChangePartyGO2NavData.orderId;
        }
        if ((i & 4) != 0) {
            set = orionChangePartyGO2NavData.onboardedIds;
        }
        if ((i & 8) != 0) {
            bVar = orionChangePartyGO2NavData.customAnimations;
        }
        if ((i & 16) != 0) {
            str3 = orionChangePartyGO2NavData.completionDeepLink;
        }
        if ((i & 32) != 0) {
            productHeaderDataRaw = orionChangePartyGO2NavData.productHeaderDataRaw;
        }
        if ((i & 64) != 0) {
            z = orionChangePartyGO2NavData.cameFromIntroScreen;
        }
        if ((i & 128) != 0) {
            str4 = orionChangePartyGO2NavData.parkGuestPerPrice;
        }
        if ((i & 256) != 0) {
            z2 = orionChangePartyGO2NavData.cameFromMultiProductScreen;
        }
        String str5 = str4;
        boolean z3 = z2;
        ProductHeaderDataRaw productHeaderDataRaw2 = productHeaderDataRaw;
        boolean z4 = z;
        String str6 = str3;
        Set set2 = set;
        return orionChangePartyGO2NavData.copy(str, str2, set2, bVar, str6, productHeaderDataRaw2, z4, str5, z3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    @NotNull
    public final Set<String> component3() {
        return this.onboardedIds;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final NavigationEntry.b getCustomAnimations() {
        return this.customAnimations;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCompletionDeepLink() {
        return this.completionDeepLink;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final ProductHeaderDataRaw getProductHeaderDataRaw() {
        return this.productHeaderDataRaw;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getCameFromIntroScreen() {
        return this.cameFromIntroScreen;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getParkGuestPerPrice() {
        return this.parkGuestPerPrice;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getCameFromMultiProductScreen() {
        return this.cameFromMultiProductScreen;
    }

    @NotNull
    public final OrionChangePartyGO2NavData copy(@NotNull String productId, @Nullable String orderId, @NotNull Set<String> onboardedIds, @Nullable NavigationEntry.b customAnimations, @Nullable String completionDeepLink, @NotNull ProductHeaderDataRaw productHeaderDataRaw, boolean cameFromIntroScreen, @Nullable String parkGuestPerPrice, boolean cameFromMultiProductScreen) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(onboardedIds, "onboardedIds");
        Intrinsics.checkNotNullParameter(productHeaderDataRaw, "productHeaderDataRaw");
        return new OrionChangePartyGO2NavData(productId, orderId, onboardedIds, customAnimations, completionDeepLink, productHeaderDataRaw, cameFromIntroScreen, parkGuestPerPrice, cameFromMultiProductScreen);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionChangePartyGO2NavData)) {
            return false;
        }
        OrionChangePartyGO2NavData orionChangePartyGO2NavData = (OrionChangePartyGO2NavData) other;
        return Intrinsics.areEqual(this.productId, orionChangePartyGO2NavData.productId) && Intrinsics.areEqual(this.orderId, orionChangePartyGO2NavData.orderId) && Intrinsics.areEqual(this.onboardedIds, orionChangePartyGO2NavData.onboardedIds) && Intrinsics.areEqual(this.customAnimations, orionChangePartyGO2NavData.customAnimations) && Intrinsics.areEqual(this.completionDeepLink, orionChangePartyGO2NavData.completionDeepLink) && Intrinsics.areEqual(this.productHeaderDataRaw, orionChangePartyGO2NavData.productHeaderDataRaw) && this.cameFromIntroScreen == orionChangePartyGO2NavData.cameFromIntroScreen && Intrinsics.areEqual(this.parkGuestPerPrice, orionChangePartyGO2NavData.parkGuestPerPrice) && this.cameFromMultiProductScreen == orionChangePartyGO2NavData.cameFromMultiProductScreen;
    }

    public final boolean getCameFromIntroScreen() {
        return this.cameFromIntroScreen;
    }

    public final boolean getCameFromMultiProductScreen() {
        return this.cameFromMultiProductScreen;
    }

    @Nullable
    public final String getCompletionDeepLink() {
        return this.completionDeepLink;
    }

    @Nullable
    public final NavigationEntry.b getCustomAnimations() {
        return this.customAnimations;
    }

    @NotNull
    public final Set<String> getOnboardedIds() {
        return this.onboardedIds;
    }

    @Nullable
    public final String getOrderId() {
        return this.orderId;
    }

    @Nullable
    public final String getParkGuestPerPrice() {
        return this.parkGuestPerPrice;
    }

    @NotNull
    public final ProductHeaderDataRaw getProductHeaderDataRaw() {
        return this.productHeaderDataRaw;
    }

    @NotNull
    public final String getProductId() {
        return this.productId;
    }

    public int hashCode() {
        int iHashCode = this.productId.hashCode() * 31;
        String str = this.orderId;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.onboardedIds.hashCode()) * 31;
        NavigationEntry.b bVar = this.customAnimations;
        int iHashCode3 = (iHashCode2 + (bVar == null ? 0 : bVar.hashCode())) * 31;
        String str2 = this.completionDeepLink;
        int iHashCode4 = (((((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.productHeaderDataRaw.hashCode()) * 31) + Boolean.hashCode(this.cameFromIntroScreen)) * 31;
        String str3 = this.parkGuestPerPrice;
        return ((iHashCode4 + (str3 != null ? str3.hashCode() : 0)) * 31) + Boolean.hashCode(this.cameFromMultiProductScreen);
    }

    @NotNull
    public String toString() {
        return "OrionChangePartyGO2NavData(productId=" + this.productId + ", orderId=" + this.orderId + ", onboardedIds=" + this.onboardedIds + ", customAnimations=" + this.customAnimations + ", completionDeepLink=" + this.completionDeepLink + ", productHeaderDataRaw=" + this.productHeaderDataRaw + ", cameFromIntroScreen=" + this.cameFromIntroScreen + ", parkGuestPerPrice=" + this.parkGuestPerPrice + ", cameFromMultiProductScreen=" + this.cameFromMultiProductScreen + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.productId);
        dest.writeString(this.orderId);
        Set<String> set = this.onboardedIds;
        dest.writeInt(set.size());
        Iterator<String> it = set.iterator();
        while (it.hasNext()) {
            dest.writeString(it.next());
        }
        dest.writeSerializable(this.customAnimations);
        dest.writeString(this.completionDeepLink);
        this.productHeaderDataRaw.writeToParcel(dest, flags);
        dest.writeInt(this.cameFromIntroScreen ? 1 : 0);
        dest.writeString(this.parkGuestPerPrice);
        dest.writeInt(this.cameFromMultiProductScreen ? 1 : 0);
    }

    public /* synthetic */ OrionChangePartyGO2NavData(String str, String str2, Set set, NavigationEntry.b bVar, String str3, ProductHeaderDataRaw productHeaderDataRaw, boolean z, String str4, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, set, bVar, str3, productHeaderDataRaw, z, (i & 128) != 0 ? null : str4, (i & 256) != 0 ? true : z2);
    }
}
