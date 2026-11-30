package com.disney.wdpro.opp.dine.mvvm.router.data.api.entity;

import com.disney.wdpro.opp.dine.data.services.util.OppSerializable;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/router/data/api/entity/Facility;", "Lcom/disney/wdpro/opp/dine/data/services/util/OppSerializable;", "facilityId", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "facilityVNId", "facilityName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getFacilityId", "()Ljava/lang/String;", "getFacilityVNId", "getFacilityName", "component1", "component2", "component3", "copy", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Facility implements OppSerializable {
    public static final int $stable = 0;

    @Nullable
    private final String facilityId;

    @Nullable
    private final String facilityName;

    @Nullable
    private final String facilityVNId;

    public Facility(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        this.facilityId = str;
        this.facilityVNId = str2;
        this.facilityName = str3;
    }

    public static /* synthetic */ Facility copy$default(Facility facility, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = facility.facilityId;
        }
        if ((i & 2) != 0) {
            str2 = facility.facilityVNId;
        }
        if ((i & 4) != 0) {
            str3 = facility.facilityName;
        }
        return facility.copy(str, str2, str3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFacilityId() {
        return this.facilityId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFacilityVNId() {
        return this.facilityVNId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFacilityName() {
        return this.facilityName;
    }

    @NotNull
    public final Facility copy(@Nullable String facilityId, @Nullable String facilityVNId, @Nullable String facilityName) {
        return new Facility(facilityId, facilityVNId, facilityName);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Facility)) {
            return false;
        }
        Facility facility = (Facility) other;
        return Intrinsics.areEqual(this.facilityId, facility.facilityId) && Intrinsics.areEqual(this.facilityVNId, facility.facilityVNId) && Intrinsics.areEqual(this.facilityName, facility.facilityName);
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
    public final String getFacilityVNId() {
        return this.facilityVNId;
    }

    public int hashCode() {
        String str = this.facilityId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.facilityVNId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.facilityName;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Facility(facilityId=" + this.facilityId + ", facilityVNId=" + this.facilityVNId + ", facilityName=" + this.facilityName + ")";
    }
}
