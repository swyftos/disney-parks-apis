package com.disney.wdpro.sag.store_list_uplift.domain.repository.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0015J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0015J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003J`\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0001¢\u0006\u0002\u0010\"J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0015\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0017\u0010\u0015R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006)"}, d2 = {"Lcom/disney/wdpro/sag/store_list_uplift/domain/repository/model/MMCStore;", "", "facilityId", "", "facilityName", "parkName", "imageUrl", "latitude", "", "longitude", "scheduledHours", "", "Lcom/disney/wdpro/sag/store_list_uplift/domain/repository/model/OperatingHourEntry;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/util/List;)V", "getFacilityId", "()Ljava/lang/String;", "getFacilityName", "getParkName", "getImageUrl", "getLatitude", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getLongitude", "getScheduledHours", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/util/List;)Lcom/disney/wdpro/sag/store_list_uplift/domain/repository/model/MMCStore;", "equals", "", "other", "hashCode", "", "toString", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class MMCStore {
    public static final int $stable = 8;

    @NotNull
    private final String facilityId;

    @NotNull
    private final String facilityName;

    @Nullable
    private final String imageUrl;

    @Nullable
    private final Double latitude;

    @Nullable
    private final Double longitude;

    @NotNull
    private final String parkName;

    @NotNull
    private final List<OperatingHourEntry> scheduledHours;

    public MMCStore(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable Double d, @Nullable Double d2, @NotNull List<OperatingHourEntry> list) {
        Intrinsics.checkNotNullParameter(str, "facilityId");
        Intrinsics.checkNotNullParameter(str2, "facilityName");
        Intrinsics.checkNotNullParameter(str3, "parkName");
        Intrinsics.checkNotNullParameter(list, "scheduledHours");
        this.facilityId = str;
        this.facilityName = str2;
        this.parkName = str3;
        this.imageUrl = str4;
        this.latitude = d;
        this.longitude = d2;
        this.scheduledHours = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MMCStore copy$default(MMCStore mMCStore, String str, String str2, String str3, String str4, Double d, Double d2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mMCStore.facilityId;
        }
        if ((i & 2) != 0) {
            str2 = mMCStore.facilityName;
        }
        if ((i & 4) != 0) {
            str3 = mMCStore.parkName;
        }
        if ((i & 8) != 0) {
            str4 = mMCStore.imageUrl;
        }
        if ((i & 16) != 0) {
            d = mMCStore.latitude;
        }
        if ((i & 32) != 0) {
            d2 = mMCStore.longitude;
        }
        if ((i & 64) != 0) {
            list = mMCStore.scheduledHours;
        }
        Double d3 = d2;
        List list2 = list;
        Double d4 = d;
        String str5 = str3;
        return mMCStore.copy(str, str2, str5, str4, d4, d3, list2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFacilityId() {
        return this.facilityId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFacilityName() {
        return this.facilityName;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getParkName() {
        return this.parkName;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Double getLatitude() {
        return this.latitude;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Double getLongitude() {
        return this.longitude;
    }

    @NotNull
    public final List<OperatingHourEntry> component7() {
        return this.scheduledHours;
    }

    @NotNull
    public final MMCStore copy(@NotNull String facilityId, @NotNull String facilityName, @NotNull String parkName, @Nullable String imageUrl, @Nullable Double latitude, @Nullable Double longitude, @NotNull List<OperatingHourEntry> scheduledHours) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(facilityName, "facilityName");
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(scheduledHours, "scheduledHours");
        return new MMCStore(facilityId, facilityName, parkName, imageUrl, latitude, longitude, scheduledHours);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MMCStore)) {
            return false;
        }
        MMCStore mMCStore = (MMCStore) other;
        return Intrinsics.areEqual(this.facilityId, mMCStore.facilityId) && Intrinsics.areEqual(this.facilityName, mMCStore.facilityName) && Intrinsics.areEqual(this.parkName, mMCStore.parkName) && Intrinsics.areEqual(this.imageUrl, mMCStore.imageUrl) && Intrinsics.areEqual(this.latitude, mMCStore.latitude) && Intrinsics.areEqual(this.longitude, mMCStore.longitude) && Intrinsics.areEqual(this.scheduledHours, mMCStore.scheduledHours);
    }

    @NotNull
    public final String getFacilityId() {
        return this.facilityId;
    }

    @NotNull
    public final String getFacilityName() {
        return this.facilityName;
    }

    @Nullable
    public final String getImageUrl() {
        return this.imageUrl;
    }

    @Nullable
    public final Double getLatitude() {
        return this.latitude;
    }

    @Nullable
    public final Double getLongitude() {
        return this.longitude;
    }

    @NotNull
    public final String getParkName() {
        return this.parkName;
    }

    @NotNull
    public final List<OperatingHourEntry> getScheduledHours() {
        return this.scheduledHours;
    }

    public int hashCode() {
        int iHashCode = ((((this.facilityId.hashCode() * 31) + this.facilityName.hashCode()) * 31) + this.parkName.hashCode()) * 31;
        String str = this.imageUrl;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Double d = this.latitude;
        int iHashCode3 = (iHashCode2 + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.longitude;
        return ((iHashCode3 + (d2 != null ? d2.hashCode() : 0)) * 31) + this.scheduledHours.hashCode();
    }

    @NotNull
    public String toString() {
        return "MMCStore(facilityId=" + this.facilityId + ", facilityName=" + this.facilityName + ", parkName=" + this.parkName + ", imageUrl=" + this.imageUrl + ", latitude=" + this.latitude + ", longitude=" + this.longitude + ", scheduledHours=" + this.scheduledHours + ")";
    }

    public /* synthetic */ MMCStore(String str, String str2, String str3, String str4, Double d, Double d2, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, d, d2, (i & 64) != 0 ? CollectionsKt.emptyList() : list);
    }
}
