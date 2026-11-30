package com.disney.wdpro.support.acp.model;

import androidx.annotation.Keep;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.google.gson.annotations.SerializedName;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/support/acp/model/ZootopiaTicketListBinding;", "Ljava/io/Serializable;", "hintTitle", "", "hintContent", "hintConfirmBtn", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getHintTitle", "()Ljava/lang/String;", "getHintContent", "getHintConfirmBtn", "component1", "component2", "component3", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ZootopiaTicketListBinding implements Serializable {

    @SerializedName("zootopiaBindingHintConfirmBtn")
    private final String hintConfirmBtn;

    @SerializedName("zootopiaBindingHintContent")
    private final String hintContent;

    @SerializedName("zootopiaBindingHintTitle")
    private final String hintTitle;

    public ZootopiaTicketListBinding(String str, String str2, String str3) {
        this.hintTitle = str;
        this.hintContent = str2;
        this.hintConfirmBtn = str3;
    }

    public static /* synthetic */ ZootopiaTicketListBinding copy$default(ZootopiaTicketListBinding zootopiaTicketListBinding, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = zootopiaTicketListBinding.hintTitle;
        }
        if ((i & 2) != 0) {
            str2 = zootopiaTicketListBinding.hintContent;
        }
        if ((i & 4) != 0) {
            str3 = zootopiaTicketListBinding.hintConfirmBtn;
        }
        return zootopiaTicketListBinding.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getHintTitle() {
        return this.hintTitle;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getHintContent() {
        return this.hintContent;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getHintConfirmBtn() {
        return this.hintConfirmBtn;
    }

    public final ZootopiaTicketListBinding copy(String hintTitle, String hintContent, String hintConfirmBtn) {
        return new ZootopiaTicketListBinding(hintTitle, hintContent, hintConfirmBtn);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ZootopiaTicketListBinding)) {
            return false;
        }
        ZootopiaTicketListBinding zootopiaTicketListBinding = (ZootopiaTicketListBinding) other;
        return Intrinsics.areEqual(this.hintTitle, zootopiaTicketListBinding.hintTitle) && Intrinsics.areEqual(this.hintContent, zootopiaTicketListBinding.hintContent) && Intrinsics.areEqual(this.hintConfirmBtn, zootopiaTicketListBinding.hintConfirmBtn);
    }

    public final String getHintConfirmBtn() {
        return this.hintConfirmBtn;
    }

    public final String getHintContent() {
        return this.hintContent;
    }

    public final String getHintTitle() {
        return this.hintTitle;
    }

    public int hashCode() {
        String str = this.hintTitle;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.hintContent;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.hintConfirmBtn;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "ZootopiaTicketListBinding(hintTitle=" + this.hintTitle + ", hintContent=" + this.hintContent + ", hintConfirmBtn=" + this.hintConfirmBtn + ")";
    }
}
