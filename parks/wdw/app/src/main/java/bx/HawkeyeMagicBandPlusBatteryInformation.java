package bx;

import com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.SelfEncodeViewModel;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: bx.b, reason: from toString */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lbx/b;", "", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "batteryIcon", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", SelfEncodeViewModel.ENCODE_STATUS, "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "a", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "b", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeMagicBandPlusBatteryInformation {
    public static final int $stable = 8;

    @NotNull
    private final MAAssetType batteryIcon;

    @NotNull
    private final TextWithAccessibility status;

    public HawkeyeMagicBandPlusBatteryInformation(@NotNull MAAssetType mAAssetType, @NotNull TextWithAccessibility textWithAccessibility) {
        Intrinsics.checkNotNullParameter(mAAssetType, "batteryIcon");
        Intrinsics.checkNotNullParameter(textWithAccessibility, SelfEncodeViewModel.ENCODE_STATUS);
        this.batteryIcon = mAAssetType;
        this.status = textWithAccessibility;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final MAAssetType getBatteryIcon() {
        return this.batteryIcon;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final TextWithAccessibility getStatus() {
        return this.status;
    }

    public boolean equals(@Nullable Object other) {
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

    @NotNull
    public String toString() {
        return "HawkeyeMagicBandPlusBatteryInformation(batteryIcon=" + this.batteryIcon + ", status=" + this.status + ")";
    }
}
