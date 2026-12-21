package com.disney.wdpro.hawkeye.headless.agt.packets.deserialization;

import com.disney.wdpro.hawkeye.headless.agt.packets.serialization.HawkeyeAgtStreamType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HawkeyeAGTStreamTypeAssembler.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/packets/deserialization/HawkeyeAGTStreamTypeAssembler;", "", "()V", "extract", "Lcom/disney/wdpro/hawkeye/headless/agt/packets/serialization/HawkeyeAgtStreamType;", "packet", "", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class HawkeyeAGTStreamTypeAssembler {
    public final HawkeyeAgtStreamType extract(byte[] packet) {
        Intrinsics.checkNotNullParameter(packet, "packet");
        return HawkeyeAgtStreamType.INSTANCE.typeOf(packet[0] >> 4);
    }
}
