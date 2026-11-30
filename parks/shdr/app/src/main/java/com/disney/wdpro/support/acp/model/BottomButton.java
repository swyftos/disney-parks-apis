package com.disney.wdpro.support.acp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003JE\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/support/acp/model/BottomButton;", "Ljava/io/Serializable;", "createPlan", "", "checkPlan", "switchToBlankDay", "editPlanDate", "copyTemplate", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCreatePlan", "()Ljava/lang/String;", "getCheckPlan", "getSwitchToBlankDay", "getEditPlanDate", "getCopyTemplate", "component1", "component2", "component3", "component4", "component5", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class BottomButton implements Serializable {
    private final String checkPlan;
    private final String copyTemplate;
    private final String createPlan;
    private final String editPlanDate;
    private final String switchToBlankDay;

    public BottomButton(String str, String str2, String str3, String str4, String str5) {
        this.createPlan = str;
        this.checkPlan = str2;
        this.switchToBlankDay = str3;
        this.editPlanDate = str4;
        this.copyTemplate = str5;
    }

    public static /* synthetic */ BottomButton copy$default(BottomButton bottomButton, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = bottomButton.createPlan;
        }
        if ((i & 2) != 0) {
            str2 = bottomButton.checkPlan;
        }
        if ((i & 4) != 0) {
            str3 = bottomButton.switchToBlankDay;
        }
        if ((i & 8) != 0) {
            str4 = bottomButton.editPlanDate;
        }
        if ((i & 16) != 0) {
            str5 = bottomButton.copyTemplate;
        }
        String str6 = str5;
        String str7 = str3;
        return bottomButton.copy(str, str2, str7, str4, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCreatePlan() {
        return this.createPlan;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCheckPlan() {
        return this.checkPlan;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSwitchToBlankDay() {
        return this.switchToBlankDay;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getEditPlanDate() {
        return this.editPlanDate;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCopyTemplate() {
        return this.copyTemplate;
    }

    public final BottomButton copy(String createPlan, String checkPlan, String switchToBlankDay, String editPlanDate, String copyTemplate) {
        return new BottomButton(createPlan, checkPlan, switchToBlankDay, editPlanDate, copyTemplate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BottomButton)) {
            return false;
        }
        BottomButton bottomButton = (BottomButton) other;
        return Intrinsics.areEqual(this.createPlan, bottomButton.createPlan) && Intrinsics.areEqual(this.checkPlan, bottomButton.checkPlan) && Intrinsics.areEqual(this.switchToBlankDay, bottomButton.switchToBlankDay) && Intrinsics.areEqual(this.editPlanDate, bottomButton.editPlanDate) && Intrinsics.areEqual(this.copyTemplate, bottomButton.copyTemplate);
    }

    public final String getCheckPlan() {
        return this.checkPlan;
    }

    public final String getCopyTemplate() {
        return this.copyTemplate;
    }

    public final String getCreatePlan() {
        return this.createPlan;
    }

    public final String getEditPlanDate() {
        return this.editPlanDate;
    }

    public final String getSwitchToBlankDay() {
        return this.switchToBlankDay;
    }

    public int hashCode() {
        String str = this.createPlan;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.checkPlan;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.switchToBlankDay;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.editPlanDate;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.copyTemplate;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        return "BottomButton(createPlan=" + this.createPlan + ", checkPlan=" + this.checkPlan + ", switchToBlankDay=" + this.switchToBlankDay + ", editPlanDate=" + this.editPlanDate + ", copyTemplate=" + this.copyTemplate + ")";
    }
}
