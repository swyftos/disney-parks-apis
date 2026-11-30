package com.disney.wdpro.support.acp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/support/acp/model/MyPlanEmptySetting;", "Ljava/io/Serializable;", "myPlanEmptyIcon", "", "myPlanEmptyTitle", "myPlanEmptySubtitle", "enableRecommendation", "", "enablePromotionCard", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)V", "getMyPlanEmptyIcon", "()Ljava/lang/String;", "getMyPlanEmptyTitle", "getMyPlanEmptySubtitle", "getEnableRecommendation", "()Z", "getEnablePromotionCard", "component1", "component2", "component3", "component4", "component5", UIProperty.action_type_copy, "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class MyPlanEmptySetting implements Serializable {
    private final boolean enablePromotionCard;
    private final boolean enableRecommendation;
    private final String myPlanEmptyIcon;
    private final String myPlanEmptySubtitle;
    private final String myPlanEmptyTitle;

    public MyPlanEmptySetting(String myPlanEmptyIcon, String myPlanEmptyTitle, String myPlanEmptySubtitle, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(myPlanEmptyIcon, "myPlanEmptyIcon");
        Intrinsics.checkNotNullParameter(myPlanEmptyTitle, "myPlanEmptyTitle");
        Intrinsics.checkNotNullParameter(myPlanEmptySubtitle, "myPlanEmptySubtitle");
        this.myPlanEmptyIcon = myPlanEmptyIcon;
        this.myPlanEmptyTitle = myPlanEmptyTitle;
        this.myPlanEmptySubtitle = myPlanEmptySubtitle;
        this.enableRecommendation = z;
        this.enablePromotionCard = z2;
    }

    public static /* synthetic */ MyPlanEmptySetting copy$default(MyPlanEmptySetting myPlanEmptySetting, String str, String str2, String str3, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = myPlanEmptySetting.myPlanEmptyIcon;
        }
        if ((i & 2) != 0) {
            str2 = myPlanEmptySetting.myPlanEmptyTitle;
        }
        if ((i & 4) != 0) {
            str3 = myPlanEmptySetting.myPlanEmptySubtitle;
        }
        if ((i & 8) != 0) {
            z = myPlanEmptySetting.enableRecommendation;
        }
        if ((i & 16) != 0) {
            z2 = myPlanEmptySetting.enablePromotionCard;
        }
        boolean z3 = z2;
        String str4 = str3;
        return myPlanEmptySetting.copy(str, str2, str4, z, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMyPlanEmptyIcon() {
        return this.myPlanEmptyIcon;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMyPlanEmptyTitle() {
        return this.myPlanEmptyTitle;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMyPlanEmptySubtitle() {
        return this.myPlanEmptySubtitle;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getEnableRecommendation() {
        return this.enableRecommendation;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getEnablePromotionCard() {
        return this.enablePromotionCard;
    }

    public final MyPlanEmptySetting copy(String myPlanEmptyIcon, String myPlanEmptyTitle, String myPlanEmptySubtitle, boolean enableRecommendation, boolean enablePromotionCard) {
        Intrinsics.checkNotNullParameter(myPlanEmptyIcon, "myPlanEmptyIcon");
        Intrinsics.checkNotNullParameter(myPlanEmptyTitle, "myPlanEmptyTitle");
        Intrinsics.checkNotNullParameter(myPlanEmptySubtitle, "myPlanEmptySubtitle");
        return new MyPlanEmptySetting(myPlanEmptyIcon, myPlanEmptyTitle, myPlanEmptySubtitle, enableRecommendation, enablePromotionCard);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MyPlanEmptySetting)) {
            return false;
        }
        MyPlanEmptySetting myPlanEmptySetting = (MyPlanEmptySetting) other;
        return Intrinsics.areEqual(this.myPlanEmptyIcon, myPlanEmptySetting.myPlanEmptyIcon) && Intrinsics.areEqual(this.myPlanEmptyTitle, myPlanEmptySetting.myPlanEmptyTitle) && Intrinsics.areEqual(this.myPlanEmptySubtitle, myPlanEmptySetting.myPlanEmptySubtitle) && this.enableRecommendation == myPlanEmptySetting.enableRecommendation && this.enablePromotionCard == myPlanEmptySetting.enablePromotionCard;
    }

    public final boolean getEnablePromotionCard() {
        return this.enablePromotionCard;
    }

    public final boolean getEnableRecommendation() {
        return this.enableRecommendation;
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

    public int hashCode() {
        return (((((((this.myPlanEmptyIcon.hashCode() * 31) + this.myPlanEmptyTitle.hashCode()) * 31) + this.myPlanEmptySubtitle.hashCode()) * 31) + Boolean.hashCode(this.enableRecommendation)) * 31) + Boolean.hashCode(this.enablePromotionCard);
    }

    public String toString() {
        return "MyPlanEmptySetting(myPlanEmptyIcon=" + this.myPlanEmptyIcon + ", myPlanEmptyTitle=" + this.myPlanEmptyTitle + ", myPlanEmptySubtitle=" + this.myPlanEmptySubtitle + ", enableRecommendation=" + this.enableRecommendation + ", enablePromotionCard=" + this.enablePromotionCard + ")";
    }
}
