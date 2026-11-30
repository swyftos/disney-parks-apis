package yv;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: yv.c, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0081\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lyv/c;", "", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset;", "lottieAsset", "", "progress", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "textWithAccessibility", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset;FLcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset;", "a", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset;", "F", "b", "()F", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "c", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeLoadingStage {
    public static final int $stable = 8;

    @NotNull
    private final MAAssetType.MALottieAsset lottieAsset;
    private final float progress;

    @NotNull
    private final TextWithAccessibility textWithAccessibility;

    public HawkeyeLoadingStage(@NotNull MAAssetType.MALottieAsset mALottieAsset, float f, @NotNull TextWithAccessibility textWithAccessibility) {
        Intrinsics.checkNotNullParameter(mALottieAsset, "lottieAsset");
        Intrinsics.checkNotNullParameter(textWithAccessibility, "textWithAccessibility");
        this.lottieAsset = mALottieAsset;
        this.progress = f;
        this.textWithAccessibility = textWithAccessibility;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final MAAssetType.MALottieAsset getLottieAsset() {
        return this.lottieAsset;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final float getProgress() {
        return this.progress;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final TextWithAccessibility getTextWithAccessibility() {
        return this.textWithAccessibility;
    }

    public boolean equals(@Nullable Object other) {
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

    @NotNull
    public String toString() {
        return "HawkeyeLoadingStage(lottieAsset=" + this.lottieAsset + ", progress=" + this.progress + ", textWithAccessibility=" + this.textWithAccessibility + ")";
    }
}
