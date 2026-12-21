package com.allegion.accessblecredential.communication;

import com.allegion.accessblecredential.exception.AlBleComponentException;
import com.allegion.altranslation.AlCborUtility;
import com.allegion.altranslation.utility.AlTranslationComponentException;
import com.allegion.core.operations.support.CRC16;
import com.fasterxml.jackson.dataformat.cbor.CBORGenerator;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b&\u0018\u0000 02\u00020\u0001:\u00010B\u0007\b\u0016¢\u0006\u0002\u0010\u0002B\u0011\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005J\u000e\u0010$\u001a\u00020\u00042\u0006\u0010%\u001a\u00020\u0004J\u000e\u0010&\u001a\u00020\u00042\u0006\u0010'\u001a\u00020\u0004J\u0010\u0010(\u001a\u00020\u00042\u0006\u0010)\u001a\u00020\u0013H\u0002J\u0012\u0010*\u001a\u0006\u0012\u0002\b\u00030+2\u0006\u0010,\u001a\u00020\u0004J\u001a\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u00010\u00042\b\u0010'\u001a\u0004\u0018\u00010\u0004R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0005R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u00020\rX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017R\u001a\u0010\u001b\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0015\"\u0004\b\u001d\u0010\u0017R\u001a\u0010\u001e\u001a\u00020\u001fX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u00061"}, d2 = {"Lcom/allegion/accessblecredential/communication/AlCBORTransmissionMessage;", "", "()V", "rawMessage", "", "([B)V", "cborData", "getCborData", "()[B", "setCborData", "cborUtility", "Lcom/allegion/altranslation/AlCborUtility;", "generator", "Lcom/fasterxml/jackson/dataformat/cbor/CBORGenerator;", "getGenerator", "()Lcom/fasterxml/jackson/dataformat/cbor/CBORGenerator;", "setGenerator", "(Lcom/fasterxml/jackson/dataformat/cbor/CBORGenerator;)V", "groupNumber", "", "getGroupNumber", "()I", "setGroupNumber", "(I)V", "lastPacketNumber", "getLastPacketNumber", "setLastPacketNumber", "packetNumber", "getPacketNumber", "setPacketNumber", "stream", "Ljava/io/ByteArrayOutputStream;", "getStream", "()Ljava/io/ByteArrayOutputStream;", "setStream", "(Ljava/io/ByteArrayOutputStream;)V", "appendCrc", "cborArray", "crcArray", "data", "intToBytes", "number", "packetsToArrayList", "Ljava/util/ArrayList;", "packet", "validate", "", "crc", "Companion", "AccessBleCredential_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class AlCBORTransmissionMessage {
    public static final int DATA_TRANSMISSION_ERROR_MESSAGE = 2;
    public static final int DATA_TRANSMISSION_FINAL_PACKET_MESSAGE = 1;
    public static final int DATA_TRANSMISSION_FLOW_CONTROL_MESSAGE = 3;
    public static final int DATA_TRANSMISSION_INTERMEDIATE_PACKET_MESSAGE = 0;

    @Nullable
    private byte[] cborData;

    @NotNull
    private final AlCborUtility cborUtility;

    @NotNull
    private CBORGenerator generator;
    private int groupNumber;
    private int lastPacketNumber;
    private int packetNumber;

    @NotNull
    private ByteArrayOutputStream stream;

    public AlCBORTransmissionMessage() throws AlBleComponentException {
        AlCborUtility alCborUtility = new AlCborUtility();
        this.cborUtility = alCborUtility;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.stream = byteArrayOutputStream;
        try {
            this.generator = alCborUtility.getCborGenerator(byteArrayOutputStream);
        } catch (AlTranslationComponentException e) {
            throw new AlBleComponentException(e);
        }
    }

    private final byte[] intToBytes(int number) {
        byte[] bArrArray = ByteBuffer.allocate(4).putInt(number).array();
        if (bArrArray[2] == 0) {
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArrArray, 3, 4);
            Intrinsics.checkNotNull(bArrCopyOfRange);
            return bArrCopyOfRange;
        }
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArrArray, 2, 4);
        Intrinsics.checkNotNull(bArrCopyOfRange2);
        return bArrCopyOfRange2;
    }

    @NotNull
    public final byte[] appendCrc(@NotNull byte[] cborArray) {
        Intrinsics.checkNotNullParameter(cborArray, "cborArray");
        byte[] bArrCopyOfRange = Arrays.copyOfRange(cborArray, 0, cborArray.length - 3);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOfRange, "copyOfRange(...)");
        byte[] bArrCrcArray = crcArray(bArrCopyOfRange);
        if (bArrCrcArray.length != 1) {
            cborArray[cborArray.length - 2] = bArrCrcArray[0];
            cborArray[cborArray.length - 1] = bArrCrcArray[1];
            return cborArray;
        }
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(cborArray, 0, cborArray.length - 1);
        bArrCopyOfRange2[bArrCopyOfRange2.length - 2] = 24;
        bArrCopyOfRange2[bArrCopyOfRange2.length - 1] = bArrCrcArray[0];
        Intrinsics.checkNotNull(bArrCopyOfRange2);
        return bArrCopyOfRange2;
    }

    @NotNull
    public final byte[] crcArray(@NotNull byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return intToBytes(CRC16.crc(data));
    }

    @Nullable
    public final byte[] getCborData() {
        return this.cborData;
    }

    @NotNull
    protected final CBORGenerator getGenerator() {
        return this.generator;
    }

    public final int getGroupNumber() {
        return this.groupNumber;
    }

    public final int getLastPacketNumber() {
        return this.lastPacketNumber;
    }

    public final int getPacketNumber() {
        return this.packetNumber;
    }

    @NotNull
    protected final ByteArrayOutputStream getStream() {
        return this.stream;
    }

    @NotNull
    public final ArrayList<?> packetsToArrayList(@NotNull byte[] packet) throws AlBleComponentException {
        Intrinsics.checkNotNullParameter(packet, "packet");
        try {
            Object objFromCbor = this.cborUtility.fromCbor(packet, ArrayList.class);
            Intrinsics.checkNotNull(objFromCbor, "null cannot be cast to non-null type java.util.ArrayList<*>");
            return (ArrayList) objFromCbor;
        } catch (AlTranslationComponentException e) {
            throw new AlBleComponentException(e);
        }
    }

    public final void setCborData(@Nullable byte[] bArr) {
        this.cborData = bArr;
    }

    protected final void setGenerator(@NotNull CBORGenerator cBORGenerator) {
        Intrinsics.checkNotNullParameter(cBORGenerator, "<set-?>");
        this.generator = cBORGenerator;
    }

    public final void setGroupNumber(int i) {
        this.groupNumber = i;
    }

    public final void setLastPacketNumber(int i) {
        this.lastPacketNumber = i;
    }

    public final void setPacketNumber(int i) {
        this.packetNumber = i;
    }

    protected final void setStream(@NotNull ByteArrayOutputStream byteArrayOutputStream) {
        Intrinsics.checkNotNullParameter(byteArrayOutputStream, "<set-?>");
        this.stream = byteArrayOutputStream;
    }

    public final boolean validate(@Nullable byte[] crc, @Nullable byte[] data) {
        return Arrays.equals(crc, (crc == null || data == null) ? null : crcArray(data));
    }

    public AlCBORTransmissionMessage(@Nullable byte[] bArr) throws AlBleComponentException {
        AlCborUtility alCborUtility = new AlCborUtility();
        this.cborUtility = alCborUtility;
        this.stream = new ByteArrayOutputStream();
        if (bArr != null) {
            ArrayList<?> arrayListPacketsToArrayList = packetsToArrayList(bArr);
            Object obj = arrayListPacketsToArrayList.get(arrayListPacketsToArrayList.size() - 1);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
            byte[] bArrIntToBytes = intToBytes(((Integer) obj).intValue());
            if (validate(bArrIntToBytes, Arrays.copyOfRange(bArr, 0, bArr.length - (bArrIntToBytes.length == 1 ? 2 : 3)))) {
                try {
                    this.generator = alCborUtility.getCborGenerator(this.stream);
                    return;
                } catch (AlTranslationComponentException e) {
                    throw new AlBleComponentException(e);
                }
            }
            throw new AlBleComponentException("CRC Validation failed on Transport Layer Message");
        }
        throw new IllegalArgumentException("Data cannot be null");
    }
}
