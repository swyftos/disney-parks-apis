package com.disney.wdpro.transportation.car_finder_ui.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/CarFinderToggles;", "", "carFinderLearnMoreFacilityId", "", "showBranding", "", "<init>", "(Ljava/lang/String;Z)V", "getCarFinderLearnMoreFacilityId", "()Ljava/lang/String;", "getShowBranding", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
public /* data */ class CarFinderToggles {

    @Nullable
    private final String carFinderLearnMoreFacilityId;
    private final boolean showBranding;

    /* JADX WARN: Illegal instructions before constructor call */
    public CarFinderToggles() {
        String str = null;
        this(str, false, 3, str);
    }

    public static /* synthetic */ CarFinderToggles copy$default(CarFinderToggles carFinderToggles, String str, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = carFinderToggles.getCarFinderLearnMoreFacilityId();
        }
        if ((i & 2) != 0) {
            z = carFinderToggles.getShowBranding();
        }
        return carFinderToggles.copy(str, z);
    }

    @Nullable
    public final String component1() {
        return getCarFinderLearnMoreFacilityId();
    }

    public final boolean component2() {
        return getShowBranding();
    }

    @NotNull
    public final CarFinderToggles copy(@Nullable String carFinderLearnMoreFacilityId, boolean showBranding) {
        return new CarFinderToggles(carFinderLearnMoreFacilityId, showBranding);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CarFinderToggles)) {
            return false;
        }
        CarFinderToggles carFinderToggles = (CarFinderToggles) other;
        return Intrinsics.areEqual(getCarFinderLearnMoreFacilityId(), carFinderToggles.getCarFinderLearnMoreFacilityId()) && getShowBranding() == carFinderToggles.getShowBranding();
    }

    @Nullable
    public String getCarFinderLearnMoreFacilityId() {
        return this.carFinderLearnMoreFacilityId;
    }

    public boolean getShowBranding() {
        return this.showBranding;
    }

    public int hashCode() {
        return ((getCarFinderLearnMoreFacilityId() == null ? 0 : getCarFinderLearnMoreFacilityId().hashCode()) * 31) + Boolean.hashCode(getShowBranding());
    }

    @NotNull
    public String toString() {
        return "CarFinderToggles(carFinderLearnMoreFacilityId=" + getCarFinderLearnMoreFacilityId() + ", showBranding=" + getShowBranding() + ")";
    }

    public CarFinderToggles(@Nullable String str, boolean z) {
        this.carFinderLearnMoreFacilityId = str;
        this.showBranding = z;
    }

    public /* synthetic */ CarFinderToggles(String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? false : z);
    }
}
