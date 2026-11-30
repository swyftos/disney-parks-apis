package com.disney.wdpro.hawkeye.ui.link.confirmation;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.link.confirmation.a, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/confirmation/a;", "", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "assetType", "", "fireworksAccessibility", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "a", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "Ljava/lang/String;", "b", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class FireworksGestureModel {
    public static final int $stable = 8;

    @Nullable
    private final MAAssetType assetType;

    @NotNull
    private final String fireworksAccessibility;

    public FireworksGestureModel(@Nullable MAAssetType mAAssetType, @NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "fireworksAccessibility");
        this.assetType = mAAssetType;
        this.fireworksAccessibility = str;
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final MAAssetType getAssetType() {
        return this.assetType;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getFireworksAccessibility() {
        return this.fireworksAccessibility;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FireworksGestureModel)) {
            return false;
        }
        FireworksGestureModel fireworksGestureModel = (FireworksGestureModel) other;
        return Intrinsics.areEqual(this.assetType, fireworksGestureModel.assetType) && Intrinsics.areEqual(this.fireworksAccessibility, fireworksGestureModel.fireworksAccessibility);
    }

    public int hashCode() {
        MAAssetType mAAssetType = this.assetType;
        return ((mAAssetType == null ? 0 : mAAssetType.hashCode()) * 31) + this.fireworksAccessibility.hashCode();
    }

    @NotNull
    public String toString() {
        return "FireworksGestureModel(assetType=" + this.assetType + ", fireworksAccessibility=" + this.fireworksAccessibility + ")";
    }
}
