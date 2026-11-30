package com.disney.wdpro.facility.dto;

import com.disney.wdpro.flutter.park.activities.NotificationCenterActivity;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\b\u0007\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\n\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/facility/dto/DashboardItemDTO;", "", NotificationCenterActivity.NOTIFICATION_ID, "", "<init>", "(Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "setId", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "facility-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DashboardItemDTO {
    private String id;

    @JsonCreator
    public DashboardItemDTO(@JsonProperty(NotificationCenterActivity.NOTIFICATION_ID) String str) {
        this.id = str;
    }

    public static /* synthetic */ DashboardItemDTO copy$default(DashboardItemDTO dashboardItemDTO, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = dashboardItemDTO.id;
        }
        return dashboardItemDTO.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    public final DashboardItemDTO copy(@JsonProperty(NotificationCenterActivity.NOTIFICATION_ID) String id) {
        return new DashboardItemDTO(id);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DashboardItemDTO) && Intrinsics.areEqual(this.id, ((DashboardItemDTO) other).id);
    }

    public final String getId() {
        return this.id;
    }

    public int hashCode() {
        String str = this.id;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final void setId(String str) {
        this.id = str;
    }

    public String toString() {
        return "DashboardItemDTO(id=" + this.id + ")";
    }
}
