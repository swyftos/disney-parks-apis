package com.disney.wdpro.support.acp.model;

import androidx.annotation.Keep;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.google.gson.annotations.SerializedName;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/support/acp/model/GlimmerTrafficControl;", "Ljava/io/Serializable;", "trafficControlPopupTitle", "", "trafficControlPopupContent", "trafficControlPopupRefreshButtonText", "trafficControlPopupCancelButtonText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTrafficControlPopupTitle", "()Ljava/lang/String;", "getTrafficControlPopupContent", "getTrafficControlPopupRefreshButtonText", "getTrafficControlPopupCancelButtonText", "component1", "component2", "component3", "component4", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class GlimmerTrafficControl implements Serializable {

    @SerializedName("glimmerTrafficControlPopupCancelButtonText")
    private final String trafficControlPopupCancelButtonText;

    @SerializedName("glimmerTrafficControlPopupContent")
    private final String trafficControlPopupContent;

    @SerializedName("glimmerTrafficControlPopupRefreshButtonText")
    private final String trafficControlPopupRefreshButtonText;

    @SerializedName("glimmerTrafficControlPopupTitle")
    private final String trafficControlPopupTitle;

    public GlimmerTrafficControl() {
        this(null, null, null, null, 15, null);
    }

    public GlimmerTrafficControl(String str, String str2, String str3, String str4) {
        this.trafficControlPopupTitle = str;
        this.trafficControlPopupContent = str2;
        this.trafficControlPopupRefreshButtonText = str3;
        this.trafficControlPopupCancelButtonText = str4;
    }

    public /* synthetic */ GlimmerTrafficControl(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4);
    }

    public static /* synthetic */ GlimmerTrafficControl copy$default(GlimmerTrafficControl glimmerTrafficControl, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = glimmerTrafficControl.trafficControlPopupTitle;
        }
        if ((i & 2) != 0) {
            str2 = glimmerTrafficControl.trafficControlPopupContent;
        }
        if ((i & 4) != 0) {
            str3 = glimmerTrafficControl.trafficControlPopupRefreshButtonText;
        }
        if ((i & 8) != 0) {
            str4 = glimmerTrafficControl.trafficControlPopupCancelButtonText;
        }
        return glimmerTrafficControl.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTrafficControlPopupTitle() {
        return this.trafficControlPopupTitle;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTrafficControlPopupContent() {
        return this.trafficControlPopupContent;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTrafficControlPopupRefreshButtonText() {
        return this.trafficControlPopupRefreshButtonText;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTrafficControlPopupCancelButtonText() {
        return this.trafficControlPopupCancelButtonText;
    }

    public final GlimmerTrafficControl copy(String trafficControlPopupTitle, String trafficControlPopupContent, String trafficControlPopupRefreshButtonText, String trafficControlPopupCancelButtonText) {
        return new GlimmerTrafficControl(trafficControlPopupTitle, trafficControlPopupContent, trafficControlPopupRefreshButtonText, trafficControlPopupCancelButtonText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GlimmerTrafficControl)) {
            return false;
        }
        GlimmerTrafficControl glimmerTrafficControl = (GlimmerTrafficControl) other;
        return Intrinsics.areEqual(this.trafficControlPopupTitle, glimmerTrafficControl.trafficControlPopupTitle) && Intrinsics.areEqual(this.trafficControlPopupContent, glimmerTrafficControl.trafficControlPopupContent) && Intrinsics.areEqual(this.trafficControlPopupRefreshButtonText, glimmerTrafficControl.trafficControlPopupRefreshButtonText) && Intrinsics.areEqual(this.trafficControlPopupCancelButtonText, glimmerTrafficControl.trafficControlPopupCancelButtonText);
    }

    public final String getTrafficControlPopupCancelButtonText() {
        return this.trafficControlPopupCancelButtonText;
    }

    public final String getTrafficControlPopupContent() {
        return this.trafficControlPopupContent;
    }

    public final String getTrafficControlPopupRefreshButtonText() {
        return this.trafficControlPopupRefreshButtonText;
    }

    public final String getTrafficControlPopupTitle() {
        return this.trafficControlPopupTitle;
    }

    public int hashCode() {
        String str = this.trafficControlPopupTitle;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.trafficControlPopupContent;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.trafficControlPopupRefreshButtonText;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.trafficControlPopupCancelButtonText;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "GlimmerTrafficControl(trafficControlPopupTitle=" + this.trafficControlPopupTitle + ", trafficControlPopupContent=" + this.trafficControlPopupContent + ", trafficControlPopupRefreshButtonText=" + this.trafficControlPopupRefreshButtonText + ", trafficControlPopupCancelButtonText=" + this.trafficControlPopupCancelButtonText + ")";
    }
}
