package com.allegion.accessblecredential.communication;

import androidx.test.rule.PortForwardingRule;
import com.allegion.accessblecredential.exception.AlBleComponentException;
import com.fasterxml.jackson.dataformat.cbor.CBORGenerator;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0006\b\u0000\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0007\b\u0016¢\u0006\u0002\u0010\u0002B\u000f\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/allegion/accessblecredential/communication/AlTransmissionIntermediatePacket;", "Lcom/allegion/accessblecredential/communication/AlCBORTransmissionMessage;", "()V", "rawMessage", "", "([B)V", "cbor", "getCbor", "()[B", "Companion", "AccessBleCredential_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AlTransmissionIntermediatePacket extends AlCBORTransmissionMessage {
    private static final int CBOR_DATA_POSITION = 4;
    private static final int GROUP_NUMBER_POSITION = 1;
    private static final int LAST_PACKET_NUMBER_POSITION = 3;
    private static final int PACKET_NUMBER_POSITION = 2;

    public AlTransmissionIntermediatePacket() throws AlBleComponentException {
    }

    @NotNull
    public final byte[] getCbor() throws AlBleComponentException {
        try {
            getGenerator().writeStartArray(6);
            getGenerator().writeNumber(0);
            getGenerator().writeNumber(getGroupNumber());
            getGenerator().writeNumber(getPacketNumber());
            getGenerator().writeNumber(getLastPacketNumber());
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(getCborData());
            CBORGenerator generator = getGenerator();
            byte[] cborData = getCborData();
            Intrinsics.checkNotNull(cborData);
            generator.writeBinary(byteArrayInputStream, cborData.length);
            getGenerator().writeNumber(PortForwardingRule.MAX_PORT);
            getGenerator().writeEndArray();
            getGenerator().close();
            byte[] byteArray = getStream().toByteArray();
            Intrinsics.checkNotNull(byteArray);
            return appendCrc(byteArray);
        } catch (IOException e) {
            throw new AlBleComponentException(e);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlTransmissionIntermediatePacket(@NotNull byte[] bArr) throws AlBleComponentException {
        super(bArr);
        Intrinsics.checkNotNullParameter(bArr, "rawMessage");
        ArrayList<?> arrayListPacketsToArrayList = packetsToArrayList(bArr);
        Object obj = arrayListPacketsToArrayList.get(1);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
        setGroupNumber(((Integer) obj).intValue());
        Object obj2 = arrayListPacketsToArrayList.get(2);
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
        setPacketNumber(((Integer) obj2).intValue());
        Object obj3 = arrayListPacketsToArrayList.get(3);
        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Int");
        setLastPacketNumber(((Integer) obj3).intValue());
        Object obj4 = arrayListPacketsToArrayList.get(4);
        Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.ByteArray");
        setCborData((byte[]) obj4);
    }
}
