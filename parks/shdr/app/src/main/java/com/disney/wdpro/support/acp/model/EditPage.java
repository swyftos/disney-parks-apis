package com.disney.wdpro.support.acp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B]\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0006HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jg\u0010&\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010*HÖ\u0003J\t\u0010+\u001a\u00020,HÖ\u0001J\t\u0010-\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0012R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0012¨\u0006."}, d2 = {"Lcom/disney/wdpro/support/acp/model/EditPage;", "Ljava/io/Serializable;", "saveFailedToast", "", "successfullySavedToast", "kindReminderToCancelEditing", "Lcom/disney/wdpro/support/acp/model/KindReminderToCancelEditing;", "editPlanPageInfo", "Lcom/disney/wdpro/support/acp/model/EditPlanPageInfo;", "deletePlanConfig", "Lcom/disney/wdpro/support/acp/model/DeletePlanConfig;", "editPlanDateConfig", "Lcom/disney/wdpro/support/acp/model/EditPlanDateConfig;", "planInfoUpdateFailedToast", "planInfoUpdatedToast", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/acp/model/KindReminderToCancelEditing;Lcom/disney/wdpro/support/acp/model/EditPlanPageInfo;Lcom/disney/wdpro/support/acp/model/DeletePlanConfig;Lcom/disney/wdpro/support/acp/model/EditPlanDateConfig;Ljava/lang/String;Ljava/lang/String;)V", "getSaveFailedToast", "()Ljava/lang/String;", "getSuccessfullySavedToast", "getKindReminderToCancelEditing", "()Lcom/disney/wdpro/support/acp/model/KindReminderToCancelEditing;", "getEditPlanPageInfo", "()Lcom/disney/wdpro/support/acp/model/EditPlanPageInfo;", "getDeletePlanConfig", "()Lcom/disney/wdpro/support/acp/model/DeletePlanConfig;", "getEditPlanDateConfig", "()Lcom/disney/wdpro/support/acp/model/EditPlanDateConfig;", "getPlanInfoUpdateFailedToast", "getPlanInfoUpdatedToast", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class EditPage implements Serializable {
    private final DeletePlanConfig deletePlanConfig;
    private final EditPlanDateConfig editPlanDateConfig;
    private final EditPlanPageInfo editPlanPageInfo;
    private final KindReminderToCancelEditing kindReminderToCancelEditing;
    private final String planInfoUpdateFailedToast;
    private final String planInfoUpdatedToast;
    private final String saveFailedToast;
    private final String successfullySavedToast;

    public EditPage(String str, String str2, KindReminderToCancelEditing kindReminderToCancelEditing, EditPlanPageInfo editPlanPageInfo, DeletePlanConfig deletePlanConfig, EditPlanDateConfig editPlanDateConfig, String str3, String str4) {
        Intrinsics.checkNotNullParameter(kindReminderToCancelEditing, "kindReminderToCancelEditing");
        this.saveFailedToast = str;
        this.successfullySavedToast = str2;
        this.kindReminderToCancelEditing = kindReminderToCancelEditing;
        this.editPlanPageInfo = editPlanPageInfo;
        this.deletePlanConfig = deletePlanConfig;
        this.editPlanDateConfig = editPlanDateConfig;
        this.planInfoUpdateFailedToast = str3;
        this.planInfoUpdatedToast = str4;
    }

    public /* synthetic */ EditPage(String str, String str2, KindReminderToCancelEditing kindReminderToCancelEditing, EditPlanPageInfo editPlanPageInfo, DeletePlanConfig deletePlanConfig, EditPlanDateConfig editPlanDateConfig, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, kindReminderToCancelEditing, editPlanPageInfo, deletePlanConfig, editPlanDateConfig, (i & 64) != 0 ? "" : str3, (i & 128) != 0 ? "" : str4);
    }

    public static /* synthetic */ EditPage copy$default(EditPage editPage, String str, String str2, KindReminderToCancelEditing kindReminderToCancelEditing, EditPlanPageInfo editPlanPageInfo, DeletePlanConfig deletePlanConfig, EditPlanDateConfig editPlanDateConfig, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = editPage.saveFailedToast;
        }
        if ((i & 2) != 0) {
            str2 = editPage.successfullySavedToast;
        }
        if ((i & 4) != 0) {
            kindReminderToCancelEditing = editPage.kindReminderToCancelEditing;
        }
        if ((i & 8) != 0) {
            editPlanPageInfo = editPage.editPlanPageInfo;
        }
        if ((i & 16) != 0) {
            deletePlanConfig = editPage.deletePlanConfig;
        }
        if ((i & 32) != 0) {
            editPlanDateConfig = editPage.editPlanDateConfig;
        }
        if ((i & 64) != 0) {
            str3 = editPage.planInfoUpdateFailedToast;
        }
        if ((i & 128) != 0) {
            str4 = editPage.planInfoUpdatedToast;
        }
        String str5 = str3;
        String str6 = str4;
        DeletePlanConfig deletePlanConfig2 = deletePlanConfig;
        EditPlanDateConfig editPlanDateConfig2 = editPlanDateConfig;
        return editPage.copy(str, str2, kindReminderToCancelEditing, editPlanPageInfo, deletePlanConfig2, editPlanDateConfig2, str5, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSaveFailedToast() {
        return this.saveFailedToast;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSuccessfullySavedToast() {
        return this.successfullySavedToast;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final KindReminderToCancelEditing getKindReminderToCancelEditing() {
        return this.kindReminderToCancelEditing;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final EditPlanPageInfo getEditPlanPageInfo() {
        return this.editPlanPageInfo;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final DeletePlanConfig getDeletePlanConfig() {
        return this.deletePlanConfig;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final EditPlanDateConfig getEditPlanDateConfig() {
        return this.editPlanDateConfig;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPlanInfoUpdateFailedToast() {
        return this.planInfoUpdateFailedToast;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getPlanInfoUpdatedToast() {
        return this.planInfoUpdatedToast;
    }

    public final EditPage copy(String saveFailedToast, String successfullySavedToast, KindReminderToCancelEditing kindReminderToCancelEditing, EditPlanPageInfo editPlanPageInfo, DeletePlanConfig deletePlanConfig, EditPlanDateConfig editPlanDateConfig, String planInfoUpdateFailedToast, String planInfoUpdatedToast) {
        Intrinsics.checkNotNullParameter(kindReminderToCancelEditing, "kindReminderToCancelEditing");
        return new EditPage(saveFailedToast, successfullySavedToast, kindReminderToCancelEditing, editPlanPageInfo, deletePlanConfig, editPlanDateConfig, planInfoUpdateFailedToast, planInfoUpdatedToast);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EditPage)) {
            return false;
        }
        EditPage editPage = (EditPage) other;
        return Intrinsics.areEqual(this.saveFailedToast, editPage.saveFailedToast) && Intrinsics.areEqual(this.successfullySavedToast, editPage.successfullySavedToast) && Intrinsics.areEqual(this.kindReminderToCancelEditing, editPage.kindReminderToCancelEditing) && Intrinsics.areEqual(this.editPlanPageInfo, editPage.editPlanPageInfo) && Intrinsics.areEqual(this.deletePlanConfig, editPage.deletePlanConfig) && Intrinsics.areEqual(this.editPlanDateConfig, editPage.editPlanDateConfig) && Intrinsics.areEqual(this.planInfoUpdateFailedToast, editPage.planInfoUpdateFailedToast) && Intrinsics.areEqual(this.planInfoUpdatedToast, editPage.planInfoUpdatedToast);
    }

    public final DeletePlanConfig getDeletePlanConfig() {
        return this.deletePlanConfig;
    }

    public final EditPlanDateConfig getEditPlanDateConfig() {
        return this.editPlanDateConfig;
    }

    public final EditPlanPageInfo getEditPlanPageInfo() {
        return this.editPlanPageInfo;
    }

    public final KindReminderToCancelEditing getKindReminderToCancelEditing() {
        return this.kindReminderToCancelEditing;
    }

    public final String getPlanInfoUpdateFailedToast() {
        return this.planInfoUpdateFailedToast;
    }

    public final String getPlanInfoUpdatedToast() {
        return this.planInfoUpdatedToast;
    }

    public final String getSaveFailedToast() {
        return this.saveFailedToast;
    }

    public final String getSuccessfullySavedToast() {
        return this.successfullySavedToast;
    }

    public int hashCode() {
        String str = this.saveFailedToast;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.successfullySavedToast;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.kindReminderToCancelEditing.hashCode()) * 31;
        EditPlanPageInfo editPlanPageInfo = this.editPlanPageInfo;
        int iHashCode3 = (iHashCode2 + (editPlanPageInfo == null ? 0 : editPlanPageInfo.hashCode())) * 31;
        DeletePlanConfig deletePlanConfig = this.deletePlanConfig;
        int iHashCode4 = (iHashCode3 + (deletePlanConfig == null ? 0 : deletePlanConfig.hashCode())) * 31;
        EditPlanDateConfig editPlanDateConfig = this.editPlanDateConfig;
        int iHashCode5 = (iHashCode4 + (editPlanDateConfig == null ? 0 : editPlanDateConfig.hashCode())) * 31;
        String str3 = this.planInfoUpdateFailedToast;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.planInfoUpdatedToast;
        return iHashCode6 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "EditPage(saveFailedToast=" + this.saveFailedToast + ", successfullySavedToast=" + this.successfullySavedToast + ", kindReminderToCancelEditing=" + this.kindReminderToCancelEditing + ", editPlanPageInfo=" + this.editPlanPageInfo + ", deletePlanConfig=" + this.deletePlanConfig + ", editPlanDateConfig=" + this.editPlanDateConfig + ", planInfoUpdateFailedToast=" + this.planInfoUpdateFailedToast + ", planInfoUpdatedToast=" + this.planInfoUpdatedToast + ")";
    }
}
