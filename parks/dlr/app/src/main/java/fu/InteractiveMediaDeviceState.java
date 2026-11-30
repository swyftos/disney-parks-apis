package fu;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: fu.t, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lfu/t;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "queryTime", "Ljava/lang/String;", "getQueryTime", "Lfu/i;", "firmwarePackage", "Lfu/i;", "b", "()Lfu/i;", "minimumRequiredFirmwarePackage", "getMinimumRequiredFirmwarePackage", "Lfu/r;", "history", "Lfu/r;", "getHistory", "()Lfu/r;", "Lfu/b;", "assetState", "Lfu/b;", "a", "()Lfu/b;", "hawkeye-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class InteractiveMediaDeviceState {

    @Nullable
    private final AssetState assetState;

    @Nullable
    private final FirmwarePackage firmwarePackage;

    @Nullable
    private final History history;

    @Nullable
    private final FirmwarePackage minimumRequiredFirmwarePackage;

    @Nullable
    private final String queryTime;

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final AssetState getAssetState() {
        return this.assetState;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final FirmwarePackage getFirmwarePackage() {
        return this.firmwarePackage;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InteractiveMediaDeviceState)) {
            return false;
        }
        InteractiveMediaDeviceState interactiveMediaDeviceState = (InteractiveMediaDeviceState) other;
        return Intrinsics.areEqual(this.queryTime, interactiveMediaDeviceState.queryTime) && Intrinsics.areEqual(this.firmwarePackage, interactiveMediaDeviceState.firmwarePackage) && Intrinsics.areEqual(this.minimumRequiredFirmwarePackage, interactiveMediaDeviceState.minimumRequiredFirmwarePackage) && Intrinsics.areEqual(this.history, interactiveMediaDeviceState.history) && Intrinsics.areEqual(this.assetState, interactiveMediaDeviceState.assetState);
    }

    public int hashCode() {
        String str = this.queryTime;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        FirmwarePackage firmwarePackage = this.firmwarePackage;
        int iHashCode2 = (iHashCode + (firmwarePackage == null ? 0 : firmwarePackage.hashCode())) * 31;
        FirmwarePackage firmwarePackage2 = this.minimumRequiredFirmwarePackage;
        int iHashCode3 = (iHashCode2 + (firmwarePackage2 == null ? 0 : firmwarePackage2.hashCode())) * 31;
        History history = this.history;
        int iHashCode4 = (iHashCode3 + (history == null ? 0 : history.hashCode())) * 31;
        AssetState assetState = this.assetState;
        return iHashCode4 + (assetState != null ? assetState.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "InteractiveMediaDeviceState(queryTime=" + this.queryTime + ", firmwarePackage=" + this.firmwarePackage + ", minimumRequiredFirmwarePackage=" + this.minimumRequiredFirmwarePackage + ", history=" + this.history + ", assetState=" + this.assetState + ")";
    }
}
