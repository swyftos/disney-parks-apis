package com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection;

import com.disney.wdpro.hawkeye.headless.agt.model.DeviceOperatingStatus;
import kotlin.Metadata;

/* JADX INFO: compiled from: ConnectionRetryStrategies.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u0002H\u0002¨\u0006\u0003"}, d2 = {"isReadyForOperation", "", "Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/connnection/DeviceReadinessData;", "hawkeye-headless-api_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class ConnectionRetryStrategiesKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isReadyForOperation(DeviceReadinessData deviceReadinessData) {
        return deviceReadinessData != null && deviceReadinessData.getOperatingStatus() == DeviceOperatingStatus.READY_FOR_OPERATION;
    }
}
