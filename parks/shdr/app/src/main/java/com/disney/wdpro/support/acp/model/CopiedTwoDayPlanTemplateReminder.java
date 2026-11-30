package com.disney.wdpro.support.acp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/support/acp/model/CopiedTwoDayPlanTemplateReminder;", "Ljava/io/Serializable;", "confirm", "", "title", "message", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getConfirm", "()Ljava/lang/String;", "getTitle", "getMessage", "component1", "component2", "component3", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CopiedTwoDayPlanTemplateReminder implements Serializable {
    private final String confirm;
    private final String message;
    private final String title;

    public CopiedTwoDayPlanTemplateReminder() {
        this(null, null, null, 7, null);
    }

    public CopiedTwoDayPlanTemplateReminder(String str, String str2, String str3) {
        this.confirm = str;
        this.title = str2;
        this.message = str3;
    }

    public /* synthetic */ CopiedTwoDayPlanTemplateReminder(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3);
    }

    public static /* synthetic */ CopiedTwoDayPlanTemplateReminder copy$default(CopiedTwoDayPlanTemplateReminder copiedTwoDayPlanTemplateReminder, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = copiedTwoDayPlanTemplateReminder.confirm;
        }
        if ((i & 2) != 0) {
            str2 = copiedTwoDayPlanTemplateReminder.title;
        }
        if ((i & 4) != 0) {
            str3 = copiedTwoDayPlanTemplateReminder.message;
        }
        return copiedTwoDayPlanTemplateReminder.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getConfirm() {
        return this.confirm;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    public final CopiedTwoDayPlanTemplateReminder copy(String confirm, String title, String message) {
        return new CopiedTwoDayPlanTemplateReminder(confirm, title, message);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CopiedTwoDayPlanTemplateReminder)) {
            return false;
        }
        CopiedTwoDayPlanTemplateReminder copiedTwoDayPlanTemplateReminder = (CopiedTwoDayPlanTemplateReminder) other;
        return Intrinsics.areEqual(this.confirm, copiedTwoDayPlanTemplateReminder.confirm) && Intrinsics.areEqual(this.title, copiedTwoDayPlanTemplateReminder.title) && Intrinsics.areEqual(this.message, copiedTwoDayPlanTemplateReminder.message);
    }

    public final String getConfirm() {
        return this.confirm;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.confirm;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.message;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "CopiedTwoDayPlanTemplateReminder(confirm=" + this.confirm + ", title=" + this.title + ", message=" + this.message + ")";
    }
}
