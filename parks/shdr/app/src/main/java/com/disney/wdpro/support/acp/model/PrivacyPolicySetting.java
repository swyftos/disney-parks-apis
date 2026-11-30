package com.disney.wdpro.support.acp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003JE\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006 "}, d2 = {"Lcom/disney/wdpro/support/acp/model/PrivacyPolicySetting;", "Ljava/io/Serializable;", "privacyPolicyTitle", "", "privacyPolicyContent", "privacyPolicyVersion", "confirmBtnText", "denyBtnText", "updatePrivacyPolicyTitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPrivacyPolicyTitle", "()Ljava/lang/String;", "getPrivacyPolicyContent", "getPrivacyPolicyVersion", "getConfirmBtnText", "getDenyBtnText", "getUpdatePrivacyPolicyTitle", "component1", "component2", "component3", "component4", "component5", "component6", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PrivacyPolicySetting implements Serializable {
    private final String confirmBtnText;
    private final String denyBtnText;
    private final String privacyPolicyContent;
    private final String privacyPolicyTitle;
    private final String privacyPolicyVersion;
    private final String updatePrivacyPolicyTitle;

    public PrivacyPolicySetting(String privacyPolicyTitle, String privacyPolicyContent, String privacyPolicyVersion, String confirmBtnText, String denyBtnText, String updatePrivacyPolicyTitle) {
        Intrinsics.checkNotNullParameter(privacyPolicyTitle, "privacyPolicyTitle");
        Intrinsics.checkNotNullParameter(privacyPolicyContent, "privacyPolicyContent");
        Intrinsics.checkNotNullParameter(privacyPolicyVersion, "privacyPolicyVersion");
        Intrinsics.checkNotNullParameter(confirmBtnText, "confirmBtnText");
        Intrinsics.checkNotNullParameter(denyBtnText, "denyBtnText");
        Intrinsics.checkNotNullParameter(updatePrivacyPolicyTitle, "updatePrivacyPolicyTitle");
        this.privacyPolicyTitle = privacyPolicyTitle;
        this.privacyPolicyContent = privacyPolicyContent;
        this.privacyPolicyVersion = privacyPolicyVersion;
        this.confirmBtnText = confirmBtnText;
        this.denyBtnText = denyBtnText;
        this.updatePrivacyPolicyTitle = updatePrivacyPolicyTitle;
    }

    public static /* synthetic */ PrivacyPolicySetting copy$default(PrivacyPolicySetting privacyPolicySetting, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = privacyPolicySetting.privacyPolicyTitle;
        }
        if ((i & 2) != 0) {
            str2 = privacyPolicySetting.privacyPolicyContent;
        }
        if ((i & 4) != 0) {
            str3 = privacyPolicySetting.privacyPolicyVersion;
        }
        if ((i & 8) != 0) {
            str4 = privacyPolicySetting.confirmBtnText;
        }
        if ((i & 16) != 0) {
            str5 = privacyPolicySetting.denyBtnText;
        }
        if ((i & 32) != 0) {
            str6 = privacyPolicySetting.updatePrivacyPolicyTitle;
        }
        String str7 = str5;
        String str8 = str6;
        return privacyPolicySetting.copy(str, str2, str3, str4, str7, str8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPrivacyPolicyTitle() {
        return this.privacyPolicyTitle;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPrivacyPolicyContent() {
        return this.privacyPolicyContent;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPrivacyPolicyVersion() {
        return this.privacyPolicyVersion;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getConfirmBtnText() {
        return this.confirmBtnText;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDenyBtnText() {
        return this.denyBtnText;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getUpdatePrivacyPolicyTitle() {
        return this.updatePrivacyPolicyTitle;
    }

    public final PrivacyPolicySetting copy(String privacyPolicyTitle, String privacyPolicyContent, String privacyPolicyVersion, String confirmBtnText, String denyBtnText, String updatePrivacyPolicyTitle) {
        Intrinsics.checkNotNullParameter(privacyPolicyTitle, "privacyPolicyTitle");
        Intrinsics.checkNotNullParameter(privacyPolicyContent, "privacyPolicyContent");
        Intrinsics.checkNotNullParameter(privacyPolicyVersion, "privacyPolicyVersion");
        Intrinsics.checkNotNullParameter(confirmBtnText, "confirmBtnText");
        Intrinsics.checkNotNullParameter(denyBtnText, "denyBtnText");
        Intrinsics.checkNotNullParameter(updatePrivacyPolicyTitle, "updatePrivacyPolicyTitle");
        return new PrivacyPolicySetting(privacyPolicyTitle, privacyPolicyContent, privacyPolicyVersion, confirmBtnText, denyBtnText, updatePrivacyPolicyTitle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PrivacyPolicySetting)) {
            return false;
        }
        PrivacyPolicySetting privacyPolicySetting = (PrivacyPolicySetting) other;
        return Intrinsics.areEqual(this.privacyPolicyTitle, privacyPolicySetting.privacyPolicyTitle) && Intrinsics.areEqual(this.privacyPolicyContent, privacyPolicySetting.privacyPolicyContent) && Intrinsics.areEqual(this.privacyPolicyVersion, privacyPolicySetting.privacyPolicyVersion) && Intrinsics.areEqual(this.confirmBtnText, privacyPolicySetting.confirmBtnText) && Intrinsics.areEqual(this.denyBtnText, privacyPolicySetting.denyBtnText) && Intrinsics.areEqual(this.updatePrivacyPolicyTitle, privacyPolicySetting.updatePrivacyPolicyTitle);
    }

    public final String getConfirmBtnText() {
        return this.confirmBtnText;
    }

    public final String getDenyBtnText() {
        return this.denyBtnText;
    }

    public final String getPrivacyPolicyContent() {
        return this.privacyPolicyContent;
    }

    public final String getPrivacyPolicyTitle() {
        return this.privacyPolicyTitle;
    }

    public final String getPrivacyPolicyVersion() {
        return this.privacyPolicyVersion;
    }

    public final String getUpdatePrivacyPolicyTitle() {
        return this.updatePrivacyPolicyTitle;
    }

    public int hashCode() {
        return (((((((((this.privacyPolicyTitle.hashCode() * 31) + this.privacyPolicyContent.hashCode()) * 31) + this.privacyPolicyVersion.hashCode()) * 31) + this.confirmBtnText.hashCode()) * 31) + this.denyBtnText.hashCode()) * 31) + this.updatePrivacyPolicyTitle.hashCode();
    }

    public String toString() {
        return "PrivacyPolicySetting(privacyPolicyTitle=" + this.privacyPolicyTitle + ", privacyPolicyContent=" + this.privacyPolicyContent + ", privacyPolicyVersion=" + this.privacyPolicyVersion + ", confirmBtnText=" + this.confirmBtnText + ", denyBtnText=" + this.denyBtnText + ", updatePrivacyPolicyTitle=" + this.updatePrivacyPolicyTitle + ")";
    }
}
