package com.disney.wdpro.support.acp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b5\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0003HÆ\u0003J\u0081\u0001\u00107\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u0003HÆ\u0001J\u0013\u00108\u001a\u0002092\b\u0010:\u001a\u0004\u0018\u00010;HÖ\u0003J\t\u0010<\u001a\u00020=HÖ\u0001J\t\u0010>\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0012\"\u0004\b\u0018\u0010\u0014R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0012\"\u0004\b\u001a\u0010\u0014R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0012\"\u0004\b\u001c\u0010\u0014R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0012\"\u0004\b\u001e\u0010\u0014R\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0012\"\u0004\b \u0010\u0014R\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0012\"\u0004\b\"\u0010\u0014R\u001a\u0010\u000b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0012\"\u0004\b$\u0010\u0014R\u001a\u0010\f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0012\"\u0004\b&\u0010\u0014R\u001a\u0010\r\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0012\"\u0004\b(\u0010\u0014R\u001a\u0010\u000e\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0012\"\u0004\b*\u0010\u0014¨\u0006?"}, d2 = {"Lcom/disney/wdpro/support/acp/model/FinderReminderNotification;", "Ljava/io/Serializable;", "setReminderSuccessWithoutDSP", "", "setReminderSuccessWithDSP", "modifyReminderSuccess", "showTimeWillStart", "showTimeExpired", "setReminderFailed", "reminderCanceled", "reminderMessageWithoutDSP", "reminderMessageWithDSP", "reminderCanceledTitle", "reminderMessageWithoutDSPTitle", "reminderMessageWithDSPTitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getSetReminderSuccessWithoutDSP", "()Ljava/lang/String;", "setSetReminderSuccessWithoutDSP", "(Ljava/lang/String;)V", "getSetReminderSuccessWithDSP", "setSetReminderSuccessWithDSP", "getModifyReminderSuccess", "setModifyReminderSuccess", "getShowTimeWillStart", "setShowTimeWillStart", "getShowTimeExpired", "setShowTimeExpired", "getSetReminderFailed", "setSetReminderFailed", "getReminderCanceled", "setReminderCanceled", "getReminderMessageWithoutDSP", "setReminderMessageWithoutDSP", "getReminderMessageWithDSP", "setReminderMessageWithDSP", "getReminderCanceledTitle", "setReminderCanceledTitle", "getReminderMessageWithoutDSPTitle", "setReminderMessageWithoutDSPTitle", "getReminderMessageWithDSPTitle", "setReminderMessageWithDSPTitle", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FinderReminderNotification implements Serializable {
    private String modifyReminderSuccess;
    private String reminderCanceled;
    private String reminderCanceledTitle;
    private String reminderMessageWithDSP;
    private String reminderMessageWithDSPTitle;
    private String reminderMessageWithoutDSP;
    private String reminderMessageWithoutDSPTitle;
    private String setReminderFailed;
    private String setReminderSuccessWithDSP;
    private String setReminderSuccessWithoutDSP;
    private String showTimeExpired;
    private String showTimeWillStart;

    public FinderReminderNotification(String setReminderSuccessWithoutDSP, String setReminderSuccessWithDSP, String modifyReminderSuccess, String showTimeWillStart, String showTimeExpired, String setReminderFailed, String reminderCanceled, String reminderMessageWithoutDSP, String reminderMessageWithDSP, String reminderCanceledTitle, String reminderMessageWithoutDSPTitle, String reminderMessageWithDSPTitle) {
        Intrinsics.checkNotNullParameter(setReminderSuccessWithoutDSP, "setReminderSuccessWithoutDSP");
        Intrinsics.checkNotNullParameter(setReminderSuccessWithDSP, "setReminderSuccessWithDSP");
        Intrinsics.checkNotNullParameter(modifyReminderSuccess, "modifyReminderSuccess");
        Intrinsics.checkNotNullParameter(showTimeWillStart, "showTimeWillStart");
        Intrinsics.checkNotNullParameter(showTimeExpired, "showTimeExpired");
        Intrinsics.checkNotNullParameter(setReminderFailed, "setReminderFailed");
        Intrinsics.checkNotNullParameter(reminderCanceled, "reminderCanceled");
        Intrinsics.checkNotNullParameter(reminderMessageWithoutDSP, "reminderMessageWithoutDSP");
        Intrinsics.checkNotNullParameter(reminderMessageWithDSP, "reminderMessageWithDSP");
        Intrinsics.checkNotNullParameter(reminderCanceledTitle, "reminderCanceledTitle");
        Intrinsics.checkNotNullParameter(reminderMessageWithoutDSPTitle, "reminderMessageWithoutDSPTitle");
        Intrinsics.checkNotNullParameter(reminderMessageWithDSPTitle, "reminderMessageWithDSPTitle");
        this.setReminderSuccessWithoutDSP = setReminderSuccessWithoutDSP;
        this.setReminderSuccessWithDSP = setReminderSuccessWithDSP;
        this.modifyReminderSuccess = modifyReminderSuccess;
        this.showTimeWillStart = showTimeWillStart;
        this.showTimeExpired = showTimeExpired;
        this.setReminderFailed = setReminderFailed;
        this.reminderCanceled = reminderCanceled;
        this.reminderMessageWithoutDSP = reminderMessageWithoutDSP;
        this.reminderMessageWithDSP = reminderMessageWithDSP;
        this.reminderCanceledTitle = reminderCanceledTitle;
        this.reminderMessageWithoutDSPTitle = reminderMessageWithoutDSPTitle;
        this.reminderMessageWithDSPTitle = reminderMessageWithDSPTitle;
    }

    public static /* synthetic */ FinderReminderNotification copy$default(FinderReminderNotification finderReminderNotification, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, int i, Object obj) {
        if ((i & 1) != 0) {
            str = finderReminderNotification.setReminderSuccessWithoutDSP;
        }
        if ((i & 2) != 0) {
            str2 = finderReminderNotification.setReminderSuccessWithDSP;
        }
        if ((i & 4) != 0) {
            str3 = finderReminderNotification.modifyReminderSuccess;
        }
        if ((i & 8) != 0) {
            str4 = finderReminderNotification.showTimeWillStart;
        }
        if ((i & 16) != 0) {
            str5 = finderReminderNotification.showTimeExpired;
        }
        if ((i & 32) != 0) {
            str6 = finderReminderNotification.setReminderFailed;
        }
        if ((i & 64) != 0) {
            str7 = finderReminderNotification.reminderCanceled;
        }
        if ((i & 128) != 0) {
            str8 = finderReminderNotification.reminderMessageWithoutDSP;
        }
        if ((i & 256) != 0) {
            str9 = finderReminderNotification.reminderMessageWithDSP;
        }
        if ((i & 512) != 0) {
            str10 = finderReminderNotification.reminderCanceledTitle;
        }
        if ((i & 1024) != 0) {
            str11 = finderReminderNotification.reminderMessageWithoutDSPTitle;
        }
        if ((i & 2048) != 0) {
            str12 = finderReminderNotification.reminderMessageWithDSPTitle;
        }
        String str13 = str11;
        String str14 = str12;
        String str15 = str9;
        String str16 = str10;
        String str17 = str7;
        String str18 = str8;
        String str19 = str5;
        String str20 = str6;
        return finderReminderNotification.copy(str, str2, str3, str4, str19, str20, str17, str18, str15, str16, str13, str14);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSetReminderSuccessWithoutDSP() {
        return this.setReminderSuccessWithoutDSP;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getReminderCanceledTitle() {
        return this.reminderCanceledTitle;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getReminderMessageWithoutDSPTitle() {
        return this.reminderMessageWithoutDSPTitle;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getReminderMessageWithDSPTitle() {
        return this.reminderMessageWithDSPTitle;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSetReminderSuccessWithDSP() {
        return this.setReminderSuccessWithDSP;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getModifyReminderSuccess() {
        return this.modifyReminderSuccess;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getShowTimeWillStart() {
        return this.showTimeWillStart;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getShowTimeExpired() {
        return this.showTimeExpired;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSetReminderFailed() {
        return this.setReminderFailed;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getReminderCanceled() {
        return this.reminderCanceled;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getReminderMessageWithoutDSP() {
        return this.reminderMessageWithoutDSP;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getReminderMessageWithDSP() {
        return this.reminderMessageWithDSP;
    }

    public final FinderReminderNotification copy(String setReminderSuccessWithoutDSP, String setReminderSuccessWithDSP, String modifyReminderSuccess, String showTimeWillStart, String showTimeExpired, String setReminderFailed, String reminderCanceled, String reminderMessageWithoutDSP, String reminderMessageWithDSP, String reminderCanceledTitle, String reminderMessageWithoutDSPTitle, String reminderMessageWithDSPTitle) {
        Intrinsics.checkNotNullParameter(setReminderSuccessWithoutDSP, "setReminderSuccessWithoutDSP");
        Intrinsics.checkNotNullParameter(setReminderSuccessWithDSP, "setReminderSuccessWithDSP");
        Intrinsics.checkNotNullParameter(modifyReminderSuccess, "modifyReminderSuccess");
        Intrinsics.checkNotNullParameter(showTimeWillStart, "showTimeWillStart");
        Intrinsics.checkNotNullParameter(showTimeExpired, "showTimeExpired");
        Intrinsics.checkNotNullParameter(setReminderFailed, "setReminderFailed");
        Intrinsics.checkNotNullParameter(reminderCanceled, "reminderCanceled");
        Intrinsics.checkNotNullParameter(reminderMessageWithoutDSP, "reminderMessageWithoutDSP");
        Intrinsics.checkNotNullParameter(reminderMessageWithDSP, "reminderMessageWithDSP");
        Intrinsics.checkNotNullParameter(reminderCanceledTitle, "reminderCanceledTitle");
        Intrinsics.checkNotNullParameter(reminderMessageWithoutDSPTitle, "reminderMessageWithoutDSPTitle");
        Intrinsics.checkNotNullParameter(reminderMessageWithDSPTitle, "reminderMessageWithDSPTitle");
        return new FinderReminderNotification(setReminderSuccessWithoutDSP, setReminderSuccessWithDSP, modifyReminderSuccess, showTimeWillStart, showTimeExpired, setReminderFailed, reminderCanceled, reminderMessageWithoutDSP, reminderMessageWithDSP, reminderCanceledTitle, reminderMessageWithoutDSPTitle, reminderMessageWithDSPTitle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FinderReminderNotification)) {
            return false;
        }
        FinderReminderNotification finderReminderNotification = (FinderReminderNotification) other;
        return Intrinsics.areEqual(this.setReminderSuccessWithoutDSP, finderReminderNotification.setReminderSuccessWithoutDSP) && Intrinsics.areEqual(this.setReminderSuccessWithDSP, finderReminderNotification.setReminderSuccessWithDSP) && Intrinsics.areEqual(this.modifyReminderSuccess, finderReminderNotification.modifyReminderSuccess) && Intrinsics.areEqual(this.showTimeWillStart, finderReminderNotification.showTimeWillStart) && Intrinsics.areEqual(this.showTimeExpired, finderReminderNotification.showTimeExpired) && Intrinsics.areEqual(this.setReminderFailed, finderReminderNotification.setReminderFailed) && Intrinsics.areEqual(this.reminderCanceled, finderReminderNotification.reminderCanceled) && Intrinsics.areEqual(this.reminderMessageWithoutDSP, finderReminderNotification.reminderMessageWithoutDSP) && Intrinsics.areEqual(this.reminderMessageWithDSP, finderReminderNotification.reminderMessageWithDSP) && Intrinsics.areEqual(this.reminderCanceledTitle, finderReminderNotification.reminderCanceledTitle) && Intrinsics.areEqual(this.reminderMessageWithoutDSPTitle, finderReminderNotification.reminderMessageWithoutDSPTitle) && Intrinsics.areEqual(this.reminderMessageWithDSPTitle, finderReminderNotification.reminderMessageWithDSPTitle);
    }

    public final String getModifyReminderSuccess() {
        return this.modifyReminderSuccess;
    }

    public final String getReminderCanceled() {
        return this.reminderCanceled;
    }

    public final String getReminderCanceledTitle() {
        return this.reminderCanceledTitle;
    }

    public final String getReminderMessageWithDSP() {
        return this.reminderMessageWithDSP;
    }

    public final String getReminderMessageWithDSPTitle() {
        return this.reminderMessageWithDSPTitle;
    }

    public final String getReminderMessageWithoutDSP() {
        return this.reminderMessageWithoutDSP;
    }

    public final String getReminderMessageWithoutDSPTitle() {
        return this.reminderMessageWithoutDSPTitle;
    }

    public final String getSetReminderFailed() {
        return this.setReminderFailed;
    }

    public final String getSetReminderSuccessWithDSP() {
        return this.setReminderSuccessWithDSP;
    }

    public final String getSetReminderSuccessWithoutDSP() {
        return this.setReminderSuccessWithoutDSP;
    }

    public final String getShowTimeExpired() {
        return this.showTimeExpired;
    }

    public final String getShowTimeWillStart() {
        return this.showTimeWillStart;
    }

    public int hashCode() {
        return (((((((((((((((((((((this.setReminderSuccessWithoutDSP.hashCode() * 31) + this.setReminderSuccessWithDSP.hashCode()) * 31) + this.modifyReminderSuccess.hashCode()) * 31) + this.showTimeWillStart.hashCode()) * 31) + this.showTimeExpired.hashCode()) * 31) + this.setReminderFailed.hashCode()) * 31) + this.reminderCanceled.hashCode()) * 31) + this.reminderMessageWithoutDSP.hashCode()) * 31) + this.reminderMessageWithDSP.hashCode()) * 31) + this.reminderCanceledTitle.hashCode()) * 31) + this.reminderMessageWithoutDSPTitle.hashCode()) * 31) + this.reminderMessageWithDSPTitle.hashCode();
    }

    public final void setModifyReminderSuccess(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.modifyReminderSuccess = str;
    }

    public final void setReminderCanceled(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.reminderCanceled = str;
    }

    public final void setReminderCanceledTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.reminderCanceledTitle = str;
    }

    public final void setReminderMessageWithDSP(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.reminderMessageWithDSP = str;
    }

    public final void setReminderMessageWithDSPTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.reminderMessageWithDSPTitle = str;
    }

    public final void setReminderMessageWithoutDSP(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.reminderMessageWithoutDSP = str;
    }

    public final void setReminderMessageWithoutDSPTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.reminderMessageWithoutDSPTitle = str;
    }

    public final void setSetReminderFailed(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.setReminderFailed = str;
    }

    public final void setSetReminderSuccessWithDSP(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.setReminderSuccessWithDSP = str;
    }

    public final void setSetReminderSuccessWithoutDSP(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.setReminderSuccessWithoutDSP = str;
    }

    public final void setShowTimeExpired(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.showTimeExpired = str;
    }

    public final void setShowTimeWillStart(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.showTimeWillStart = str;
    }

    public String toString() {
        return "FinderReminderNotification(setReminderSuccessWithoutDSP=" + this.setReminderSuccessWithoutDSP + ", setReminderSuccessWithDSP=" + this.setReminderSuccessWithDSP + ", modifyReminderSuccess=" + this.modifyReminderSuccess + ", showTimeWillStart=" + this.showTimeWillStart + ", showTimeExpired=" + this.showTimeExpired + ", setReminderFailed=" + this.setReminderFailed + ", reminderCanceled=" + this.reminderCanceled + ", reminderMessageWithoutDSP=" + this.reminderMessageWithoutDSP + ", reminderMessageWithDSP=" + this.reminderMessageWithDSP + ", reminderCanceledTitle=" + this.reminderCanceledTitle + ", reminderMessageWithoutDSPTitle=" + this.reminderMessageWithoutDSPTitle + ", reminderMessageWithDSPTitle=" + this.reminderMessageWithDSPTitle + ")";
    }
}
