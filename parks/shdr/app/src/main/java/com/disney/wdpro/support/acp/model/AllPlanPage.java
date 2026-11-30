package com.disney.wdpro.support.acp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/support/acp/model/AllPlanPage;", "Ljava/io/Serializable;", "createNewPlan", "", "deleteIcon", "Lcom/disney/wdpro/support/acp/model/DeleteIcon;", "deletePopup", "Lcom/disney/wdpro/support/acp/model/DeletePopup;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/support/acp/model/DeleteIcon;Lcom/disney/wdpro/support/acp/model/DeletePopup;)V", "getCreateNewPlan", "()Ljava/lang/String;", "getDeleteIcon", "()Lcom/disney/wdpro/support/acp/model/DeleteIcon;", "getDeletePopup", "()Lcom/disney/wdpro/support/acp/model/DeletePopup;", "component1", "component2", "component3", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AllPlanPage implements Serializable {
    private final String createNewPlan;
    private final DeleteIcon deleteIcon;
    private final DeletePopup deletePopup;

    public AllPlanPage(String str, DeleteIcon deleteIcon, DeletePopup deletePopup) {
        this.createNewPlan = str;
        this.deleteIcon = deleteIcon;
        this.deletePopup = deletePopup;
    }

    public /* synthetic */ AllPlanPage(String str, DeleteIcon deleteIcon, DeletePopup deletePopup, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, deleteIcon, deletePopup);
    }

    public static /* synthetic */ AllPlanPage copy$default(AllPlanPage allPlanPage, String str, DeleteIcon deleteIcon, DeletePopup deletePopup, int i, Object obj) {
        if ((i & 1) != 0) {
            str = allPlanPage.createNewPlan;
        }
        if ((i & 2) != 0) {
            deleteIcon = allPlanPage.deleteIcon;
        }
        if ((i & 4) != 0) {
            deletePopup = allPlanPage.deletePopup;
        }
        return allPlanPage.copy(str, deleteIcon, deletePopup);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCreateNewPlan() {
        return this.createNewPlan;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DeleteIcon getDeleteIcon() {
        return this.deleteIcon;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final DeletePopup getDeletePopup() {
        return this.deletePopup;
    }

    public final AllPlanPage copy(String createNewPlan, DeleteIcon deleteIcon, DeletePopup deletePopup) {
        return new AllPlanPage(createNewPlan, deleteIcon, deletePopup);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AllPlanPage)) {
            return false;
        }
        AllPlanPage allPlanPage = (AllPlanPage) other;
        return Intrinsics.areEqual(this.createNewPlan, allPlanPage.createNewPlan) && Intrinsics.areEqual(this.deleteIcon, allPlanPage.deleteIcon) && Intrinsics.areEqual(this.deletePopup, allPlanPage.deletePopup);
    }

    public final String getCreateNewPlan() {
        return this.createNewPlan;
    }

    public final DeleteIcon getDeleteIcon() {
        return this.deleteIcon;
    }

    public final DeletePopup getDeletePopup() {
        return this.deletePopup;
    }

    public int hashCode() {
        String str = this.createNewPlan;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        DeleteIcon deleteIcon = this.deleteIcon;
        int iHashCode2 = (iHashCode + (deleteIcon == null ? 0 : deleteIcon.hashCode())) * 31;
        DeletePopup deletePopup = this.deletePopup;
        return iHashCode2 + (deletePopup != null ? deletePopup.hashCode() : 0);
    }

    public String toString() {
        return "AllPlanPage(createNewPlan=" + this.createNewPlan + ", deleteIcon=" + this.deleteIcon + ", deletePopup=" + this.deletePopup + ")";
    }
}
