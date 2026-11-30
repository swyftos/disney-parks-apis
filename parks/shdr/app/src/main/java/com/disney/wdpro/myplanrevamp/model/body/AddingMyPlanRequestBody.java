package com.disney.wdpro.myplanrevamp.model.body;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J7\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\rR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006!"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/model/body/AddingMyPlanRequestBody;", "", "planId", "", "planVersion", "planDate", "facilityIds", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getPlanId", "()Ljava/lang/String;", "setPlanId", "(Ljava/lang/String;)V", "getPlanVersion", "setPlanVersion", "getPlanDate", "setPlanDate", "getFacilityIds", "()Ljava/util/List;", "setFacilityIds", "(Ljava/util/List;)V", "component1", "component2", "component3", "component4", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AddingMyPlanRequestBody {
    private List<String> facilityIds;
    private String planDate;
    private String planId;
    private String planVersion;

    public AddingMyPlanRequestBody(String planId, String planVersion, String planDate, List<String> facilityIds) {
        Intrinsics.checkNotNullParameter(planId, "planId");
        Intrinsics.checkNotNullParameter(planVersion, "planVersion");
        Intrinsics.checkNotNullParameter(planDate, "planDate");
        Intrinsics.checkNotNullParameter(facilityIds, "facilityIds");
        this.planId = planId;
        this.planVersion = planVersion;
        this.planDate = planDate;
        this.facilityIds = facilityIds;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AddingMyPlanRequestBody copy$default(AddingMyPlanRequestBody addingMyPlanRequestBody, String str, String str2, String str3, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = addingMyPlanRequestBody.planId;
        }
        if ((i & 2) != 0) {
            str2 = addingMyPlanRequestBody.planVersion;
        }
        if ((i & 4) != 0) {
            str3 = addingMyPlanRequestBody.planDate;
        }
        if ((i & 8) != 0) {
            list = addingMyPlanRequestBody.facilityIds;
        }
        return addingMyPlanRequestBody.copy(str, str2, str3, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPlanId() {
        return this.planId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPlanVersion() {
        return this.planVersion;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPlanDate() {
        return this.planDate;
    }

    public final List<String> component4() {
        return this.facilityIds;
    }

    public final AddingMyPlanRequestBody copy(String planId, String planVersion, String planDate, List<String> facilityIds) {
        Intrinsics.checkNotNullParameter(planId, "planId");
        Intrinsics.checkNotNullParameter(planVersion, "planVersion");
        Intrinsics.checkNotNullParameter(planDate, "planDate");
        Intrinsics.checkNotNullParameter(facilityIds, "facilityIds");
        return new AddingMyPlanRequestBody(planId, planVersion, planDate, facilityIds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AddingMyPlanRequestBody)) {
            return false;
        }
        AddingMyPlanRequestBody addingMyPlanRequestBody = (AddingMyPlanRequestBody) other;
        return Intrinsics.areEqual(this.planId, addingMyPlanRequestBody.planId) && Intrinsics.areEqual(this.planVersion, addingMyPlanRequestBody.planVersion) && Intrinsics.areEqual(this.planDate, addingMyPlanRequestBody.planDate) && Intrinsics.areEqual(this.facilityIds, addingMyPlanRequestBody.facilityIds);
    }

    public final List<String> getFacilityIds() {
        return this.facilityIds;
    }

    public final String getPlanDate() {
        return this.planDate;
    }

    public final String getPlanId() {
        return this.planId;
    }

    public final String getPlanVersion() {
        return this.planVersion;
    }

    public int hashCode() {
        return (((((this.planId.hashCode() * 31) + this.planVersion.hashCode()) * 31) + this.planDate.hashCode()) * 31) + this.facilityIds.hashCode();
    }

    public final void setFacilityIds(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.facilityIds = list;
    }

    public final void setPlanDate(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.planDate = str;
    }

    public final void setPlanId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.planId = str;
    }

    public final void setPlanVersion(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.planVersion = str;
    }

    public String toString() {
        return "AddingMyPlanRequestBody(planId=" + this.planId + ", planVersion=" + this.planVersion + ", planDate=" + this.planDate + ", facilityIds=" + this.facilityIds + ")";
    }
}
