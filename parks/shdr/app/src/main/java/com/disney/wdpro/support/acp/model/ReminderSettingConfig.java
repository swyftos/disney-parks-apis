package com.disney.wdpro.support.acp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003Ju\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000f¨\u0006)"}, d2 = {"Lcom/disney/wdpro/support/acp/model/ReminderSettingConfig;", "Ljava/io/Serializable;", "pageTitle", "", "pageSubtitle", "settingBtnText", "purchasedItemHeaderMsg", "setSuccessfulToast", "setFailedToast", "timeTooCloseToast", "wishItemCardSetTimeReminder", "needShowSettingNumber", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPageTitle", "()Ljava/lang/String;", "getPageSubtitle", "getSettingBtnText", "getPurchasedItemHeaderMsg", "getSetSuccessfulToast", "getSetFailedToast", "getTimeTooCloseToast", "getWishItemCardSetTimeReminder", "getNeedShowSettingNumber", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ReminderSettingConfig implements Serializable {
    private final String needShowSettingNumber;
    private final String pageSubtitle;
    private final String pageTitle;
    private final String purchasedItemHeaderMsg;
    private final String setFailedToast;
    private final String setSuccessfulToast;
    private final String settingBtnText;
    private final String timeTooCloseToast;
    private final String wishItemCardSetTimeReminder;

    public ReminderSettingConfig(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        this.pageTitle = str;
        this.pageSubtitle = str2;
        this.settingBtnText = str3;
        this.purchasedItemHeaderMsg = str4;
        this.setSuccessfulToast = str5;
        this.setFailedToast = str6;
        this.timeTooCloseToast = str7;
        this.wishItemCardSetTimeReminder = str8;
        this.needShowSettingNumber = str9;
    }

    public static /* synthetic */ ReminderSettingConfig copy$default(ReminderSettingConfig reminderSettingConfig, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i, Object obj) {
        if ((i & 1) != 0) {
            str = reminderSettingConfig.pageTitle;
        }
        if ((i & 2) != 0) {
            str2 = reminderSettingConfig.pageSubtitle;
        }
        if ((i & 4) != 0) {
            str3 = reminderSettingConfig.settingBtnText;
        }
        if ((i & 8) != 0) {
            str4 = reminderSettingConfig.purchasedItemHeaderMsg;
        }
        if ((i & 16) != 0) {
            str5 = reminderSettingConfig.setSuccessfulToast;
        }
        if ((i & 32) != 0) {
            str6 = reminderSettingConfig.setFailedToast;
        }
        if ((i & 64) != 0) {
            str7 = reminderSettingConfig.timeTooCloseToast;
        }
        if ((i & 128) != 0) {
            str8 = reminderSettingConfig.wishItemCardSetTimeReminder;
        }
        if ((i & 256) != 0) {
            str9 = reminderSettingConfig.needShowSettingNumber;
        }
        String str10 = str8;
        String str11 = str9;
        String str12 = str6;
        String str13 = str7;
        String str14 = str5;
        String str15 = str3;
        return reminderSettingConfig.copy(str, str2, str15, str4, str14, str12, str13, str10, str11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPageTitle() {
        return this.pageTitle;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPageSubtitle() {
        return this.pageSubtitle;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSettingBtnText() {
        return this.settingBtnText;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPurchasedItemHeaderMsg() {
        return this.purchasedItemHeaderMsg;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSetSuccessfulToast() {
        return this.setSuccessfulToast;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSetFailedToast() {
        return this.setFailedToast;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getTimeTooCloseToast() {
        return this.timeTooCloseToast;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getWishItemCardSetTimeReminder() {
        return this.wishItemCardSetTimeReminder;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getNeedShowSettingNumber() {
        return this.needShowSettingNumber;
    }

    public final ReminderSettingConfig copy(String pageTitle, String pageSubtitle, String settingBtnText, String purchasedItemHeaderMsg, String setSuccessfulToast, String setFailedToast, String timeTooCloseToast, String wishItemCardSetTimeReminder, String needShowSettingNumber) {
        return new ReminderSettingConfig(pageTitle, pageSubtitle, settingBtnText, purchasedItemHeaderMsg, setSuccessfulToast, setFailedToast, timeTooCloseToast, wishItemCardSetTimeReminder, needShowSettingNumber);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReminderSettingConfig)) {
            return false;
        }
        ReminderSettingConfig reminderSettingConfig = (ReminderSettingConfig) other;
        return Intrinsics.areEqual(this.pageTitle, reminderSettingConfig.pageTitle) && Intrinsics.areEqual(this.pageSubtitle, reminderSettingConfig.pageSubtitle) && Intrinsics.areEqual(this.settingBtnText, reminderSettingConfig.settingBtnText) && Intrinsics.areEqual(this.purchasedItemHeaderMsg, reminderSettingConfig.purchasedItemHeaderMsg) && Intrinsics.areEqual(this.setSuccessfulToast, reminderSettingConfig.setSuccessfulToast) && Intrinsics.areEqual(this.setFailedToast, reminderSettingConfig.setFailedToast) && Intrinsics.areEqual(this.timeTooCloseToast, reminderSettingConfig.timeTooCloseToast) && Intrinsics.areEqual(this.wishItemCardSetTimeReminder, reminderSettingConfig.wishItemCardSetTimeReminder) && Intrinsics.areEqual(this.needShowSettingNumber, reminderSettingConfig.needShowSettingNumber);
    }

    public final String getNeedShowSettingNumber() {
        return this.needShowSettingNumber;
    }

    public final String getPageSubtitle() {
        return this.pageSubtitle;
    }

    public final String getPageTitle() {
        return this.pageTitle;
    }

    public final String getPurchasedItemHeaderMsg() {
        return this.purchasedItemHeaderMsg;
    }

    public final String getSetFailedToast() {
        return this.setFailedToast;
    }

    public final String getSetSuccessfulToast() {
        return this.setSuccessfulToast;
    }

    public final String getSettingBtnText() {
        return this.settingBtnText;
    }

    public final String getTimeTooCloseToast() {
        return this.timeTooCloseToast;
    }

    public final String getWishItemCardSetTimeReminder() {
        return this.wishItemCardSetTimeReminder;
    }

    public int hashCode() {
        String str = this.pageTitle;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.pageSubtitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.settingBtnText;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.purchasedItemHeaderMsg;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.setSuccessfulToast;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.setFailedToast;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.timeTooCloseToast;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.wishItemCardSetTimeReminder;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.needShowSettingNumber;
        return iHashCode8 + (str9 != null ? str9.hashCode() : 0);
    }

    public String toString() {
        return "ReminderSettingConfig(pageTitle=" + this.pageTitle + ", pageSubtitle=" + this.pageSubtitle + ", settingBtnText=" + this.settingBtnText + ", purchasedItemHeaderMsg=" + this.purchasedItemHeaderMsg + ", setSuccessfulToast=" + this.setSuccessfulToast + ", setFailedToast=" + this.setFailedToast + ", timeTooCloseToast=" + this.timeTooCloseToast + ", wishItemCardSetTimeReminder=" + this.wishItemCardSetTimeReminder + ", needShowSettingNumber=" + this.needShowSettingNumber + ")";
    }
}
