package com.disney.wdpro.hawkeye.headless.agt.packets.serialization;

import com.disney.wdpro.hawkeye.headless.result.HawkeyeResult;
import kotlin.Metadata;

/* JADX INFO: compiled from: HawkeyeAgtPayloadAssembler.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004H&¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/packets/serialization/HawkeyeAgtPayloadAssembler;", "", "extractPayload", "Lcom/disney/wdpro/hawkeye/headless/result/HawkeyeResult;", "", "responseBuffer", "Lcom/disney/wdpro/hawkeye/headless/agt/packets/serialization/HawkeyeAgtResponseBuffer;", "rawPacket", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface HawkeyeAgtPayloadAssembler {
    HawkeyeResult<byte[]> extractPayload(HawkeyeAgtResponseBuffer responseBuffer, byte[] rawPacket);
}
