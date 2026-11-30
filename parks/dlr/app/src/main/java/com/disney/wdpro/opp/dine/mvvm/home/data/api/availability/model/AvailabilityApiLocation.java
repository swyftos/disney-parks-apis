package com.disney.wdpro.opp.dine.mvvm.home.data.api.availability.model;

import com.disney.wdpro.opp.dine.data.services.util.OppSerializable;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u000bHÆ\u0003JW\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006%"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/data/api/availability/model/AvailabilityApiLocation;", "Lcom/disney/wdpro/opp/dine/data/services/util/OppSerializable;", "restaurantId", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "restaurantName", "facilityId", "facilityName", "availableWindows", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/mvvm/home/data/api/availability/model/AvailabilityApiArrivalWindow;", "media", "Lcom/disney/wdpro/opp/dine/mvvm/home/data/api/availability/model/AvailabilityApiMedia;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/disney/wdpro/opp/dine/mvvm/home/data/api/availability/model/AvailabilityApiMedia;)V", "getRestaurantId", "()Ljava/lang/String;", "getRestaurantName", "getFacilityId", "getFacilityName", "getAvailableWindows", "()Ljava/util/List;", "getMedia", "()Lcom/disney/wdpro/opp/dine/mvvm/home/data/api/availability/model/AvailabilityApiMedia;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AvailabilityApiLocation implements OppSerializable {
    public static final int $stable = 8;

    @Nullable
    private final List<AvailabilityApiArrivalWindow> availableWindows;

    @Nullable
    private final String facilityId;

    @Nullable
    private final String facilityName;

    @Nullable
    private final AvailabilityApiMedia media;

    @Nullable
    private final String restaurantId;

    @Nullable
    private final String restaurantName;

    public AvailabilityApiLocation(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable List<AvailabilityApiArrivalWindow> list, @Nullable AvailabilityApiMedia availabilityApiMedia) {
        this.restaurantId = str;
        this.restaurantName = str2;
        this.facilityId = str3;
        this.facilityName = str4;
        this.availableWindows = list;
        this.media = availabilityApiMedia;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AvailabilityApiLocation copy$default(AvailabilityApiLocation availabilityApiLocation, String str, String str2, String str3, String str4, List list, AvailabilityApiMedia availabilityApiMedia, int i, Object obj) {
        if ((i & 1) != 0) {
            str = availabilityApiLocation.restaurantId;
        }
        if ((i & 2) != 0) {
            str2 = availabilityApiLocation.restaurantName;
        }
        if ((i & 4) != 0) {
            str3 = availabilityApiLocation.facilityId;
        }
        if ((i & 8) != 0) {
            str4 = availabilityApiLocation.facilityName;
        }
        if ((i & 16) != 0) {
            list = availabilityApiLocation.availableWindows;
        }
        if ((i & 32) != 0) {
            availabilityApiMedia = availabilityApiLocation.media;
        }
        List list2 = list;
        AvailabilityApiMedia availabilityApiMedia2 = availabilityApiMedia;
        return availabilityApiLocation.copy(str, str2, str3, str4, list2, availabilityApiMedia2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRestaurantId() {
        return this.restaurantId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRestaurantName() {
        return this.restaurantName;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFacilityId() {
        return this.facilityId;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getFacilityName() {
        return this.facilityName;
    }

    @Nullable
    public final List<AvailabilityApiArrivalWindow> component5() {
        return this.availableWindows;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final AvailabilityApiMedia getMedia() {
        return this.media;
    }

    @NotNull
    public final AvailabilityApiLocation copy(@Nullable String restaurantId, @Nullable String restaurantName, @Nullable String facilityId, @Nullable String facilityName, @Nullable List<AvailabilityApiArrivalWindow> availableWindows, @Nullable AvailabilityApiMedia media) {
        return new AvailabilityApiLocation(restaurantId, restaurantName, facilityId, facilityName, availableWindows, media);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AvailabilityApiLocation)) {
            return false;
        }
        AvailabilityApiLocation availabilityApiLocation = (AvailabilityApiLocation) other;
        return Intrinsics.areEqual(this.restaurantId, availabilityApiLocation.restaurantId) && Intrinsics.areEqual(this.restaurantName, availabilityApiLocation.restaurantName) && Intrinsics.areEqual(this.facilityId, availabilityApiLocation.facilityId) && Intrinsics.areEqual(this.facilityName, availabilityApiLocation.facilityName) && Intrinsics.areEqual(this.availableWindows, availabilityApiLocation.availableWindows) && Intrinsics.areEqual(this.media, availabilityApiLocation.media);
    }

    @Nullable
    public final List<AvailabilityApiArrivalWindow> getAvailableWindows() {
        return this.availableWindows;
    }

    @Nullable
    public final String getFacilityId() {
        return this.facilityId;
    }

    @Nullable
    public final String getFacilityName() {
        return this.facilityName;
    }

    @Nullable
    public final AvailabilityApiMedia getMedia() {
        return this.media;
    }

    @Nullable
    public final String getRestaurantId() {
        return this.restaurantId;
    }

    @Nullable
    public final String getRestaurantName() {
        return this.restaurantName;
    }

    public int hashCode() {
        String str = this.restaurantId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.restaurantName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.facilityId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.facilityName;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<AvailabilityApiArrivalWindow> list = this.availableWindows;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        AvailabilityApiMedia availabilityApiMedia = this.media;
        return iHashCode5 + (availabilityApiMedia != null ? availabilityApiMedia.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AvailabilityApiLocation(restaurantId=" + this.restaurantId + ", restaurantName=" + this.restaurantName + ", facilityId=" + this.facilityId + ", facilityName=" + this.facilityName + ", availableWindows=" + this.availableWindows + ", media=" + this.media + ")";
    }
}
