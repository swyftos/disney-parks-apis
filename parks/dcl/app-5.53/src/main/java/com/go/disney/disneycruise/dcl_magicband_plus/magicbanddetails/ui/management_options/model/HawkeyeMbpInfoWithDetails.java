package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.management_options.model;

import com.disney.wdpro.hawkeye.headless.agt.model.HawkeyePeripheralDeviceStatus;
import com.disney.wdpro.hawkeye.headless.api.model.HawkeyeDevice;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.model.HawkeyeMbpBaseInfoWithPhysicalDevice;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HawkeyeMbpInfoWithDetails.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ<\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/model/HawkeyeMbpInfoWithDetails;", "", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMbpBaseInfoWithPhysicalDevice$HawkeyeMagicBandPlusBaseInfo;", "baseInfo", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/model/HawkeyeMBPDetailsInfoResult;", "detailsInfo", "Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDevice;", "physicalDevice", "Lcom/disney/wdpro/hawkeye/headless/agt/model/HawkeyePeripheralDeviceStatus;", "physicalDeviceStatus", "<init>", "(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMbpBaseInfoWithPhysicalDevice$HawkeyeMagicBandPlusBaseInfo;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/model/HawkeyeMBPDetailsInfoResult;Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDevice;Lcom/disney/wdpro/hawkeye/headless/agt/model/HawkeyePeripheralDeviceStatus;)V", "copy", "(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMbpBaseInfoWithPhysicalDevice$HawkeyeMagicBandPlusBaseInfo;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/model/HawkeyeMBPDetailsInfoResult;Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDevice;Lcom/disney/wdpro/hawkeye/headless/agt/model/HawkeyePeripheralDeviceStatus;)Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/model/HawkeyeMbpInfoWithDetails;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMbpBaseInfoWithPhysicalDevice$HawkeyeMagicBandPlusBaseInfo;", "getBaseInfo", "()Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMbpBaseInfoWithPhysicalDevice$HawkeyeMagicBandPlusBaseInfo;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/model/HawkeyeMBPDetailsInfoResult;", "getDetailsInfo", "()Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/model/HawkeyeMBPDetailsInfoResult;", "Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDevice;", "getPhysicalDevice", "()Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDevice;", "Lcom/disney/wdpro/hawkeye/headless/agt/model/HawkeyePeripheralDeviceStatus;", "getPhysicalDeviceStatus", "()Lcom/disney/wdpro/hawkeye/headless/agt/model/HawkeyePeripheralDeviceStatus;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class HawkeyeMbpInfoWithDetails {
    private final HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMagicBandPlusBaseInfo baseInfo;
    private final HawkeyeMBPDetailsInfoResult detailsInfo;
    private final HawkeyeDevice physicalDevice;
    private final HawkeyePeripheralDeviceStatus physicalDeviceStatus;

    public static /* synthetic */ HawkeyeMbpInfoWithDetails copy$default(HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails, HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMagicBandPlusBaseInfo hawkeyeMagicBandPlusBaseInfo, HawkeyeMBPDetailsInfoResult hawkeyeMBPDetailsInfoResult, HawkeyeDevice hawkeyeDevice, HawkeyePeripheralDeviceStatus hawkeyePeripheralDeviceStatus, int i, Object obj) {
        if ((i & 1) != 0) {
            hawkeyeMagicBandPlusBaseInfo = hawkeyeMbpInfoWithDetails.baseInfo;
        }
        if ((i & 2) != 0) {
            hawkeyeMBPDetailsInfoResult = hawkeyeMbpInfoWithDetails.detailsInfo;
        }
        if ((i & 4) != 0) {
            hawkeyeDevice = hawkeyeMbpInfoWithDetails.physicalDevice;
        }
        if ((i & 8) != 0) {
            hawkeyePeripheralDeviceStatus = hawkeyeMbpInfoWithDetails.physicalDeviceStatus;
        }
        return hawkeyeMbpInfoWithDetails.copy(hawkeyeMagicBandPlusBaseInfo, hawkeyeMBPDetailsInfoResult, hawkeyeDevice, hawkeyePeripheralDeviceStatus);
    }

    public final HawkeyeMbpInfoWithDetails copy(HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMagicBandPlusBaseInfo baseInfo, HawkeyeMBPDetailsInfoResult detailsInfo, HawkeyeDevice physicalDevice, HawkeyePeripheralDeviceStatus physicalDeviceStatus) {
        Intrinsics.checkNotNullParameter(baseInfo, "baseInfo");
        Intrinsics.checkNotNullParameter(detailsInfo, "detailsInfo");
        return new HawkeyeMbpInfoWithDetails(baseInfo, detailsInfo, physicalDevice, physicalDeviceStatus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeMbpInfoWithDetails)) {
            return false;
        }
        HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails = (HawkeyeMbpInfoWithDetails) other;
        return Intrinsics.areEqual(this.baseInfo, hawkeyeMbpInfoWithDetails.baseInfo) && Intrinsics.areEqual(this.detailsInfo, hawkeyeMbpInfoWithDetails.detailsInfo) && Intrinsics.areEqual(this.physicalDevice, hawkeyeMbpInfoWithDetails.physicalDevice) && Intrinsics.areEqual(this.physicalDeviceStatus, hawkeyeMbpInfoWithDetails.physicalDeviceStatus);
    }

    public int hashCode() {
        int iHashCode = ((this.baseInfo.hashCode() * 31) + this.detailsInfo.hashCode()) * 31;
        HawkeyeDevice hawkeyeDevice = this.physicalDevice;
        int iHashCode2 = (iHashCode + (hawkeyeDevice == null ? 0 : hawkeyeDevice.hashCode())) * 31;
        HawkeyePeripheralDeviceStatus hawkeyePeripheralDeviceStatus = this.physicalDeviceStatus;
        return iHashCode2 + (hawkeyePeripheralDeviceStatus != null ? hawkeyePeripheralDeviceStatus.hashCode() : 0);
    }

    public String toString() {
        return "HawkeyeMbpInfoWithDetails(baseInfo=" + this.baseInfo + ", detailsInfo=" + this.detailsInfo + ", physicalDevice=" + this.physicalDevice + ", physicalDeviceStatus=" + this.physicalDeviceStatus + ")";
    }

    public HawkeyeMbpInfoWithDetails(HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMagicBandPlusBaseInfo hawkeyeMagicBandPlusBaseInfo, HawkeyeMBPDetailsInfoResult hawkeyeMBPDetailsInfoResult, HawkeyeDevice hawkeyeDevice, HawkeyePeripheralDeviceStatus hawkeyePeripheralDeviceStatus) {
        Intrinsics.checkNotNullParameter(hawkeyeMagicBandPlusBaseInfo, "baseInfo");
        Intrinsics.checkNotNullParameter(hawkeyeMBPDetailsInfoResult, "detailsInfo");
        this.baseInfo = hawkeyeMagicBandPlusBaseInfo;
        this.detailsInfo = hawkeyeMBPDetailsInfoResult;
        this.physicalDevice = hawkeyeDevice;
        this.physicalDeviceStatus = hawkeyePeripheralDeviceStatus;
    }

    public final HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMagicBandPlusBaseInfo getBaseInfo() {
        return this.baseInfo;
    }

    public /* synthetic */ HawkeyeMbpInfoWithDetails(HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMagicBandPlusBaseInfo hawkeyeMagicBandPlusBaseInfo, HawkeyeMBPDetailsInfoResult hawkeyeMBPDetailsInfoResult, HawkeyeDevice hawkeyeDevice, HawkeyePeripheralDeviceStatus hawkeyePeripheralDeviceStatus, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(hawkeyeMagicBandPlusBaseInfo, (i & 2) != 0 ? HawkeyeMBPDetailsInfoResult.HawkeyeMBPDetailsInfoNotFetched.INSTANCE : hawkeyeMBPDetailsInfoResult, (i & 4) != 0 ? null : hawkeyeDevice, (i & 8) != 0 ? null : hawkeyePeripheralDeviceStatus);
    }

    public final HawkeyeMBPDetailsInfoResult getDetailsInfo() {
        return this.detailsInfo;
    }

    public final HawkeyeDevice getPhysicalDevice() {
        return this.physicalDevice;
    }

    public final HawkeyePeripheralDeviceStatus getPhysicalDeviceStatus() {
        return this.physicalDeviceStatus;
    }
}
