package com.disney.wdpro.ma.orion.ui.routing.purchase.individual.navigation;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionProductType;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.time.LocalTime;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bm\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u000bHÆ\u0003J\u000f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00030\rHÆ\u0003J\t\u0010,\u001a\u00020\u000fHÆ\u0003J\t\u0010-\u001a\u00020\u0006HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\u0081\u0001\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00062\b\b\u0002\u0010\u0011\u001a\u00020\u0003HÆ\u0001J\u0006\u00100\u001a\u000201J\u0013\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u000105HÖ\u0003J\t\u00106\u001a\u000201HÖ\u0001J\t\u00107\u001a\u00020\u0003HÖ\u0001J\u0016\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u000201R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\r¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u0010\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0018R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0015¨\u0006="}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/routing/purchase/individual/navigation/OrionIndividualRoutingFragmentNavData;", "Landroid/os/Parcelable;", "productId", "", "attractionName", "initialTimeToSelect", "Ljava/time/LocalTime;", "parkName", "parkId", OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "onboardedIds", "", ServicesConstants.PRODUCT_TYPE, "Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", OrionDeepLinkConstants.AVAIL_TIME_KEY, "bookingWindow", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalTime;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/util/List;Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;Ljava/time/LocalTime;Ljava/lang/String;)V", "getProductId", "()Ljava/lang/String;", "getAttractionName", "getInitialTimeToSelect", "()Ljava/time/LocalTime;", "getParkName", "getParkId", "getCompletionDeepLink", "getFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "getOnboardedIds", "()Ljava/util/List;", "getProductType", "()Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", "getAvailTime", "getBookingWindow", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionIndividualRoutingFragmentNavData implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<OrionIndividualRoutingFragmentNavData> CREATOR = new Creator();

    @NotNull
    private final String attractionName;

    @NotNull
    private final LocalTime availTime;

    @NotNull
    private final String bookingWindow;

    @Nullable
    private final String completionDeepLink;

    @NotNull
    private final OrionFacilityInfo facilityInfo;

    @Nullable
    private final LocalTime initialTimeToSelect;

    @NotNull
    private final List<String> onboardedIds;

    @NotNull
    private final String parkId;

    @NotNull
    private final String parkName;

    @NotNull
    private final String productId;

    @NotNull
    private final OrionProductType productType;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OrionIndividualRoutingFragmentNavData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionIndividualRoutingFragmentNavData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new OrionIndividualRoutingFragmentNavData(parcel.readString(), parcel.readString(), (LocalTime) parcel.readSerializable(), parcel.readString(), parcel.readString(), parcel.readString(), OrionFacilityInfo.CREATOR.createFromParcel(parcel), parcel.createStringArrayList(), OrionProductType.valueOf(parcel.readString()), (LocalTime) parcel.readSerializable(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionIndividualRoutingFragmentNavData[] newArray(int i) {
            return new OrionIndividualRoutingFragmentNavData[i];
        }
    }

    public OrionIndividualRoutingFragmentNavData(@NotNull String str, @NotNull String str2, @Nullable LocalTime localTime, @NotNull String str3, @NotNull String str4, @Nullable String str5, @NotNull OrionFacilityInfo orionFacilityInfo, @NotNull List<String> list, @NotNull OrionProductType orionProductType, @NotNull LocalTime localTime2, @NotNull String str6) {
        Intrinsics.checkNotNullParameter(str, "productId");
        Intrinsics.checkNotNullParameter(str2, "attractionName");
        Intrinsics.checkNotNullParameter(str3, "parkName");
        Intrinsics.checkNotNullParameter(str4, "parkId");
        Intrinsics.checkNotNullParameter(orionFacilityInfo, "facilityInfo");
        Intrinsics.checkNotNullParameter(list, "onboardedIds");
        Intrinsics.checkNotNullParameter(orionProductType, ServicesConstants.PRODUCT_TYPE);
        Intrinsics.checkNotNullParameter(localTime2, OrionDeepLinkConstants.AVAIL_TIME_KEY);
        Intrinsics.checkNotNullParameter(str6, "bookingWindow");
        this.productId = str;
        this.attractionName = str2;
        this.initialTimeToSelect = localTime;
        this.parkName = str3;
        this.parkId = str4;
        this.completionDeepLink = str5;
        this.facilityInfo = orionFacilityInfo;
        this.onboardedIds = list;
        this.productType = orionProductType;
        this.availTime = localTime2;
        this.bookingWindow = str6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionIndividualRoutingFragmentNavData copy$default(OrionIndividualRoutingFragmentNavData orionIndividualRoutingFragmentNavData, String str, String str2, LocalTime localTime, String str3, String str4, String str5, OrionFacilityInfo orionFacilityInfo, List list, OrionProductType orionProductType, LocalTime localTime2, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionIndividualRoutingFragmentNavData.productId;
        }
        if ((i & 2) != 0) {
            str2 = orionIndividualRoutingFragmentNavData.attractionName;
        }
        if ((i & 4) != 0) {
            localTime = orionIndividualRoutingFragmentNavData.initialTimeToSelect;
        }
        if ((i & 8) != 0) {
            str3 = orionIndividualRoutingFragmentNavData.parkName;
        }
        if ((i & 16) != 0) {
            str4 = orionIndividualRoutingFragmentNavData.parkId;
        }
        if ((i & 32) != 0) {
            str5 = orionIndividualRoutingFragmentNavData.completionDeepLink;
        }
        if ((i & 64) != 0) {
            orionFacilityInfo = orionIndividualRoutingFragmentNavData.facilityInfo;
        }
        if ((i & 128) != 0) {
            list = orionIndividualRoutingFragmentNavData.onboardedIds;
        }
        if ((i & 256) != 0) {
            orionProductType = orionIndividualRoutingFragmentNavData.productType;
        }
        if ((i & 512) != 0) {
            localTime2 = orionIndividualRoutingFragmentNavData.availTime;
        }
        if ((i & 1024) != 0) {
            str6 = orionIndividualRoutingFragmentNavData.bookingWindow;
        }
        LocalTime localTime3 = localTime2;
        String str7 = str6;
        List list2 = list;
        OrionProductType orionProductType2 = orionProductType;
        String str8 = str5;
        OrionFacilityInfo orionFacilityInfo2 = orionFacilityInfo;
        String str9 = str4;
        LocalTime localTime4 = localTime;
        return orionIndividualRoutingFragmentNavData.copy(str, str2, localTime4, str3, str9, str8, orionFacilityInfo2, list2, orionProductType2, localTime3, str7);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final LocalTime getAvailTime() {
        return this.availTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getBookingWindow() {
        return this.bookingWindow;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAttractionName() {
        return this.attractionName;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final LocalTime getInitialTimeToSelect() {
        return this.initialTimeToSelect;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getParkName() {
        return this.parkName;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getParkId() {
        return this.parkId;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCompletionDeepLink() {
        return this.completionDeepLink;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final OrionFacilityInfo getFacilityInfo() {
        return this.facilityInfo;
    }

    @NotNull
    public final List<String> component8() {
        return this.onboardedIds;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final OrionProductType getProductType() {
        return this.productType;
    }

    @NotNull
    public final OrionIndividualRoutingFragmentNavData copy(@NotNull String productId, @NotNull String attractionName, @Nullable LocalTime initialTimeToSelect, @NotNull String parkName, @NotNull String parkId, @Nullable String completionDeepLink, @NotNull OrionFacilityInfo facilityInfo, @NotNull List<String> onboardedIds, @NotNull OrionProductType productType, @NotNull LocalTime availTime, @NotNull String bookingWindow) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(attractionName, "attractionName");
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(parkId, "parkId");
        Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
        Intrinsics.checkNotNullParameter(onboardedIds, "onboardedIds");
        Intrinsics.checkNotNullParameter(productType, ServicesConstants.PRODUCT_TYPE);
        Intrinsics.checkNotNullParameter(availTime, OrionDeepLinkConstants.AVAIL_TIME_KEY);
        Intrinsics.checkNotNullParameter(bookingWindow, "bookingWindow");
        return new OrionIndividualRoutingFragmentNavData(productId, attractionName, initialTimeToSelect, parkName, parkId, completionDeepLink, facilityInfo, onboardedIds, productType, availTime, bookingWindow);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionIndividualRoutingFragmentNavData)) {
            return false;
        }
        OrionIndividualRoutingFragmentNavData orionIndividualRoutingFragmentNavData = (OrionIndividualRoutingFragmentNavData) other;
        return Intrinsics.areEqual(this.productId, orionIndividualRoutingFragmentNavData.productId) && Intrinsics.areEqual(this.attractionName, orionIndividualRoutingFragmentNavData.attractionName) && Intrinsics.areEqual(this.initialTimeToSelect, orionIndividualRoutingFragmentNavData.initialTimeToSelect) && Intrinsics.areEqual(this.parkName, orionIndividualRoutingFragmentNavData.parkName) && Intrinsics.areEqual(this.parkId, orionIndividualRoutingFragmentNavData.parkId) && Intrinsics.areEqual(this.completionDeepLink, orionIndividualRoutingFragmentNavData.completionDeepLink) && Intrinsics.areEqual(this.facilityInfo, orionIndividualRoutingFragmentNavData.facilityInfo) && Intrinsics.areEqual(this.onboardedIds, orionIndividualRoutingFragmentNavData.onboardedIds) && this.productType == orionIndividualRoutingFragmentNavData.productType && Intrinsics.areEqual(this.availTime, orionIndividualRoutingFragmentNavData.availTime) && Intrinsics.areEqual(this.bookingWindow, orionIndividualRoutingFragmentNavData.bookingWindow);
    }

    @NotNull
    public final String getAttractionName() {
        return this.attractionName;
    }

    @NotNull
    public final LocalTime getAvailTime() {
        return this.availTime;
    }

    @NotNull
    public final String getBookingWindow() {
        return this.bookingWindow;
    }

    @Nullable
    public final String getCompletionDeepLink() {
        return this.completionDeepLink;
    }

    @NotNull
    public final OrionFacilityInfo getFacilityInfo() {
        return this.facilityInfo;
    }

    @Nullable
    public final LocalTime getInitialTimeToSelect() {
        return this.initialTimeToSelect;
    }

    @NotNull
    public final List<String> getOnboardedIds() {
        return this.onboardedIds;
    }

    @NotNull
    public final String getParkId() {
        return this.parkId;
    }

    @NotNull
    public final String getParkName() {
        return this.parkName;
    }

    @NotNull
    public final String getProductId() {
        return this.productId;
    }

    @NotNull
    public final OrionProductType getProductType() {
        return this.productType;
    }

    public int hashCode() {
        int iHashCode = ((this.productId.hashCode() * 31) + this.attractionName.hashCode()) * 31;
        LocalTime localTime = this.initialTimeToSelect;
        int iHashCode2 = (((((iHashCode + (localTime == null ? 0 : localTime.hashCode())) * 31) + this.parkName.hashCode()) * 31) + this.parkId.hashCode()) * 31;
        String str = this.completionDeepLink;
        return ((((((((((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + this.facilityInfo.hashCode()) * 31) + this.onboardedIds.hashCode()) * 31) + this.productType.hashCode()) * 31) + this.availTime.hashCode()) * 31) + this.bookingWindow.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionIndividualRoutingFragmentNavData(productId=" + this.productId + ", attractionName=" + this.attractionName + ", initialTimeToSelect=" + this.initialTimeToSelect + ", parkName=" + this.parkName + ", parkId=" + this.parkId + ", completionDeepLink=" + this.completionDeepLink + ", facilityInfo=" + this.facilityInfo + ", onboardedIds=" + this.onboardedIds + ", productType=" + this.productType + ", availTime=" + this.availTime + ", bookingWindow=" + this.bookingWindow + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.productId);
        dest.writeString(this.attractionName);
        dest.writeSerializable(this.initialTimeToSelect);
        dest.writeString(this.parkName);
        dest.writeString(this.parkId);
        dest.writeString(this.completionDeepLink);
        this.facilityInfo.writeToParcel(dest, flags);
        dest.writeStringList(this.onboardedIds);
        dest.writeString(this.productType.name());
        dest.writeSerializable(this.availTime);
        dest.writeString(this.bookingWindow);
    }

    public /* synthetic */ OrionIndividualRoutingFragmentNavData(String str, String str2, LocalTime localTime, String str3, String str4, String str5, OrionFacilityInfo orionFacilityInfo, List list, OrionProductType orionProductType, LocalTime localTime2, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? null : localTime, str3, str4, str5, orionFacilityInfo, list, orionProductType, localTime2, (i & 1024) != 0 ? "0" : str6);
    }
}
