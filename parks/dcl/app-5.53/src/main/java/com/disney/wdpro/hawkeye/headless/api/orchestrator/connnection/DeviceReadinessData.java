package com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection;

import com.disney.wdpro.hawkeye.headless.agt.model.DeviceOperatingStatus;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConnectionRetryStrategies.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/connnection/DeviceReadinessData;", "", "Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/connnection/ConnectionData;", "connectionData", "Lcom/disney/wdpro/hawkeye/headless/agt/model/DeviceOperatingStatus;", "operatingStatus", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/connnection/ConnectionData;Lcom/disney/wdpro/hawkeye/headless/agt/model/DeviceOperatingStatus;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/connnection/ConnectionData;", "getConnectionData", "()Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/connnection/ConnectionData;", "Lcom/disney/wdpro/hawkeye/headless/agt/model/DeviceOperatingStatus;", "getOperatingStatus", "()Lcom/disney/wdpro/hawkeye/headless/agt/model/DeviceOperatingStatus;", "hawkeye-headless-api_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
final /* data */ class DeviceReadinessData {
    private final ConnectionData connectionData;
    private final DeviceOperatingStatus operatingStatus;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeviceReadinessData)) {
            return false;
        }
        DeviceReadinessData deviceReadinessData = (DeviceReadinessData) other;
        return Intrinsics.areEqual(this.connectionData, deviceReadinessData.connectionData) && this.operatingStatus == deviceReadinessData.operatingStatus;
    }

    public int hashCode() {
        return (this.connectionData.hashCode() * 31) + this.operatingStatus.hashCode();
    }

    public DeviceReadinessData(ConnectionData connectionData, DeviceOperatingStatus operatingStatus) {
        Intrinsics.checkNotNullParameter(connectionData, "connectionData");
        Intrinsics.checkNotNullParameter(operatingStatus, "operatingStatus");
        this.connectionData = connectionData;
        this.operatingStatus = operatingStatus;
    }

    public final ConnectionData getConnectionData() {
        return this.connectionData;
    }

    public final DeviceOperatingStatus getOperatingStatus() {
        return this.operatingStatus;
    }

    public String toString() {
        return "bondingState: " + this.connectionData.getBondingState() + " , connectionStatus: " + this.connectionData.getConnectionState() + ", operatingStatus: " + this.operatingStatus;
    }
}
