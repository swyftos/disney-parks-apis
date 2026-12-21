package com.disney.wdpro.hawkeye.headless.agt.packets.serialization;

import com.disney.wdpro.hawkeye.headless.result.HawkeyeResult;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: HawkeyeAgtPayloadPackager.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J<\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rH&¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/packets/serialization/HawkeyeAgtPayloadPackager;", "", "createAgtPackets", "Lcom/disney/wdpro/hawkeye/headless/result/HawkeyeResult;", "", "", "streamType", "Lcom/disney/wdpro/hawkeye/headless/agt/packets/serialization/HawkeyeAgtStreamType;", "appId", "", "transactionId", "payload", "requireAck", "", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface HawkeyeAgtPayloadPackager {
    HawkeyeResult<List<byte[]>> createAgtPackets(HawkeyeAgtStreamType streamType, int appId, int transactionId, byte[] payload, boolean requireAck);
}
