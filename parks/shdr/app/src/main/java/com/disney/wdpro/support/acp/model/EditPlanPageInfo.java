package com.disney.wdpro.support.acp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\"\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u007f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0081\u0001\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010(HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010¨\u0006,"}, d2 = {"Lcom/disney/wdpro/support/acp/model/EditPlanPageInfo;", "Ljava/io/Serializable;", "title", "", "deleteHintTitle", "hintDescribe", "deleteButtonTitle", "planDateTitle", "planNameTitle", "planNameTooLongToast", "notSupportSpecialCharactersToast", "illegalSensitiveWordsToast", "editPlanNameTitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getDeleteHintTitle", "getHintDescribe", "getDeleteButtonTitle", "getPlanDateTitle", "getPlanNameTitle", "getPlanNameTooLongToast", "getNotSupportSpecialCharactersToast", "getIllegalSensitiveWordsToast", "getEditPlanNameTitle", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class EditPlanPageInfo implements Serializable {
    private final String deleteButtonTitle;
    private final String deleteHintTitle;
    private final String editPlanNameTitle;
    private final String hintDescribe;
    private final String illegalSensitiveWordsToast;
    private final String notSupportSpecialCharactersToast;
    private final String planDateTitle;
    private final String planNameTitle;
    private final String planNameTooLongToast;
    private final String title;

    public EditPlanPageInfo() {
        this(null, null, null, null, null, null, null, null, null, null, 1023, null);
    }

    public EditPlanPageInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
        this.title = str;
        this.deleteHintTitle = str2;
        this.hintDescribe = str3;
        this.deleteButtonTitle = str4;
        this.planDateTitle = str5;
        this.planNameTitle = str6;
        this.planNameTooLongToast = str7;
        this.notSupportSpecialCharactersToast = str8;
        this.illegalSensitiveWordsToast = str9;
        this.editPlanNameTitle = str10;
    }

    public /* synthetic */ EditPlanPageInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "" : str5, (i & 32) != 0 ? "" : str6, (i & 64) != 0 ? "" : str7, (i & 128) != 0 ? "" : str8, (i & 256) != 0 ? "" : str9, (i & 512) != 0 ? "" : str10);
    }

    public static /* synthetic */ EditPlanPageInfo copy$default(EditPlanPageInfo editPlanPageInfo, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i, Object obj) {
        if ((i & 1) != 0) {
            str = editPlanPageInfo.title;
        }
        if ((i & 2) != 0) {
            str2 = editPlanPageInfo.deleteHintTitle;
        }
        if ((i & 4) != 0) {
            str3 = editPlanPageInfo.hintDescribe;
        }
        if ((i & 8) != 0) {
            str4 = editPlanPageInfo.deleteButtonTitle;
        }
        if ((i & 16) != 0) {
            str5 = editPlanPageInfo.planDateTitle;
        }
        if ((i & 32) != 0) {
            str6 = editPlanPageInfo.planNameTitle;
        }
        if ((i & 64) != 0) {
            str7 = editPlanPageInfo.planNameTooLongToast;
        }
        if ((i & 128) != 0) {
            str8 = editPlanPageInfo.notSupportSpecialCharactersToast;
        }
        if ((i & 256) != 0) {
            str9 = editPlanPageInfo.illegalSensitiveWordsToast;
        }
        if ((i & 512) != 0) {
            str10 = editPlanPageInfo.editPlanNameTitle;
        }
        String str11 = str9;
        String str12 = str10;
        String str13 = str7;
        String str14 = str8;
        String str15 = str5;
        String str16 = str6;
        return editPlanPageInfo.copy(str, str2, str3, str4, str15, str16, str13, str14, str11, str12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getEditPlanNameTitle() {
        return this.editPlanNameTitle;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDeleteHintTitle() {
        return this.deleteHintTitle;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getHintDescribe() {
        return this.hintDescribe;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDeleteButtonTitle() {
        return this.deleteButtonTitle;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPlanDateTitle() {
        return this.planDateTitle;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPlanNameTitle() {
        return this.planNameTitle;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPlanNameTooLongToast() {
        return this.planNameTooLongToast;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getNotSupportSpecialCharactersToast() {
        return this.notSupportSpecialCharactersToast;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getIllegalSensitiveWordsToast() {
        return this.illegalSensitiveWordsToast;
    }

    public final EditPlanPageInfo copy(String title, String deleteHintTitle, String hintDescribe, String deleteButtonTitle, String planDateTitle, String planNameTitle, String planNameTooLongToast, String notSupportSpecialCharactersToast, String illegalSensitiveWordsToast, String editPlanNameTitle) {
        return new EditPlanPageInfo(title, deleteHintTitle, hintDescribe, deleteButtonTitle, planDateTitle, planNameTitle, planNameTooLongToast, notSupportSpecialCharactersToast, illegalSensitiveWordsToast, editPlanNameTitle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EditPlanPageInfo)) {
            return false;
        }
        EditPlanPageInfo editPlanPageInfo = (EditPlanPageInfo) other;
        return Intrinsics.areEqual(this.title, editPlanPageInfo.title) && Intrinsics.areEqual(this.deleteHintTitle, editPlanPageInfo.deleteHintTitle) && Intrinsics.areEqual(this.hintDescribe, editPlanPageInfo.hintDescribe) && Intrinsics.areEqual(this.deleteButtonTitle, editPlanPageInfo.deleteButtonTitle) && Intrinsics.areEqual(this.planDateTitle, editPlanPageInfo.planDateTitle) && Intrinsics.areEqual(this.planNameTitle, editPlanPageInfo.planNameTitle) && Intrinsics.areEqual(this.planNameTooLongToast, editPlanPageInfo.planNameTooLongToast) && Intrinsics.areEqual(this.notSupportSpecialCharactersToast, editPlanPageInfo.notSupportSpecialCharactersToast) && Intrinsics.areEqual(this.illegalSensitiveWordsToast, editPlanPageInfo.illegalSensitiveWordsToast) && Intrinsics.areEqual(this.editPlanNameTitle, editPlanPageInfo.editPlanNameTitle);
    }

    public final String getDeleteButtonTitle() {
        return this.deleteButtonTitle;
    }

    public final String getDeleteHintTitle() {
        return this.deleteHintTitle;
    }

    public final String getEditPlanNameTitle() {
        return this.editPlanNameTitle;
    }

    public final String getHintDescribe() {
        return this.hintDescribe;
    }

    public final String getIllegalSensitiveWordsToast() {
        return this.illegalSensitiveWordsToast;
    }

    public final String getNotSupportSpecialCharactersToast() {
        return this.notSupportSpecialCharactersToast;
    }

    public final String getPlanDateTitle() {
        return this.planDateTitle;
    }

    public final String getPlanNameTitle() {
        return this.planNameTitle;
    }

    public final String getPlanNameTooLongToast() {
        return this.planNameTooLongToast;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.deleteHintTitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.hintDescribe;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.deleteButtonTitle;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.planDateTitle;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.planNameTitle;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.planNameTooLongToast;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.notSupportSpecialCharactersToast;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.illegalSensitiveWordsToast;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.editPlanNameTitle;
        return iHashCode9 + (str10 != null ? str10.hashCode() : 0);
    }

    public String toString() {
        return "EditPlanPageInfo(title=" + this.title + ", deleteHintTitle=" + this.deleteHintTitle + ", hintDescribe=" + this.hintDescribe + ", deleteButtonTitle=" + this.deleteButtonTitle + ", planDateTitle=" + this.planDateTitle + ", planNameTitle=" + this.planNameTitle + ", planNameTooLongToast=" + this.planNameTooLongToast + ", notSupportSpecialCharactersToast=" + this.notSupportSpecialCharactersToast + ", illegalSensitiveWordsToast=" + this.illegalSensitiveWordsToast + ", editPlanNameTitle=" + this.editPlanNameTitle + ")";
    }
}
