package com.disney.wdpro.myplanrevamp.constants;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/constants/DialogCopyCase;", "", "hitTitle", "", "hintDescriptor", "positiveBtnText", "negativeBtnText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getHitTitle", "()Ljava/lang/String;", "setHitTitle", "(Ljava/lang/String;)V", "getHintDescriptor", "setHintDescriptor", "getPositiveBtnText", "setPositiveBtnText", "getNegativeBtnText", "setNegativeBtnText", "component1", "component2", "component3", "component4", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DialogCopyCase {
    private String hintDescriptor;
    private String hitTitle;
    private String negativeBtnText;
    private String positiveBtnText;

    public DialogCopyCase() {
        this(null, null, null, null, 15, null);
    }

    public DialogCopyCase(String str, String str2, String str3, String str4) {
        this.hitTitle = str;
        this.hintDescriptor = str2;
        this.positiveBtnText = str3;
        this.negativeBtnText = str4;
    }

    public /* synthetic */ DialogCopyCase(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4);
    }

    public static /* synthetic */ DialogCopyCase copy$default(DialogCopyCase dialogCopyCase, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = dialogCopyCase.hitTitle;
        }
        if ((i & 2) != 0) {
            str2 = dialogCopyCase.hintDescriptor;
        }
        if ((i & 4) != 0) {
            str3 = dialogCopyCase.positiveBtnText;
        }
        if ((i & 8) != 0) {
            str4 = dialogCopyCase.negativeBtnText;
        }
        return dialogCopyCase.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getHitTitle() {
        return this.hitTitle;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getHintDescriptor() {
        return this.hintDescriptor;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPositiveBtnText() {
        return this.positiveBtnText;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getNegativeBtnText() {
        return this.negativeBtnText;
    }

    public final DialogCopyCase copy(String hitTitle, String hintDescriptor, String positiveBtnText, String negativeBtnText) {
        return new DialogCopyCase(hitTitle, hintDescriptor, positiveBtnText, negativeBtnText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DialogCopyCase)) {
            return false;
        }
        DialogCopyCase dialogCopyCase = (DialogCopyCase) other;
        return Intrinsics.areEqual(this.hitTitle, dialogCopyCase.hitTitle) && Intrinsics.areEqual(this.hintDescriptor, dialogCopyCase.hintDescriptor) && Intrinsics.areEqual(this.positiveBtnText, dialogCopyCase.positiveBtnText) && Intrinsics.areEqual(this.negativeBtnText, dialogCopyCase.negativeBtnText);
    }

    public final String getHintDescriptor() {
        return this.hintDescriptor;
    }

    public final String getHitTitle() {
        return this.hitTitle;
    }

    public final String getNegativeBtnText() {
        return this.negativeBtnText;
    }

    public final String getPositiveBtnText() {
        return this.positiveBtnText;
    }

    public int hashCode() {
        String str = this.hitTitle;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.hintDescriptor;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.positiveBtnText;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.negativeBtnText;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final void setHintDescriptor(String str) {
        this.hintDescriptor = str;
    }

    public final void setHitTitle(String str) {
        this.hitTitle = str;
    }

    public final void setNegativeBtnText(String str) {
        this.negativeBtnText = str;
    }

    public final void setPositiveBtnText(String str) {
        this.positiveBtnText = str;
    }

    public String toString() {
        return "DialogCopyCase(hitTitle=" + this.hitTitle + ", hintDescriptor=" + this.hintDescriptor + ", positiveBtnText=" + this.positiveBtnText + ", negativeBtnText=" + this.negativeBtnText + ")";
    }
}
