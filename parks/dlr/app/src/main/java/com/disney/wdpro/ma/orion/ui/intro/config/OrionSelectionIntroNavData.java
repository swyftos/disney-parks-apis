package com.disney.wdpro.ma.orion.ui.intro.config;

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
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b#\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bu\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\r\u0012\u0006\u0010\u000e\u001a\u00020\u0005\u0012\u0006\u0010\u000f\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0005¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\t\u0010*\u001a\u00020\u0007HÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J\t\u0010,\u001a\u00020\u0005HÆ\u0003J\t\u0010-\u001a\u00020\u000bHÆ\u0003J\u000f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00050\rHÆ\u0003J\t\u0010/\u001a\u00020\u0005HÆ\u0003J\t\u00100\u001a\u00020\u0007HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u00102\u001a\u00020\u0012HÆ\u0003J\t\u00103\u001a\u00020\u0005HÆ\u0003J\u0089\u0001\u00104\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u000b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00072\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u0005HÆ\u0001J\u0006\u00105\u001a\u000206J\u0013\u00107\u001a\u00020\u00122\b\u00108\u001a\u0004\u0018\u000109HÖ\u0003J\t\u0010:\u001a\u000206HÖ\u0001J\t\u0010;\u001a\u00020\u0005HÖ\u0001J\u0016\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u000206R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\r¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0019R\u0011\u0010\u000f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001bR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0019R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\u0013\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0019¨\u0006A"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/intro/config/OrionSelectionIntroNavData;", "Landroid/os/Parcelable;", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "attractionName", "", "initialTimeToSelect", "Ljava/time/LocalTime;", "parkName", "parkId", ServicesConstants.PRODUCT_TYPE, "Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", "onboardedIds", "", "productId", OrionDeepLinkConstants.AVAIL_TIME_KEY, OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, OrionDeepLinkConstants.SHOW_CLOSE_ICON_KEY, "", "bookingWindow", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/lang/String;Ljava/time/LocalTime;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;Ljava/util/List;Ljava/lang/String;Ljava/time/LocalTime;Ljava/lang/String;ZLjava/lang/String;)V", "getFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "getAttractionName", "()Ljava/lang/String;", "getInitialTimeToSelect", "()Ljava/time/LocalTime;", "getParkName", "getParkId", "getProductType", "()Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", "getOnboardedIds", "()Ljava/util/List;", "getProductId", "getAvailTime", "getCompletionDeepLink", "getShowCloseIcon", "()Z", "getBookingWindow", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionSelectionIntroNavData implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<OrionSelectionIntroNavData> CREATOR = new Creator();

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

    @NotNull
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
    private final boolean showCloseIcon;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OrionSelectionIntroNavData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionSelectionIntroNavData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new OrionSelectionIntroNavData(OrionFacilityInfo.CREATOR.createFromParcel(parcel), parcel.readString(), (LocalTime) parcel.readSerializable(), parcel.readString(), parcel.readString(), OrionProductType.valueOf(parcel.readString()), parcel.createStringArrayList(), parcel.readString(), (LocalTime) parcel.readSerializable(), parcel.readString(), parcel.readInt() != 0, parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionSelectionIntroNavData[] newArray(int i) {
            return new OrionSelectionIntroNavData[i];
        }
    }

    public OrionSelectionIntroNavData(@NotNull OrionFacilityInfo orionFacilityInfo, @NotNull String str, @NotNull LocalTime localTime, @NotNull String str2, @NotNull String str3, @NotNull OrionProductType orionProductType, @NotNull List<String> list, @NotNull String str4, @NotNull LocalTime localTime2, @Nullable String str5, boolean z, @NotNull String str6) {
        Intrinsics.checkNotNullParameter(orionFacilityInfo, "facilityInfo");
        Intrinsics.checkNotNullParameter(str, "attractionName");
        Intrinsics.checkNotNullParameter(localTime, "initialTimeToSelect");
        Intrinsics.checkNotNullParameter(str2, "parkName");
        Intrinsics.checkNotNullParameter(str3, "parkId");
        Intrinsics.checkNotNullParameter(orionProductType, ServicesConstants.PRODUCT_TYPE);
        Intrinsics.checkNotNullParameter(list, "onboardedIds");
        Intrinsics.checkNotNullParameter(str4, "productId");
        Intrinsics.checkNotNullParameter(localTime2, OrionDeepLinkConstants.AVAIL_TIME_KEY);
        Intrinsics.checkNotNullParameter(str6, "bookingWindow");
        this.facilityInfo = orionFacilityInfo;
        this.attractionName = str;
        this.initialTimeToSelect = localTime;
        this.parkName = str2;
        this.parkId = str3;
        this.productType = orionProductType;
        this.onboardedIds = list;
        this.productId = str4;
        this.availTime = localTime2;
        this.completionDeepLink = str5;
        this.showCloseIcon = z;
        this.bookingWindow = str6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionSelectionIntroNavData copy$default(OrionSelectionIntroNavData orionSelectionIntroNavData, OrionFacilityInfo orionFacilityInfo, String str, LocalTime localTime, String str2, String str3, OrionProductType orionProductType, List list, String str4, LocalTime localTime2, String str5, boolean z, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            orionFacilityInfo = orionSelectionIntroNavData.facilityInfo;
        }
        if ((i & 2) != 0) {
            str = orionSelectionIntroNavData.attractionName;
        }
        if ((i & 4) != 0) {
            localTime = orionSelectionIntroNavData.initialTimeToSelect;
        }
        if ((i & 8) != 0) {
            str2 = orionSelectionIntroNavData.parkName;
        }
        if ((i & 16) != 0) {
            str3 = orionSelectionIntroNavData.parkId;
        }
        if ((i & 32) != 0) {
            orionProductType = orionSelectionIntroNavData.productType;
        }
        if ((i & 64) != 0) {
            list = orionSelectionIntroNavData.onboardedIds;
        }
        if ((i & 128) != 0) {
            str4 = orionSelectionIntroNavData.productId;
        }
        if ((i & 256) != 0) {
            localTime2 = orionSelectionIntroNavData.availTime;
        }
        if ((i & 512) != 0) {
            str5 = orionSelectionIntroNavData.completionDeepLink;
        }
        if ((i & 1024) != 0) {
            z = orionSelectionIntroNavData.showCloseIcon;
        }
        if ((i & 2048) != 0) {
            str6 = orionSelectionIntroNavData.bookingWindow;
        }
        boolean z2 = z;
        String str7 = str6;
        LocalTime localTime3 = localTime2;
        String str8 = str5;
        List list2 = list;
        String str9 = str4;
        String str10 = str3;
        OrionProductType orionProductType2 = orionProductType;
        return orionSelectionIntroNavData.copy(orionFacilityInfo, str, localTime, str2, str10, orionProductType2, list2, str9, localTime3, str8, z2, str7);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OrionFacilityInfo getFacilityInfo() {
        return this.facilityInfo;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getCompletionDeepLink() {
        return this.completionDeepLink;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getShowCloseIcon() {
        return this.showCloseIcon;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getBookingWindow() {
        return this.bookingWindow;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAttractionName() {
        return this.attractionName;
    }

    @NotNull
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

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final OrionProductType getProductType() {
        return this.productType;
    }

    @NotNull
    public final List<String> component7() {
        return this.onboardedIds;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final LocalTime getAvailTime() {
        return this.availTime;
    }

    @NotNull
    public final OrionSelectionIntroNavData copy(@NotNull OrionFacilityInfo facilityInfo, @NotNull String attractionName, @NotNull LocalTime initialTimeToSelect, @NotNull String parkName, @NotNull String parkId, @NotNull OrionProductType productType, @NotNull List<String> onboardedIds, @NotNull String productId, @NotNull LocalTime availTime, @Nullable String completionDeepLink, boolean showCloseIcon, @NotNull String bookingWindow) {
        Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
        Intrinsics.checkNotNullParameter(attractionName, "attractionName");
        Intrinsics.checkNotNullParameter(initialTimeToSelect, "initialTimeToSelect");
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(parkId, "parkId");
        Intrinsics.checkNotNullParameter(productType, ServicesConstants.PRODUCT_TYPE);
        Intrinsics.checkNotNullParameter(onboardedIds, "onboardedIds");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(availTime, OrionDeepLinkConstants.AVAIL_TIME_KEY);
        Intrinsics.checkNotNullParameter(bookingWindow, "bookingWindow");
        return new OrionSelectionIntroNavData(facilityInfo, attractionName, initialTimeToSelect, parkName, parkId, productType, onboardedIds, productId, availTime, completionDeepLink, showCloseIcon, bookingWindow);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionSelectionIntroNavData)) {
            return false;
        }
        OrionSelectionIntroNavData orionSelectionIntroNavData = (OrionSelectionIntroNavData) other;
        return Intrinsics.areEqual(this.facilityInfo, orionSelectionIntroNavData.facilityInfo) && Intrinsics.areEqual(this.attractionName, orionSelectionIntroNavData.attractionName) && Intrinsics.areEqual(this.initialTimeToSelect, orionSelectionIntroNavData.initialTimeToSelect) && Intrinsics.areEqual(this.parkName, orionSelectionIntroNavData.parkName) && Intrinsics.areEqual(this.parkId, orionSelectionIntroNavData.parkId) && this.productType == orionSelectionIntroNavData.productType && Intrinsics.areEqual(this.onboardedIds, orionSelectionIntroNavData.onboardedIds) && Intrinsics.areEqual(this.productId, orionSelectionIntroNavData.productId) && Intrinsics.areEqual(this.availTime, orionSelectionIntroNavData.availTime) && Intrinsics.areEqual(this.completionDeepLink, orionSelectionIntroNavData.completionDeepLink) && this.showCloseIcon == orionSelectionIntroNavData.showCloseIcon && Intrinsics.areEqual(this.bookingWindow, orionSelectionIntroNavData.bookingWindow);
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

    @NotNull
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

    public final boolean getShowCloseIcon() {
        return this.showCloseIcon;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((this.facilityInfo.hashCode() * 31) + this.attractionName.hashCode()) * 31) + this.initialTimeToSelect.hashCode()) * 31) + this.parkName.hashCode()) * 31) + this.parkId.hashCode()) * 31) + this.productType.hashCode()) * 31) + this.onboardedIds.hashCode()) * 31) + this.productId.hashCode()) * 31) + this.availTime.hashCode()) * 31;
        String str = this.completionDeepLink;
        return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.showCloseIcon)) * 31) + this.bookingWindow.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionSelectionIntroNavData(facilityInfo=" + this.facilityInfo + ", attractionName=" + this.attractionName + ", initialTimeToSelect=" + this.initialTimeToSelect + ", parkName=" + this.parkName + ", parkId=" + this.parkId + ", productType=" + this.productType + ", onboardedIds=" + this.onboardedIds + ", productId=" + this.productId + ", availTime=" + this.availTime + ", completionDeepLink=" + this.completionDeepLink + ", showCloseIcon=" + this.showCloseIcon + ", bookingWindow=" + this.bookingWindow + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        this.facilityInfo.writeToParcel(dest, flags);
        dest.writeString(this.attractionName);
        dest.writeSerializable(this.initialTimeToSelect);
        dest.writeString(this.parkName);
        dest.writeString(this.parkId);
        dest.writeString(this.productType.name());
        dest.writeStringList(this.onboardedIds);
        dest.writeString(this.productId);
        dest.writeSerializable(this.availTime);
        dest.writeString(this.completionDeepLink);
        dest.writeInt(this.showCloseIcon ? 1 : 0);
        dest.writeString(this.bookingWindow);
    }

    public /* synthetic */ OrionSelectionIntroNavData(OrionFacilityInfo orionFacilityInfo, String str, LocalTime localTime, String str2, String str3, OrionProductType orionProductType, List list, String str4, LocalTime localTime2, String str5, boolean z, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(orionFacilityInfo, str, localTime, str2, str3, orionProductType, list, str4, localTime2, (i & 512) != 0 ? null : str5, (i & 1024) != 0 ? false : z, (i & 2048) != 0 ? "0" : str6);
    }
}
