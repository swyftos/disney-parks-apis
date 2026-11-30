package com.disney.wdpro.ma.orion.ui.select_time.config;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionProductType;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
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
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0085\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0006\u0010*\u001a\u00020+J\u0016\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020+R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0019R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0019R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0019R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010(R\u0011\u0010\u0015\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0019¨\u00061"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/select_time/config/OrionSelectATimeNavData;", "Landroid/os/Parcelable;", "activeGuestId", "", "productId", ServicesConstants.PRODUCT_TYPE, "Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", "attractionName", "eligibleGuests", "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "ineligibleGuests", "initialTimeToSelect", "Ljava/time/LocalTime;", "parkName", "parkId", OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "isOnboarded", "", "bookingWindow", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;Ljava/lang/String;Ljava/util/Set;Ljava/util/Set;Ljava/time/LocalTime;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;ZLjava/lang/String;)V", "getActiveGuestId", "()Ljava/lang/String;", "getProductId", "getProductType", "()Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", "getAttractionName", "getEligibleGuests", "()Ljava/util/Set;", "getIneligibleGuests", "getInitialTimeToSelect", "()Ljava/time/LocalTime;", "getParkName", "getParkId", "getCompletionDeepLink", "getFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "()Z", "getBookingWindow", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionSelectATimeNavData implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<OrionSelectATimeNavData> CREATOR = new Creator();

    @NotNull
    private final String activeGuestId;

    @NotNull
    private final String attractionName;

    @NotNull
    private final String bookingWindow;

    @Nullable
    private final String completionDeepLink;

    @NotNull
    private final Set<OrionGuestModel> eligibleGuests;

    @Nullable
    private final OrionFacilityInfo facilityInfo;

    @NotNull
    private final Set<OrionGuestModel> ineligibleGuests;

    @Nullable
    private final LocalTime initialTimeToSelect;
    private final boolean isOnboarded;

    @NotNull
    private final String parkId;

    @NotNull
    private final String parkName;

    @NotNull
    private final String productId;

    @NotNull
    private final OrionProductType productType;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OrionSelectATimeNavData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionSelectATimeNavData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            OrionProductType orionProductTypeValueOf = OrionProductType.valueOf(parcel.readString());
            String string3 = parcel.readString();
            int i = parcel.readInt();
            LinkedHashSet linkedHashSet = new LinkedHashSet(i);
            for (int i2 = 0; i2 != i; i2++) {
                linkedHashSet.add(OrionGuestModel.CREATOR.createFromParcel(parcel));
            }
            int i3 = parcel.readInt();
            LinkedHashSet linkedHashSet2 = new LinkedHashSet(i3);
            for (int i4 = 0; i4 != i3; i4++) {
                linkedHashSet2.add(OrionGuestModel.CREATOR.createFromParcel(parcel));
            }
            return new OrionSelectATimeNavData(string, string2, orionProductTypeValueOf, string3, linkedHashSet, linkedHashSet2, (LocalTime) parcel.readSerializable(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : OrionFacilityInfo.CREATOR.createFromParcel(parcel), parcel.readInt() != 0, parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionSelectATimeNavData[] newArray(int i) {
            return new OrionSelectATimeNavData[i];
        }
    }

    public OrionSelectATimeNavData(@NotNull String str, @NotNull String str2, @NotNull OrionProductType orionProductType, @NotNull String str3, @NotNull Set<OrionGuestModel> set, @NotNull Set<OrionGuestModel> set2, @Nullable LocalTime localTime, @NotNull String str4, @NotNull String str5, @Nullable String str6, @Nullable OrionFacilityInfo orionFacilityInfo, boolean z, @NotNull String str7) {
        Intrinsics.checkNotNullParameter(str, "activeGuestId");
        Intrinsics.checkNotNullParameter(str2, "productId");
        Intrinsics.checkNotNullParameter(orionProductType, ServicesConstants.PRODUCT_TYPE);
        Intrinsics.checkNotNullParameter(str3, "attractionName");
        Intrinsics.checkNotNullParameter(set, "eligibleGuests");
        Intrinsics.checkNotNullParameter(set2, "ineligibleGuests");
        Intrinsics.checkNotNullParameter(str4, "parkName");
        Intrinsics.checkNotNullParameter(str5, "parkId");
        Intrinsics.checkNotNullParameter(str7, "bookingWindow");
        this.activeGuestId = str;
        this.productId = str2;
        this.productType = orionProductType;
        this.attractionName = str3;
        this.eligibleGuests = set;
        this.ineligibleGuests = set2;
        this.initialTimeToSelect = localTime;
        this.parkName = str4;
        this.parkId = str5;
        this.completionDeepLink = str6;
        this.facilityInfo = orionFacilityInfo;
        this.isOnboarded = z;
        this.bookingWindow = str7;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @NotNull
    public final String getActiveGuestId() {
        return this.activeGuestId;
    }

    @NotNull
    public final String getAttractionName() {
        return this.attractionName;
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
    public final Set<OrionGuestModel> getEligibleGuests() {
        return this.eligibleGuests;
    }

    @Nullable
    public final OrionFacilityInfo getFacilityInfo() {
        return this.facilityInfo;
    }

    @NotNull
    public final Set<OrionGuestModel> getIneligibleGuests() {
        return this.ineligibleGuests;
    }

    @Nullable
    public final LocalTime getInitialTimeToSelect() {
        return this.initialTimeToSelect;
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

    /* JADX INFO: renamed from: isOnboarded, reason: from getter */
    public final boolean getIsOnboarded() {
        return this.isOnboarded;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.activeGuestId);
        dest.writeString(this.productId);
        dest.writeString(this.productType.name());
        dest.writeString(this.attractionName);
        Set<OrionGuestModel> set = this.eligibleGuests;
        dest.writeInt(set.size());
        Iterator<OrionGuestModel> it = set.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
        Set<OrionGuestModel> set2 = this.ineligibleGuests;
        dest.writeInt(set2.size());
        Iterator<OrionGuestModel> it2 = set2.iterator();
        while (it2.hasNext()) {
            it2.next().writeToParcel(dest, flags);
        }
        dest.writeSerializable(this.initialTimeToSelect);
        dest.writeString(this.parkName);
        dest.writeString(this.parkId);
        dest.writeString(this.completionDeepLink);
        OrionFacilityInfo orionFacilityInfo = this.facilityInfo;
        if (orionFacilityInfo == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            orionFacilityInfo.writeToParcel(dest, flags);
        }
        dest.writeInt(this.isOnboarded ? 1 : 0);
        dest.writeString(this.bookingWindow);
    }

    public /* synthetic */ OrionSelectATimeNavData(String str, String str2, OrionProductType orionProductType, String str3, Set set, Set set2, LocalTime localTime, String str4, String str5, String str6, OrionFacilityInfo orionFacilityInfo, boolean z, String str7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, orionProductType, str3, set, set2, (i & 64) != 0 ? null : localTime, str4, str5, str6, orionFacilityInfo, z, (i & 4096) != 0 ? "0" : str7);
    }
}
