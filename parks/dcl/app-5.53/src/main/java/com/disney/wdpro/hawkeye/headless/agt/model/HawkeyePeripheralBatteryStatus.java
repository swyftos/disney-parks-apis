package com.disney.wdpro.hawkeye.headless.agt.model;

import kotlin.Metadata;

/* JADX INFO: compiled from: HawkeyePeripheralBatteryStatus.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000e\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0005\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/model/HawkeyePeripheralBatteryStatus;", "", "", "chargePercentage", "", "isCharging", "<init>", "(IZ)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "I", "getChargePercentage", "Z", "()Z", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class HawkeyePeripheralBatteryStatus {
    private final int chargePercentage;
    private final boolean isCharging;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyePeripheralBatteryStatus)) {
            return false;
        }
        HawkeyePeripheralBatteryStatus hawkeyePeripheralBatteryStatus = (HawkeyePeripheralBatteryStatus) other;
        return this.chargePercentage == hawkeyePeripheralBatteryStatus.chargePercentage && this.isCharging == hawkeyePeripheralBatteryStatus.isCharging;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    public int hashCode() {
        int iHashCode = Integer.hashCode(this.chargePercentage) * 31;
        boolean z = this.isCharging;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return iHashCode + r1;
    }

    public String toString() {
        return "HawkeyePeripheralBatteryStatus(chargePercentage=" + this.chargePercentage + ", isCharging=" + this.isCharging + ')';
    }

    public HawkeyePeripheralBatteryStatus(int i, boolean z) {
        this.chargePercentage = i;
        this.isCharging = z;
    }

    public final int getChargePercentage() {
        return this.chargePercentage;
    }

    /* JADX INFO: renamed from: isCharging, reason: from getter */
    public final boolean getIsCharging() {
        return this.isCharging;
    }
}
