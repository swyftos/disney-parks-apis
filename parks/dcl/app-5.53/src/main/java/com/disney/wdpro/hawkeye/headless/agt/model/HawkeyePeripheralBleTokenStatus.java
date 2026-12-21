package com.disney.wdpro.hawkeye.headless.agt.model;

import kotlin.Metadata;

/* JADX INFO: compiled from: HawkeyePeripheralBleTokenStatus.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/model/HawkeyePeripheralBleTokenStatus;", "", "", "needsRefresh", "", "timeToExpirationInMillis", "<init>", "(ZJ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "getNeedsRefresh", "()Z", "J", "getTimeToExpirationInMillis", "()J", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class HawkeyePeripheralBleTokenStatus {
    private final boolean needsRefresh;
    private final long timeToExpirationInMillis;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyePeripheralBleTokenStatus)) {
            return false;
        }
        HawkeyePeripheralBleTokenStatus hawkeyePeripheralBleTokenStatus = (HawkeyePeripheralBleTokenStatus) other;
        return this.needsRefresh == hawkeyePeripheralBleTokenStatus.needsRefresh && this.timeToExpirationInMillis == hawkeyePeripheralBleTokenStatus.timeToExpirationInMillis;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public int hashCode() {
        boolean z = this.needsRefresh;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        return (r0 * 31) + Long.hashCode(this.timeToExpirationInMillis);
    }

    public String toString() {
        return "HawkeyePeripheralBleTokenStatus(needsRefresh=" + this.needsRefresh + ", timeToExpirationInMillis=" + this.timeToExpirationInMillis + ')';
    }

    public HawkeyePeripheralBleTokenStatus(boolean z, long j) {
        this.needsRefresh = z;
        this.timeToExpirationInMillis = j;
    }

    public final boolean getNeedsRefresh() {
        return this.needsRefresh;
    }

    public final long getTimeToExpirationInMillis() {
        return this.timeToExpirationInMillis;
    }
}
