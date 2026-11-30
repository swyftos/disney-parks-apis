package com.disney.wdpro.hybrid_framework.hybridactions.utils;

import androidx.annotation.Keep;
import com.disney.wdpro.facialpass.FacialPassConstants;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Keep
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J+\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/hybrid_framework/hybridactions/utils/PassActiveBean;", "Ljava/io/Serializable;", "confirmationId", "", FacialPassConstants.KEY_REQUEST_VISUAL_ID, "webNeedsDismiss", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getConfirmationId", "()Ljava/lang/String;", "setConfirmationId", "(Ljava/lang/String;)V", "getVisualId", "setVisualId", "getWebNeedsDismiss", "()Z", "setWebNeedsDismiss", "(Z)V", "component1", "component2", "component3", UIProperty.action_type_copy, "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PassActiveBean implements Serializable {
    private String confirmationId;
    private String visualId;
    private boolean webNeedsDismiss;

    public PassActiveBean() {
        this(null, null, false, 7, null);
    }

    public PassActiveBean(String str, String str2, boolean z) {
        this.confirmationId = str;
        this.visualId = str2;
        this.webNeedsDismiss = z;
    }

    public /* synthetic */ PassActiveBean(String str, String str2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? true : z);
    }

    public static /* synthetic */ PassActiveBean copy$default(PassActiveBean passActiveBean, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = passActiveBean.confirmationId;
        }
        if ((i & 2) != 0) {
            str2 = passActiveBean.visualId;
        }
        if ((i & 4) != 0) {
            z = passActiveBean.webNeedsDismiss;
        }
        return passActiveBean.copy(str, str2, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getConfirmationId() {
        return this.confirmationId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getVisualId() {
        return this.visualId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getWebNeedsDismiss() {
        return this.webNeedsDismiss;
    }

    public final PassActiveBean copy(String confirmationId, String visualId, boolean webNeedsDismiss) {
        return new PassActiveBean(confirmationId, visualId, webNeedsDismiss);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PassActiveBean)) {
            return false;
        }
        PassActiveBean passActiveBean = (PassActiveBean) other;
        return Intrinsics.areEqual(this.confirmationId, passActiveBean.confirmationId) && Intrinsics.areEqual(this.visualId, passActiveBean.visualId) && this.webNeedsDismiss == passActiveBean.webNeedsDismiss;
    }

    public final String getConfirmationId() {
        return this.confirmationId;
    }

    public final String getVisualId() {
        return this.visualId;
    }

    public final boolean getWebNeedsDismiss() {
        return this.webNeedsDismiss;
    }

    public int hashCode() {
        String str = this.confirmationId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.visualId;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + Boolean.hashCode(this.webNeedsDismiss);
    }

    public final void setConfirmationId(String str) {
        this.confirmationId = str;
    }

    public final void setVisualId(String str) {
        this.visualId = str;
    }

    public final void setWebNeedsDismiss(boolean z) {
        this.webNeedsDismiss = z;
    }

    public String toString() {
        return "PassActiveBean(confirmationId=" + this.confirmationId + ", visualId=" + this.visualId + ", webNeedsDismiss=" + this.webNeedsDismiss + ")";
    }
}
