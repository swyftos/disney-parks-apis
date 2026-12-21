package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.model.management_settings;

import com.disney.wdpro.hawkeye.headless.api.model.HawkeyeDevice;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.model.HawkeyeMediaType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HawkeyeMbpPhysicalDevice.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/management_settings/HawkeyeMbpPhysicalDevice;", "", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMediaType$HawkeyeMagicBandPlus;", "magicBandPlus", "Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDevice;", "physicalDevice", "<init>", "(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMediaType$HawkeyeMagicBandPlus;Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDevice;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMediaType$HawkeyeMagicBandPlus;", "getMagicBandPlus", "()Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMediaType$HawkeyeMagicBandPlus;", "Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDevice;", "getPhysicalDevice", "()Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDevice;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class HawkeyeMbpPhysicalDevice {
    private final HawkeyeMediaType.HawkeyeMagicBandPlus magicBandPlus;
    private final HawkeyeDevice physicalDevice;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeMbpPhysicalDevice)) {
            return false;
        }
        HawkeyeMbpPhysicalDevice hawkeyeMbpPhysicalDevice = (HawkeyeMbpPhysicalDevice) other;
        return Intrinsics.areEqual(this.magicBandPlus, hawkeyeMbpPhysicalDevice.magicBandPlus) && Intrinsics.areEqual(this.physicalDevice, hawkeyeMbpPhysicalDevice.physicalDevice);
    }

    public int hashCode() {
        int iHashCode = this.magicBandPlus.hashCode() * 31;
        HawkeyeDevice hawkeyeDevice = this.physicalDevice;
        return iHashCode + (hawkeyeDevice == null ? 0 : hawkeyeDevice.hashCode());
    }

    public String toString() {
        return "HawkeyeMbpPhysicalDevice(magicBandPlus=" + this.magicBandPlus + ", physicalDevice=" + this.physicalDevice + ")";
    }

    public HawkeyeMbpPhysicalDevice(HawkeyeMediaType.HawkeyeMagicBandPlus hawkeyeMagicBandPlus, HawkeyeDevice hawkeyeDevice) {
        Intrinsics.checkNotNullParameter(hawkeyeMagicBandPlus, "magicBandPlus");
        this.magicBandPlus = hawkeyeMagicBandPlus;
        this.physicalDevice = hawkeyeDevice;
    }

    public final HawkeyeMediaType.HawkeyeMagicBandPlus getMagicBandPlus() {
        return this.magicBandPlus;
    }

    public final HawkeyeDevice getPhysicalDevice() {
        return this.physicalDevice;
    }
}
