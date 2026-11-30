package com.disney.wdpro.myplanrevamp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0011\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003JD\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u00052\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0012\u0010\u0010R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\""}, d2 = {"Lcom/disney/wdpro/myplanrevamp/model/InterestedFacility;", "Ljava/io/Serializable;", "currentVersion", "", "nextCursor", "", "hasNextCursor", "groups", "", "Lcom/disney/wdpro/myplanrevamp/model/InterestedFacilityGroup;", "<init>", "(Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;)V", "getCurrentVersion", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getNextCursor", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getHasNextCursor", "getGroups", "()Ljava/util/List;", "component1", "component2", "component3", "component4", UIProperty.action_type_copy, "(Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;)Lcom/disney/wdpro/myplanrevamp/model/InterestedFacility;", "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class InterestedFacility implements Serializable {
    private final Long currentVersion;
    private final List<InterestedFacilityGroup> groups;
    private final Boolean hasNextCursor;
    private final Boolean nextCursor;

    public InterestedFacility(Long l, Boolean bool, Boolean bool2, List<InterestedFacilityGroup> list) {
        this.currentVersion = l;
        this.nextCursor = bool;
        this.hasNextCursor = bool2;
        this.groups = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InterestedFacility copy$default(InterestedFacility interestedFacility, Long l, Boolean bool, Boolean bool2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            l = interestedFacility.currentVersion;
        }
        if ((i & 2) != 0) {
            bool = interestedFacility.nextCursor;
        }
        if ((i & 4) != 0) {
            bool2 = interestedFacility.hasNextCursor;
        }
        if ((i & 8) != 0) {
            list = interestedFacility.groups;
        }
        return interestedFacility.copy(l, bool, bool2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Long getCurrentVersion() {
        return this.currentVersion;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getNextCursor() {
        return this.nextCursor;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getHasNextCursor() {
        return this.hasNextCursor;
    }

    public final List<InterestedFacilityGroup> component4() {
        return this.groups;
    }

    public final InterestedFacility copy(Long currentVersion, Boolean nextCursor, Boolean hasNextCursor, List<InterestedFacilityGroup> groups) {
        return new InterestedFacility(currentVersion, nextCursor, hasNextCursor, groups);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InterestedFacility)) {
            return false;
        }
        InterestedFacility interestedFacility = (InterestedFacility) other;
        return Intrinsics.areEqual(this.currentVersion, interestedFacility.currentVersion) && Intrinsics.areEqual(this.nextCursor, interestedFacility.nextCursor) && Intrinsics.areEqual(this.hasNextCursor, interestedFacility.hasNextCursor) && Intrinsics.areEqual(this.groups, interestedFacility.groups);
    }

    public final Long getCurrentVersion() {
        return this.currentVersion;
    }

    public final List<InterestedFacilityGroup> getGroups() {
        return this.groups;
    }

    public final Boolean getHasNextCursor() {
        return this.hasNextCursor;
    }

    public final Boolean getNextCursor() {
        return this.nextCursor;
    }

    public int hashCode() {
        Long l = this.currentVersion;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Boolean bool = this.nextCursor;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.hasNextCursor;
        int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        List<InterestedFacilityGroup> list = this.groups;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "InterestedFacility(currentVersion=" + this.currentVersion + ", nextCursor=" + this.nextCursor + ", hasNextCursor=" + this.hasNextCursor + ", groups=" + this.groups + ")";
    }
}
