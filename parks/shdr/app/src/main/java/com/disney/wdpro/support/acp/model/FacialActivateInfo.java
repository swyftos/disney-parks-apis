package com.disney.wdpro.support.acp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/support/acp/model/FacialActivateInfo;", "Ljava/io/Serializable;", "redeemBackground", "", "redeemNormalBackground", "redeemSuccessBackground", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getRedeemBackground", "()Ljava/lang/String;", "getRedeemNormalBackground", "getRedeemSuccessBackground", "component1", "component2", "component3", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FacialActivateInfo implements Serializable {
    private final String redeemBackground;
    private final String redeemNormalBackground;
    private final String redeemSuccessBackground;

    public FacialActivateInfo(String redeemBackground, String redeemNormalBackground, String redeemSuccessBackground) {
        Intrinsics.checkNotNullParameter(redeemBackground, "redeemBackground");
        Intrinsics.checkNotNullParameter(redeemNormalBackground, "redeemNormalBackground");
        Intrinsics.checkNotNullParameter(redeemSuccessBackground, "redeemSuccessBackground");
        this.redeemBackground = redeemBackground;
        this.redeemNormalBackground = redeemNormalBackground;
        this.redeemSuccessBackground = redeemSuccessBackground;
    }

    public static /* synthetic */ FacialActivateInfo copy$default(FacialActivateInfo facialActivateInfo, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = facialActivateInfo.redeemBackground;
        }
        if ((i & 2) != 0) {
            str2 = facialActivateInfo.redeemNormalBackground;
        }
        if ((i & 4) != 0) {
            str3 = facialActivateInfo.redeemSuccessBackground;
        }
        return facialActivateInfo.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRedeemBackground() {
        return this.redeemBackground;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRedeemNormalBackground() {
        return this.redeemNormalBackground;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRedeemSuccessBackground() {
        return this.redeemSuccessBackground;
    }

    public final FacialActivateInfo copy(String redeemBackground, String redeemNormalBackground, String redeemSuccessBackground) {
        Intrinsics.checkNotNullParameter(redeemBackground, "redeemBackground");
        Intrinsics.checkNotNullParameter(redeemNormalBackground, "redeemNormalBackground");
        Intrinsics.checkNotNullParameter(redeemSuccessBackground, "redeemSuccessBackground");
        return new FacialActivateInfo(redeemBackground, redeemNormalBackground, redeemSuccessBackground);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FacialActivateInfo)) {
            return false;
        }
        FacialActivateInfo facialActivateInfo = (FacialActivateInfo) other;
        return Intrinsics.areEqual(this.redeemBackground, facialActivateInfo.redeemBackground) && Intrinsics.areEqual(this.redeemNormalBackground, facialActivateInfo.redeemNormalBackground) && Intrinsics.areEqual(this.redeemSuccessBackground, facialActivateInfo.redeemSuccessBackground);
    }

    public final String getRedeemBackground() {
        return this.redeemBackground;
    }

    public final String getRedeemNormalBackground() {
        return this.redeemNormalBackground;
    }

    public final String getRedeemSuccessBackground() {
        return this.redeemSuccessBackground;
    }

    public int hashCode() {
        return (((this.redeemBackground.hashCode() * 31) + this.redeemNormalBackground.hashCode()) * 31) + this.redeemSuccessBackground.hashCode();
    }

    public String toString() {
        return "FacialActivateInfo(redeemBackground=" + this.redeemBackground + ", redeemNormalBackground=" + this.redeemNormalBackground + ", redeemSuccessBackground=" + this.redeemSuccessBackground + ")";
    }
}
