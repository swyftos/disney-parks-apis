package com.disney.wdpro.support.acp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003JE\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006 "}, d2 = {"Lcom/disney/wdpro/support/acp/model/FacialVerifyPageContent;", "Ljava/io/Serializable;", "termsAndConditionsTitle", "", "termsAndConditionsContent", "resendCodeTermsAndConditionsTitle", "resendCodeTermsAndConditionsContent", "resendCodeNotReceiveButtonText", "resendCodeNotReceivePopupText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTermsAndConditionsTitle", "()Ljava/lang/String;", "getTermsAndConditionsContent", "getResendCodeTermsAndConditionsTitle", "getResendCodeTermsAndConditionsContent", "getResendCodeNotReceiveButtonText", "getResendCodeNotReceivePopupText", "component1", "component2", "component3", "component4", "component5", "component6", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FacialVerifyPageContent implements Serializable {
    private final String resendCodeNotReceiveButtonText;
    private final String resendCodeNotReceivePopupText;
    private final String resendCodeTermsAndConditionsContent;
    private final String resendCodeTermsAndConditionsTitle;
    private final String termsAndConditionsContent;
    private final String termsAndConditionsTitle;

    public FacialVerifyPageContent(String termsAndConditionsTitle, String termsAndConditionsContent, String resendCodeTermsAndConditionsTitle, String resendCodeTermsAndConditionsContent, String resendCodeNotReceiveButtonText, String resendCodeNotReceivePopupText) {
        Intrinsics.checkNotNullParameter(termsAndConditionsTitle, "termsAndConditionsTitle");
        Intrinsics.checkNotNullParameter(termsAndConditionsContent, "termsAndConditionsContent");
        Intrinsics.checkNotNullParameter(resendCodeTermsAndConditionsTitle, "resendCodeTermsAndConditionsTitle");
        Intrinsics.checkNotNullParameter(resendCodeTermsAndConditionsContent, "resendCodeTermsAndConditionsContent");
        Intrinsics.checkNotNullParameter(resendCodeNotReceiveButtonText, "resendCodeNotReceiveButtonText");
        Intrinsics.checkNotNullParameter(resendCodeNotReceivePopupText, "resendCodeNotReceivePopupText");
        this.termsAndConditionsTitle = termsAndConditionsTitle;
        this.termsAndConditionsContent = termsAndConditionsContent;
        this.resendCodeTermsAndConditionsTitle = resendCodeTermsAndConditionsTitle;
        this.resendCodeTermsAndConditionsContent = resendCodeTermsAndConditionsContent;
        this.resendCodeNotReceiveButtonText = resendCodeNotReceiveButtonText;
        this.resendCodeNotReceivePopupText = resendCodeNotReceivePopupText;
    }

    public static /* synthetic */ FacialVerifyPageContent copy$default(FacialVerifyPageContent facialVerifyPageContent, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = facialVerifyPageContent.termsAndConditionsTitle;
        }
        if ((i & 2) != 0) {
            str2 = facialVerifyPageContent.termsAndConditionsContent;
        }
        if ((i & 4) != 0) {
            str3 = facialVerifyPageContent.resendCodeTermsAndConditionsTitle;
        }
        if ((i & 8) != 0) {
            str4 = facialVerifyPageContent.resendCodeTermsAndConditionsContent;
        }
        if ((i & 16) != 0) {
            str5 = facialVerifyPageContent.resendCodeNotReceiveButtonText;
        }
        if ((i & 32) != 0) {
            str6 = facialVerifyPageContent.resendCodeNotReceivePopupText;
        }
        String str7 = str5;
        String str8 = str6;
        return facialVerifyPageContent.copy(str, str2, str3, str4, str7, str8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTermsAndConditionsTitle() {
        return this.termsAndConditionsTitle;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTermsAndConditionsContent() {
        return this.termsAndConditionsContent;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getResendCodeTermsAndConditionsTitle() {
        return this.resendCodeTermsAndConditionsTitle;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getResendCodeTermsAndConditionsContent() {
        return this.resendCodeTermsAndConditionsContent;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getResendCodeNotReceiveButtonText() {
        return this.resendCodeNotReceiveButtonText;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getResendCodeNotReceivePopupText() {
        return this.resendCodeNotReceivePopupText;
    }

    public final FacialVerifyPageContent copy(String termsAndConditionsTitle, String termsAndConditionsContent, String resendCodeTermsAndConditionsTitle, String resendCodeTermsAndConditionsContent, String resendCodeNotReceiveButtonText, String resendCodeNotReceivePopupText) {
        Intrinsics.checkNotNullParameter(termsAndConditionsTitle, "termsAndConditionsTitle");
        Intrinsics.checkNotNullParameter(termsAndConditionsContent, "termsAndConditionsContent");
        Intrinsics.checkNotNullParameter(resendCodeTermsAndConditionsTitle, "resendCodeTermsAndConditionsTitle");
        Intrinsics.checkNotNullParameter(resendCodeTermsAndConditionsContent, "resendCodeTermsAndConditionsContent");
        Intrinsics.checkNotNullParameter(resendCodeNotReceiveButtonText, "resendCodeNotReceiveButtonText");
        Intrinsics.checkNotNullParameter(resendCodeNotReceivePopupText, "resendCodeNotReceivePopupText");
        return new FacialVerifyPageContent(termsAndConditionsTitle, termsAndConditionsContent, resendCodeTermsAndConditionsTitle, resendCodeTermsAndConditionsContent, resendCodeNotReceiveButtonText, resendCodeNotReceivePopupText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FacialVerifyPageContent)) {
            return false;
        }
        FacialVerifyPageContent facialVerifyPageContent = (FacialVerifyPageContent) other;
        return Intrinsics.areEqual(this.termsAndConditionsTitle, facialVerifyPageContent.termsAndConditionsTitle) && Intrinsics.areEqual(this.termsAndConditionsContent, facialVerifyPageContent.termsAndConditionsContent) && Intrinsics.areEqual(this.resendCodeTermsAndConditionsTitle, facialVerifyPageContent.resendCodeTermsAndConditionsTitle) && Intrinsics.areEqual(this.resendCodeTermsAndConditionsContent, facialVerifyPageContent.resendCodeTermsAndConditionsContent) && Intrinsics.areEqual(this.resendCodeNotReceiveButtonText, facialVerifyPageContent.resendCodeNotReceiveButtonText) && Intrinsics.areEqual(this.resendCodeNotReceivePopupText, facialVerifyPageContent.resendCodeNotReceivePopupText);
    }

    public final String getResendCodeNotReceiveButtonText() {
        return this.resendCodeNotReceiveButtonText;
    }

    public final String getResendCodeNotReceivePopupText() {
        return this.resendCodeNotReceivePopupText;
    }

    public final String getResendCodeTermsAndConditionsContent() {
        return this.resendCodeTermsAndConditionsContent;
    }

    public final String getResendCodeTermsAndConditionsTitle() {
        return this.resendCodeTermsAndConditionsTitle;
    }

    public final String getTermsAndConditionsContent() {
        return this.termsAndConditionsContent;
    }

    public final String getTermsAndConditionsTitle() {
        return this.termsAndConditionsTitle;
    }

    public int hashCode() {
        return (((((((((this.termsAndConditionsTitle.hashCode() * 31) + this.termsAndConditionsContent.hashCode()) * 31) + this.resendCodeTermsAndConditionsTitle.hashCode()) * 31) + this.resendCodeTermsAndConditionsContent.hashCode()) * 31) + this.resendCodeNotReceiveButtonText.hashCode()) * 31) + this.resendCodeNotReceivePopupText.hashCode();
    }

    public String toString() {
        return "FacialVerifyPageContent(termsAndConditionsTitle=" + this.termsAndConditionsTitle + ", termsAndConditionsContent=" + this.termsAndConditionsContent + ", resendCodeTermsAndConditionsTitle=" + this.resendCodeTermsAndConditionsTitle + ", resendCodeTermsAndConditionsContent=" + this.resendCodeTermsAndConditionsContent + ", resendCodeNotReceiveButtonText=" + this.resendCodeNotReceiveButtonText + ", resendCodeNotReceivePopupText=" + this.resendCodeNotReceivePopupText + ")";
    }
}
