package com.disney.wdpro.myplanrevamp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0014J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0014J\u0010\u0010 \u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0014J\u0011\u0010!\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\rHÆ\u0003Jh\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0002\u0010$J\u0013\u0010%\u001a\u00020\u00062\b\u0010&\u001a\u0004\u0018\u00010'HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0016\u0010\u0014R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0017\u0010\u0014R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006+"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/model/InterestedFacilityGroup;", "Ljava/io/Serializable;", "id", "", "name", "showDSP", "", "showDPA", "showCoupon", "lists", "", "Lcom/disney/wdpro/myplanrevamp/model/MyPlanFinderItem;", "group", "Lcom/disney/wdpro/myplanrevamp/model/GroupBean;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;Lcom/disney/wdpro/myplanrevamp/model/GroupBean;)V", "getId", "()Ljava/lang/String;", "getName", "getShowDSP", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getShowDPA", "getShowCoupon", "getLists", "()Ljava/util/List;", "getGroup", "()Lcom/disney/wdpro/myplanrevamp/model/GroupBean;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", UIProperty.action_type_copy, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;Lcom/disney/wdpro/myplanrevamp/model/GroupBean;)Lcom/disney/wdpro/myplanrevamp/model/InterestedFacilityGroup;", "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class InterestedFacilityGroup implements Serializable {
    private final GroupBean group;
    private final String id;
    private final List<MyPlanFinderItem> lists;
    private final String name;
    private final Boolean showCoupon;
    private final Boolean showDPA;
    private final Boolean showDSP;

    public InterestedFacilityGroup(String str, String str2, Boolean bool, Boolean bool2, Boolean bool3, List<MyPlanFinderItem> list, GroupBean groupBean) {
        this.id = str;
        this.name = str2;
        this.showDSP = bool;
        this.showDPA = bool2;
        this.showCoupon = bool3;
        this.lists = list;
        this.group = groupBean;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InterestedFacilityGroup copy$default(InterestedFacilityGroup interestedFacilityGroup, String str, String str2, Boolean bool, Boolean bool2, Boolean bool3, List list, GroupBean groupBean, int i, Object obj) {
        if ((i & 1) != 0) {
            str = interestedFacilityGroup.id;
        }
        if ((i & 2) != 0) {
            str2 = interestedFacilityGroup.name;
        }
        if ((i & 4) != 0) {
            bool = interestedFacilityGroup.showDSP;
        }
        if ((i & 8) != 0) {
            bool2 = interestedFacilityGroup.showDPA;
        }
        if ((i & 16) != 0) {
            bool3 = interestedFacilityGroup.showCoupon;
        }
        if ((i & 32) != 0) {
            list = interestedFacilityGroup.lists;
        }
        if ((i & 64) != 0) {
            groupBean = interestedFacilityGroup.group;
        }
        List list2 = list;
        GroupBean groupBean2 = groupBean;
        Boolean bool4 = bool3;
        Boolean bool5 = bool;
        return interestedFacilityGroup.copy(str, str2, bool5, bool2, bool4, list2, groupBean2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getShowDSP() {
        return this.showDSP;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getShowDPA() {
        return this.showDPA;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getShowCoupon() {
        return this.showCoupon;
    }

    public final List<MyPlanFinderItem> component6() {
        return this.lists;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final GroupBean getGroup() {
        return this.group;
    }

    public final InterestedFacilityGroup copy(String id, String name, Boolean showDSP, Boolean showDPA, Boolean showCoupon, List<MyPlanFinderItem> lists, GroupBean group) {
        return new InterestedFacilityGroup(id, name, showDSP, showDPA, showCoupon, lists, group);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InterestedFacilityGroup)) {
            return false;
        }
        InterestedFacilityGroup interestedFacilityGroup = (InterestedFacilityGroup) other;
        return Intrinsics.areEqual(this.id, interestedFacilityGroup.id) && Intrinsics.areEqual(this.name, interestedFacilityGroup.name) && Intrinsics.areEqual(this.showDSP, interestedFacilityGroup.showDSP) && Intrinsics.areEqual(this.showDPA, interestedFacilityGroup.showDPA) && Intrinsics.areEqual(this.showCoupon, interestedFacilityGroup.showCoupon) && Intrinsics.areEqual(this.lists, interestedFacilityGroup.lists) && Intrinsics.areEqual(this.group, interestedFacilityGroup.group);
    }

    public final GroupBean getGroup() {
        return this.group;
    }

    public final String getId() {
        return this.id;
    }

    public final List<MyPlanFinderItem> getLists() {
        return this.lists;
    }

    public final String getName() {
        return this.name;
    }

    public final Boolean getShowCoupon() {
        return this.showCoupon;
    }

    public final Boolean getShowDPA() {
        return this.showDPA;
    }

    public final Boolean getShowDSP() {
        return this.showDSP;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.name;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.showDSP;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.showDPA;
        int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.showCoupon;
        int iHashCode5 = (iHashCode4 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        List<MyPlanFinderItem> list = this.lists;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        GroupBean groupBean = this.group;
        return iHashCode6 + (groupBean != null ? groupBean.hashCode() : 0);
    }

    public String toString() {
        return "InterestedFacilityGroup(id=" + this.id + ", name=" + this.name + ", showDSP=" + this.showDSP + ", showDPA=" + this.showDPA + ", showCoupon=" + this.showCoupon + ", lists=" + this.lists + ", group=" + this.group + ")";
    }
}
