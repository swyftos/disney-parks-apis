package com.disney.wdpro.opp.dine.mvvm.commons.entity;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/commons/entity/FacilityData;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "name", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "parkOrResort", "landArea", "mealPeriodName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getParkOrResort", "getLandArea", "getMealPeriodName", "component1", "component2", "component3", "component4", "copy", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class FacilityData {
    public static final int $stable = 0;

    @Nullable
    private final String landArea;

    @Nullable
    private final String mealPeriodName;

    @Nullable
    private final String name;

    @Nullable
    private final String parkOrResort;

    public FacilityData(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        this.name = str;
        this.parkOrResort = str2;
        this.landArea = str3;
        this.mealPeriodName = str4;
    }

    public static /* synthetic */ FacilityData copy$default(FacilityData facilityData, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = facilityData.name;
        }
        if ((i & 2) != 0) {
            str2 = facilityData.parkOrResort;
        }
        if ((i & 4) != 0) {
            str3 = facilityData.landArea;
        }
        if ((i & 8) != 0) {
            str4 = facilityData.mealPeriodName;
        }
        return facilityData.copy(str, str2, str3, str4);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getParkOrResort() {
        return this.parkOrResort;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLandArea() {
        return this.landArea;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMealPeriodName() {
        return this.mealPeriodName;
    }

    @NotNull
    public final FacilityData copy(@Nullable String name, @Nullable String parkOrResort, @Nullable String landArea, @Nullable String mealPeriodName) {
        return new FacilityData(name, parkOrResort, landArea, mealPeriodName);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FacilityData)) {
            return false;
        }
        FacilityData facilityData = (FacilityData) other;
        return Intrinsics.areEqual(this.name, facilityData.name) && Intrinsics.areEqual(this.parkOrResort, facilityData.parkOrResort) && Intrinsics.areEqual(this.landArea, facilityData.landArea) && Intrinsics.areEqual(this.mealPeriodName, facilityData.mealPeriodName);
    }

    @Nullable
    public final String getLandArea() {
        return this.landArea;
    }

    @Nullable
    public final String getMealPeriodName() {
        return this.mealPeriodName;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final String getParkOrResort() {
        return this.parkOrResort;
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.parkOrResort;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.landArea;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.mealPeriodName;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FacilityData(name=" + this.name + ", parkOrResort=" + this.parkOrResort + ", landArea=" + this.landArea + ", mealPeriodName=" + this.mealPeriodName + ")";
    }
}
