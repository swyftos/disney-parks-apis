package com.disney.wdpro.support.acp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003JC\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/support/acp/model/MyPlanTemplateConfiguration;", "Ljava/io/Serializable;", "addTemplateBtnText", "", "copyTemplateFailedToast", "oneDayPlanMergedSuccessfullyToast", "addLimitToast", "copiedTwoDayPlanTemplateReminder", "Lcom/disney/wdpro/support/acp/model/CopiedTwoDayPlanTemplateReminder;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/acp/model/CopiedTwoDayPlanTemplateReminder;)V", "getAddTemplateBtnText", "()Ljava/lang/String;", "getCopyTemplateFailedToast", "getOneDayPlanMergedSuccessfullyToast", "getAddLimitToast", "getCopiedTwoDayPlanTemplateReminder", "()Lcom/disney/wdpro/support/acp/model/CopiedTwoDayPlanTemplateReminder;", "component1", "component2", "component3", "component4", "component5", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class MyPlanTemplateConfiguration implements Serializable {
    private final String addLimitToast;
    private final String addTemplateBtnText;
    private final CopiedTwoDayPlanTemplateReminder copiedTwoDayPlanTemplateReminder;
    private final String copyTemplateFailedToast;
    private final String oneDayPlanMergedSuccessfullyToast;

    public MyPlanTemplateConfiguration(String str, String str2, String str3, String str4, CopiedTwoDayPlanTemplateReminder copiedTwoDayPlanTemplateReminder) {
        Intrinsics.checkNotNullParameter(copiedTwoDayPlanTemplateReminder, "copiedTwoDayPlanTemplateReminder");
        this.addTemplateBtnText = str;
        this.copyTemplateFailedToast = str2;
        this.oneDayPlanMergedSuccessfullyToast = str3;
        this.addLimitToast = str4;
        this.copiedTwoDayPlanTemplateReminder = copiedTwoDayPlanTemplateReminder;
    }

    public /* synthetic */ MyPlanTemplateConfiguration(String str, String str2, String str3, String str4, CopiedTwoDayPlanTemplateReminder copiedTwoDayPlanTemplateReminder, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, copiedTwoDayPlanTemplateReminder);
    }

    public static /* synthetic */ MyPlanTemplateConfiguration copy$default(MyPlanTemplateConfiguration myPlanTemplateConfiguration, String str, String str2, String str3, String str4, CopiedTwoDayPlanTemplateReminder copiedTwoDayPlanTemplateReminder, int i, Object obj) {
        if ((i & 1) != 0) {
            str = myPlanTemplateConfiguration.addTemplateBtnText;
        }
        if ((i & 2) != 0) {
            str2 = myPlanTemplateConfiguration.copyTemplateFailedToast;
        }
        if ((i & 4) != 0) {
            str3 = myPlanTemplateConfiguration.oneDayPlanMergedSuccessfullyToast;
        }
        if ((i & 8) != 0) {
            str4 = myPlanTemplateConfiguration.addLimitToast;
        }
        if ((i & 16) != 0) {
            copiedTwoDayPlanTemplateReminder = myPlanTemplateConfiguration.copiedTwoDayPlanTemplateReminder;
        }
        CopiedTwoDayPlanTemplateReminder copiedTwoDayPlanTemplateReminder2 = copiedTwoDayPlanTemplateReminder;
        String str5 = str3;
        return myPlanTemplateConfiguration.copy(str, str2, str5, str4, copiedTwoDayPlanTemplateReminder2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAddTemplateBtnText() {
        return this.addTemplateBtnText;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCopyTemplateFailedToast() {
        return this.copyTemplateFailedToast;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOneDayPlanMergedSuccessfullyToast() {
        return this.oneDayPlanMergedSuccessfullyToast;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAddLimitToast() {
        return this.addLimitToast;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final CopiedTwoDayPlanTemplateReminder getCopiedTwoDayPlanTemplateReminder() {
        return this.copiedTwoDayPlanTemplateReminder;
    }

    public final MyPlanTemplateConfiguration copy(String addTemplateBtnText, String copyTemplateFailedToast, String oneDayPlanMergedSuccessfullyToast, String addLimitToast, CopiedTwoDayPlanTemplateReminder copiedTwoDayPlanTemplateReminder) {
        Intrinsics.checkNotNullParameter(copiedTwoDayPlanTemplateReminder, "copiedTwoDayPlanTemplateReminder");
        return new MyPlanTemplateConfiguration(addTemplateBtnText, copyTemplateFailedToast, oneDayPlanMergedSuccessfullyToast, addLimitToast, copiedTwoDayPlanTemplateReminder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MyPlanTemplateConfiguration)) {
            return false;
        }
        MyPlanTemplateConfiguration myPlanTemplateConfiguration = (MyPlanTemplateConfiguration) other;
        return Intrinsics.areEqual(this.addTemplateBtnText, myPlanTemplateConfiguration.addTemplateBtnText) && Intrinsics.areEqual(this.copyTemplateFailedToast, myPlanTemplateConfiguration.copyTemplateFailedToast) && Intrinsics.areEqual(this.oneDayPlanMergedSuccessfullyToast, myPlanTemplateConfiguration.oneDayPlanMergedSuccessfullyToast) && Intrinsics.areEqual(this.addLimitToast, myPlanTemplateConfiguration.addLimitToast) && Intrinsics.areEqual(this.copiedTwoDayPlanTemplateReminder, myPlanTemplateConfiguration.copiedTwoDayPlanTemplateReminder);
    }

    public final String getAddLimitToast() {
        return this.addLimitToast;
    }

    public final String getAddTemplateBtnText() {
        return this.addTemplateBtnText;
    }

    public final CopiedTwoDayPlanTemplateReminder getCopiedTwoDayPlanTemplateReminder() {
        return this.copiedTwoDayPlanTemplateReminder;
    }

    public final String getCopyTemplateFailedToast() {
        return this.copyTemplateFailedToast;
    }

    public final String getOneDayPlanMergedSuccessfullyToast() {
        return this.oneDayPlanMergedSuccessfullyToast;
    }

    public int hashCode() {
        String str = this.addTemplateBtnText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.copyTemplateFailedToast;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.oneDayPlanMergedSuccessfullyToast;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.addLimitToast;
        return ((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.copiedTwoDayPlanTemplateReminder.hashCode();
    }

    public String toString() {
        return "MyPlanTemplateConfiguration(addTemplateBtnText=" + this.addTemplateBtnText + ", copyTemplateFailedToast=" + this.copyTemplateFailedToast + ", oneDayPlanMergedSuccessfullyToast=" + this.oneDayPlanMergedSuccessfullyToast + ", addLimitToast=" + this.addLimitToast + ", copiedTwoDayPlanTemplateReminder=" + this.copiedTwoDayPlanTemplateReminder + ")";
    }
}
