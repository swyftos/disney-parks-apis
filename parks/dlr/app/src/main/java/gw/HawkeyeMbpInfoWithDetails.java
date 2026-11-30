package gw;

import com.disney.wdpro.hawkeye.domain.HawkeyeMbpBaseInfoWithPhysicalDevice;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: gw.h, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0081\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ>\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lgw/h;", "", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeMbpBaseInfoWithPhysicalDevice$HawkeyeMagicBandPlusBaseInfo;", "baseInfo", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeMbpBaseInfoWithPhysicalDevice$HawkeyeMBPDetailsInfo;", "detailsInfo", "Lmt/b;", "physicalDevice", "Lct/f;", "physicalDeviceStatus", "<init>", "(Lcom/disney/wdpro/hawkeye/domain/HawkeyeMbpBaseInfoWithPhysicalDevice$HawkeyeMagicBandPlusBaseInfo;Lcom/disney/wdpro/hawkeye/domain/HawkeyeMbpBaseInfoWithPhysicalDevice$HawkeyeMBPDetailsInfo;Lmt/b;Lct/f;)V", "a", "(Lcom/disney/wdpro/hawkeye/domain/HawkeyeMbpBaseInfoWithPhysicalDevice$HawkeyeMagicBandPlusBaseInfo;Lcom/disney/wdpro/hawkeye/domain/HawkeyeMbpBaseInfoWithPhysicalDevice$HawkeyeMBPDetailsInfo;Lmt/b;Lct/f;)Lgw/h;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeMbpBaseInfoWithPhysicalDevice$HawkeyeMagicBandPlusBaseInfo;", "c", "()Lcom/disney/wdpro/hawkeye/domain/HawkeyeMbpBaseInfoWithPhysicalDevice$HawkeyeMagicBandPlusBaseInfo;", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeMbpBaseInfoWithPhysicalDevice$HawkeyeMBPDetailsInfo;", "d", "()Lcom/disney/wdpro/hawkeye/domain/HawkeyeMbpBaseInfoWithPhysicalDevice$HawkeyeMBPDetailsInfo;", "Lmt/b;", "e", "()Lmt/b;", "Lct/f;", "f", "()Lct/f;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeMbpInfoWithDetails {
    public static final int $stable = 8;

    @NotNull
    private final HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMagicBandPlusBaseInfo baseInfo;

    @Nullable
    private final HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMBPDetailsInfo detailsInfo;

    @Nullable
    private final mt.b physicalDevice;

    @Nullable
    private final ct.f physicalDeviceStatus;

    public HawkeyeMbpInfoWithDetails(@NotNull HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMagicBandPlusBaseInfo hawkeyeMagicBandPlusBaseInfo, @Nullable HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMBPDetailsInfo hawkeyeMBPDetailsInfo, @Nullable mt.b bVar, @Nullable ct.f fVar) {
        Intrinsics.checkNotNullParameter(hawkeyeMagicBandPlusBaseInfo, "baseInfo");
        this.baseInfo = hawkeyeMagicBandPlusBaseInfo;
        this.detailsInfo = hawkeyeMBPDetailsInfo;
        this.physicalDevice = bVar;
        this.physicalDeviceStatus = fVar;
    }

    public static /* synthetic */ HawkeyeMbpInfoWithDetails b(HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails, HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMagicBandPlusBaseInfo hawkeyeMagicBandPlusBaseInfo, HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMBPDetailsInfo hawkeyeMBPDetailsInfo, mt.b bVar, ct.f fVar, int i, Object obj) {
        if ((i & 1) != 0) {
            hawkeyeMagicBandPlusBaseInfo = hawkeyeMbpInfoWithDetails.baseInfo;
        }
        if ((i & 2) != 0) {
            hawkeyeMBPDetailsInfo = hawkeyeMbpInfoWithDetails.detailsInfo;
        }
        if ((i & 4) != 0) {
            bVar = hawkeyeMbpInfoWithDetails.physicalDevice;
        }
        if ((i & 8) != 0) {
            fVar = hawkeyeMbpInfoWithDetails.physicalDeviceStatus;
        }
        return hawkeyeMbpInfoWithDetails.a(hawkeyeMagicBandPlusBaseInfo, hawkeyeMBPDetailsInfo, bVar, fVar);
    }

    @NotNull
    public final HawkeyeMbpInfoWithDetails a(@NotNull HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMagicBandPlusBaseInfo baseInfo, @Nullable HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMBPDetailsInfo detailsInfo, @Nullable mt.b physicalDevice, @Nullable ct.f physicalDeviceStatus) {
        Intrinsics.checkNotNullParameter(baseInfo, "baseInfo");
        return new HawkeyeMbpInfoWithDetails(baseInfo, detailsInfo, physicalDevice, physicalDeviceStatus);
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMagicBandPlusBaseInfo getBaseInfo() {
        return this.baseInfo;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMBPDetailsInfo getDetailsInfo() {
        return this.detailsInfo;
    }

    @Nullable
    /* JADX INFO: renamed from: e, reason: from getter */
    public final mt.b getPhysicalDevice() {
        return this.physicalDevice;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeMbpInfoWithDetails)) {
            return false;
        }
        HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails = (HawkeyeMbpInfoWithDetails) other;
        return Intrinsics.areEqual(this.baseInfo, hawkeyeMbpInfoWithDetails.baseInfo) && Intrinsics.areEqual(this.detailsInfo, hawkeyeMbpInfoWithDetails.detailsInfo) && Intrinsics.areEqual(this.physicalDevice, hawkeyeMbpInfoWithDetails.physicalDevice) && Intrinsics.areEqual(this.physicalDeviceStatus, hawkeyeMbpInfoWithDetails.physicalDeviceStatus);
    }

    @Nullable
    /* JADX INFO: renamed from: f, reason: from getter */
    public final ct.f getPhysicalDeviceStatus() {
        return this.physicalDeviceStatus;
    }

    public int hashCode() {
        int iHashCode = this.baseInfo.hashCode() * 31;
        HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMBPDetailsInfo hawkeyeMBPDetailsInfo = this.detailsInfo;
        int iHashCode2 = (iHashCode + (hawkeyeMBPDetailsInfo == null ? 0 : hawkeyeMBPDetailsInfo.hashCode())) * 31;
        mt.b bVar = this.physicalDevice;
        int iHashCode3 = (iHashCode2 + (bVar == null ? 0 : bVar.hashCode())) * 31;
        ct.f fVar = this.physicalDeviceStatus;
        return iHashCode3 + (fVar != null ? fVar.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "HawkeyeMbpInfoWithDetails(baseInfo=" + this.baseInfo + ", detailsInfo=" + this.detailsInfo + ", physicalDevice=" + this.physicalDevice + ", physicalDeviceStatus=" + this.physicalDeviceStatus + ")";
    }

    public /* synthetic */ HawkeyeMbpInfoWithDetails(HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMagicBandPlusBaseInfo hawkeyeMagicBandPlusBaseInfo, HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMBPDetailsInfo hawkeyeMBPDetailsInfo, mt.b bVar, ct.f fVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(hawkeyeMagicBandPlusBaseInfo, hawkeyeMBPDetailsInfo, (i & 4) != 0 ? null : bVar, (i & 8) != 0 ? null : fVar);
    }
}
