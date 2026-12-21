package com.disney.wdpro.hawkeye.headless.agt;

import kotlin.Metadata;

/* JADX INFO: compiled from: AGTHandShakeStateMachine.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/HandshakeStage;", "", "(Ljava/lang/String;I)V", "EXPECTING_PV_PACKET", "EXPECTING_DEVICE_INFO_QUERY", "EXPECTING_DEVICE_FEATURE_QUERY", "EXPECTING_DEVICE_FIRMWARE_INFORMATION_QUERY", "EXPECT_CENTRAL_INFORMATION_QUERY", "HANDSHAKE_FAILURE", "READY", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public enum HandshakeStage {
    EXPECTING_PV_PACKET,
    EXPECTING_DEVICE_INFO_QUERY,
    EXPECTING_DEVICE_FEATURE_QUERY,
    EXPECTING_DEVICE_FIRMWARE_INFORMATION_QUERY,
    EXPECT_CENTRAL_INFORMATION_QUERY,
    HANDSHAKE_FAILURE,
    READY
}
