package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.model;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HawkeyeMagicBandPlusModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u001d\u0010\u0019R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001e\u001a\u0004\b\b\u0010\u001fR\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010\u001e\u001a\u0004\b\t\u0010\u001fR\u0017\u0010\n\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\n\u0010\u001e\u001a\u0004\b\n\u0010\u001fR\u0017\u0010\u000b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001e\u001a\u0004\b \u0010\u001f¨\u0006!"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMagicBandPlusUiModel;", "", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "vid", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "image", "productName", "", "isBandImageSemiTransparent", "isConnected", "isPaired", "needsUpdate", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;ZZZZ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getVid", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getImage", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getProductName", "Z", "()Z", "getNeedsUpdate", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class HawkeyeMagicBandPlusUiModel {
    private final MAAssetType image;
    private final boolean isBandImageSemiTransparent;
    private final boolean isConnected;
    private final boolean isPaired;
    private final boolean needsUpdate;
    private final TextWithAccessibility productName;
    private final TextWithAccessibility vid;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeMagicBandPlusUiModel)) {
            return false;
        }
        HawkeyeMagicBandPlusUiModel hawkeyeMagicBandPlusUiModel = (HawkeyeMagicBandPlusUiModel) other;
        return Intrinsics.areEqual(this.vid, hawkeyeMagicBandPlusUiModel.vid) && Intrinsics.areEqual(this.image, hawkeyeMagicBandPlusUiModel.image) && Intrinsics.areEqual(this.productName, hawkeyeMagicBandPlusUiModel.productName) && this.isBandImageSemiTransparent == hawkeyeMagicBandPlusUiModel.isBandImageSemiTransparent && this.isConnected == hawkeyeMagicBandPlusUiModel.isConnected && this.isPaired == hawkeyeMagicBandPlusUiModel.isPaired && this.needsUpdate == hawkeyeMagicBandPlusUiModel.needsUpdate;
    }

    public int hashCode() {
        int iHashCode = this.vid.hashCode() * 31;
        MAAssetType mAAssetType = this.image;
        return ((((((((((iHashCode + (mAAssetType == null ? 0 : mAAssetType.hashCode())) * 31) + this.productName.hashCode()) * 31) + Boolean.hashCode(this.isBandImageSemiTransparent)) * 31) + Boolean.hashCode(this.isConnected)) * 31) + Boolean.hashCode(this.isPaired)) * 31) + Boolean.hashCode(this.needsUpdate);
    }

    public String toString() {
        return "HawkeyeMagicBandPlusUiModel(vid=" + this.vid + ", image=" + this.image + ", productName=" + this.productName + ", isBandImageSemiTransparent=" + this.isBandImageSemiTransparent + ", isConnected=" + this.isConnected + ", isPaired=" + this.isPaired + ", needsUpdate=" + this.needsUpdate + ")";
    }

    public HawkeyeMagicBandPlusUiModel(TextWithAccessibility textWithAccessibility, MAAssetType mAAssetType, TextWithAccessibility textWithAccessibility2, boolean z, boolean z2, boolean z3, boolean z4) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "vid");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "productName");
        this.vid = textWithAccessibility;
        this.image = mAAssetType;
        this.productName = textWithAccessibility2;
        this.isBandImageSemiTransparent = z;
        this.isConnected = z2;
        this.isPaired = z3;
        this.needsUpdate = z4;
    }

    public /* synthetic */ HawkeyeMagicBandPlusUiModel(TextWithAccessibility textWithAccessibility, MAAssetType mAAssetType, TextWithAccessibility textWithAccessibility2, boolean z, boolean z2, boolean z3, boolean z4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(textWithAccessibility, mAAssetType, textWithAccessibility2, (i & 8) != 0 ? true : z, z2, z3, z4);
    }

    public final TextWithAccessibility getVid() {
        return this.vid;
    }

    public final MAAssetType getImage() {
        return this.image;
    }

    public final TextWithAccessibility getProductName() {
        return this.productName;
    }

    /* JADX INFO: renamed from: isBandImageSemiTransparent, reason: from getter */
    public final boolean getIsBandImageSemiTransparent() {
        return this.isBandImageSemiTransparent;
    }

    /* JADX INFO: renamed from: isConnected, reason: from getter */
    public final boolean getIsConnected() {
        return this.isConnected;
    }

    /* JADX INFO: renamed from: isPaired, reason: from getter */
    public final boolean getIsPaired() {
        return this.isPaired;
    }

    public final boolean getNeedsUpdate() {
        return this.needsUpdate;
    }
}
