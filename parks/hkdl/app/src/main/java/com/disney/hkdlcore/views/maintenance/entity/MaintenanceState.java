package com.disney.hkdlcore.views.maintenance.entity;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\rJ2\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/disney/hkdlcore/views/maintenance/entity/MaintenanceState;", C4Constants.LogDomain.DEFAULT, "title", C4Constants.LogDomain.DEFAULT, "desc", "imageResourceId", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "getTitle", "()Ljava/lang/String;", "getDesc", "getImageResourceId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/disney/hkdlcore/views/maintenance/entity/MaintenanceState;", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", "toString", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class MaintenanceState {
    public static final int $stable = 0;
    private final String desc;
    private final Integer imageResourceId;
    private final String title;

    public MaintenanceState() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ MaintenanceState copy$default(MaintenanceState maintenanceState, String str, String str2, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            str = maintenanceState.title;
        }
        if ((i & 2) != 0) {
            str2 = maintenanceState.desc;
        }
        if ((i & 4) != 0) {
            num = maintenanceState.imageResourceId;
        }
        return maintenanceState.copy(str, str2, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDesc() {
        return this.desc;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getImageResourceId() {
        return this.imageResourceId;
    }

    public final MaintenanceState copy(String title, String desc, Integer imageResourceId) {
        return new MaintenanceState(title, desc, imageResourceId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MaintenanceState)) {
            return false;
        }
        MaintenanceState maintenanceState = (MaintenanceState) other;
        return Intrinsics.areEqual(this.title, maintenanceState.title) && Intrinsics.areEqual(this.desc, maintenanceState.desc) && Intrinsics.areEqual(this.imageResourceId, maintenanceState.imageResourceId);
    }

    public final String getDesc() {
        return this.desc;
    }

    public final Integer getImageResourceId() {
        return this.imageResourceId;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.desc;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.imageResourceId;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "MaintenanceState(title=" + this.title + ", desc=" + this.desc + ", imageResourceId=" + this.imageResourceId + ")";
    }

    public MaintenanceState(String str, String str2, Integer num) {
        this.title = str;
        this.desc = str2;
        this.imageResourceId = num;
    }

    public /* synthetic */ MaintenanceState(String str, String str2, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : num);
    }
}
