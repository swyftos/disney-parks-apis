package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.model;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HawkeyeMagicBandPlusModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMagicBandPlusBatteryInformation;", "", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "batteryIcon", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "status", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getBatteryIcon", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getStatus", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class HawkeyeMagicBandPlusBatteryInformation {
    private final MAAssetType batteryIcon;
    private final TextWithAccessibility status;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeMagicBandPlusBatteryInformation)) {
            return false;
        }
        HawkeyeMagicBandPlusBatteryInformation hawkeyeMagicBandPlusBatteryInformation = (HawkeyeMagicBandPlusBatteryInformation) other;
        return Intrinsics.areEqual(this.batteryIcon, hawkeyeMagicBandPlusBatteryInformation.batteryIcon) && Intrinsics.areEqual(this.status, hawkeyeMagicBandPlusBatteryInformation.status);
    }

    public int hashCode() {
        return (this.batteryIcon.hashCode() * 31) + this.status.hashCode();
    }

    public String toString() {
        return "HawkeyeMagicBandPlusBatteryInformation(batteryIcon=" + this.batteryIcon + ", status=" + this.status + ")";
    }

    public HawkeyeMagicBandPlusBatteryInformation(MAAssetType mAAssetType, TextWithAccessibility textWithAccessibility) {
        Intrinsics.checkNotNullParameter(mAAssetType, "batteryIcon");
        Intrinsics.checkNotNullParameter(textWithAccessibility, "status");
        this.batteryIcon = mAAssetType;
        this.status = textWithAccessibility;
    }

    public final MAAssetType getBatteryIcon() {
        return this.batteryIcon;
    }

    public final TextWithAccessibility getStatus() {
        return this.status;
    }
}
