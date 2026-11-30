package com.disney.wdpro.transportation.car_finder_ui.data.model;

import com.disney.wdpro.transportation.car_finder_ui.domain.model.LocationModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001B1\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J3\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000b¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/data/model/ParkingLotProperties;", "", "id", "", "locations", "", "Lcom/disney/wdpro/transportation/car_finder_ui/data/model/Location;", "name", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getLocations", "()Ljava/util/List;", "getName", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
public /* data */ class ParkingLotProperties {

    @Nullable
    private final String id;

    @Nullable
    private final List<Location> locations;

    @Nullable
    private final String name;

    public ParkingLotProperties() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ParkingLotProperties copy$default(ParkingLotProperties parkingLotProperties, String str, List list, String str2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = parkingLotProperties.getId();
        }
        if ((i & 2) != 0) {
            list = parkingLotProperties.getLocations();
        }
        if ((i & 4) != 0) {
            str2 = parkingLotProperties.getName();
        }
        return parkingLotProperties.copy(str, list, str2);
    }

    @Nullable
    public final String component1() {
        return getId();
    }

    @Nullable
    public final List<Location> component2() {
        return getLocations();
    }

    @Nullable
    public final String component3() {
        return getName();
    }

    @NotNull
    public final ParkingLotProperties copy(@Nullable String id, @Nullable List<? extends Location> locations, @Nullable String name) {
        return new ParkingLotProperties(id, locations, name);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ParkingLotProperties)) {
            return false;
        }
        ParkingLotProperties parkingLotProperties = (ParkingLotProperties) other;
        return Intrinsics.areEqual(getId(), parkingLotProperties.getId()) && Intrinsics.areEqual(getLocations(), parkingLotProperties.getLocations()) && Intrinsics.areEqual(getName(), parkingLotProperties.getName());
    }

    @Nullable
    public String getId() {
        return this.id;
    }

    @Nullable
    public List<Location> getLocations() {
        return this.locations;
    }

    @Nullable
    public String getName() {
        return this.name;
    }

    public int hashCode() {
        return ((((getId() == null ? 0 : getId().hashCode()) * 31) + (getLocations() == null ? 0 : getLocations().hashCode())) * 31) + (getName() != null ? getName().hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ParkingLotProperties(id=" + getId() + ", locations=" + getLocations() + ", name=" + getName() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ParkingLotProperties(@Nullable String str, @Nullable List<? extends Location> list, @Nullable String str2) {
        this.id = str;
        this.locations = list;
        this.name = str2;
    }

    public /* synthetic */ ParkingLotProperties(String str, List list, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : list, (i & 4) != 0 ? null : str2);
    }
}
