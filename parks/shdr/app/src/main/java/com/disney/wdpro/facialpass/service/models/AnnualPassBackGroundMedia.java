package com.disney.wdpro.facialpass.service.models;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/facialpass/service/models/AnnualPassBackGroundMedia;", "", "AnnualPassMickeyAndBGImage", "Lcom/disney/wdpro/facialpass/service/models/AnnualPassMickeyAndBGImage;", "AnnualPassBGBottom", "Lcom/disney/wdpro/facialpass/service/models/AnnualPassBGBottom;", "wechatProductImage", "Lcom/disney/wdpro/facialpass/service/models/WechatProductImage;", "<init>", "(Lcom/disney/wdpro/facialpass/service/models/AnnualPassMickeyAndBGImage;Lcom/disney/wdpro/facialpass/service/models/AnnualPassBGBottom;Lcom/disney/wdpro/facialpass/service/models/WechatProductImage;)V", "getAnnualPassMickeyAndBGImage", "()Lcom/disney/wdpro/facialpass/service/models/AnnualPassMickeyAndBGImage;", "getAnnualPassBGBottom", "()Lcom/disney/wdpro/facialpass/service/models/AnnualPassBGBottom;", "getWechatProductImage", "()Lcom/disney/wdpro/facialpass/service/models/WechatProductImage;", "component1", "component2", "component3", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "", "facial-pass_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AnnualPassBackGroundMedia {
    private final AnnualPassBGBottom AnnualPassBGBottom;
    private final AnnualPassMickeyAndBGImage AnnualPassMickeyAndBGImage;
    private final WechatProductImage wechatProductImage;

    public AnnualPassBackGroundMedia(AnnualPassMickeyAndBGImage annualPassMickeyAndBGImage, AnnualPassBGBottom annualPassBGBottom, WechatProductImage wechatProductImage) {
        this.AnnualPassMickeyAndBGImage = annualPassMickeyAndBGImage;
        this.AnnualPassBGBottom = annualPassBGBottom;
        this.wechatProductImage = wechatProductImage;
    }

    public static /* synthetic */ AnnualPassBackGroundMedia copy$default(AnnualPassBackGroundMedia annualPassBackGroundMedia, AnnualPassMickeyAndBGImage annualPassMickeyAndBGImage, AnnualPassBGBottom annualPassBGBottom, WechatProductImage wechatProductImage, int i, Object obj) {
        if ((i & 1) != 0) {
            annualPassMickeyAndBGImage = annualPassBackGroundMedia.AnnualPassMickeyAndBGImage;
        }
        if ((i & 2) != 0) {
            annualPassBGBottom = annualPassBackGroundMedia.AnnualPassBGBottom;
        }
        if ((i & 4) != 0) {
            wechatProductImage = annualPassBackGroundMedia.wechatProductImage;
        }
        return annualPassBackGroundMedia.copy(annualPassMickeyAndBGImage, annualPassBGBottom, wechatProductImage);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AnnualPassMickeyAndBGImage getAnnualPassMickeyAndBGImage() {
        return this.AnnualPassMickeyAndBGImage;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final AnnualPassBGBottom getAnnualPassBGBottom() {
        return this.AnnualPassBGBottom;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final WechatProductImage getWechatProductImage() {
        return this.wechatProductImage;
    }

    public final AnnualPassBackGroundMedia copy(AnnualPassMickeyAndBGImage AnnualPassMickeyAndBGImage, AnnualPassBGBottom AnnualPassBGBottom, WechatProductImage wechatProductImage) {
        return new AnnualPassBackGroundMedia(AnnualPassMickeyAndBGImage, AnnualPassBGBottom, wechatProductImage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnnualPassBackGroundMedia)) {
            return false;
        }
        AnnualPassBackGroundMedia annualPassBackGroundMedia = (AnnualPassBackGroundMedia) other;
        return Intrinsics.areEqual(this.AnnualPassMickeyAndBGImage, annualPassBackGroundMedia.AnnualPassMickeyAndBGImage) && Intrinsics.areEqual(this.AnnualPassBGBottom, annualPassBackGroundMedia.AnnualPassBGBottom) && Intrinsics.areEqual(this.wechatProductImage, annualPassBackGroundMedia.wechatProductImage);
    }

    public final AnnualPassBGBottom getAnnualPassBGBottom() {
        return this.AnnualPassBGBottom;
    }

    public final AnnualPassMickeyAndBGImage getAnnualPassMickeyAndBGImage() {
        return this.AnnualPassMickeyAndBGImage;
    }

    public final WechatProductImage getWechatProductImage() {
        return this.wechatProductImage;
    }

    public int hashCode() {
        AnnualPassMickeyAndBGImage annualPassMickeyAndBGImage = this.AnnualPassMickeyAndBGImage;
        int iHashCode = (annualPassMickeyAndBGImage == null ? 0 : annualPassMickeyAndBGImage.hashCode()) * 31;
        AnnualPassBGBottom annualPassBGBottom = this.AnnualPassBGBottom;
        int iHashCode2 = (iHashCode + (annualPassBGBottom == null ? 0 : annualPassBGBottom.hashCode())) * 31;
        WechatProductImage wechatProductImage = this.wechatProductImage;
        return iHashCode2 + (wechatProductImage != null ? wechatProductImage.hashCode() : 0);
    }

    public String toString() {
        return "AnnualPassBackGroundMedia(AnnualPassMickeyAndBGImage=" + this.AnnualPassMickeyAndBGImage + ", AnnualPassBGBottom=" + this.AnnualPassBGBottom + ", wechatProductImage=" + this.wechatProductImage + ")";
    }
}
