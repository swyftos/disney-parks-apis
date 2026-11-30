package com.disney.wdpro.support.acp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b%\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003Jw\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u0003HÆ\u0001J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010+HÖ\u0003J\t\u0010,\u001a\u00020-HÖ\u0001J\t\u0010.\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011¨\u0006/"}, d2 = {"Lcom/disney/wdpro/support/acp/model/FacialVerifyStatusData;", "Ljava/io/Serializable;", "passNotExist", "", "activationCodeInvalid", "passActivated", "passStatusInvalid", "resendSuccessContent", "resendSuccessContentForGeneral", "resendFailedFrequently", "resendFailedOrderActivated", "resendFailedOrderNotExist", "resendFailedOrderIncorrect", "otherErrorMsg", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPassNotExist", "()Ljava/lang/String;", "getActivationCodeInvalid", "getPassActivated", "getPassStatusInvalid", "getResendSuccessContent", "getResendSuccessContentForGeneral", "getResendFailedFrequently", "getResendFailedOrderActivated", "getResendFailedOrderNotExist", "getResendFailedOrderIncorrect", "getOtherErrorMsg", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FacialVerifyStatusData implements Serializable {
    private final String activationCodeInvalid;
    private final String otherErrorMsg;
    private final String passActivated;
    private final String passNotExist;
    private final String passStatusInvalid;
    private final String resendFailedFrequently;
    private final String resendFailedOrderActivated;
    private final String resendFailedOrderIncorrect;
    private final String resendFailedOrderNotExist;
    private final String resendSuccessContent;
    private final String resendSuccessContentForGeneral;

    public FacialVerifyStatusData(String passNotExist, String activationCodeInvalid, String passActivated, String passStatusInvalid, String resendSuccessContent, String resendSuccessContentForGeneral, String resendFailedFrequently, String resendFailedOrderActivated, String resendFailedOrderNotExist, String resendFailedOrderIncorrect, String otherErrorMsg) {
        Intrinsics.checkNotNullParameter(passNotExist, "passNotExist");
        Intrinsics.checkNotNullParameter(activationCodeInvalid, "activationCodeInvalid");
        Intrinsics.checkNotNullParameter(passActivated, "passActivated");
        Intrinsics.checkNotNullParameter(passStatusInvalid, "passStatusInvalid");
        Intrinsics.checkNotNullParameter(resendSuccessContent, "resendSuccessContent");
        Intrinsics.checkNotNullParameter(resendSuccessContentForGeneral, "resendSuccessContentForGeneral");
        Intrinsics.checkNotNullParameter(resendFailedFrequently, "resendFailedFrequently");
        Intrinsics.checkNotNullParameter(resendFailedOrderActivated, "resendFailedOrderActivated");
        Intrinsics.checkNotNullParameter(resendFailedOrderNotExist, "resendFailedOrderNotExist");
        Intrinsics.checkNotNullParameter(resendFailedOrderIncorrect, "resendFailedOrderIncorrect");
        Intrinsics.checkNotNullParameter(otherErrorMsg, "otherErrorMsg");
        this.passNotExist = passNotExist;
        this.activationCodeInvalid = activationCodeInvalid;
        this.passActivated = passActivated;
        this.passStatusInvalid = passStatusInvalid;
        this.resendSuccessContent = resendSuccessContent;
        this.resendSuccessContentForGeneral = resendSuccessContentForGeneral;
        this.resendFailedFrequently = resendFailedFrequently;
        this.resendFailedOrderActivated = resendFailedOrderActivated;
        this.resendFailedOrderNotExist = resendFailedOrderNotExist;
        this.resendFailedOrderIncorrect = resendFailedOrderIncorrect;
        this.otherErrorMsg = otherErrorMsg;
    }

    public static /* synthetic */ FacialVerifyStatusData copy$default(FacialVerifyStatusData facialVerifyStatusData, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, int i, Object obj) {
        if ((i & 1) != 0) {
            str = facialVerifyStatusData.passNotExist;
        }
        if ((i & 2) != 0) {
            str2 = facialVerifyStatusData.activationCodeInvalid;
        }
        if ((i & 4) != 0) {
            str3 = facialVerifyStatusData.passActivated;
        }
        if ((i & 8) != 0) {
            str4 = facialVerifyStatusData.passStatusInvalid;
        }
        if ((i & 16) != 0) {
            str5 = facialVerifyStatusData.resendSuccessContent;
        }
        if ((i & 32) != 0) {
            str6 = facialVerifyStatusData.resendSuccessContentForGeneral;
        }
        if ((i & 64) != 0) {
            str7 = facialVerifyStatusData.resendFailedFrequently;
        }
        if ((i & 128) != 0) {
            str8 = facialVerifyStatusData.resendFailedOrderActivated;
        }
        if ((i & 256) != 0) {
            str9 = facialVerifyStatusData.resendFailedOrderNotExist;
        }
        if ((i & 512) != 0) {
            str10 = facialVerifyStatusData.resendFailedOrderIncorrect;
        }
        if ((i & 1024) != 0) {
            str11 = facialVerifyStatusData.otherErrorMsg;
        }
        String str12 = str10;
        String str13 = str11;
        String str14 = str8;
        String str15 = str9;
        String str16 = str6;
        String str17 = str7;
        String str18 = str5;
        String str19 = str3;
        return facialVerifyStatusData.copy(str, str2, str19, str4, str18, str16, str17, str14, str15, str12, str13);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPassNotExist() {
        return this.passNotExist;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getResendFailedOrderIncorrect() {
        return this.resendFailedOrderIncorrect;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getOtherErrorMsg() {
        return this.otherErrorMsg;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getActivationCodeInvalid() {
        return this.activationCodeInvalid;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPassActivated() {
        return this.passActivated;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPassStatusInvalid() {
        return this.passStatusInvalid;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getResendSuccessContent() {
        return this.resendSuccessContent;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getResendSuccessContentForGeneral() {
        return this.resendSuccessContentForGeneral;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getResendFailedFrequently() {
        return this.resendFailedFrequently;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getResendFailedOrderActivated() {
        return this.resendFailedOrderActivated;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getResendFailedOrderNotExist() {
        return this.resendFailedOrderNotExist;
    }

    public final FacialVerifyStatusData copy(String passNotExist, String activationCodeInvalid, String passActivated, String passStatusInvalid, String resendSuccessContent, String resendSuccessContentForGeneral, String resendFailedFrequently, String resendFailedOrderActivated, String resendFailedOrderNotExist, String resendFailedOrderIncorrect, String otherErrorMsg) {
        Intrinsics.checkNotNullParameter(passNotExist, "passNotExist");
        Intrinsics.checkNotNullParameter(activationCodeInvalid, "activationCodeInvalid");
        Intrinsics.checkNotNullParameter(passActivated, "passActivated");
        Intrinsics.checkNotNullParameter(passStatusInvalid, "passStatusInvalid");
        Intrinsics.checkNotNullParameter(resendSuccessContent, "resendSuccessContent");
        Intrinsics.checkNotNullParameter(resendSuccessContentForGeneral, "resendSuccessContentForGeneral");
        Intrinsics.checkNotNullParameter(resendFailedFrequently, "resendFailedFrequently");
        Intrinsics.checkNotNullParameter(resendFailedOrderActivated, "resendFailedOrderActivated");
        Intrinsics.checkNotNullParameter(resendFailedOrderNotExist, "resendFailedOrderNotExist");
        Intrinsics.checkNotNullParameter(resendFailedOrderIncorrect, "resendFailedOrderIncorrect");
        Intrinsics.checkNotNullParameter(otherErrorMsg, "otherErrorMsg");
        return new FacialVerifyStatusData(passNotExist, activationCodeInvalid, passActivated, passStatusInvalid, resendSuccessContent, resendSuccessContentForGeneral, resendFailedFrequently, resendFailedOrderActivated, resendFailedOrderNotExist, resendFailedOrderIncorrect, otherErrorMsg);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FacialVerifyStatusData)) {
            return false;
        }
        FacialVerifyStatusData facialVerifyStatusData = (FacialVerifyStatusData) other;
        return Intrinsics.areEqual(this.passNotExist, facialVerifyStatusData.passNotExist) && Intrinsics.areEqual(this.activationCodeInvalid, facialVerifyStatusData.activationCodeInvalid) && Intrinsics.areEqual(this.passActivated, facialVerifyStatusData.passActivated) && Intrinsics.areEqual(this.passStatusInvalid, facialVerifyStatusData.passStatusInvalid) && Intrinsics.areEqual(this.resendSuccessContent, facialVerifyStatusData.resendSuccessContent) && Intrinsics.areEqual(this.resendSuccessContentForGeneral, facialVerifyStatusData.resendSuccessContentForGeneral) && Intrinsics.areEqual(this.resendFailedFrequently, facialVerifyStatusData.resendFailedFrequently) && Intrinsics.areEqual(this.resendFailedOrderActivated, facialVerifyStatusData.resendFailedOrderActivated) && Intrinsics.areEqual(this.resendFailedOrderNotExist, facialVerifyStatusData.resendFailedOrderNotExist) && Intrinsics.areEqual(this.resendFailedOrderIncorrect, facialVerifyStatusData.resendFailedOrderIncorrect) && Intrinsics.areEqual(this.otherErrorMsg, facialVerifyStatusData.otherErrorMsg);
    }

    public final String getActivationCodeInvalid() {
        return this.activationCodeInvalid;
    }

    public final String getOtherErrorMsg() {
        return this.otherErrorMsg;
    }

    public final String getPassActivated() {
        return this.passActivated;
    }

    public final String getPassNotExist() {
        return this.passNotExist;
    }

    public final String getPassStatusInvalid() {
        return this.passStatusInvalid;
    }

    public final String getResendFailedFrequently() {
        return this.resendFailedFrequently;
    }

    public final String getResendFailedOrderActivated() {
        return this.resendFailedOrderActivated;
    }

    public final String getResendFailedOrderIncorrect() {
        return this.resendFailedOrderIncorrect;
    }

    public final String getResendFailedOrderNotExist() {
        return this.resendFailedOrderNotExist;
    }

    public final String getResendSuccessContent() {
        return this.resendSuccessContent;
    }

    public final String getResendSuccessContentForGeneral() {
        return this.resendSuccessContentForGeneral;
    }

    public int hashCode() {
        return (((((((((((((((((((this.passNotExist.hashCode() * 31) + this.activationCodeInvalid.hashCode()) * 31) + this.passActivated.hashCode()) * 31) + this.passStatusInvalid.hashCode()) * 31) + this.resendSuccessContent.hashCode()) * 31) + this.resendSuccessContentForGeneral.hashCode()) * 31) + this.resendFailedFrequently.hashCode()) * 31) + this.resendFailedOrderActivated.hashCode()) * 31) + this.resendFailedOrderNotExist.hashCode()) * 31) + this.resendFailedOrderIncorrect.hashCode()) * 31) + this.otherErrorMsg.hashCode();
    }

    public String toString() {
        return "FacialVerifyStatusData(passNotExist=" + this.passNotExist + ", activationCodeInvalid=" + this.activationCodeInvalid + ", passActivated=" + this.passActivated + ", passStatusInvalid=" + this.passStatusInvalid + ", resendSuccessContent=" + this.resendSuccessContent + ", resendSuccessContentForGeneral=" + this.resendSuccessContentForGeneral + ", resendFailedFrequently=" + this.resendFailedFrequently + ", resendFailedOrderActivated=" + this.resendFailedOrderActivated + ", resendFailedOrderNotExist=" + this.resendFailedOrderNotExist + ", resendFailedOrderIncorrect=" + this.resendFailedOrderIncorrect + ", otherErrorMsg=" + this.otherErrorMsg + ")";
    }
}
