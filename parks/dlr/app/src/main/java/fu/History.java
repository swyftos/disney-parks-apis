package fu;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: fu.r, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u001f\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001f\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R\u001f\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0014\u0010\u0010R\u001f\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u000e\u001a\u0004\b\u0016\u0010\u0010R\u001f\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u000e\u001a\u0004\b\u0018\u0010\u0010R\u001f\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u000e\u001a\u0004\b\u001a\u0010\u0010¨\u0006\u001b"}, d2 = {"Lfu/r;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", StringUtils.EMPTY, "selectedMediaAssetPackageHistory", "Ljava/util/List;", "getSelectedMediaAssetPackageHistory", "()Ljava/util/List;", "assetOverrideHistory", "getAssetOverrideHistory", "mediaAssetPackageSyncHistory", "getMediaAssetPackageSyncHistory", "firmwareSyncHistory", "getFirmwareSyncHistory", "paringHistory", "getParingHistory", "settingUpdateHistory", "getSettingUpdateHistory", "hawkeye-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class History {

    @Nullable
    private final List<Object> assetOverrideHistory;

    @Nullable
    private final List<Object> firmwareSyncHistory;

    @Nullable
    private final List<Object> mediaAssetPackageSyncHistory;

    @Nullable
    private final List<Object> paringHistory;

    @Nullable
    private final List<Object> selectedMediaAssetPackageHistory;

    @Nullable
    private final List<Object> settingUpdateHistory;

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof History)) {
            return false;
        }
        History history = (History) other;
        return Intrinsics.areEqual(this.selectedMediaAssetPackageHistory, history.selectedMediaAssetPackageHistory) && Intrinsics.areEqual(this.assetOverrideHistory, history.assetOverrideHistory) && Intrinsics.areEqual(this.mediaAssetPackageSyncHistory, history.mediaAssetPackageSyncHistory) && Intrinsics.areEqual(this.firmwareSyncHistory, history.firmwareSyncHistory) && Intrinsics.areEqual(this.paringHistory, history.paringHistory) && Intrinsics.areEqual(this.settingUpdateHistory, history.settingUpdateHistory);
    }

    public int hashCode() {
        List<Object> list = this.selectedMediaAssetPackageHistory;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<Object> list2 = this.assetOverrideHistory;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<Object> list3 = this.mediaAssetPackageSyncHistory;
        int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<Object> list4 = this.firmwareSyncHistory;
        int iHashCode4 = (iHashCode3 + (list4 == null ? 0 : list4.hashCode())) * 31;
        List<Object> list5 = this.paringHistory;
        int iHashCode5 = (iHashCode4 + (list5 == null ? 0 : list5.hashCode())) * 31;
        List<Object> list6 = this.settingUpdateHistory;
        return iHashCode5 + (list6 != null ? list6.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "History(selectedMediaAssetPackageHistory=" + this.selectedMediaAssetPackageHistory + ", assetOverrideHistory=" + this.assetOverrideHistory + ", mediaAssetPackageSyncHistory=" + this.mediaAssetPackageSyncHistory + ", firmwareSyncHistory=" + this.firmwareSyncHistory + ", paringHistory=" + this.paringHistory + ", settingUpdateHistory=" + this.settingUpdateHistory + ")";
    }
}
