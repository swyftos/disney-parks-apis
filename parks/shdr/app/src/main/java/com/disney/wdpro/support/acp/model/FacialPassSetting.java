package com.disney.wdpro.support.acp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.cmp.PKIFailureInfo;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b8\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B»\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\u0006\u0010\u000e\u001a\u00020\u0005\u0012\u0006\u0010\u000f\u001a\u00020\u0005\u0012\u0006\u0010\u0010\u001a\u00020\u0005\u0012\u0006\u0010\u0011\u001a\u00020\u0005\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b \u0010!J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\t\u0010A\u001a\u00020\u0005HÆ\u0003J\t\u0010B\u001a\u00020\u0005HÆ\u0003J\t\u0010C\u001a\u00020\u0005HÆ\u0003J\t\u0010D\u001a\u00020\u0005HÆ\u0003J\t\u0010E\u001a\u00020\u0005HÆ\u0003J\t\u0010F\u001a\u00020\u0005HÆ\u0003J\t\u0010G\u001a\u00020\u0005HÆ\u0003J\t\u0010H\u001a\u00020\u0005HÆ\u0003J\t\u0010I\u001a\u00020\u0005HÆ\u0003J\t\u0010J\u001a\u00020\u0005HÆ\u0003J\t\u0010K\u001a\u00020\u0005HÆ\u0003J\t\u0010L\u001a\u00020\u0005HÆ\u0003J\t\u0010M\u001a\u00020\u0005HÆ\u0003J\t\u0010N\u001a\u00020\u0013HÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0019HÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\u001bHÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\u001dHÆ\u0003J\u000b\u0010T\u001a\u0004\u0018\u00010\u001fHÆ\u0003Jç\u0001\u0010U\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÆ\u0001J\u0013\u0010V\u001a\u00020\u00132\b\u0010W\u001a\u0004\u0018\u00010XHÖ\u0003J\t\u0010Y\u001a\u00020\u0003HÖ\u0001J\t\u0010Z\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b&\u0010%R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b'\u0010%R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b(\u0010%R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b)\u0010%R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b*\u0010%R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b+\u0010%R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b,\u0010%R\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b-\u0010%R\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b.\u0010%R\u0011\u0010\u000f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b/\u0010%R\u0011\u0010\u0010\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b0\u0010%R\u0011\u0010\u0011\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b1\u0010%R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u001b¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u001d¢\u0006\b\n\u0000\u001a\u0004\b<\u0010=R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u001f¢\u0006\b\n\u0000\u001a\u0004\b>\u0010?¨\u0006["}, d2 = {"Lcom/disney/wdpro/support/acp/model/FacialPassSetting;", "Ljava/io/Serializable;", "PrivacyButtonEnableTime", "", "ChildPassButton", "", "ChildPassButtonDescription", "SeniorPassButton", "SeniorPassButtonDescription", "DisabledPassButton", "DisabledPassButtonDescription", "OtherPassButton", "OtherPassButtonDescription", "ChildPassNoteContent", "SeniorPassNoteContent", "DisabledPassNoteContent", "SelectPassAlertTitle", "SelectPassAlertNote", "showSelectPassAlert", "", "successContent", "Lcom/disney/wdpro/support/acp/model/FacialPassSuccessData;", "verifyStatusContent", "Lcom/disney/wdpro/support/acp/model/FacialVerifyStatusData;", "verifyPageContent", "Lcom/disney/wdpro/support/acp/model/FacialVerifyPageContent;", "normalFailedContent", "Lcom/disney/wdpro/support/acp/model/FacialNormalFailedContent;", "activatedFailedContent", "Lcom/disney/wdpro/support/acp/model/FacialActivatedFailedContent;", "apRedeemInfo", "Lcom/disney/wdpro/support/acp/model/FacialActivateInfo;", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLcom/disney/wdpro/support/acp/model/FacialPassSuccessData;Lcom/disney/wdpro/support/acp/model/FacialVerifyStatusData;Lcom/disney/wdpro/support/acp/model/FacialVerifyPageContent;Lcom/disney/wdpro/support/acp/model/FacialNormalFailedContent;Lcom/disney/wdpro/support/acp/model/FacialActivatedFailedContent;Lcom/disney/wdpro/support/acp/model/FacialActivateInfo;)V", "getPrivacyButtonEnableTime", "()I", "getChildPassButton", "()Ljava/lang/String;", "getChildPassButtonDescription", "getSeniorPassButton", "getSeniorPassButtonDescription", "getDisabledPassButton", "getDisabledPassButtonDescription", "getOtherPassButton", "getOtherPassButtonDescription", "getChildPassNoteContent", "getSeniorPassNoteContent", "getDisabledPassNoteContent", "getSelectPassAlertTitle", "getSelectPassAlertNote", "getShowSelectPassAlert", "()Z", "getSuccessContent", "()Lcom/disney/wdpro/support/acp/model/FacialPassSuccessData;", "getVerifyStatusContent", "()Lcom/disney/wdpro/support/acp/model/FacialVerifyStatusData;", "getVerifyPageContent", "()Lcom/disney/wdpro/support/acp/model/FacialVerifyPageContent;", "getNormalFailedContent", "()Lcom/disney/wdpro/support/acp/model/FacialNormalFailedContent;", "getActivatedFailedContent", "()Lcom/disney/wdpro/support/acp/model/FacialActivatedFailedContent;", "getApRedeemInfo", "()Lcom/disney/wdpro/support/acp/model/FacialActivateInfo;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", UIProperty.action_type_copy, "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FacialPassSetting implements Serializable {
    private final String ChildPassButton;
    private final String ChildPassButtonDescription;
    private final String ChildPassNoteContent;
    private final String DisabledPassButton;
    private final String DisabledPassButtonDescription;
    private final String DisabledPassNoteContent;
    private final String OtherPassButton;
    private final String OtherPassButtonDescription;
    private final int PrivacyButtonEnableTime;
    private final String SelectPassAlertNote;
    private final String SelectPassAlertTitle;
    private final String SeniorPassButton;
    private final String SeniorPassButtonDescription;
    private final String SeniorPassNoteContent;
    private final FacialActivatedFailedContent activatedFailedContent;
    private final FacialActivateInfo apRedeemInfo;
    private final FacialNormalFailedContent normalFailedContent;
    private final boolean showSelectPassAlert;
    private final FacialPassSuccessData successContent;
    private final FacialVerifyPageContent verifyPageContent;
    private final FacialVerifyStatusData verifyStatusContent;

    public FacialPassSetting(int i, String ChildPassButton, String ChildPassButtonDescription, String SeniorPassButton, String SeniorPassButtonDescription, String DisabledPassButton, String DisabledPassButtonDescription, String OtherPassButton, String OtherPassButtonDescription, String ChildPassNoteContent, String SeniorPassNoteContent, String DisabledPassNoteContent, String SelectPassAlertTitle, String SelectPassAlertNote, boolean z, FacialPassSuccessData facialPassSuccessData, FacialVerifyStatusData facialVerifyStatusData, FacialVerifyPageContent facialVerifyPageContent, FacialNormalFailedContent facialNormalFailedContent, FacialActivatedFailedContent facialActivatedFailedContent, FacialActivateInfo facialActivateInfo) {
        Intrinsics.checkNotNullParameter(ChildPassButton, "ChildPassButton");
        Intrinsics.checkNotNullParameter(ChildPassButtonDescription, "ChildPassButtonDescription");
        Intrinsics.checkNotNullParameter(SeniorPassButton, "SeniorPassButton");
        Intrinsics.checkNotNullParameter(SeniorPassButtonDescription, "SeniorPassButtonDescription");
        Intrinsics.checkNotNullParameter(DisabledPassButton, "DisabledPassButton");
        Intrinsics.checkNotNullParameter(DisabledPassButtonDescription, "DisabledPassButtonDescription");
        Intrinsics.checkNotNullParameter(OtherPassButton, "OtherPassButton");
        Intrinsics.checkNotNullParameter(OtherPassButtonDescription, "OtherPassButtonDescription");
        Intrinsics.checkNotNullParameter(ChildPassNoteContent, "ChildPassNoteContent");
        Intrinsics.checkNotNullParameter(SeniorPassNoteContent, "SeniorPassNoteContent");
        Intrinsics.checkNotNullParameter(DisabledPassNoteContent, "DisabledPassNoteContent");
        Intrinsics.checkNotNullParameter(SelectPassAlertTitle, "SelectPassAlertTitle");
        Intrinsics.checkNotNullParameter(SelectPassAlertNote, "SelectPassAlertNote");
        this.PrivacyButtonEnableTime = i;
        this.ChildPassButton = ChildPassButton;
        this.ChildPassButtonDescription = ChildPassButtonDescription;
        this.SeniorPassButton = SeniorPassButton;
        this.SeniorPassButtonDescription = SeniorPassButtonDescription;
        this.DisabledPassButton = DisabledPassButton;
        this.DisabledPassButtonDescription = DisabledPassButtonDescription;
        this.OtherPassButton = OtherPassButton;
        this.OtherPassButtonDescription = OtherPassButtonDescription;
        this.ChildPassNoteContent = ChildPassNoteContent;
        this.SeniorPassNoteContent = SeniorPassNoteContent;
        this.DisabledPassNoteContent = DisabledPassNoteContent;
        this.SelectPassAlertTitle = SelectPassAlertTitle;
        this.SelectPassAlertNote = SelectPassAlertNote;
        this.showSelectPassAlert = z;
        this.successContent = facialPassSuccessData;
        this.verifyStatusContent = facialVerifyStatusData;
        this.verifyPageContent = facialVerifyPageContent;
        this.normalFailedContent = facialNormalFailedContent;
        this.activatedFailedContent = facialActivatedFailedContent;
        this.apRedeemInfo = facialActivateInfo;
    }

    public static /* synthetic */ FacialPassSetting copy$default(FacialPassSetting facialPassSetting, int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, boolean z, FacialPassSuccessData facialPassSuccessData, FacialVerifyStatusData facialVerifyStatusData, FacialVerifyPageContent facialVerifyPageContent, FacialNormalFailedContent facialNormalFailedContent, FacialActivatedFailedContent facialActivatedFailedContent, FacialActivateInfo facialActivateInfo, int i2, Object obj) {
        FacialActivateInfo facialActivateInfo2;
        FacialActivatedFailedContent facialActivatedFailedContent2;
        int i3 = (i2 & 1) != 0 ? facialPassSetting.PrivacyButtonEnableTime : i;
        String str14 = (i2 & 2) != 0 ? facialPassSetting.ChildPassButton : str;
        String str15 = (i2 & 4) != 0 ? facialPassSetting.ChildPassButtonDescription : str2;
        String str16 = (i2 & 8) != 0 ? facialPassSetting.SeniorPassButton : str3;
        String str17 = (i2 & 16) != 0 ? facialPassSetting.SeniorPassButtonDescription : str4;
        String str18 = (i2 & 32) != 0 ? facialPassSetting.DisabledPassButton : str5;
        String str19 = (i2 & 64) != 0 ? facialPassSetting.DisabledPassButtonDescription : str6;
        String str20 = (i2 & 128) != 0 ? facialPassSetting.OtherPassButton : str7;
        String str21 = (i2 & 256) != 0 ? facialPassSetting.OtherPassButtonDescription : str8;
        String str22 = (i2 & 512) != 0 ? facialPassSetting.ChildPassNoteContent : str9;
        String str23 = (i2 & 1024) != 0 ? facialPassSetting.SeniorPassNoteContent : str10;
        String str24 = (i2 & 2048) != 0 ? facialPassSetting.DisabledPassNoteContent : str11;
        String str25 = (i2 & 4096) != 0 ? facialPassSetting.SelectPassAlertTitle : str12;
        String str26 = (i2 & 8192) != 0 ? facialPassSetting.SelectPassAlertNote : str13;
        int i4 = i3;
        boolean z2 = (i2 & 16384) != 0 ? facialPassSetting.showSelectPassAlert : z;
        FacialPassSuccessData facialPassSuccessData2 = (i2 & 32768) != 0 ? facialPassSetting.successContent : facialPassSuccessData;
        FacialVerifyStatusData facialVerifyStatusData2 = (i2 & 65536) != 0 ? facialPassSetting.verifyStatusContent : facialVerifyStatusData;
        FacialVerifyPageContent facialVerifyPageContent2 = (i2 & 131072) != 0 ? facialPassSetting.verifyPageContent : facialVerifyPageContent;
        FacialNormalFailedContent facialNormalFailedContent2 = (i2 & 262144) != 0 ? facialPassSetting.normalFailedContent : facialNormalFailedContent;
        FacialActivatedFailedContent facialActivatedFailedContent3 = (i2 & PKIFailureInfo.signerNotTrusted) != 0 ? facialPassSetting.activatedFailedContent : facialActivatedFailedContent;
        if ((i2 & 1048576) != 0) {
            facialActivatedFailedContent2 = facialActivatedFailedContent3;
            facialActivateInfo2 = facialPassSetting.apRedeemInfo;
        } else {
            facialActivateInfo2 = facialActivateInfo;
            facialActivatedFailedContent2 = facialActivatedFailedContent3;
        }
        return facialPassSetting.copy(i4, str14, str15, str16, str17, str18, str19, str20, str21, str22, str23, str24, str25, str26, z2, facialPassSuccessData2, facialVerifyStatusData2, facialVerifyPageContent2, facialNormalFailedContent2, facialActivatedFailedContent2, facialActivateInfo2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getPrivacyButtonEnableTime() {
        return this.PrivacyButtonEnableTime;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getChildPassNoteContent() {
        return this.ChildPassNoteContent;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getSeniorPassNoteContent() {
        return this.SeniorPassNoteContent;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getDisabledPassNoteContent() {
        return this.DisabledPassNoteContent;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getSelectPassAlertTitle() {
        return this.SelectPassAlertTitle;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getSelectPassAlertNote() {
        return this.SelectPassAlertNote;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final boolean getShowSelectPassAlert() {
        return this.showSelectPassAlert;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final FacialPassSuccessData getSuccessContent() {
        return this.successContent;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final FacialVerifyStatusData getVerifyStatusContent() {
        return this.verifyStatusContent;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final FacialVerifyPageContent getVerifyPageContent() {
        return this.verifyPageContent;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final FacialNormalFailedContent getNormalFailedContent() {
        return this.normalFailedContent;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getChildPassButton() {
        return this.ChildPassButton;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final FacialActivatedFailedContent getActivatedFailedContent() {
        return this.activatedFailedContent;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final FacialActivateInfo getApRedeemInfo() {
        return this.apRedeemInfo;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getChildPassButtonDescription() {
        return this.ChildPassButtonDescription;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSeniorPassButton() {
        return this.SeniorPassButton;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSeniorPassButtonDescription() {
        return this.SeniorPassButtonDescription;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDisabledPassButton() {
        return this.DisabledPassButton;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDisabledPassButtonDescription() {
        return this.DisabledPassButtonDescription;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getOtherPassButton() {
        return this.OtherPassButton;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getOtherPassButtonDescription() {
        return this.OtherPassButtonDescription;
    }

    public final FacialPassSetting copy(int PrivacyButtonEnableTime, String ChildPassButton, String ChildPassButtonDescription, String SeniorPassButton, String SeniorPassButtonDescription, String DisabledPassButton, String DisabledPassButtonDescription, String OtherPassButton, String OtherPassButtonDescription, String ChildPassNoteContent, String SeniorPassNoteContent, String DisabledPassNoteContent, String SelectPassAlertTitle, String SelectPassAlertNote, boolean showSelectPassAlert, FacialPassSuccessData successContent, FacialVerifyStatusData verifyStatusContent, FacialVerifyPageContent verifyPageContent, FacialNormalFailedContent normalFailedContent, FacialActivatedFailedContent activatedFailedContent, FacialActivateInfo apRedeemInfo) {
        Intrinsics.checkNotNullParameter(ChildPassButton, "ChildPassButton");
        Intrinsics.checkNotNullParameter(ChildPassButtonDescription, "ChildPassButtonDescription");
        Intrinsics.checkNotNullParameter(SeniorPassButton, "SeniorPassButton");
        Intrinsics.checkNotNullParameter(SeniorPassButtonDescription, "SeniorPassButtonDescription");
        Intrinsics.checkNotNullParameter(DisabledPassButton, "DisabledPassButton");
        Intrinsics.checkNotNullParameter(DisabledPassButtonDescription, "DisabledPassButtonDescription");
        Intrinsics.checkNotNullParameter(OtherPassButton, "OtherPassButton");
        Intrinsics.checkNotNullParameter(OtherPassButtonDescription, "OtherPassButtonDescription");
        Intrinsics.checkNotNullParameter(ChildPassNoteContent, "ChildPassNoteContent");
        Intrinsics.checkNotNullParameter(SeniorPassNoteContent, "SeniorPassNoteContent");
        Intrinsics.checkNotNullParameter(DisabledPassNoteContent, "DisabledPassNoteContent");
        Intrinsics.checkNotNullParameter(SelectPassAlertTitle, "SelectPassAlertTitle");
        Intrinsics.checkNotNullParameter(SelectPassAlertNote, "SelectPassAlertNote");
        return new FacialPassSetting(PrivacyButtonEnableTime, ChildPassButton, ChildPassButtonDescription, SeniorPassButton, SeniorPassButtonDescription, DisabledPassButton, DisabledPassButtonDescription, OtherPassButton, OtherPassButtonDescription, ChildPassNoteContent, SeniorPassNoteContent, DisabledPassNoteContent, SelectPassAlertTitle, SelectPassAlertNote, showSelectPassAlert, successContent, verifyStatusContent, verifyPageContent, normalFailedContent, activatedFailedContent, apRedeemInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FacialPassSetting)) {
            return false;
        }
        FacialPassSetting facialPassSetting = (FacialPassSetting) other;
        return this.PrivacyButtonEnableTime == facialPassSetting.PrivacyButtonEnableTime && Intrinsics.areEqual(this.ChildPassButton, facialPassSetting.ChildPassButton) && Intrinsics.areEqual(this.ChildPassButtonDescription, facialPassSetting.ChildPassButtonDescription) && Intrinsics.areEqual(this.SeniorPassButton, facialPassSetting.SeniorPassButton) && Intrinsics.areEqual(this.SeniorPassButtonDescription, facialPassSetting.SeniorPassButtonDescription) && Intrinsics.areEqual(this.DisabledPassButton, facialPassSetting.DisabledPassButton) && Intrinsics.areEqual(this.DisabledPassButtonDescription, facialPassSetting.DisabledPassButtonDescription) && Intrinsics.areEqual(this.OtherPassButton, facialPassSetting.OtherPassButton) && Intrinsics.areEqual(this.OtherPassButtonDescription, facialPassSetting.OtherPassButtonDescription) && Intrinsics.areEqual(this.ChildPassNoteContent, facialPassSetting.ChildPassNoteContent) && Intrinsics.areEqual(this.SeniorPassNoteContent, facialPassSetting.SeniorPassNoteContent) && Intrinsics.areEqual(this.DisabledPassNoteContent, facialPassSetting.DisabledPassNoteContent) && Intrinsics.areEqual(this.SelectPassAlertTitle, facialPassSetting.SelectPassAlertTitle) && Intrinsics.areEqual(this.SelectPassAlertNote, facialPassSetting.SelectPassAlertNote) && this.showSelectPassAlert == facialPassSetting.showSelectPassAlert && Intrinsics.areEqual(this.successContent, facialPassSetting.successContent) && Intrinsics.areEqual(this.verifyStatusContent, facialPassSetting.verifyStatusContent) && Intrinsics.areEqual(this.verifyPageContent, facialPassSetting.verifyPageContent) && Intrinsics.areEqual(this.normalFailedContent, facialPassSetting.normalFailedContent) && Intrinsics.areEqual(this.activatedFailedContent, facialPassSetting.activatedFailedContent) && Intrinsics.areEqual(this.apRedeemInfo, facialPassSetting.apRedeemInfo);
    }

    public final FacialActivatedFailedContent getActivatedFailedContent() {
        return this.activatedFailedContent;
    }

    public final FacialActivateInfo getApRedeemInfo() {
        return this.apRedeemInfo;
    }

    public final String getChildPassButton() {
        return this.ChildPassButton;
    }

    public final String getChildPassButtonDescription() {
        return this.ChildPassButtonDescription;
    }

    public final String getChildPassNoteContent() {
        return this.ChildPassNoteContent;
    }

    public final String getDisabledPassButton() {
        return this.DisabledPassButton;
    }

    public final String getDisabledPassButtonDescription() {
        return this.DisabledPassButtonDescription;
    }

    public final String getDisabledPassNoteContent() {
        return this.DisabledPassNoteContent;
    }

    public final FacialNormalFailedContent getNormalFailedContent() {
        return this.normalFailedContent;
    }

    public final String getOtherPassButton() {
        return this.OtherPassButton;
    }

    public final String getOtherPassButtonDescription() {
        return this.OtherPassButtonDescription;
    }

    public final int getPrivacyButtonEnableTime() {
        return this.PrivacyButtonEnableTime;
    }

    public final String getSelectPassAlertNote() {
        return this.SelectPassAlertNote;
    }

    public final String getSelectPassAlertTitle() {
        return this.SelectPassAlertTitle;
    }

    public final String getSeniorPassButton() {
        return this.SeniorPassButton;
    }

    public final String getSeniorPassButtonDescription() {
        return this.SeniorPassButtonDescription;
    }

    public final String getSeniorPassNoteContent() {
        return this.SeniorPassNoteContent;
    }

    public final boolean getShowSelectPassAlert() {
        return this.showSelectPassAlert;
    }

    public final FacialPassSuccessData getSuccessContent() {
        return this.successContent;
    }

    public final FacialVerifyPageContent getVerifyPageContent() {
        return this.verifyPageContent;
    }

    public final FacialVerifyStatusData getVerifyStatusContent() {
        return this.verifyStatusContent;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((((((((((((Integer.hashCode(this.PrivacyButtonEnableTime) * 31) + this.ChildPassButton.hashCode()) * 31) + this.ChildPassButtonDescription.hashCode()) * 31) + this.SeniorPassButton.hashCode()) * 31) + this.SeniorPassButtonDescription.hashCode()) * 31) + this.DisabledPassButton.hashCode()) * 31) + this.DisabledPassButtonDescription.hashCode()) * 31) + this.OtherPassButton.hashCode()) * 31) + this.OtherPassButtonDescription.hashCode()) * 31) + this.ChildPassNoteContent.hashCode()) * 31) + this.SeniorPassNoteContent.hashCode()) * 31) + this.DisabledPassNoteContent.hashCode()) * 31) + this.SelectPassAlertTitle.hashCode()) * 31) + this.SelectPassAlertNote.hashCode()) * 31) + Boolean.hashCode(this.showSelectPassAlert)) * 31;
        FacialPassSuccessData facialPassSuccessData = this.successContent;
        int iHashCode2 = (iHashCode + (facialPassSuccessData == null ? 0 : facialPassSuccessData.hashCode())) * 31;
        FacialVerifyStatusData facialVerifyStatusData = this.verifyStatusContent;
        int iHashCode3 = (iHashCode2 + (facialVerifyStatusData == null ? 0 : facialVerifyStatusData.hashCode())) * 31;
        FacialVerifyPageContent facialVerifyPageContent = this.verifyPageContent;
        int iHashCode4 = (iHashCode3 + (facialVerifyPageContent == null ? 0 : facialVerifyPageContent.hashCode())) * 31;
        FacialNormalFailedContent facialNormalFailedContent = this.normalFailedContent;
        int iHashCode5 = (iHashCode4 + (facialNormalFailedContent == null ? 0 : facialNormalFailedContent.hashCode())) * 31;
        FacialActivatedFailedContent facialActivatedFailedContent = this.activatedFailedContent;
        int iHashCode6 = (iHashCode5 + (facialActivatedFailedContent == null ? 0 : facialActivatedFailedContent.hashCode())) * 31;
        FacialActivateInfo facialActivateInfo = this.apRedeemInfo;
        return iHashCode6 + (facialActivateInfo != null ? facialActivateInfo.hashCode() : 0);
    }

    public String toString() {
        return "FacialPassSetting(PrivacyButtonEnableTime=" + this.PrivacyButtonEnableTime + ", ChildPassButton=" + this.ChildPassButton + ", ChildPassButtonDescription=" + this.ChildPassButtonDescription + ", SeniorPassButton=" + this.SeniorPassButton + ", SeniorPassButtonDescription=" + this.SeniorPassButtonDescription + ", DisabledPassButton=" + this.DisabledPassButton + ", DisabledPassButtonDescription=" + this.DisabledPassButtonDescription + ", OtherPassButton=" + this.OtherPassButton + ", OtherPassButtonDescription=" + this.OtherPassButtonDescription + ", ChildPassNoteContent=" + this.ChildPassNoteContent + ", SeniorPassNoteContent=" + this.SeniorPassNoteContent + ", DisabledPassNoteContent=" + this.DisabledPassNoteContent + ", SelectPassAlertTitle=" + this.SelectPassAlertTitle + ", SelectPassAlertNote=" + this.SelectPassAlertNote + ", showSelectPassAlert=" + this.showSelectPassAlert + ", successContent=" + this.successContent + ", verifyStatusContent=" + this.verifyStatusContent + ", verifyPageContent=" + this.verifyPageContent + ", normalFailedContent=" + this.normalFailedContent + ", activatedFailedContent=" + this.activatedFailedContent + ", apRedeemInfo=" + this.apRedeemInfo + ")";
    }
}
