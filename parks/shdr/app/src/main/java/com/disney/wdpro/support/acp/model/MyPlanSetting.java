package com.disney.wdpro.support.acp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\bHÆ\u0003J\t\u0010#\u001a\u00020\nHÆ\u0003J;\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010%\u001a\u00020\u00052\b\u0010&\u001a\u0004\u0018\u00010'HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020+HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006,"}, d2 = {"Lcom/disney/wdpro/support/acp/model/MyPlanSetting;", "Ljava/io/Serializable;", "myPlanEmpty", "Lcom/disney/wdpro/support/acp/model/MyPlanEmpty;", "enableRecommendation", "", "enablePromotionCard", "myPlanAPBenefit", "Lcom/disney/wdpro/support/acp/model/MyPlanAPBenefit;", "redemptionQRCodeTip", "Lcom/disney/wdpro/support/acp/model/MyPlanQRCodeTip;", "<init>", "(Lcom/disney/wdpro/support/acp/model/MyPlanEmpty;ZZLcom/disney/wdpro/support/acp/model/MyPlanAPBenefit;Lcom/disney/wdpro/support/acp/model/MyPlanQRCodeTip;)V", "getMyPlanEmpty", "()Lcom/disney/wdpro/support/acp/model/MyPlanEmpty;", "setMyPlanEmpty", "(Lcom/disney/wdpro/support/acp/model/MyPlanEmpty;)V", "getEnableRecommendation", "()Z", "setEnableRecommendation", "(Z)V", "getEnablePromotionCard", "setEnablePromotionCard", "getMyPlanAPBenefit", "()Lcom/disney/wdpro/support/acp/model/MyPlanAPBenefit;", "setMyPlanAPBenefit", "(Lcom/disney/wdpro/support/acp/model/MyPlanAPBenefit;)V", "getRedemptionQRCodeTip", "()Lcom/disney/wdpro/support/acp/model/MyPlanQRCodeTip;", "setRedemptionQRCodeTip", "(Lcom/disney/wdpro/support/acp/model/MyPlanQRCodeTip;)V", "component1", "component2", "component3", "component4", "component5", UIProperty.action_type_copy, "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class MyPlanSetting implements Serializable {
    private boolean enablePromotionCard;
    private boolean enableRecommendation;
    private MyPlanAPBenefit myPlanAPBenefit;
    private MyPlanEmpty myPlanEmpty;
    private MyPlanQRCodeTip redemptionQRCodeTip;

    public MyPlanSetting(MyPlanEmpty myPlanEmpty, boolean z, boolean z2, MyPlanAPBenefit myPlanAPBenefit, MyPlanQRCodeTip redemptionQRCodeTip) {
        Intrinsics.checkNotNullParameter(myPlanEmpty, "myPlanEmpty");
        Intrinsics.checkNotNullParameter(myPlanAPBenefit, "myPlanAPBenefit");
        Intrinsics.checkNotNullParameter(redemptionQRCodeTip, "redemptionQRCodeTip");
        this.myPlanEmpty = myPlanEmpty;
        this.enableRecommendation = z;
        this.enablePromotionCard = z2;
        this.myPlanAPBenefit = myPlanAPBenefit;
        this.redemptionQRCodeTip = redemptionQRCodeTip;
    }

    public static /* synthetic */ MyPlanSetting copy$default(MyPlanSetting myPlanSetting, MyPlanEmpty myPlanEmpty, boolean z, boolean z2, MyPlanAPBenefit myPlanAPBenefit, MyPlanQRCodeTip myPlanQRCodeTip, int i, Object obj) {
        if ((i & 1) != 0) {
            myPlanEmpty = myPlanSetting.myPlanEmpty;
        }
        if ((i & 2) != 0) {
            z = myPlanSetting.enableRecommendation;
        }
        if ((i & 4) != 0) {
            z2 = myPlanSetting.enablePromotionCard;
        }
        if ((i & 8) != 0) {
            myPlanAPBenefit = myPlanSetting.myPlanAPBenefit;
        }
        if ((i & 16) != 0) {
            myPlanQRCodeTip = myPlanSetting.redemptionQRCodeTip;
        }
        MyPlanQRCodeTip myPlanQRCodeTip2 = myPlanQRCodeTip;
        boolean z3 = z2;
        return myPlanSetting.copy(myPlanEmpty, z, z3, myPlanAPBenefit, myPlanQRCodeTip2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MyPlanEmpty getMyPlanEmpty() {
        return this.myPlanEmpty;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getEnableRecommendation() {
        return this.enableRecommendation;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getEnablePromotionCard() {
        return this.enablePromotionCard;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final MyPlanAPBenefit getMyPlanAPBenefit() {
        return this.myPlanAPBenefit;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final MyPlanQRCodeTip getRedemptionQRCodeTip() {
        return this.redemptionQRCodeTip;
    }

    public final MyPlanSetting copy(MyPlanEmpty myPlanEmpty, boolean enableRecommendation, boolean enablePromotionCard, MyPlanAPBenefit myPlanAPBenefit, MyPlanQRCodeTip redemptionQRCodeTip) {
        Intrinsics.checkNotNullParameter(myPlanEmpty, "myPlanEmpty");
        Intrinsics.checkNotNullParameter(myPlanAPBenefit, "myPlanAPBenefit");
        Intrinsics.checkNotNullParameter(redemptionQRCodeTip, "redemptionQRCodeTip");
        return new MyPlanSetting(myPlanEmpty, enableRecommendation, enablePromotionCard, myPlanAPBenefit, redemptionQRCodeTip);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MyPlanSetting)) {
            return false;
        }
        MyPlanSetting myPlanSetting = (MyPlanSetting) other;
        return Intrinsics.areEqual(this.myPlanEmpty, myPlanSetting.myPlanEmpty) && this.enableRecommendation == myPlanSetting.enableRecommendation && this.enablePromotionCard == myPlanSetting.enablePromotionCard && Intrinsics.areEqual(this.myPlanAPBenefit, myPlanSetting.myPlanAPBenefit) && Intrinsics.areEqual(this.redemptionQRCodeTip, myPlanSetting.redemptionQRCodeTip);
    }

    public final boolean getEnablePromotionCard() {
        return this.enablePromotionCard;
    }

    public final boolean getEnableRecommendation() {
        return this.enableRecommendation;
    }

    public final MyPlanAPBenefit getMyPlanAPBenefit() {
        return this.myPlanAPBenefit;
    }

    public final MyPlanEmpty getMyPlanEmpty() {
        return this.myPlanEmpty;
    }

    public final MyPlanQRCodeTip getRedemptionQRCodeTip() {
        return this.redemptionQRCodeTip;
    }

    public int hashCode() {
        return (((((((this.myPlanEmpty.hashCode() * 31) + Boolean.hashCode(this.enableRecommendation)) * 31) + Boolean.hashCode(this.enablePromotionCard)) * 31) + this.myPlanAPBenefit.hashCode()) * 31) + this.redemptionQRCodeTip.hashCode();
    }

    public final void setEnablePromotionCard(boolean z) {
        this.enablePromotionCard = z;
    }

    public final void setEnableRecommendation(boolean z) {
        this.enableRecommendation = z;
    }

    public final void setMyPlanAPBenefit(MyPlanAPBenefit myPlanAPBenefit) {
        Intrinsics.checkNotNullParameter(myPlanAPBenefit, "<set-?>");
        this.myPlanAPBenefit = myPlanAPBenefit;
    }

    public final void setMyPlanEmpty(MyPlanEmpty myPlanEmpty) {
        Intrinsics.checkNotNullParameter(myPlanEmpty, "<set-?>");
        this.myPlanEmpty = myPlanEmpty;
    }

    public final void setRedemptionQRCodeTip(MyPlanQRCodeTip myPlanQRCodeTip) {
        Intrinsics.checkNotNullParameter(myPlanQRCodeTip, "<set-?>");
        this.redemptionQRCodeTip = myPlanQRCodeTip;
    }

    public String toString() {
        return "MyPlanSetting(myPlanEmpty=" + this.myPlanEmpty + ", enableRecommendation=" + this.enableRecommendation + ", enablePromotionCard=" + this.enablePromotionCard + ", myPlanAPBenefit=" + this.myPlanAPBenefit + ", redemptionQRCodeTip=" + this.redemptionQRCodeTip + ")";
    }
}
