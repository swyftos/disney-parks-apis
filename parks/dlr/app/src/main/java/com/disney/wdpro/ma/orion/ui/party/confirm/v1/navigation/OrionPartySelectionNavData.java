package com.disney.wdpro.ma.orion.ui.party.confirm.v1.navigation;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionSegment;
import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionProductType;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bm\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\r\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010*\u001a\u00020\rHÆ\u0003J\t\u0010+\u001a\u00020\rHÆ\u0003J\t\u0010,\u001a\u00020\rHÆ\u0003J\u0011\u0010-\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011HÆ\u0003J\u007f\u0010.\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011HÆ\u0001J\u0006\u0010/\u001a\u000200J\u0013\u00101\u001a\u00020\r2\b\u00102\u001a\u0004\u0018\u000103HÖ\u0003J\t\u00104\u001a\u000200HÖ\u0001J\t\u00105\u001a\u00020\u0007HÖ\u0001J\u0016\u00106\u001a\u0002072\u0006\u00108\u001a\u0002092\u0006\u0010:\u001a\u000200R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001aR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001aR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u000e\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b!\u0010 R\u0011\u0010\u000f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010 R\u0019\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#¨\u0006;"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/navigation/OrionPartySelectionNavData;", "Landroid/os/Parcelable;", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", ServicesConstants.PRODUCT_TYPE, "Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", "productId", "", OrionDeepLinkConstants.AVAIL_TIME_KEY, "Ljava/time/LocalTime;", OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, "geniePlusCompletionDeepLink", "showCloseOnGeniePurchaseFlow", "", "hasSeenGenieIntro", "isOnboarded", "segments", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionSegment;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;Ljava/lang/String;Ljava/time/LocalTime;Ljava/lang/String;Ljava/lang/String;ZZZLjava/util/List;)V", "getFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "getProductType", "()Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", "getProductId", "()Ljava/lang/String;", "getAvailTime", "()Ljava/time/LocalTime;", "getCompletionDeepLink", "getGeniePlusCompletionDeepLink", "getShowCloseOnGeniePurchaseFlow", "()Z", "getHasSeenGenieIntro", "getSegments", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionPartySelectionNavData implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<OrionPartySelectionNavData> CREATOR = new Creator();

    @Nullable
    private final LocalTime availTime;

    @Nullable
    private final String completionDeepLink;

    @Nullable
    private final OrionFacilityInfo facilityInfo;

    @Nullable
    private final String geniePlusCompletionDeepLink;
    private final boolean hasSeenGenieIntro;
    private final boolean isOnboarded;

    @Nullable
    private final String productId;

    @NotNull
    private final OrionProductType productType;

    @Nullable
    private final List<OrionSegment> segments;
    private final boolean showCloseOnGeniePurchaseFlow;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OrionPartySelectionNavData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionPartySelectionNavData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            ArrayList arrayList = null;
            OrionFacilityInfo orionFacilityInfoCreateFromParcel = parcel.readInt() == 0 ? null : OrionFacilityInfo.CREATOR.createFromParcel(parcel);
            OrionProductType orionProductTypeValueOf = OrionProductType.valueOf(parcel.readString());
            String string = parcel.readString();
            LocalTime localTime = (LocalTime) parcel.readSerializable();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            boolean z = true;
            if (parcel.readInt() == 0) {
                z = false;
            }
            boolean z2 = parcel.readInt() != 0;
            boolean z3 = parcel.readInt() != 0 ? z : false;
            if (parcel.readInt() != 0) {
                int i = parcel.readInt();
                arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(parcel.readParcelable(OrionPartySelectionNavData.class.getClassLoader()));
                }
            }
            return new OrionPartySelectionNavData(orionFacilityInfoCreateFromParcel, orionProductTypeValueOf, string, localTime, string2, string3, z, z2, z3, arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionPartySelectionNavData[] newArray(int i) {
            return new OrionPartySelectionNavData[i];
        }
    }

    public OrionPartySelectionNavData(@Nullable OrionFacilityInfo orionFacilityInfo, @NotNull OrionProductType orionProductType, @Nullable String str, @Nullable LocalTime localTime, @Nullable String str2, @Nullable String str3, boolean z, boolean z2, boolean z3, @Nullable List<OrionSegment> list) {
        Intrinsics.checkNotNullParameter(orionProductType, ServicesConstants.PRODUCT_TYPE);
        this.facilityInfo = orionFacilityInfo;
        this.productType = orionProductType;
        this.productId = str;
        this.availTime = localTime;
        this.completionDeepLink = str2;
        this.geniePlusCompletionDeepLink = str3;
        this.showCloseOnGeniePurchaseFlow = z;
        this.hasSeenGenieIntro = z2;
        this.isOnboarded = z3;
        this.segments = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionPartySelectionNavData copy$default(OrionPartySelectionNavData orionPartySelectionNavData, OrionFacilityInfo orionFacilityInfo, OrionProductType orionProductType, String str, LocalTime localTime, String str2, String str3, boolean z, boolean z2, boolean z3, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            orionFacilityInfo = orionPartySelectionNavData.facilityInfo;
        }
        if ((i & 2) != 0) {
            orionProductType = orionPartySelectionNavData.productType;
        }
        if ((i & 4) != 0) {
            str = orionPartySelectionNavData.productId;
        }
        if ((i & 8) != 0) {
            localTime = orionPartySelectionNavData.availTime;
        }
        if ((i & 16) != 0) {
            str2 = orionPartySelectionNavData.completionDeepLink;
        }
        if ((i & 32) != 0) {
            str3 = orionPartySelectionNavData.geniePlusCompletionDeepLink;
        }
        if ((i & 64) != 0) {
            z = orionPartySelectionNavData.showCloseOnGeniePurchaseFlow;
        }
        if ((i & 128) != 0) {
            z2 = orionPartySelectionNavData.hasSeenGenieIntro;
        }
        if ((i & 256) != 0) {
            z3 = orionPartySelectionNavData.isOnboarded;
        }
        if ((i & 512) != 0) {
            list = orionPartySelectionNavData.segments;
        }
        boolean z4 = z3;
        List list2 = list;
        boolean z5 = z;
        boolean z6 = z2;
        String str4 = str2;
        String str5 = str3;
        return orionPartySelectionNavData.copy(orionFacilityInfo, orionProductType, str, localTime, str4, str5, z5, z6, z4, list2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OrionFacilityInfo getFacilityInfo() {
        return this.facilityInfo;
    }

    @Nullable
    public final List<OrionSegment> component10() {
        return this.segments;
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

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getGeniePlusCompletionDeepLink() {
        return this.geniePlusCompletionDeepLink;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getShowCloseOnGeniePurchaseFlow() {
        return this.showCloseOnGeniePurchaseFlow;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getHasSeenGenieIntro() {
        return this.hasSeenGenieIntro;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getIsOnboarded() {
        return this.isOnboarded;
    }

    @NotNull
    public final OrionPartySelectionNavData copy(@Nullable OrionFacilityInfo facilityInfo, @NotNull OrionProductType productType, @Nullable String productId, @Nullable LocalTime availTime, @Nullable String completionDeepLink, @Nullable String geniePlusCompletionDeepLink, boolean showCloseOnGeniePurchaseFlow, boolean hasSeenGenieIntro, boolean isOnboarded, @Nullable List<OrionSegment> segments) {
        Intrinsics.checkNotNullParameter(productType, ServicesConstants.PRODUCT_TYPE);
        return new OrionPartySelectionNavData(facilityInfo, productType, productId, availTime, completionDeepLink, geniePlusCompletionDeepLink, showCloseOnGeniePurchaseFlow, hasSeenGenieIntro, isOnboarded, segments);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionPartySelectionNavData)) {
            return false;
        }
        OrionPartySelectionNavData orionPartySelectionNavData = (OrionPartySelectionNavData) other;
        return Intrinsics.areEqual(this.facilityInfo, orionPartySelectionNavData.facilityInfo) && this.productType == orionPartySelectionNavData.productType && Intrinsics.areEqual(this.productId, orionPartySelectionNavData.productId) && Intrinsics.areEqual(this.availTime, orionPartySelectionNavData.availTime) && Intrinsics.areEqual(this.completionDeepLink, orionPartySelectionNavData.completionDeepLink) && Intrinsics.areEqual(this.geniePlusCompletionDeepLink, orionPartySelectionNavData.geniePlusCompletionDeepLink) && this.showCloseOnGeniePurchaseFlow == orionPartySelectionNavData.showCloseOnGeniePurchaseFlow && this.hasSeenGenieIntro == orionPartySelectionNavData.hasSeenGenieIntro && this.isOnboarded == orionPartySelectionNavData.isOnboarded && Intrinsics.areEqual(this.segments, orionPartySelectionNavData.segments);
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
    public final String getGeniePlusCompletionDeepLink() {
        return this.geniePlusCompletionDeepLink;
    }

    public final boolean getHasSeenGenieIntro() {
        return this.hasSeenGenieIntro;
    }

    @Nullable
    public final String getProductId() {
        return this.productId;
    }

    @NotNull
    public final OrionProductType getProductType() {
        return this.productType;
    }

    @Nullable
    public final List<OrionSegment> getSegments() {
        return this.segments;
    }

    public final boolean getShowCloseOnGeniePurchaseFlow() {
        return this.showCloseOnGeniePurchaseFlow;
    }

    public int hashCode() {
        OrionFacilityInfo orionFacilityInfo = this.facilityInfo;
        int iHashCode = (((orionFacilityInfo == null ? 0 : orionFacilityInfo.hashCode()) * 31) + this.productType.hashCode()) * 31;
        String str = this.productId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        LocalTime localTime = this.availTime;
        int iHashCode3 = (iHashCode2 + (localTime == null ? 0 : localTime.hashCode())) * 31;
        String str2 = this.completionDeepLink;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.geniePlusCompletionDeepLink;
        int iHashCode5 = (((((((iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31) + Boolean.hashCode(this.showCloseOnGeniePurchaseFlow)) * 31) + Boolean.hashCode(this.hasSeenGenieIntro)) * 31) + Boolean.hashCode(this.isOnboarded)) * 31;
        List<OrionSegment> list = this.segments;
        return iHashCode5 + (list != null ? list.hashCode() : 0);
    }

    public final boolean isOnboarded() {
        return this.isOnboarded;
    }

    @NotNull
    public String toString() {
        return "OrionPartySelectionNavData(facilityInfo=" + this.facilityInfo + ", productType=" + this.productType + ", productId=" + this.productId + ", availTime=" + this.availTime + ", completionDeepLink=" + this.completionDeepLink + ", geniePlusCompletionDeepLink=" + this.geniePlusCompletionDeepLink + ", showCloseOnGeniePurchaseFlow=" + this.showCloseOnGeniePurchaseFlow + ", hasSeenGenieIntro=" + this.hasSeenGenieIntro + ", isOnboarded=" + this.isOnboarded + ", segments=" + this.segments + ")";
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
        dest.writeString(this.geniePlusCompletionDeepLink);
        dest.writeInt(this.showCloseOnGeniePurchaseFlow ? 1 : 0);
        dest.writeInt(this.hasSeenGenieIntro ? 1 : 0);
        dest.writeInt(this.isOnboarded ? 1 : 0);
        List<OrionSegment> list = this.segments;
        if (list == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(list.size());
        Iterator<OrionSegment> it = list.iterator();
        while (it.hasNext()) {
            dest.writeParcelable((Parcelable) it.next(), flags);
        }
    }

    public /* synthetic */ OrionPartySelectionNavData(OrionFacilityInfo orionFacilityInfo, OrionProductType orionProductType, String str, LocalTime localTime, String str2, String str3, boolean z, boolean z2, boolean z3, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(orionFacilityInfo, orionProductType, str, localTime, str2, str3, (i & 64) != 0 ? true : z, (i & 128) != 0 ? false : z2, z3, list);
    }
}
