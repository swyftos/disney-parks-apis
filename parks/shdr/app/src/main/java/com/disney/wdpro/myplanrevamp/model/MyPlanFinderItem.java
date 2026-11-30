package com.disney.wdpro.myplanrevamp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J>\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/model/MyPlanFinderItem;", "Ljava/io/Serializable;", "entityId", "", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_ENTITY_TYPE, "orderFixed", "", "facilityId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)V", "getEntityId", "()Ljava/lang/String;", "getEntityType", "getOrderFixed", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getFacilityId", "component1", "component2", "component3", "component4", UIProperty.action_type_copy, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)Lcom/disney/wdpro/myplanrevamp/model/MyPlanFinderItem;", "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class MyPlanFinderItem implements Serializable {
    private final String entityId;
    private final String entityType;
    private final String facilityId;
    private final Boolean orderFixed;

    public MyPlanFinderItem(String str, String str2, Boolean bool, String str3) {
        this.entityId = str;
        this.entityType = str2;
        this.orderFixed = bool;
        this.facilityId = str3;
    }

    public static /* synthetic */ MyPlanFinderItem copy$default(MyPlanFinderItem myPlanFinderItem, String str, String str2, Boolean bool, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = myPlanFinderItem.entityId;
        }
        if ((i & 2) != 0) {
            str2 = myPlanFinderItem.entityType;
        }
        if ((i & 4) != 0) {
            bool = myPlanFinderItem.orderFixed;
        }
        if ((i & 8) != 0) {
            str3 = myPlanFinderItem.facilityId;
        }
        return myPlanFinderItem.copy(str, str2, bool, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEntityId() {
        return this.entityId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEntityType() {
        return this.entityType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getOrderFixed() {
        return this.orderFixed;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getFacilityId() {
        return this.facilityId;
    }

    public final MyPlanFinderItem copy(String entityId, String entityType, Boolean orderFixed, String facilityId) {
        return new MyPlanFinderItem(entityId, entityType, orderFixed, facilityId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MyPlanFinderItem)) {
            return false;
        }
        MyPlanFinderItem myPlanFinderItem = (MyPlanFinderItem) other;
        return Intrinsics.areEqual(this.entityId, myPlanFinderItem.entityId) && Intrinsics.areEqual(this.entityType, myPlanFinderItem.entityType) && Intrinsics.areEqual(this.orderFixed, myPlanFinderItem.orderFixed) && Intrinsics.areEqual(this.facilityId, myPlanFinderItem.facilityId);
    }

    public final String getEntityId() {
        return this.entityId;
    }

    public final String getEntityType() {
        return this.entityType;
    }

    public final String getFacilityId() {
        return this.facilityId;
    }

    public final Boolean getOrderFixed() {
        return this.orderFixed;
    }

    public int hashCode() {
        String str = this.entityId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.entityType;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.orderFixed;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str3 = this.facilityId;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "MyPlanFinderItem(entityId=" + this.entityId + ", entityType=" + this.entityType + ", orderFixed=" + this.orderFixed + ", facilityId=" + this.facilityId + ")";
    }
}
