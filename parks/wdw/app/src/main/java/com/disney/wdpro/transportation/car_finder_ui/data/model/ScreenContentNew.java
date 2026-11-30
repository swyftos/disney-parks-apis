package com.disney.wdpro.transportation.car_finder_ui.data.model;

import com.disney.wdpro.transportation.car_finder_ui.domain.model.LocationModel;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001B\u0097\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\"\b\u0002\u0010\t\u001a\u001c\u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005\u0018\u00010\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0017\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\u0017\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\u0017\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\u0017\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J#\u0010\u0019\u001a\u001c\u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005\u0018\u00010\u0005HÆ\u0003J\u0099\u0001\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\"\b\u0002\u0010\t\u001a\u001c\u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\"\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\"\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\"\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\"\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR.\u0010\t\u001a\u001c\u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000f¨\u0006!"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/data/model/ScreenContentNew;", "", "title", "", "findParkingLocation", "", "about", "locationInfo", "parkList", "parkListByPark", "<init>", "(Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)V", "getTitle", "()Ljava/lang/String;", "getFindParkingLocation", "()Ljava/util/Map;", "getAbout", "getLocationInfo", "getParkList", "getParkListByPark", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
public /* data */ class ScreenContentNew {

    @Nullable
    private final Map<String, String> about;

    @Nullable
    private final Map<String, String> findParkingLocation;

    @Nullable
    private final Map<String, String> locationInfo;

    @Nullable
    private final Map<String, String> parkList;

    @Nullable
    private final Map<String, Map<String, String>> parkListByPark;

    @Nullable
    private final String title;

    public ScreenContentNew() {
        this(null, null, null, null, null, null, 63, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ScreenContentNew copy$default(ScreenContentNew screenContentNew, String str, Map map, Map map2, Map map3, Map map4, Map map5, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = screenContentNew.getTitle();
        }
        if ((i & 2) != 0) {
            map = screenContentNew.getFindParkingLocation();
        }
        if ((i & 4) != 0) {
            map2 = screenContentNew.getAbout();
        }
        if ((i & 8) != 0) {
            map3 = screenContentNew.getLocationInfo();
        }
        if ((i & 16) != 0) {
            map4 = screenContentNew.getParkList();
        }
        if ((i & 32) != 0) {
            map5 = screenContentNew.getParkListByPark();
        }
        Map map6 = map4;
        Map map7 = map5;
        return screenContentNew.copy(str, map, map2, map3, map6, map7);
    }

    @Nullable
    public final String component1() {
        return getTitle();
    }

    @Nullable
    public final Map<String, String> component2() {
        return getFindParkingLocation();
    }

    @Nullable
    public final Map<String, String> component3() {
        return getAbout();
    }

    @Nullable
    public final Map<String, String> component4() {
        return getLocationInfo();
    }

    @Nullable
    public final Map<String, String> component5() {
        return getParkList();
    }

    @Nullable
    public final Map<String, Map<String, String>> component6() {
        return getParkListByPark();
    }

    @NotNull
    public final ScreenContentNew copy(@Nullable String title, @Nullable Map<String, String> findParkingLocation, @Nullable Map<String, String> about, @Nullable Map<String, String> locationInfo, @Nullable Map<String, String> parkList, @Nullable Map<String, ? extends Map<String, String>> parkListByPark) {
        return new ScreenContentNew(title, findParkingLocation, about, locationInfo, parkList, parkListByPark);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScreenContentNew)) {
            return false;
        }
        ScreenContentNew screenContentNew = (ScreenContentNew) other;
        return Intrinsics.areEqual(getTitle(), screenContentNew.getTitle()) && Intrinsics.areEqual(getFindParkingLocation(), screenContentNew.getFindParkingLocation()) && Intrinsics.areEqual(getAbout(), screenContentNew.getAbout()) && Intrinsics.areEqual(getLocationInfo(), screenContentNew.getLocationInfo()) && Intrinsics.areEqual(getParkList(), screenContentNew.getParkList()) && Intrinsics.areEqual(getParkListByPark(), screenContentNew.getParkListByPark());
    }

    @Nullable
    public Map<String, String> getAbout() {
        return this.about;
    }

    @Nullable
    public Map<String, String> getFindParkingLocation() {
        return this.findParkingLocation;
    }

    @Nullable
    public Map<String, String> getLocationInfo() {
        return this.locationInfo;
    }

    @Nullable
    public Map<String, String> getParkList() {
        return this.parkList;
    }

    @Nullable
    public Map<String, Map<String, String>> getParkListByPark() {
        return this.parkListByPark;
    }

    @Nullable
    public String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return ((((((((((getTitle() == null ? 0 : getTitle().hashCode()) * 31) + (getFindParkingLocation() == null ? 0 : getFindParkingLocation().hashCode())) * 31) + (getAbout() == null ? 0 : getAbout().hashCode())) * 31) + (getLocationInfo() == null ? 0 : getLocationInfo().hashCode())) * 31) + (getParkList() == null ? 0 : getParkList().hashCode())) * 31) + (getParkListByPark() != null ? getParkListByPark().hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ScreenContentNew(title=" + getTitle() + ", findParkingLocation=" + getFindParkingLocation() + ", about=" + getAbout() + ", locationInfo=" + getLocationInfo() + ", parkList=" + getParkList() + ", parkListByPark=" + getParkListByPark() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ScreenContentNew(@Nullable String str, @Nullable Map<String, String> map, @Nullable Map<String, String> map2, @Nullable Map<String, String> map3, @Nullable Map<String, String> map4, @Nullable Map<String, ? extends Map<String, String>> map5) {
        this.title = str;
        this.findParkingLocation = map;
        this.about = map2;
        this.locationInfo = map3;
        this.parkList = map4;
        this.parkListByPark = map5;
    }

    public /* synthetic */ ScreenContentNew(String str, Map map, Map map2, Map map3, Map map4, Map map5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : map, (i & 4) != 0 ? null : map2, (i & 8) != 0 ? null : map3, (i & 16) != 0 ? null : map4, (i & 32) != 0 ? null : map5);
    }
}
