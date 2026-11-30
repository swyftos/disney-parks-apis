package com.disney.wdpro.ma.orion.ui.party.change.navigation;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionProductType;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.time.LocalTime;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001d\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Ba\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00070\fHÆ\u0003J\t\u0010'\u001a\u00020\u000eHÆ\u0003J\t\u0010(\u001a\u00020\u000eHÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0007HÆ\u0003Js\u0010*\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0006\u0010+\u001a\u00020,J\u0013\u0010-\u001a\u00020\u000e2\b\u0010.\u001a\u0004\u0018\u00010/HÖ\u0003J\t\u00100\u001a\u00020,HÖ\u0001J\t\u00101\u001a\u00020\u0007HÖ\u0001J\u0016\u00102\u001a\u0002032\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u00020,R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u001eR\u0011\u0010\u000f\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0018¨\u00067"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/change/navigation/OrionChangePartyNavData;", "Landroid/os/Parcelable;", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", ServicesConstants.PRODUCT_TYPE, "Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", "productId", "", OrionDeepLinkConstants.AVAIL_TIME_KEY, "Ljava/time/LocalTime;", OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, "selectedIds", "", "isOnboarded", "", "useItineraryCache", "originalFacilityId", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;Ljava/lang/String;Ljava/time/LocalTime;Ljava/lang/String;Ljava/util/Set;ZZLjava/lang/String;)V", "getFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "getProductType", "()Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", "getProductId", "()Ljava/lang/String;", "getAvailTime", "()Ljava/time/LocalTime;", "getCompletionDeepLink", "getSelectedIds", "()Ljava/util/Set;", "()Z", "getUseItineraryCache", "getOriginalFacilityId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionChangePartyNavData implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<OrionChangePartyNavData> CREATOR = new Creator();

    @Nullable
    private final LocalTime availTime;

    @Nullable
    private final String completionDeepLink;

    @Nullable
    private final OrionFacilityInfo facilityInfo;
    private final boolean isOnboarded;

    @Nullable
    private final String originalFacilityId;

    @Nullable
    private final String productId;

    @NotNull
    private final OrionProductType productType;

    @NotNull
    private final Set<String> selectedIds;
    private final boolean useItineraryCache;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OrionChangePartyNavData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionChangePartyNavData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            OrionFacilityInfo orionFacilityInfoCreateFromParcel = parcel.readInt() == 0 ? null : OrionFacilityInfo.CREATOR.createFromParcel(parcel);
            OrionProductType orionProductTypeValueOf = OrionProductType.valueOf(parcel.readString());
            String string = parcel.readString();
            LocalTime localTime = (LocalTime) parcel.readSerializable();
            String string2 = parcel.readString();
            int i = parcel.readInt();
            LinkedHashSet linkedHashSet = new LinkedHashSet(i);
            for (int i2 = 0; i2 != i; i2++) {
                linkedHashSet.add(parcel.readString());
            }
            boolean z = true;
            if (parcel.readInt() == 0) {
                z = false;
            }
            return new OrionChangePartyNavData(orionFacilityInfoCreateFromParcel, orionProductTypeValueOf, string, localTime, string2, linkedHashSet, z, parcel.readInt() != 0, parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionChangePartyNavData[] newArray(int i) {
            return new OrionChangePartyNavData[i];
        }
    }

    public OrionChangePartyNavData(@Nullable OrionFacilityInfo orionFacilityInfo, @NotNull OrionProductType orionProductType, @Nullable String str, @Nullable LocalTime localTime, @Nullable String str2, @NotNull Set<String> set, boolean z, boolean z2, @Nullable String str3) {
        Intrinsics.checkNotNullParameter(orionProductType, ServicesConstants.PRODUCT_TYPE);
        Intrinsics.checkNotNullParameter(set, "selectedIds");
        this.facilityInfo = orionFacilityInfo;
        this.productType = orionProductType;
        this.productId = str;
        this.availTime = localTime;
        this.completionDeepLink = str2;
        this.selectedIds = set;
        this.isOnboarded = z;
        this.useItineraryCache = z2;
        this.originalFacilityId = str3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionChangePartyNavData copy$default(OrionChangePartyNavData orionChangePartyNavData, OrionFacilityInfo orionFacilityInfo, OrionProductType orionProductType, String str, LocalTime localTime, String str2, Set set, boolean z, boolean z2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            orionFacilityInfo = orionChangePartyNavData.facilityInfo;
        }
        if ((i & 2) != 0) {
            orionProductType = orionChangePartyNavData.productType;
        }
        if ((i & 4) != 0) {
            str = orionChangePartyNavData.productId;
        }
        if ((i & 8) != 0) {
            localTime = orionChangePartyNavData.availTime;
        }
        if ((i & 16) != 0) {
            str2 = orionChangePartyNavData.completionDeepLink;
        }
        if ((i & 32) != 0) {
            set = orionChangePartyNavData.selectedIds;
        }
        if ((i & 64) != 0) {
            z = orionChangePartyNavData.isOnboarded;
        }
        if ((i & 128) != 0) {
            z2 = orionChangePartyNavData.useItineraryCache;
        }
        if ((i & 256) != 0) {
            str3 = orionChangePartyNavData.originalFacilityId;
        }
        boolean z3 = z2;
        String str4 = str3;
        Set set2 = set;
        boolean z4 = z;
        String str5 = str2;
        String str6 = str;
        return orionChangePartyNavData.copy(orionFacilityInfo, orionProductType, str6, localTime, str5, set2, z4, z3, str4);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OrionFacilityInfo getFacilityInfo() {
        return this.facilityInfo;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final OrionProductType getProductType() {
        return this.productType;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final LocalTime getAvailTime() {
        return this.availTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCompletionDeepLink() {
        return this.completionDeepLink;
    }

    @NotNull
    public final Set<String> component6() {
        return this.selectedIds;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsOnboarded() {
        return this.isOnboarded;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getUseItineraryCache() {
        return this.useItineraryCache;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getOriginalFacilityId() {
        return this.originalFacilityId;
    }

    @NotNull
    public final OrionChangePartyNavData copy(@Nullable OrionFacilityInfo facilityInfo, @NotNull OrionProductType productType, @Nullable String productId, @Nullable LocalTime availTime, @Nullable String completionDeepLink, @NotNull Set<String> selectedIds, boolean isOnboarded, boolean useItineraryCache, @Nullable String originalFacilityId) {
        Intrinsics.checkNotNullParameter(productType, ServicesConstants.PRODUCT_TYPE);
        Intrinsics.checkNotNullParameter(selectedIds, "selectedIds");
        return new OrionChangePartyNavData(facilityInfo, productType, productId, availTime, completionDeepLink, selectedIds, isOnboarded, useItineraryCache, originalFacilityId);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionChangePartyNavData)) {
            return false;
        }
        OrionChangePartyNavData orionChangePartyNavData = (OrionChangePartyNavData) other;
        return Intrinsics.areEqual(this.facilityInfo, orionChangePartyNavData.facilityInfo) && this.productType == orionChangePartyNavData.productType && Intrinsics.areEqual(this.productId, orionChangePartyNavData.productId) && Intrinsics.areEqual(this.availTime, orionChangePartyNavData.availTime) && Intrinsics.areEqual(this.completionDeepLink, orionChangePartyNavData.completionDeepLink) && Intrinsics.areEqual(this.selectedIds, orionChangePartyNavData.selectedIds) && this.isOnboarded == orionChangePartyNavData.isOnboarded && this.useItineraryCache == orionChangePartyNavData.useItineraryCache && Intrinsics.areEqual(this.originalFacilityId, orionChangePartyNavData.originalFacilityId);
    }

    @Nullable
    public final LocalTime getAvailTime() {
        return this.availTime;
    }

    @Nullable
    public final String getCompletionDeepLink() {
        return this.completionDeepLink;
    }

    @Nullable
    public final OrionFacilityInfo getFacilityInfo() {
        return this.facilityInfo;
    }

    @Nullable
    public final String getOriginalFacilityId() {
        return this.originalFacilityId;
    }

    @Nullable
    public final String getProductId() {
        return this.productId;
    }

    @NotNull
    public final OrionProductType getProductType() {
        return this.productType;
    }

    @NotNull
    public final Set<String> getSelectedIds() {
        return this.selectedIds;
    }

    public final boolean getUseItineraryCache() {
        return this.useItineraryCache;
    }

    public int hashCode() {
        OrionFacilityInfo orionFacilityInfo = this.facilityInfo;
        int iHashCode = (((orionFacilityInfo == null ? 0 : orionFacilityInfo.hashCode()) * 31) + this.productType.hashCode()) * 31;
        String str = this.productId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        LocalTime localTime = this.availTime;
        int iHashCode3 = (iHashCode2 + (localTime == null ? 0 : localTime.hashCode())) * 31;
        String str2 = this.completionDeepLink;
        int iHashCode4 = (((((((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.selectedIds.hashCode()) * 31) + Boolean.hashCode(this.isOnboarded)) * 31) + Boolean.hashCode(this.useItineraryCache)) * 31;
        String str3 = this.originalFacilityId;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public final boolean isOnboarded() {
        return this.isOnboarded;
    }

    @NotNull
    public String toString() {
        return "OrionChangePartyNavData(facilityInfo=" + this.facilityInfo + ", productType=" + this.productType + ", productId=" + this.productId + ", availTime=" + this.availTime + ", completionDeepLink=" + this.completionDeepLink + ", selectedIds=" + this.selectedIds + ", isOnboarded=" + this.isOnboarded + ", useItineraryCache=" + this.useItineraryCache + ", originalFacilityId=" + this.originalFacilityId + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        OrionFacilityInfo orionFacilityInfo = this.facilityInfo;
        if (orionFacilityInfo == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            orionFacilityInfo.writeToParcel(dest, flags);
        }
        dest.writeString(this.productType.name());
        dest.writeString(this.productId);
        dest.writeSerializable(this.availTime);
        dest.writeString(this.completionDeepLink);
        Set<String> set = this.selectedIds;
        dest.writeInt(set.size());
        Iterator<String> it = set.iterator();
        while (it.hasNext()) {
            dest.writeString(it.next());
        }
        dest.writeInt(this.isOnboarded ? 1 : 0);
        dest.writeInt(this.useItineraryCache ? 1 : 0);
        dest.writeString(this.originalFacilityId);
    }

    public /* synthetic */ OrionChangePartyNavData(OrionFacilityInfo orionFacilityInfo, OrionProductType orionProductType, String str, LocalTime localTime, String str2, Set set, boolean z, boolean z2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(orionFacilityInfo, orionProductType, str, localTime, str2, set, z, z2, (i & 256) != 0 ? null : str3);
    }
}
