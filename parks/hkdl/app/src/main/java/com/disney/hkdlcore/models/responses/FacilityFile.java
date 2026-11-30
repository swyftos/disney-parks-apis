package com.disney.hkdlcore.models.responses;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/disney/hkdlcore/models/responses/FacilityFile;", C4Constants.LogDomain.DEFAULT, "lastUpdated", C4Constants.LogDomain.DEFAULT, "facility", C4Constants.LogDomain.DEFAULT, "Lcom/disney/hkdlcore/models/responses/Facility;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getLastUpdated", "()Ljava/lang/String;", "getFacility", "()Ljava/util/List;", "component1", "component2", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class FacilityFile {
    public static final int $stable = 8;
    private final List<Facility> facility;
    private final String lastUpdated;

    public FacilityFile(String str, List<Facility> list) {
        Intrinsics.checkNotNullParameter(str, "lastUpdated");
        Intrinsics.checkNotNullParameter(list, "facility");
        this.lastUpdated = str;
        this.facility = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FacilityFile copy$default(FacilityFile facilityFile, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = facilityFile.lastUpdated;
        }
        if ((i & 2) != 0) {
            list = facilityFile.facility;
        }
        return facilityFile.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLastUpdated() {
        return this.lastUpdated;
    }

    public final List<Facility> component2() {
        return this.facility;
    }

    public final FacilityFile copy(String lastUpdated, List<Facility> facility) {
        Intrinsics.checkNotNullParameter(lastUpdated, "lastUpdated");
        Intrinsics.checkNotNullParameter(facility, "facility");
        return new FacilityFile(lastUpdated, facility);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FacilityFile)) {
            return false;
        }
        FacilityFile facilityFile = (FacilityFile) other;
        return Intrinsics.areEqual(this.lastUpdated, facilityFile.lastUpdated) && Intrinsics.areEqual(this.facility, facilityFile.facility);
    }

    public final List<Facility> getFacility() {
        return this.facility;
    }

    public final String getLastUpdated() {
        return this.lastUpdated;
    }

    public int hashCode() {
        return (this.lastUpdated.hashCode() * 31) + this.facility.hashCode();
    }

    public String toString() {
        return "FacilityFile(lastUpdated=" + this.lastUpdated + ", facility=" + this.facility + ")";
    }
}
