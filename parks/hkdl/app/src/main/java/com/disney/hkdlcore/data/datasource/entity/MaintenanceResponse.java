package com.disney.hkdlcore.data.datasource.entity;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\t\u0010\r\u001a\u00020\u000eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u000f"}, d2 = {"Lcom/disney/hkdlcore/data/datasource/entity/MaintenanceResponse;", C4Constants.LogDomain.DEFAULT, "isMaintenance", C4Constants.LogDomain.DEFAULT, "<init>", "(Z)V", "()Z", "component1", "copy", "equals", "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class MaintenanceResponse {
    public static final int $stable = 0;
    private final boolean isMaintenance;

    public MaintenanceResponse() {
        this(false, 1, null);
    }

    public static /* synthetic */ MaintenanceResponse copy$default(MaintenanceResponse maintenanceResponse, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = maintenanceResponse.isMaintenance;
        }
        return maintenanceResponse.copy(z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsMaintenance() {
        return this.isMaintenance;
    }

    public final MaintenanceResponse copy(boolean isMaintenance) {
        return new MaintenanceResponse(isMaintenance);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof MaintenanceResponse) && this.isMaintenance == ((MaintenanceResponse) other).isMaintenance;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isMaintenance);
    }

    public final boolean isMaintenance() {
        return this.isMaintenance;
    }

    public String toString() {
        return "MaintenanceResponse(isMaintenance=" + this.isMaintenance + ")";
    }

    public MaintenanceResponse(boolean z) {
        this.isMaintenance = z;
    }

    public /* synthetic */ MaintenanceResponse(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z);
    }
}
