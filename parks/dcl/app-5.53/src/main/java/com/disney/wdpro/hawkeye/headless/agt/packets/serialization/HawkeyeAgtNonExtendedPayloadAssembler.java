package com.disney.wdpro.hawkeye.headless.agt.packets.serialization;

import com.disney.wdpro.hawkeye.headless.agt.packets.deserialization.HawkeyeAGTStreamTypeAssembler;
import com.disney.wdpro.hawkeye.headless.result.HawkeyeResult;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HawkeyeAgtPayloadAssembler.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/packets/serialization/HawkeyeAgtNonExtendedPayloadAssembler;", "Lcom/disney/wdpro/hawkeye/headless/agt/packets/serialization/HawkeyeAgtPayloadAssembler;", "Lcom/disney/wdpro/hawkeye/headless/agt/packets/deserialization/HawkeyeAGTStreamTypeAssembler;", "streamTypeAssembler", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/packets/deserialization/HawkeyeAGTStreamTypeAssembler;)V", "Lcom/disney/wdpro/hawkeye/headless/agt/packets/serialization/HawkeyeAgtResponseBuffer;", "responseBuffer", "", "rawPacket", "Lcom/disney/wdpro/hawkeye/headless/result/HawkeyeResult;", "extractPayload", "(Lcom/disney/wdpro/hawkeye/headless/agt/packets/serialization/HawkeyeAgtResponseBuffer;[B)Lcom/disney/wdpro/hawkeye/headless/result/HawkeyeResult;", "Lcom/disney/wdpro/hawkeye/headless/agt/packets/deserialization/HawkeyeAGTStreamTypeAssembler;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Instrumented
public final class HawkeyeAgtNonExtendedPayloadAssembler implements HawkeyeAgtPayloadAssembler {
    private final HawkeyeAGTStreamTypeAssembler streamTypeAssembler;

    /* JADX INFO: compiled from: HawkeyeAgtPayloadAssembler.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[HawkeyeAgtTransactionType.values().length];
            try {
                iArr[HawkeyeAgtTransactionType.FIRST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public HawkeyeAgtNonExtendedPayloadAssembler(HawkeyeAGTStreamTypeAssembler streamTypeAssembler) {
        Intrinsics.checkNotNullParameter(streamTypeAssembler, "streamTypeAssembler");
        this.streamTypeAssembler = streamTypeAssembler;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.hawkeye.headless.agt.packets.serialization.HawkeyeAgtPayloadAssembler
    public HawkeyeResult<byte[]> extractPayload(HawkeyeAgtResponseBuffer responseBuffer, byte[] rawPacket) {
        int i;
        Intrinsics.checkNotNullParameter(responseBuffer, "responseBuffer");
        Intrinsics.checkNotNullParameter(rawPacket, "rawPacket");
        try {
            byte[] bArr = (byte[]) rawPacket.clone();
            HawkeyeAgtStreamType hawkeyeAgtStreamTypeExtract = this.streamTypeAssembler.extract(bArr);
            if (hawkeyeAgtStreamTypeExtract == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            byte b = (byte) (bArr[0] & 15);
            LogInstrumentation.d("PayloadAssemblerDebug", "The streamtype is: " + hawkeyeAgtStreamTypeExtract + " and transactionId: " + ((int) b));
            int i2 = bArr[1];
            byte b2 = (byte) (i2 >> 4);
            HawkeyeAgtTransactionType hawkeyeAgtTransactionTypeTypeOf = HawkeyeAgtTransactionType.INSTANCE.typeOf((i2 & 15) >> 2);
            if (hawkeyeAgtTransactionTypeTypeOf == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            LogInstrumentation.d("PayloadAssemblerDebug", "the transaction type was: " + hawkeyeAgtTransactionTypeTypeOf);
            boolean z = bArr[1] & 1;
            if (responseBuffer.getTransactionPackets(b) == null) {
                LogInstrumentation.d("PayloadAssemblerDebug", "Packets for transaction were null");
                if (WhenMappings.$EnumSwitchMapping$0[hawkeyeAgtTransactionTypeTypeOf.ordinal()] == 1) {
                    responseBuffer.setRemainingLengths(b, (bArr[3] << 8) | bArr[4] ? 1 : 0);
                    responseBuffer.incrementPacketCount(b);
                    i = z == 0 ? bArr[5] : (bArr[5] << 8) | bArr[6];
                    int length = bArr.length;
                    for (int i3 = z == 0 ? 6 : 7; i3 < length; i3++) {
                        responseBuffer.updateResponseBuffer(b, bArr[i3]);
                    }
                } else {
                    LogInstrumentation.e("AGT", "The first packet of a new transaction must have transactionType = 00");
                    i = 0;
                }
            } else {
                LogInstrumentation.d("PayloadAssemblerDebug", "Packets for transaction were not null");
                if (b2 == responseBuffer.getPacketsReceived(b) % 16) {
                    i = z == 0 ? bArr[2] : (bArr[2] << 8) | bArr[3];
                    int length2 = bArr.length;
                    for (int i4 = z == 0 ? 3 : 4; i4 < length2; i4++) {
                        responseBuffer.updateResponseBuffer(b, bArr[i4]);
                    }
                    responseBuffer.incrementPacketCount(b);
                } else {
                    responseBuffer.clearAll(b);
                    i = 0;
                }
            }
            int remainingLengths = responseBuffer.getRemainingLengths(b);
            int i5 = remainingLengths - i;
            LogInstrumentation.d("PayloadAssemblerDebug", "remainingLength: " + remainingLengths + " payloadLength: " + i);
            HawkeyeAgtTransactionType hawkeyeAgtTransactionType = HawkeyeAgtTransactionType.LAST;
            byte[] byteArray = null;
            if (hawkeyeAgtTransactionTypeTypeOf == hawkeyeAgtTransactionType || i5 <= 0) {
                List<Byte> transactionPackets = responseBuffer.getTransactionPackets(b);
                byteArray = transactionPackets != null ? CollectionsKt.toByteArray(transactionPackets) : null;
                responseBuffer.clearAll(b);
                LogInstrumentation.d("PayloadAssemblerDebug", "returning the transaction packets");
            } else {
                responseBuffer.setRemainingLengths(b, i5);
                StringBuilder sb = new StringBuilder();
                sb.append("transaction type last is ");
                sb.append(hawkeyeAgtTransactionTypeTypeOf == hawkeyeAgtTransactionType);
                sb.append(" and remainingLength: ");
                sb.append(i5);
                LogInstrumentation.d("PayloadAssemblerDebug", sb.toString());
            }
            return new HawkeyeResult.Success(byteArray);
        } catch (Exception e) {
            return new HawkeyeResult.Failure(e);
        }
    }
}
