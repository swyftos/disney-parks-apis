package com.disney.wdpro.facilityui.activities.dcs.response;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u0018\u0019B)\u0012\u0012\u0010\u0002\u001a\u000e\u0012\b\u0012\u00060\u0004R\u00020\u0000\u0018\u00010\u0003\u0012\f\u0010\u0005\u001a\b\u0018\u00010\u0006R\u00020\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\r\u001a\u000e\u0012\b\u0012\u00060\u0004R\u00020\u0000\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0018\u00010\u0006R\u00020\u0000HÆ\u0003J/\u0010\u000f\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\b\u0012\u00060\u0004R\u00020\u0000\u0018\u00010\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0018\u00010\u0006R\u00020\u0000HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\b\u0012\u00060\u0004R\u00020\u0000\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\b\u0018\u00010\u0006R\u00020\u0000¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/facilityui/activities/dcs/response/GroupInfo;", "Ljava/io/Serializable;", "facilities", "", "Lcom/disney/wdpro/facilityui/activities/dcs/response/GroupInfo$Facility;", "descriptions", "Lcom/disney/wdpro/facilityui/activities/dcs/response/GroupInfo$Descriptions;", "<init>", "(Ljava/util/List;Lcom/disney/wdpro/facilityui/activities/dcs/response/GroupInfo$Descriptions;)V", "getFacilities", "()Ljava/util/List;", "getDescriptions", "()Lcom/disney/wdpro/facilityui/activities/dcs/response/GroupInfo$Descriptions;", "component1", "component2", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "", "Facility", "Descriptions", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class GroupInfo implements Serializable {
    private final Descriptions descriptions;
    private final List<Facility> facilities;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001:\u0001\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\f\u0018\u00010\u0005R\u00060\u0000R\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/facilityui/activities/dcs/response/GroupInfo$Descriptions;", "Ljava/io/Serializable;", "<init>", "(Lcom/disney/wdpro/facilityui/activities/dcs/response/GroupInfo;)V", "groupName", "Lcom/disney/wdpro/facilityui/activities/dcs/response/GroupInfo$Descriptions$GroupName;", "Lcom/disney/wdpro/facilityui/activities/dcs/response/GroupInfo;", "getGroupName", "()Lcom/disney/wdpro/facilityui/activities/dcs/response/GroupInfo$Descriptions$GroupName;", "GroupName", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class Descriptions implements Serializable {
        private final GroupName groupName;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/facilityui/activities/dcs/response/GroupInfo$Descriptions$GroupName;", "Ljava/io/Serializable;", "<init>", "(Lcom/disney/wdpro/facilityui/activities/dcs/response/GroupInfo$Descriptions;)V", "text", "", "getText", "()Ljava/lang/String;", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public final class GroupName implements Serializable {
            private final String text;

            public GroupName() {
            }

            public final String getText() {
                return this.text;
            }
        }

        public Descriptions() {
        }

        public final GroupName getGroupName() {
            return this.groupName;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/facilityui/activities/dcs/response/GroupInfo$Facility;", "Ljava/io/Serializable;", "<init>", "(Lcom/disney/wdpro/facilityui/activities/dcs/response/GroupInfo;)V", "id", "", "getId", "()Ljava/lang/String;", "destinationId", "getDestinationId", "name", "getName", "type", "getType", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class Facility implements Serializable {
        private final String destinationId;
        private final String id;
        private final String name;
        private final String type;

        public Facility() {
        }

        public final String getDestinationId() {
            return this.destinationId;
        }

        public final String getId() {
            return this.id;
        }

        public final String getName() {
            return this.name;
        }

        public final String getType() {
            return this.type;
        }
    }

    public GroupInfo(List<Facility> list, Descriptions descriptions) {
        this.facilities = list;
        this.descriptions = descriptions;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GroupInfo copy$default(GroupInfo groupInfo, List list, Descriptions descriptions, int i, Object obj) {
        if ((i & 1) != 0) {
            list = groupInfo.facilities;
        }
        if ((i & 2) != 0) {
            descriptions = groupInfo.descriptions;
        }
        return groupInfo.copy(list, descriptions);
    }

    public final List<Facility> component1() {
        return this.facilities;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Descriptions getDescriptions() {
        return this.descriptions;
    }

    public final GroupInfo copy(List<Facility> facilities, Descriptions descriptions) {
        return new GroupInfo(facilities, descriptions);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GroupInfo)) {
            return false;
        }
        GroupInfo groupInfo = (GroupInfo) other;
        return Intrinsics.areEqual(this.facilities, groupInfo.facilities) && Intrinsics.areEqual(this.descriptions, groupInfo.descriptions);
    }

    public final Descriptions getDescriptions() {
        return this.descriptions;
    }

    public final List<Facility> getFacilities() {
        return this.facilities;
    }

    public int hashCode() {
        List<Facility> list = this.facilities;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Descriptions descriptions = this.descriptions;
        return iHashCode + (descriptions != null ? descriptions.hashCode() : 0);
    }

    public String toString() {
        return "GroupInfo(facilities=" + this.facilities + ", descriptions=" + this.descriptions + ")";
    }
}
