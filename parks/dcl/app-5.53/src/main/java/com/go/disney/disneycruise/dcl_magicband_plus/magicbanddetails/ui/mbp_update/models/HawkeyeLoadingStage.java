package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.models;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HawkeyeMbpUpdateScreenStates.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeLoadingStage;", "", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset;", "lottieAsset", "", "progress", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "textWithAccessibility", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset;FLcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset;", "getLottieAsset", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset;", "F", "getProgress", "()F", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getTextWithAccessibility", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class HawkeyeLoadingStage {
    private final MAAssetType.MALottieAsset lottieAsset;
    private final float progress;
    private final TextWithAccessibility textWithAccessibility;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeLoadingStage)) {
            return false;
        }
        HawkeyeLoadingStage hawkeyeLoadingStage = (HawkeyeLoadingStage) other;
        return Intrinsics.areEqual(this.lottieAsset, hawkeyeLoadingStage.lottieAsset) && Float.compare(this.progress, hawkeyeLoadingStage.progress) == 0 && Intrinsics.areEqual(this.textWithAccessibility, hawkeyeLoadingStage.textWithAccessibility);
    }

    public int hashCode() {
        return (((this.lottieAsset.hashCode() * 31) + Float.hashCode(this.progress)) * 31) + this.textWithAccessibility.hashCode();
    }

    public String toString() {
        return "HawkeyeLoadingStage(lottieAsset=" + this.lottieAsset + ", progress=" + this.progress + ", textWithAccessibility=" + this.textWithAccessibility + ")";
    }

    public HawkeyeLoadingStage(MAAssetType.MALottieAsset mALottieAsset, float f, TextWithAccessibility textWithAccessibility) {
        Intrinsics.checkNotNullParameter(mALottieAsset, "lottieAsset");
        Intrinsics.checkNotNullParameter(textWithAccessibility, "textWithAccessibility");
        this.lottieAsset = mALottieAsset;
        this.progress = f;
        this.textWithAccessibility = textWithAccessibility;
    }

    public final MAAssetType.MALottieAsset getLottieAsset() {
        return this.lottieAsset;
    }

    public final float getProgress() {
        return this.progress;
    }

    public final TextWithAccessibility getTextWithAccessibility() {
        return this.textWithAccessibility;
    }
}
