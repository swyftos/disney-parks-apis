package com.disney.wdpro.support.acp.model.easyLogin;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003J9\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/support/acp/model/easyLogin/EasyLoginPageConfig;", "Ljava/io/Serializable;", "title", "", "loginButton", "otherLogin", "tandC", "Lcom/disney/wdpro/support/acp/model/easyLogin/TandCDialogInfo;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/acp/model/easyLogin/TandCDialogInfo;)V", "getTitle", "()Ljava/lang/String;", "getLoginButton", "getOtherLogin", "getTandC", "()Lcom/disney/wdpro/support/acp/model/easyLogin/TandCDialogInfo;", "component1", "component2", "component3", "component4", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class EasyLoginPageConfig implements Serializable {
    private final String loginButton;
    private final String otherLogin;
    private final TandCDialogInfo tandC;
    private final String title;

    public EasyLoginPageConfig(String str, String str2, String str3, TandCDialogInfo tandCDialogInfo) {
        this.title = str;
        this.loginButton = str2;
        this.otherLogin = str3;
        this.tandC = tandCDialogInfo;
    }

    public static /* synthetic */ EasyLoginPageConfig copy$default(EasyLoginPageConfig easyLoginPageConfig, String str, String str2, String str3, TandCDialogInfo tandCDialogInfo, int i, Object obj) {
        if ((i & 1) != 0) {
            str = easyLoginPageConfig.title;
        }
        if ((i & 2) != 0) {
            str2 = easyLoginPageConfig.loginButton;
        }
        if ((i & 4) != 0) {
            str3 = easyLoginPageConfig.otherLogin;
        }
        if ((i & 8) != 0) {
            tandCDialogInfo = easyLoginPageConfig.tandC;
        }
        return easyLoginPageConfig.copy(str, str2, str3, tandCDialogInfo);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLoginButton() {
        return this.loginButton;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOtherLogin() {
        return this.otherLogin;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final TandCDialogInfo getTandC() {
        return this.tandC;
    }

    public final EasyLoginPageConfig copy(String title, String loginButton, String otherLogin, TandCDialogInfo tandC) {
        return new EasyLoginPageConfig(title, loginButton, otherLogin, tandC);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EasyLoginPageConfig)) {
            return false;
        }
        EasyLoginPageConfig easyLoginPageConfig = (EasyLoginPageConfig) other;
        return Intrinsics.areEqual(this.title, easyLoginPageConfig.title) && Intrinsics.areEqual(this.loginButton, easyLoginPageConfig.loginButton) && Intrinsics.areEqual(this.otherLogin, easyLoginPageConfig.otherLogin) && Intrinsics.areEqual(this.tandC, easyLoginPageConfig.tandC);
    }

    public final String getLoginButton() {
        return this.loginButton;
    }

    public final String getOtherLogin() {
        return this.otherLogin;
    }

    public final TandCDialogInfo getTandC() {
        return this.tandC;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.loginButton;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.otherLogin;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        TandCDialogInfo tandCDialogInfo = this.tandC;
        return iHashCode3 + (tandCDialogInfo != null ? tandCDialogInfo.hashCode() : 0);
    }

    public String toString() {
        return "EasyLoginPageConfig(title=" + this.title + ", loginButton=" + this.loginButton + ", otherLogin=" + this.otherLogin + ", tandC=" + this.tandC + ")";
    }
}
