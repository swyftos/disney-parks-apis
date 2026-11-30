package com.disney.wdpro.support.acp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/support/acp/model/WarmTipsForAlreadyHavePlan;", "Ljava/io/Serializable;", "cancelBtnText", "", "title", "confirmBtnText", "content", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCancelBtnText", "()Ljava/lang/String;", "getTitle", "getConfirmBtnText", "getContent", "component1", "component2", "component3", "component4", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class WarmTipsForAlreadyHavePlan implements Serializable {
    private final String cancelBtnText;
    private final String confirmBtnText;
    private final String content;
    private final String title;

    public WarmTipsForAlreadyHavePlan() {
        this(null, null, null, null, 15, null);
    }

    public WarmTipsForAlreadyHavePlan(String str, String str2, String str3, String str4) {
        this.cancelBtnText = str;
        this.title = str2;
        this.confirmBtnText = str3;
        this.content = str4;
    }

    public /* synthetic */ WarmTipsForAlreadyHavePlan(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4);
    }

    public static /* synthetic */ WarmTipsForAlreadyHavePlan copy$default(WarmTipsForAlreadyHavePlan warmTipsForAlreadyHavePlan, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = warmTipsForAlreadyHavePlan.cancelBtnText;
        }
        if ((i & 2) != 0) {
            str2 = warmTipsForAlreadyHavePlan.title;
        }
        if ((i & 4) != 0) {
            str3 = warmTipsForAlreadyHavePlan.confirmBtnText;
        }
        if ((i & 8) != 0) {
            str4 = warmTipsForAlreadyHavePlan.content;
        }
        return warmTipsForAlreadyHavePlan.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCancelBtnText() {
        return this.cancelBtnText;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getConfirmBtnText() {
        return this.confirmBtnText;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    public final WarmTipsForAlreadyHavePlan copy(String cancelBtnText, String title, String confirmBtnText, String content) {
        return new WarmTipsForAlreadyHavePlan(cancelBtnText, title, confirmBtnText, content);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WarmTipsForAlreadyHavePlan)) {
            return false;
        }
        WarmTipsForAlreadyHavePlan warmTipsForAlreadyHavePlan = (WarmTipsForAlreadyHavePlan) other;
        return Intrinsics.areEqual(this.cancelBtnText, warmTipsForAlreadyHavePlan.cancelBtnText) && Intrinsics.areEqual(this.title, warmTipsForAlreadyHavePlan.title) && Intrinsics.areEqual(this.confirmBtnText, warmTipsForAlreadyHavePlan.confirmBtnText) && Intrinsics.areEqual(this.content, warmTipsForAlreadyHavePlan.content);
    }

    public final String getCancelBtnText() {
        return this.cancelBtnText;
    }

    public final String getConfirmBtnText() {
        return this.confirmBtnText;
    }

    public final String getContent() {
        return this.content;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.cancelBtnText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.confirmBtnText;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.content;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "WarmTipsForAlreadyHavePlan(cancelBtnText=" + this.cancelBtnText + ", title=" + this.title + ", confirmBtnText=" + this.confirmBtnText + ", content=" + this.content + ")";
    }
}
