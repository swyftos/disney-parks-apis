package com.disney.wdpro.support.acp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003J9\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/support/acp/model/EditPlanDateConfig;", "Ljava/io/Serializable;", "cannotEditDialogWarmTipsContent", "", "cannotEditDialogWarmTipsTitle", "maximumLimitErrorToast", "warmTipsForAlreadyHavePlan", "Lcom/disney/wdpro/support/acp/model/WarmTipsForAlreadyHavePlan;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/acp/model/WarmTipsForAlreadyHavePlan;)V", "getCannotEditDialogWarmTipsContent", "()Ljava/lang/String;", "getCannotEditDialogWarmTipsTitle", "getMaximumLimitErrorToast", "getWarmTipsForAlreadyHavePlan", "()Lcom/disney/wdpro/support/acp/model/WarmTipsForAlreadyHavePlan;", "component1", "component2", "component3", "component4", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class EditPlanDateConfig implements Serializable {
    private final String cannotEditDialogWarmTipsContent;
    private final String cannotEditDialogWarmTipsTitle;
    private final String maximumLimitErrorToast;
    private final WarmTipsForAlreadyHavePlan warmTipsForAlreadyHavePlan;

    public EditPlanDateConfig(String str, String str2, String str3, WarmTipsForAlreadyHavePlan warmTipsForAlreadyHavePlan) {
        this.cannotEditDialogWarmTipsContent = str;
        this.cannotEditDialogWarmTipsTitle = str2;
        this.maximumLimitErrorToast = str3;
        this.warmTipsForAlreadyHavePlan = warmTipsForAlreadyHavePlan;
    }

    public /* synthetic */ EditPlanDateConfig(String str, String str2, String str3, WarmTipsForAlreadyHavePlan warmTipsForAlreadyHavePlan, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, warmTipsForAlreadyHavePlan);
    }

    public static /* synthetic */ EditPlanDateConfig copy$default(EditPlanDateConfig editPlanDateConfig, String str, String str2, String str3, WarmTipsForAlreadyHavePlan warmTipsForAlreadyHavePlan, int i, Object obj) {
        if ((i & 1) != 0) {
            str = editPlanDateConfig.cannotEditDialogWarmTipsContent;
        }
        if ((i & 2) != 0) {
            str2 = editPlanDateConfig.cannotEditDialogWarmTipsTitle;
        }
        if ((i & 4) != 0) {
            str3 = editPlanDateConfig.maximumLimitErrorToast;
        }
        if ((i & 8) != 0) {
            warmTipsForAlreadyHavePlan = editPlanDateConfig.warmTipsForAlreadyHavePlan;
        }
        return editPlanDateConfig.copy(str, str2, str3, warmTipsForAlreadyHavePlan);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCannotEditDialogWarmTipsContent() {
        return this.cannotEditDialogWarmTipsContent;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCannotEditDialogWarmTipsTitle() {
        return this.cannotEditDialogWarmTipsTitle;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMaximumLimitErrorToast() {
        return this.maximumLimitErrorToast;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final WarmTipsForAlreadyHavePlan getWarmTipsForAlreadyHavePlan() {
        return this.warmTipsForAlreadyHavePlan;
    }

    public final EditPlanDateConfig copy(String cannotEditDialogWarmTipsContent, String cannotEditDialogWarmTipsTitle, String maximumLimitErrorToast, WarmTipsForAlreadyHavePlan warmTipsForAlreadyHavePlan) {
        return new EditPlanDateConfig(cannotEditDialogWarmTipsContent, cannotEditDialogWarmTipsTitle, maximumLimitErrorToast, warmTipsForAlreadyHavePlan);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EditPlanDateConfig)) {
            return false;
        }
        EditPlanDateConfig editPlanDateConfig = (EditPlanDateConfig) other;
        return Intrinsics.areEqual(this.cannotEditDialogWarmTipsContent, editPlanDateConfig.cannotEditDialogWarmTipsContent) && Intrinsics.areEqual(this.cannotEditDialogWarmTipsTitle, editPlanDateConfig.cannotEditDialogWarmTipsTitle) && Intrinsics.areEqual(this.maximumLimitErrorToast, editPlanDateConfig.maximumLimitErrorToast) && Intrinsics.areEqual(this.warmTipsForAlreadyHavePlan, editPlanDateConfig.warmTipsForAlreadyHavePlan);
    }

    public final String getCannotEditDialogWarmTipsContent() {
        return this.cannotEditDialogWarmTipsContent;
    }

    public final String getCannotEditDialogWarmTipsTitle() {
        return this.cannotEditDialogWarmTipsTitle;
    }

    public final String getMaximumLimitErrorToast() {
        return this.maximumLimitErrorToast;
    }

    public final WarmTipsForAlreadyHavePlan getWarmTipsForAlreadyHavePlan() {
        return this.warmTipsForAlreadyHavePlan;
    }

    public int hashCode() {
        String str = this.cannotEditDialogWarmTipsContent;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.cannotEditDialogWarmTipsTitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.maximumLimitErrorToast;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        WarmTipsForAlreadyHavePlan warmTipsForAlreadyHavePlan = this.warmTipsForAlreadyHavePlan;
        return iHashCode3 + (warmTipsForAlreadyHavePlan != null ? warmTipsForAlreadyHavePlan.hashCode() : 0);
    }

    public String toString() {
        return "EditPlanDateConfig(cannotEditDialogWarmTipsContent=" + this.cannotEditDialogWarmTipsContent + ", cannotEditDialogWarmTipsTitle=" + this.cannotEditDialogWarmTipsTitle + ", maximumLimitErrorToast=" + this.maximumLimitErrorToast + ", warmTipsForAlreadyHavePlan=" + this.warmTipsForAlreadyHavePlan + ")";
    }
}
