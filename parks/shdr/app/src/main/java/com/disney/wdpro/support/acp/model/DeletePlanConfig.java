package com.disney.wdpro.support.acp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bs\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003Ju\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000f¨\u0006)"}, d2 = {"Lcom/disney/wdpro/support/acp/model/DeletePlanConfig;", "Ljava/io/Serializable;", "deletePlanFailToast", "", "deleteEndPlanDialogMsg", "deletePlanDialogWarmTipsDescription", "deletePlanDialogWarmTipsTitle", "deletePlanDialogDescription", "deletePlanDialogTitle", "deleteEndPlanDialogButtonText", "deletePlanSuccess", "deleteEndPlanTitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDeletePlanFailToast", "()Ljava/lang/String;", "getDeleteEndPlanDialogMsg", "getDeletePlanDialogWarmTipsDescription", "getDeletePlanDialogWarmTipsTitle", "getDeletePlanDialogDescription", "getDeletePlanDialogTitle", "getDeleteEndPlanDialogButtonText", "getDeletePlanSuccess", "getDeleteEndPlanTitle", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DeletePlanConfig implements Serializable {
    private final String deleteEndPlanDialogButtonText;
    private final String deleteEndPlanDialogMsg;
    private final String deleteEndPlanTitle;
    private final String deletePlanDialogDescription;
    private final String deletePlanDialogTitle;
    private final String deletePlanDialogWarmTipsDescription;
    private final String deletePlanDialogWarmTipsTitle;
    private final String deletePlanFailToast;
    private final String deletePlanSuccess;

    public DeletePlanConfig() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    public DeletePlanConfig(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        this.deletePlanFailToast = str;
        this.deleteEndPlanDialogMsg = str2;
        this.deletePlanDialogWarmTipsDescription = str3;
        this.deletePlanDialogWarmTipsTitle = str4;
        this.deletePlanDialogDescription = str5;
        this.deletePlanDialogTitle = str6;
        this.deleteEndPlanDialogButtonText = str7;
        this.deletePlanSuccess = str8;
        this.deleteEndPlanTitle = str9;
    }

    public /* synthetic */ DeletePlanConfig(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "" : str5, (i & 32) != 0 ? "" : str6, (i & 64) != 0 ? "" : str7, (i & 128) != 0 ? "" : str8, (i & 256) != 0 ? "" : str9);
    }

    public static /* synthetic */ DeletePlanConfig copy$default(DeletePlanConfig deletePlanConfig, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i, Object obj) {
        if ((i & 1) != 0) {
            str = deletePlanConfig.deletePlanFailToast;
        }
        if ((i & 2) != 0) {
            str2 = deletePlanConfig.deleteEndPlanDialogMsg;
        }
        if ((i & 4) != 0) {
            str3 = deletePlanConfig.deletePlanDialogWarmTipsDescription;
        }
        if ((i & 8) != 0) {
            str4 = deletePlanConfig.deletePlanDialogWarmTipsTitle;
        }
        if ((i & 16) != 0) {
            str5 = deletePlanConfig.deletePlanDialogDescription;
        }
        if ((i & 32) != 0) {
            str6 = deletePlanConfig.deletePlanDialogTitle;
        }
        if ((i & 64) != 0) {
            str7 = deletePlanConfig.deleteEndPlanDialogButtonText;
        }
        if ((i & 128) != 0) {
            str8 = deletePlanConfig.deletePlanSuccess;
        }
        if ((i & 256) != 0) {
            str9 = deletePlanConfig.deleteEndPlanTitle;
        }
        String str10 = str8;
        String str11 = str9;
        String str12 = str6;
        String str13 = str7;
        String str14 = str5;
        String str15 = str3;
        return deletePlanConfig.copy(str, str2, str15, str4, str14, str12, str13, str10, str11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDeletePlanFailToast() {
        return this.deletePlanFailToast;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDeleteEndPlanDialogMsg() {
        return this.deleteEndPlanDialogMsg;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDeletePlanDialogWarmTipsDescription() {
        return this.deletePlanDialogWarmTipsDescription;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDeletePlanDialogWarmTipsTitle() {
        return this.deletePlanDialogWarmTipsTitle;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDeletePlanDialogDescription() {
        return this.deletePlanDialogDescription;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDeletePlanDialogTitle() {
        return this.deletePlanDialogTitle;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDeleteEndPlanDialogButtonText() {
        return this.deleteEndPlanDialogButtonText;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getDeletePlanSuccess() {
        return this.deletePlanSuccess;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getDeleteEndPlanTitle() {
        return this.deleteEndPlanTitle;
    }

    public final DeletePlanConfig copy(String deletePlanFailToast, String deleteEndPlanDialogMsg, String deletePlanDialogWarmTipsDescription, String deletePlanDialogWarmTipsTitle, String deletePlanDialogDescription, String deletePlanDialogTitle, String deleteEndPlanDialogButtonText, String deletePlanSuccess, String deleteEndPlanTitle) {
        return new DeletePlanConfig(deletePlanFailToast, deleteEndPlanDialogMsg, deletePlanDialogWarmTipsDescription, deletePlanDialogWarmTipsTitle, deletePlanDialogDescription, deletePlanDialogTitle, deleteEndPlanDialogButtonText, deletePlanSuccess, deleteEndPlanTitle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeletePlanConfig)) {
            return false;
        }
        DeletePlanConfig deletePlanConfig = (DeletePlanConfig) other;
        return Intrinsics.areEqual(this.deletePlanFailToast, deletePlanConfig.deletePlanFailToast) && Intrinsics.areEqual(this.deleteEndPlanDialogMsg, deletePlanConfig.deleteEndPlanDialogMsg) && Intrinsics.areEqual(this.deletePlanDialogWarmTipsDescription, deletePlanConfig.deletePlanDialogWarmTipsDescription) && Intrinsics.areEqual(this.deletePlanDialogWarmTipsTitle, deletePlanConfig.deletePlanDialogWarmTipsTitle) && Intrinsics.areEqual(this.deletePlanDialogDescription, deletePlanConfig.deletePlanDialogDescription) && Intrinsics.areEqual(this.deletePlanDialogTitle, deletePlanConfig.deletePlanDialogTitle) && Intrinsics.areEqual(this.deleteEndPlanDialogButtonText, deletePlanConfig.deleteEndPlanDialogButtonText) && Intrinsics.areEqual(this.deletePlanSuccess, deletePlanConfig.deletePlanSuccess) && Intrinsics.areEqual(this.deleteEndPlanTitle, deletePlanConfig.deleteEndPlanTitle);
    }

    public final String getDeleteEndPlanDialogButtonText() {
        return this.deleteEndPlanDialogButtonText;
    }

    public final String getDeleteEndPlanDialogMsg() {
        return this.deleteEndPlanDialogMsg;
    }

    public final String getDeleteEndPlanTitle() {
        return this.deleteEndPlanTitle;
    }

    public final String getDeletePlanDialogDescription() {
        return this.deletePlanDialogDescription;
    }

    public final String getDeletePlanDialogTitle() {
        return this.deletePlanDialogTitle;
    }

    public final String getDeletePlanDialogWarmTipsDescription() {
        return this.deletePlanDialogWarmTipsDescription;
    }

    public final String getDeletePlanDialogWarmTipsTitle() {
        return this.deletePlanDialogWarmTipsTitle;
    }

    public final String getDeletePlanFailToast() {
        return this.deletePlanFailToast;
    }

    public final String getDeletePlanSuccess() {
        return this.deletePlanSuccess;
    }

    public int hashCode() {
        String str = this.deletePlanFailToast;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.deleteEndPlanDialogMsg;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.deletePlanDialogWarmTipsDescription;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.deletePlanDialogWarmTipsTitle;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.deletePlanDialogDescription;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.deletePlanDialogTitle;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.deleteEndPlanDialogButtonText;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.deletePlanSuccess;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.deleteEndPlanTitle;
        return iHashCode8 + (str9 != null ? str9.hashCode() : 0);
    }

    public String toString() {
        return "DeletePlanConfig(deletePlanFailToast=" + this.deletePlanFailToast + ", deleteEndPlanDialogMsg=" + this.deleteEndPlanDialogMsg + ", deletePlanDialogWarmTipsDescription=" + this.deletePlanDialogWarmTipsDescription + ", deletePlanDialogWarmTipsTitle=" + this.deletePlanDialogWarmTipsTitle + ", deletePlanDialogDescription=" + this.deletePlanDialogDescription + ", deletePlanDialogTitle=" + this.deletePlanDialogTitle + ", deleteEndPlanDialogButtonText=" + this.deleteEndPlanDialogButtonText + ", deletePlanSuccess=" + this.deletePlanSuccess + ", deleteEndPlanTitle=" + this.deleteEndPlanTitle + ")";
    }
}
