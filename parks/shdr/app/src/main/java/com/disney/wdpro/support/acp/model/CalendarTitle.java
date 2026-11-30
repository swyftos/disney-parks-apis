package com.disney.wdpro.support.acp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/support/acp/model/CalendarTitle;", "Ljava/io/Serializable;", "createPlan", "", "checkPlan", "editPlanDate", "copyTemplate", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCreatePlan", "()Ljava/lang/String;", "getCheckPlan", "getEditPlanDate", "getCopyTemplate", "component1", "component2", "component3", "component4", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CalendarTitle implements Serializable {
    private final String checkPlan;
    private final String copyTemplate;
    private final String createPlan;
    private final String editPlanDate;

    public CalendarTitle(String str, String str2, String str3, String str4) {
        this.createPlan = str;
        this.checkPlan = str2;
        this.editPlanDate = str3;
        this.copyTemplate = str4;
    }

    public static /* synthetic */ CalendarTitle copy$default(CalendarTitle calendarTitle, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = calendarTitle.createPlan;
        }
        if ((i & 2) != 0) {
            str2 = calendarTitle.checkPlan;
        }
        if ((i & 4) != 0) {
            str3 = calendarTitle.editPlanDate;
        }
        if ((i & 8) != 0) {
            str4 = calendarTitle.copyTemplate;
        }
        return calendarTitle.copy(str, str2, str3, str4);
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
    public final String getEditPlanDate() {
        return this.editPlanDate;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCopyTemplate() {
        return this.copyTemplate;
    }

    public final CalendarTitle copy(String createPlan, String checkPlan, String editPlanDate, String copyTemplate) {
        return new CalendarTitle(createPlan, checkPlan, editPlanDate, copyTemplate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CalendarTitle)) {
            return false;
        }
        CalendarTitle calendarTitle = (CalendarTitle) other;
        return Intrinsics.areEqual(this.createPlan, calendarTitle.createPlan) && Intrinsics.areEqual(this.checkPlan, calendarTitle.checkPlan) && Intrinsics.areEqual(this.editPlanDate, calendarTitle.editPlanDate) && Intrinsics.areEqual(this.copyTemplate, calendarTitle.copyTemplate);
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

    public int hashCode() {
        String str = this.createPlan;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.checkPlan;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.editPlanDate;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.copyTemplate;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "CalendarTitle(createPlan=" + this.createPlan + ", checkPlan=" + this.checkPlan + ", editPlanDate=" + this.editPlanDate + ", copyTemplate=" + this.copyTemplate + ")";
    }
}
