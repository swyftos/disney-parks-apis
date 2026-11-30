package com.disney.wdpro.support.acp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J;\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\rR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\rR\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000b\"\u0004\b\u0015\u0010\r¨\u0006#"}, d2 = {"Lcom/disney/wdpro/support/acp/model/MyPlanEmpty;", "Ljava/io/Serializable;", "myPlanEmptyTitle", "", "myPlanEmptySubtitle", "myPlanEmptyIcon", "myPlanEmptyToHybridPageCTA", "myPlanEmptyToHybridPageUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getMyPlanEmptyTitle", "()Ljava/lang/String;", "setMyPlanEmptyTitle", "(Ljava/lang/String;)V", "getMyPlanEmptySubtitle", "setMyPlanEmptySubtitle", "getMyPlanEmptyIcon", "setMyPlanEmptyIcon", "getMyPlanEmptyToHybridPageCTA", "setMyPlanEmptyToHybridPageCTA", "getMyPlanEmptyToHybridPageUrl", "setMyPlanEmptyToHybridPageUrl", "component1", "component2", "component3", "component4", "component5", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class MyPlanEmpty implements Serializable {
    private String myPlanEmptyIcon;
    private String myPlanEmptySubtitle;
    private String myPlanEmptyTitle;
    private String myPlanEmptyToHybridPageCTA;
    private String myPlanEmptyToHybridPageUrl;

    public MyPlanEmpty(String myPlanEmptyTitle, String myPlanEmptySubtitle, String myPlanEmptyIcon, String myPlanEmptyToHybridPageCTA, String myPlanEmptyToHybridPageUrl) {
        Intrinsics.checkNotNullParameter(myPlanEmptyTitle, "myPlanEmptyTitle");
        Intrinsics.checkNotNullParameter(myPlanEmptySubtitle, "myPlanEmptySubtitle");
        Intrinsics.checkNotNullParameter(myPlanEmptyIcon, "myPlanEmptyIcon");
        Intrinsics.checkNotNullParameter(myPlanEmptyToHybridPageCTA, "myPlanEmptyToHybridPageCTA");
        Intrinsics.checkNotNullParameter(myPlanEmptyToHybridPageUrl, "myPlanEmptyToHybridPageUrl");
        this.myPlanEmptyTitle = myPlanEmptyTitle;
        this.myPlanEmptySubtitle = myPlanEmptySubtitle;
        this.myPlanEmptyIcon = myPlanEmptyIcon;
        this.myPlanEmptyToHybridPageCTA = myPlanEmptyToHybridPageCTA;
        this.myPlanEmptyToHybridPageUrl = myPlanEmptyToHybridPageUrl;
    }

    public static /* synthetic */ MyPlanEmpty copy$default(MyPlanEmpty myPlanEmpty, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = myPlanEmpty.myPlanEmptyTitle;
        }
        if ((i & 2) != 0) {
            str2 = myPlanEmpty.myPlanEmptySubtitle;
        }
        if ((i & 4) != 0) {
            str3 = myPlanEmpty.myPlanEmptyIcon;
        }
        if ((i & 8) != 0) {
            str4 = myPlanEmpty.myPlanEmptyToHybridPageCTA;
        }
        if ((i & 16) != 0) {
            str5 = myPlanEmpty.myPlanEmptyToHybridPageUrl;
        }
        String str6 = str5;
        String str7 = str3;
        return myPlanEmpty.copy(str, str2, str7, str4, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMyPlanEmptyTitle() {
        return this.myPlanEmptyTitle;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMyPlanEmptySubtitle() {
        return this.myPlanEmptySubtitle;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMyPlanEmptyIcon() {
        return this.myPlanEmptyIcon;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMyPlanEmptyToHybridPageCTA() {
        return this.myPlanEmptyToHybridPageCTA;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getMyPlanEmptyToHybridPageUrl() {
        return this.myPlanEmptyToHybridPageUrl;
    }

    public final MyPlanEmpty copy(String myPlanEmptyTitle, String myPlanEmptySubtitle, String myPlanEmptyIcon, String myPlanEmptyToHybridPageCTA, String myPlanEmptyToHybridPageUrl) {
        Intrinsics.checkNotNullParameter(myPlanEmptyTitle, "myPlanEmptyTitle");
        Intrinsics.checkNotNullParameter(myPlanEmptySubtitle, "myPlanEmptySubtitle");
        Intrinsics.checkNotNullParameter(myPlanEmptyIcon, "myPlanEmptyIcon");
        Intrinsics.checkNotNullParameter(myPlanEmptyToHybridPageCTA, "myPlanEmptyToHybridPageCTA");
        Intrinsics.checkNotNullParameter(myPlanEmptyToHybridPageUrl, "myPlanEmptyToHybridPageUrl");
        return new MyPlanEmpty(myPlanEmptyTitle, myPlanEmptySubtitle, myPlanEmptyIcon, myPlanEmptyToHybridPageCTA, myPlanEmptyToHybridPageUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MyPlanEmpty)) {
            return false;
        }
        MyPlanEmpty myPlanEmpty = (MyPlanEmpty) other;
        return Intrinsics.areEqual(this.myPlanEmptyTitle, myPlanEmpty.myPlanEmptyTitle) && Intrinsics.areEqual(this.myPlanEmptySubtitle, myPlanEmpty.myPlanEmptySubtitle) && Intrinsics.areEqual(this.myPlanEmptyIcon, myPlanEmpty.myPlanEmptyIcon) && Intrinsics.areEqual(this.myPlanEmptyToHybridPageCTA, myPlanEmpty.myPlanEmptyToHybridPageCTA) && Intrinsics.areEqual(this.myPlanEmptyToHybridPageUrl, myPlanEmpty.myPlanEmptyToHybridPageUrl);
    }

    public final String getMyPlanEmptyIcon() {
        return this.myPlanEmptyIcon;
    }

    public final String getMyPlanEmptySubtitle() {
        return this.myPlanEmptySubtitle;
    }

    public final String getMyPlanEmptyTitle() {
        return this.myPlanEmptyTitle;
    }

    public final String getMyPlanEmptyToHybridPageCTA() {
        return this.myPlanEmptyToHybridPageCTA;
    }

    public final String getMyPlanEmptyToHybridPageUrl() {
        return this.myPlanEmptyToHybridPageUrl;
    }

    public int hashCode() {
        return (((((((this.myPlanEmptyTitle.hashCode() * 31) + this.myPlanEmptySubtitle.hashCode()) * 31) + this.myPlanEmptyIcon.hashCode()) * 31) + this.myPlanEmptyToHybridPageCTA.hashCode()) * 31) + this.myPlanEmptyToHybridPageUrl.hashCode();
    }

    public final void setMyPlanEmptyIcon(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.myPlanEmptyIcon = str;
    }

    public final void setMyPlanEmptySubtitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.myPlanEmptySubtitle = str;
    }

    public final void setMyPlanEmptyTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.myPlanEmptyTitle = str;
    }

    public final void setMyPlanEmptyToHybridPageCTA(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.myPlanEmptyToHybridPageCTA = str;
    }

    public final void setMyPlanEmptyToHybridPageUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.myPlanEmptyToHybridPageUrl = str;
    }

    public String toString() {
        return "MyPlanEmpty(myPlanEmptyTitle=" + this.myPlanEmptyTitle + ", myPlanEmptySubtitle=" + this.myPlanEmptySubtitle + ", myPlanEmptyIcon=" + this.myPlanEmptyIcon + ", myPlanEmptyToHybridPageCTA=" + this.myPlanEmptyToHybridPageCTA + ", myPlanEmptyToHybridPageUrl=" + this.myPlanEmptyToHybridPageUrl + ")";
    }
}
