package com.disney.wdpro.support.acp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006 "}, d2 = {"Lcom/disney/wdpro/support/acp/model/DeletePopup;", "Ljava/io/Serializable;", "title", "", "content", "confirmBtn", "cancelBtn", "deleteSuccessToast", "deleteFailedToast", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getContent", "getConfirmBtn", "getCancelBtn", "getDeleteSuccessToast", "getDeleteFailedToast", "component1", "component2", "component3", "component4", "component5", "component6", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DeletePopup implements Serializable {
    private final String cancelBtn;
    private final String confirmBtn;
    private final String content;
    private final String deleteFailedToast;
    private final String deleteSuccessToast;
    private final String title;

    public DeletePopup() {
        this(null, null, null, null, null, null, 63, null);
    }

    public DeletePopup(String str, String str2, String str3, String str4, String str5, String str6) {
        this.title = str;
        this.content = str2;
        this.confirmBtn = str3;
        this.cancelBtn = str4;
        this.deleteSuccessToast = str5;
        this.deleteFailedToast = str6;
    }

    public /* synthetic */ DeletePopup(String str, String str2, String str3, String str4, String str5, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "" : str5, (i & 32) != 0 ? "" : str6);
    }

    public static /* synthetic */ DeletePopup copy$default(DeletePopup deletePopup, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = deletePopup.title;
        }
        if ((i & 2) != 0) {
            str2 = deletePopup.content;
        }
        if ((i & 4) != 0) {
            str3 = deletePopup.confirmBtn;
        }
        if ((i & 8) != 0) {
            str4 = deletePopup.cancelBtn;
        }
        if ((i & 16) != 0) {
            str5 = deletePopup.deleteSuccessToast;
        }
        if ((i & 32) != 0) {
            str6 = deletePopup.deleteFailedToast;
        }
        String str7 = str5;
        String str8 = str6;
        return deletePopup.copy(str, str2, str3, str4, str7, str8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getConfirmBtn() {
        return this.confirmBtn;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCancelBtn() {
        return this.cancelBtn;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDeleteSuccessToast() {
        return this.deleteSuccessToast;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDeleteFailedToast() {
        return this.deleteFailedToast;
    }

    public final DeletePopup copy(String title, String content, String confirmBtn, String cancelBtn, String deleteSuccessToast, String deleteFailedToast) {
        return new DeletePopup(title, content, confirmBtn, cancelBtn, deleteSuccessToast, deleteFailedToast);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeletePopup)) {
            return false;
        }
        DeletePopup deletePopup = (DeletePopup) other;
        return Intrinsics.areEqual(this.title, deletePopup.title) && Intrinsics.areEqual(this.content, deletePopup.content) && Intrinsics.areEqual(this.confirmBtn, deletePopup.confirmBtn) && Intrinsics.areEqual(this.cancelBtn, deletePopup.cancelBtn) && Intrinsics.areEqual(this.deleteSuccessToast, deletePopup.deleteSuccessToast) && Intrinsics.areEqual(this.deleteFailedToast, deletePopup.deleteFailedToast);
    }

    public final String getCancelBtn() {
        return this.cancelBtn;
    }

    public final String getConfirmBtn() {
        return this.confirmBtn;
    }

    public final String getContent() {
        return this.content;
    }

    public final String getDeleteFailedToast() {
        return this.deleteFailedToast;
    }

    public final String getDeleteSuccessToast() {
        return this.deleteSuccessToast;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.content;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.confirmBtn;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.cancelBtn;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.deleteSuccessToast;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.deleteFailedToast;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        return "DeletePopup(title=" + this.title + ", content=" + this.content + ", confirmBtn=" + this.confirmBtn + ", cancelBtn=" + this.cancelBtn + ", deleteSuccessToast=" + this.deleteSuccessToast + ", deleteFailedToast=" + this.deleteFailedToast + ")";
    }
}
