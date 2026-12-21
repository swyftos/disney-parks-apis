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
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0006\b\u0000\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0007\b\u0016¢\u0006\u0002\u0010\u0002B\u000f\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\b\"\u0004\b\n\u0010\u0005R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/allegion/accessblecredential/communication/AlTransmissionFinalPacket;", "Lcom/allegion/accessblecredential/communication/AlCBORTransmissionMessage;", "()V", "rawMessage", "", "([B)V", "cbor", "getCbor", "()[B", "getRawMessage", "setRawMessage", "totalCborLength", "", "getTotalCborLength", "()I", "setTotalCborLength", "(I)V", "Companion", "AccessBleCredential_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AlTransmissionFinalPacket extends AlCBORTransmissionMessage {
    private static final int CBOR_DATA_POSITION = 5;
    private static final int CBOR_TOTAL_LENGTH_POSITION = 4;
    private static final int GROUP_NUMBER_POSITION = 1;
    private static final int LAST_PACKET_NUMBER_POSITION = 3;
    private static final int PACKET_NUMBER_POSITION = 2;

    @Nullable
    private byte[] rawMessage;
    private int totalCborLength;

    public AlTransmissionFinalPacket() throws AlBleComponentException {
    }

    @NotNull
    public final byte[] getCbor() throws AlBleComponentException {
        try {
            getGenerator().writeStartArray(7);
            getGenerator().writeNumber(1);
            getGenerator().writeNumber(getGroupNumber());
            getGenerator().writeNumber(getPacketNumber());
            getGenerator().writeNumber(getLastPacketNumber());
            getGenerator().writeNumber(this.totalCborLength);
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

    @Nullable
    public final byte[] getRawMessage() {
        return this.rawMessage;
    }

    public final int getTotalCborLength() {
        return this.totalCborLength;
    }

    public final void setRawMessage(@Nullable byte[] bArr) {
        this.rawMessage = bArr;
    }

    public final void setTotalCborLength(int i) {
        this.totalCborLength = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlTransmissionFinalPacket(@NotNull byte[] bArr) throws AlBleComponentException {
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
        Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.Int");
        this.totalCborLength = ((Integer) obj4).intValue();
        Object obj5 = arrayListPacketsToArrayList.get(5);
        Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type kotlin.ByteArray");
        setCborData((byte[]) obj5);
        this.rawMessage = bArr;
    }
}
