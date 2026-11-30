package com.disney.wdpro.sag.store_list_uplift.data.api.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\n¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003J\u000f\u0010$\u001a\b\u0012\u0004\u0012\u00020\r0\nHÆ\u0003Jg\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\nHÆ\u0001J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u000b8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006,"}, d2 = {"Lcom/disney/wdpro/sag/store_list_uplift/data/api/model/FacilityStore;", "", "facilityId", "", "facilityName", "contentType", "type", "imageUrl", "locationType", "coordinates", "", "Lcom/disney/wdpro/sag/store_list_uplift/data/api/model/Coordinates;", "operatingSchedules", "Lcom/disney/wdpro/sag/store_list_uplift/data/api/model/OperatingSchedule;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getFacilityId", "()Ljava/lang/String;", "getFacilityName", "getContentType", "getType", "getImageUrl", "getLocationType", "getCoordinates", "()Ljava/util/List;", "getOperatingSchedules", "locationCoordinates", "getLocationCoordinates", "()Lcom/disney/wdpro/sag/store_list_uplift/data/api/model/Coordinates;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class FacilityStore {
    public static final int $stable = 8;

    @NotNull
    private final String contentType;

    @NotNull
    private final List<Coordinates> coordinates;

    @NotNull
    private final String facilityId;

    @NotNull
    private final String facilityName;

    @Nullable
    private final String imageUrl;

    @NotNull
    private final String locationType;

    @NotNull
    private final List<OperatingSchedule> operatingSchedules;

    @NotNull
    private final String type;

    public FacilityStore(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @Nullable String str5, @NotNull String str6, @NotNull List<Coordinates> list, @NotNull List<OperatingSchedule> list2) {
        Intrinsics.checkNotNullParameter(str, "facilityId");
        Intrinsics.checkNotNullParameter(str2, "facilityName");
        Intrinsics.checkNotNullParameter(str3, "contentType");
        Intrinsics.checkNotNullParameter(str4, "type");
        Intrinsics.checkNotNullParameter(str6, "locationType");
        Intrinsics.checkNotNullParameter(list, "coordinates");
        Intrinsics.checkNotNullParameter(list2, "operatingSchedules");
        this.facilityId = str;
        this.facilityName = str2;
        this.contentType = str3;
        this.type = str4;
        this.imageUrl = str5;
        this.locationType = str6;
        this.coordinates = list;
        this.operatingSchedules = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FacilityStore copy$default(FacilityStore facilityStore, String str, String str2, String str3, String str4, String str5, String str6, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = facilityStore.facilityId;
        }
        if ((i & 2) != 0) {
            str2 = facilityStore.facilityName;
        }
        if ((i & 4) != 0) {
            str3 = facilityStore.contentType;
        }
        if ((i & 8) != 0) {
            str4 = facilityStore.type;
        }
        if ((i & 16) != 0) {
            str5 = facilityStore.imageUrl;
        }
        if ((i & 32) != 0) {
            str6 = facilityStore.locationType;
        }
        if ((i & 64) != 0) {
            list = facilityStore.coordinates;
        }
        if ((i & 128) != 0) {
            list2 = facilityStore.operatingSchedules;
        }
        List list3 = list;
        List list4 = list2;
        String str7 = str5;
        String str8 = str6;
        return facilityStore.copy(str, str2, str3, str4, str7, str8, list3, list4);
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
    public final String getContentType() {
        return this.contentType;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getLocationType() {
        return this.locationType;
    }

    @NotNull
    public final List<Coordinates> component7() {
        return this.coordinates;
    }

    @NotNull
    public final List<OperatingSchedule> component8() {
        return this.operatingSchedules;
    }

    @NotNull
    public final FacilityStore copy(@NotNull String facilityId, @NotNull String facilityName, @NotNull String contentType, @NotNull String type, @Nullable String imageUrl, @NotNull String locationType, @NotNull List<Coordinates> coordinates, @NotNull List<OperatingSchedule> operatingSchedules) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(facilityName, "facilityName");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(locationType, "locationType");
        Intrinsics.checkNotNullParameter(coordinates, "coordinates");
        Intrinsics.checkNotNullParameter(operatingSchedules, "operatingSchedules");
        return new FacilityStore(facilityId, facilityName, contentType, type, imageUrl, locationType, coordinates, operatingSchedules);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FacilityStore)) {
            return false;
        }
        FacilityStore facilityStore = (FacilityStore) other;
        return Intrinsics.areEqual(this.facilityId, facilityStore.facilityId) && Intrinsics.areEqual(this.facilityName, facilityStore.facilityName) && Intrinsics.areEqual(this.contentType, facilityStore.contentType) && Intrinsics.areEqual(this.type, facilityStore.type) && Intrinsics.areEqual(this.imageUrl, facilityStore.imageUrl) && Intrinsics.areEqual(this.locationType, facilityStore.locationType) && Intrinsics.areEqual(this.coordinates, facilityStore.coordinates) && Intrinsics.areEqual(this.operatingSchedules, facilityStore.operatingSchedules);
    }

    @NotNull
    public final String getContentType() {
        return this.contentType;
    }

    @NotNull
    public final List<Coordinates> getCoordinates() {
        return this.coordinates;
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
    public final Coordinates getLocationCoordinates() {
        return (Coordinates) CollectionsKt.firstOrNull(this.coordinates);
    }

    @NotNull
    public final String getLocationType() {
        return this.locationType;
    }

    @NotNull
    public final List<OperatingSchedule> getOperatingSchedules() {
        return this.operatingSchedules;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = ((((((this.facilityId.hashCode() * 31) + this.facilityName.hashCode()) * 31) + this.contentType.hashCode()) * 31) + this.type.hashCode()) * 31;
        String str = this.imageUrl;
        return ((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.locationType.hashCode()) * 31) + this.coordinates.hashCode()) * 31) + this.operatingSchedules.hashCode();
    }

    @NotNull
    public String toString() {
        return "FacilityStore(facilityId=" + this.facilityId + ", facilityName=" + this.facilityName + ", contentType=" + this.contentType + ", type=" + this.type + ", imageUrl=" + this.imageUrl + ", locationType=" + this.locationType + ", coordinates=" + this.coordinates + ", operatingSchedules=" + this.operatingSchedules + ")";
    }
}
