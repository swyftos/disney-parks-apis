package com.disney.wdpro.support.acp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u001b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\tHÆ\u0003JE\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010#\u001a\u00020\t2\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u0013\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\r\"\u0004\b\u0017\u0010\u000fR\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006)"}, d2 = {"Lcom/disney/wdpro/support/acp/model/MyPlanAPBenefit;", "Ljava/io/Serializable;", "myPlanAPBenefitIcon", "", "myPlanAPBenefitTitle", "myPlanAPBenefitSubTitle", "myPlanAPBenefitButton", "myPlanAPBenefitButtonUrl", "enableMyPlanAPBenefit", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getMyPlanAPBenefitIcon", "()Ljava/lang/String;", "setMyPlanAPBenefitIcon", "(Ljava/lang/String;)V", "getMyPlanAPBenefitTitle", "setMyPlanAPBenefitTitle", "getMyPlanAPBenefitSubTitle", "setMyPlanAPBenefitSubTitle", "getMyPlanAPBenefitButton", "setMyPlanAPBenefitButton", "getMyPlanAPBenefitButtonUrl", "setMyPlanAPBenefitButtonUrl", "getEnableMyPlanAPBenefit", "()Z", "setEnableMyPlanAPBenefit", "(Z)V", "component1", "component2", "component3", "component4", "component5", "component6", UIProperty.action_type_copy, "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class MyPlanAPBenefit implements Serializable {
    private boolean enableMyPlanAPBenefit;
    private String myPlanAPBenefitButton;
    private String myPlanAPBenefitButtonUrl;
    private String myPlanAPBenefitIcon;
    private String myPlanAPBenefitSubTitle;
    private String myPlanAPBenefitTitle;

    public MyPlanAPBenefit(String myPlanAPBenefitIcon, String myPlanAPBenefitTitle, String myPlanAPBenefitSubTitle, String myPlanAPBenefitButton, String myPlanAPBenefitButtonUrl, boolean z) {
        Intrinsics.checkNotNullParameter(myPlanAPBenefitIcon, "myPlanAPBenefitIcon");
        Intrinsics.checkNotNullParameter(myPlanAPBenefitTitle, "myPlanAPBenefitTitle");
        Intrinsics.checkNotNullParameter(myPlanAPBenefitSubTitle, "myPlanAPBenefitSubTitle");
        Intrinsics.checkNotNullParameter(myPlanAPBenefitButton, "myPlanAPBenefitButton");
        Intrinsics.checkNotNullParameter(myPlanAPBenefitButtonUrl, "myPlanAPBenefitButtonUrl");
        this.myPlanAPBenefitIcon = myPlanAPBenefitIcon;
        this.myPlanAPBenefitTitle = myPlanAPBenefitTitle;
        this.myPlanAPBenefitSubTitle = myPlanAPBenefitSubTitle;
        this.myPlanAPBenefitButton = myPlanAPBenefitButton;
        this.myPlanAPBenefitButtonUrl = myPlanAPBenefitButtonUrl;
        this.enableMyPlanAPBenefit = z;
    }

    public static /* synthetic */ MyPlanAPBenefit copy$default(MyPlanAPBenefit myPlanAPBenefit, String str, String str2, String str3, String str4, String str5, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = myPlanAPBenefit.myPlanAPBenefitIcon;
        }
        if ((i & 2) != 0) {
            str2 = myPlanAPBenefit.myPlanAPBenefitTitle;
        }
        if ((i & 4) != 0) {
            str3 = myPlanAPBenefit.myPlanAPBenefitSubTitle;
        }
        if ((i & 8) != 0) {
            str4 = myPlanAPBenefit.myPlanAPBenefitButton;
        }
        if ((i & 16) != 0) {
            str5 = myPlanAPBenefit.myPlanAPBenefitButtonUrl;
        }
        if ((i & 32) != 0) {
            z = myPlanAPBenefit.enableMyPlanAPBenefit;
        }
        String str6 = str5;
        boolean z2 = z;
        return myPlanAPBenefit.copy(str, str2, str3, str4, str6, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMyPlanAPBenefitIcon() {
        return this.myPlanAPBenefitIcon;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMyPlanAPBenefitTitle() {
        return this.myPlanAPBenefitTitle;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMyPlanAPBenefitSubTitle() {
        return this.myPlanAPBenefitSubTitle;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMyPlanAPBenefitButton() {
        return this.myPlanAPBenefitButton;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getMyPlanAPBenefitButtonUrl() {
        return this.myPlanAPBenefitButtonUrl;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getEnableMyPlanAPBenefit() {
        return this.enableMyPlanAPBenefit;
    }

    public final MyPlanAPBenefit copy(String myPlanAPBenefitIcon, String myPlanAPBenefitTitle, String myPlanAPBenefitSubTitle, String myPlanAPBenefitButton, String myPlanAPBenefitButtonUrl, boolean enableMyPlanAPBenefit) {
        Intrinsics.checkNotNullParameter(myPlanAPBenefitIcon, "myPlanAPBenefitIcon");
        Intrinsics.checkNotNullParameter(myPlanAPBenefitTitle, "myPlanAPBenefitTitle");
        Intrinsics.checkNotNullParameter(myPlanAPBenefitSubTitle, "myPlanAPBenefitSubTitle");
        Intrinsics.checkNotNullParameter(myPlanAPBenefitButton, "myPlanAPBenefitButton");
        Intrinsics.checkNotNullParameter(myPlanAPBenefitButtonUrl, "myPlanAPBenefitButtonUrl");
        return new MyPlanAPBenefit(myPlanAPBenefitIcon, myPlanAPBenefitTitle, myPlanAPBenefitSubTitle, myPlanAPBenefitButton, myPlanAPBenefitButtonUrl, enableMyPlanAPBenefit);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MyPlanAPBenefit)) {
            return false;
        }
        MyPlanAPBenefit myPlanAPBenefit = (MyPlanAPBenefit) other;
        return Intrinsics.areEqual(this.myPlanAPBenefitIcon, myPlanAPBenefit.myPlanAPBenefitIcon) && Intrinsics.areEqual(this.myPlanAPBenefitTitle, myPlanAPBenefit.myPlanAPBenefitTitle) && Intrinsics.areEqual(this.myPlanAPBenefitSubTitle, myPlanAPBenefit.myPlanAPBenefitSubTitle) && Intrinsics.areEqual(this.myPlanAPBenefitButton, myPlanAPBenefit.myPlanAPBenefitButton) && Intrinsics.areEqual(this.myPlanAPBenefitButtonUrl, myPlanAPBenefit.myPlanAPBenefitButtonUrl) && this.enableMyPlanAPBenefit == myPlanAPBenefit.enableMyPlanAPBenefit;
    }

    public final boolean getEnableMyPlanAPBenefit() {
        return this.enableMyPlanAPBenefit;
    }

    public final String getMyPlanAPBenefitButton() {
        return this.myPlanAPBenefitButton;
    }

    public final String getMyPlanAPBenefitButtonUrl() {
        return this.myPlanAPBenefitButtonUrl;
    }

    public final String getMyPlanAPBenefitIcon() {
        return this.myPlanAPBenefitIcon;
    }

    public final String getMyPlanAPBenefitSubTitle() {
        return this.myPlanAPBenefitSubTitle;
    }

    public final String getMyPlanAPBenefitTitle() {
        return this.myPlanAPBenefitTitle;
    }

    public int hashCode() {
        return (((((((((this.myPlanAPBenefitIcon.hashCode() * 31) + this.myPlanAPBenefitTitle.hashCode()) * 31) + this.myPlanAPBenefitSubTitle.hashCode()) * 31) + this.myPlanAPBenefitButton.hashCode()) * 31) + this.myPlanAPBenefitButtonUrl.hashCode()) * 31) + Boolean.hashCode(this.enableMyPlanAPBenefit);
    }

    public final void setEnableMyPlanAPBenefit(boolean z) {
        this.enableMyPlanAPBenefit = z;
    }

    public final void setMyPlanAPBenefitButton(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.myPlanAPBenefitButton = str;
    }

    public final void setMyPlanAPBenefitButtonUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.myPlanAPBenefitButtonUrl = str;
    }

    public final void setMyPlanAPBenefitIcon(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.myPlanAPBenefitIcon = str;
    }

    public final void setMyPlanAPBenefitSubTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.myPlanAPBenefitSubTitle = str;
    }

    public final void setMyPlanAPBenefitTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.myPlanAPBenefitTitle = str;
    }

    public String toString() {
        return "MyPlanAPBenefit(myPlanAPBenefitIcon=" + this.myPlanAPBenefitIcon + ", myPlanAPBenefitTitle=" + this.myPlanAPBenefitTitle + ", myPlanAPBenefitSubTitle=" + this.myPlanAPBenefitSubTitle + ", myPlanAPBenefitButton=" + this.myPlanAPBenefitButton + ", myPlanAPBenefitButtonUrl=" + this.myPlanAPBenefitButtonUrl + ", enableMyPlanAPBenefit=" + this.enableMyPlanAPBenefit + ")";
    }
}
