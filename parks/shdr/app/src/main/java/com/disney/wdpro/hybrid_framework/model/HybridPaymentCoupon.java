package com.disney.wdpro.hybrid_framework.model;

import com.disney.wdpro.facialpass.FacialPassConstants;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/hybrid_framework/model/HybridPaymentCoupon;", "Ljava/io/Serializable;", FacialPassConstants.KEY_REQUEST_OPT_OUT_VISUAL_ID, "", "discountAmount", "", "<init>", "(Ljava/lang/String;F)V", "getVid", "()Ljava/lang/String;", "getDiscountAmount", "()F", "component1", "component2", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class HybridPaymentCoupon implements Serializable {
    private final float discountAmount;
    private final String vid;

    public HybridPaymentCoupon(String vid, float f) {
        Intrinsics.checkNotNullParameter(vid, "vid");
        this.vid = vid;
        this.discountAmount = f;
    }

    public static /* synthetic */ HybridPaymentCoupon copy$default(HybridPaymentCoupon hybridPaymentCoupon, String str, float f, int i, Object obj) {
        if ((i & 1) != 0) {
            str = hybridPaymentCoupon.vid;
        }
        if ((i & 2) != 0) {
            f = hybridPaymentCoupon.discountAmount;
        }
        return hybridPaymentCoupon.copy(str, f);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVid() {
        return this.vid;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getDiscountAmount() {
        return this.discountAmount;
    }

    public final HybridPaymentCoupon copy(String vid, float discountAmount) {
        Intrinsics.checkNotNullParameter(vid, "vid");
        return new HybridPaymentCoupon(vid, discountAmount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HybridPaymentCoupon)) {
            return false;
        }
        HybridPaymentCoupon hybridPaymentCoupon = (HybridPaymentCoupon) other;
        return Intrinsics.areEqual(this.vid, hybridPaymentCoupon.vid) && Float.compare(this.discountAmount, hybridPaymentCoupon.discountAmount) == 0;
    }

    public final float getDiscountAmount() {
        return this.discountAmount;
    }

    public final String getVid() {
        return this.vid;
    }

    public int hashCode() {
        return (this.vid.hashCode() * 31) + Float.hashCode(this.discountAmount);
    }

    public String toString() {
        return "HybridPaymentCoupon(vid=" + this.vid + ", discountAmount=" + this.discountAmount + ")";
    }
}
