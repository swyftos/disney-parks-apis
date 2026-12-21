package com.go.disney.disneycruise.onboard.data.magicband.update;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MagicBandFirmware.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/go/disney/disneycruise/onboard/data/magicband/update/MagicBandFirmware;", "", "firmware", "Lcom/go/disney/disneycruise/onboard/data/magicband/update/Firmware;", "staticImdm", "Lcom/go/disney/disneycruise/onboard/data/magicband/update/StaticImdm;", "<init>", "(Lcom/go/disney/disneycruise/onboard/data/magicband/update/Firmware;Lcom/go/disney/disneycruise/onboard/data/magicband/update/StaticImdm;)V", "getFirmware", "()Lcom/go/disney/disneycruise/onboard/data/magicband/update/Firmware;", "setFirmware", "(Lcom/go/disney/disneycruise/onboard/data/magicband/update/Firmware;)V", "getStaticImdm", "()Lcom/go/disney/disneycruise/onboard/data/magicband/update/StaticImdm;", "setStaticImdm", "(Lcom/go/disney/disneycruise/onboard/data/magicband/update/StaticImdm;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class MagicBandFirmware {
    private Firmware firmware;
    private StaticImdm staticImdm;

    /* JADX WARN: Multi-variable type inference failed */
    public MagicBandFirmware() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ MagicBandFirmware copy$default(MagicBandFirmware magicBandFirmware, Firmware firmware, StaticImdm staticImdm, int i, Object obj) {
        if ((i & 1) != 0) {
            firmware = magicBandFirmware.firmware;
        }
        if ((i & 2) != 0) {
            staticImdm = magicBandFirmware.staticImdm;
        }
        return magicBandFirmware.copy(firmware, staticImdm);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Firmware getFirmware() {
        return this.firmware;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final StaticImdm getStaticImdm() {
        return this.staticImdm;
    }

    public final MagicBandFirmware copy(Firmware firmware, StaticImdm staticImdm) {
        return new MagicBandFirmware(firmware, staticImdm);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MagicBandFirmware)) {
            return false;
        }
        MagicBandFirmware magicBandFirmware = (MagicBandFirmware) other;
        return Intrinsics.areEqual(this.firmware, magicBandFirmware.firmware) && Intrinsics.areEqual(this.staticImdm, magicBandFirmware.staticImdm);
    }

    public int hashCode() {
        Firmware firmware = this.firmware;
        int iHashCode = (firmware == null ? 0 : firmware.hashCode()) * 31;
        StaticImdm staticImdm = this.staticImdm;
        return iHashCode + (staticImdm != null ? staticImdm.hashCode() : 0);
    }

    public String toString() {
        return "MagicBandFirmware(firmware=" + this.firmware + ", staticImdm=" + this.staticImdm + ")";
    }

    public MagicBandFirmware(Firmware firmware, StaticImdm staticImdm) {
        this.firmware = firmware;
        this.staticImdm = staticImdm;
    }

    public /* synthetic */ MagicBandFirmware(Firmware firmware, StaticImdm staticImdm, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new Firmware(null, null, null, null, null, null, 63, null) : firmware, (i & 2) != 0 ? new StaticImdm(null, null, null, null, null, null, 63, null) : staticImdm);
    }

    public final Firmware getFirmware() {
        return this.firmware;
    }

    public final void setFirmware(Firmware firmware) {
        this.firmware = firmware;
    }

    public final StaticImdm getStaticImdm() {
        return this.staticImdm;
    }

    public final void setStaticImdm(StaticImdm staticImdm) {
        this.staticImdm = staticImdm;
    }
}
