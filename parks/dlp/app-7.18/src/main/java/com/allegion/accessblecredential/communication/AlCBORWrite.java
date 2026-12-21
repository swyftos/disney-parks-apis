package com.allegion.accessblecredential.communication;

import com.allegion.accessblecredential.exception.AlBleComponentException;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0003J\u0016\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0003J\u001e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\f2\b\u0010\r\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u0003J\u0016\u0010\u000e\u001a\u00020\u00032\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\fH\u0002J\u001e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\f2\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0006H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/allegion/accessblecredential/communication/AlCBORWrite;", "", "mtuSize", "", "(I)V", "buildFlowControl", "", "messageCount", "buildTransportError", "groupNumber", "packetNumber", "buildTransportPackets", "Ljava/util/ArrayList;", "cborData", "calculateCBORLength", "packetsCBORArrayList", "segmentArray", "blockSize", "array", "Companion", "AccessBleCredential_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AlCBORWrite {
    private final int mtuSize;
    private static final int CBOR_HEADER_SIZE = 20;

    public AlCBORWrite(int i) {
        this.mtuSize = i - CBOR_HEADER_SIZE;
    }

    private final int calculateCBORLength(ArrayList<byte[]> packetsCBORArrayList) {
        if (packetsCBORArrayList.size() == 1) {
            return 0;
        }
        return packetsCBORArrayList.get(0).length;
    }

    private final ArrayList<byte[]> segmentArray(int blockSize, byte[] array) {
        ArrayList<byte[]> arrayList = new ArrayList<>();
        if (array.length <= blockSize) {
            arrayList.add(array);
            return arrayList;
        }
        int length = array.length % blockSize;
        int length2 = array.length / blockSize;
        int i = 0;
        if (length != 0) {
            length2++;
        }
        while (i < length2) {
            int i2 = i * blockSize;
            i++;
            int i3 = i * blockSize;
            if (i3 > array.length) {
                i3 = length + i2;
            }
            arrayList.add(Arrays.copyOfRange(array, i2, i3));
        }
        return arrayList;
    }

    @NotNull
    public final byte[] buildFlowControl(int messageCount) throws AlBleComponentException {
        if (messageCount < 0) {
            throw new IllegalArgumentException("Message count cannot be less than 0");
        }
        AlTransmissionFlowControl alTransmissionFlowControl = new AlTransmissionFlowControl();
        alTransmissionFlowControl.setGroupNumber(messageCount);
        return alTransmissionFlowControl.getCbor();
    }

    @NotNull
    public final byte[] buildTransportError(int groupNumber, int packetNumber) throws AlBleComponentException {
        if (groupNumber < 0 && packetNumber < 1) {
            throw new IllegalArgumentException("Message count cannot be less than 0");
        }
        AlTransmissionErrorHandling alTransmissionErrorHandling = new AlTransmissionErrorHandling();
        alTransmissionErrorHandling.setGroupNumber(groupNumber);
        alTransmissionErrorHandling.setPacketNumber(packetNumber);
        return alTransmissionErrorHandling.getCbor();
    }

    @NotNull
    public final ArrayList<byte[]> buildTransportPackets(@Nullable byte[] cborData, int messageCount) throws AlBleComponentException {
        if (cborData == null || messageCount < 0) {
            throw new IllegalArgumentException("Input parameters cannot be null or less than 0");
        }
        ArrayList<byte[]> arrayListSegmentArray = segmentArray(this.mtuSize, cborData);
        ArrayList<byte[]> arrayList = new ArrayList<>();
        int i = 1;
        for (byte[] bArr : arrayListSegmentArray) {
            if (i != arrayListSegmentArray.size()) {
                AlTransmissionIntermediatePacket alTransmissionIntermediatePacket = new AlTransmissionIntermediatePacket();
                alTransmissionIntermediatePacket.setGroupNumber(messageCount);
                alTransmissionIntermediatePacket.setPacketNumber(i);
                alTransmissionIntermediatePacket.setCborData(bArr);
                alTransmissionIntermediatePacket.setLastPacketNumber(arrayListSegmentArray.size());
                arrayList.add(alTransmissionIntermediatePacket.getCbor());
            } else {
                AlTransmissionFinalPacket alTransmissionFinalPacket = new AlTransmissionFinalPacket();
                alTransmissionFinalPacket.setGroupNumber(messageCount);
                alTransmissionFinalPacket.setPacketNumber(i);
                alTransmissionFinalPacket.setCborData(bArr);
                alTransmissionFinalPacket.setLastPacketNumber(arrayListSegmentArray.size());
                alTransmissionFinalPacket.setTotalCborLength(calculateCBORLength(arrayListSegmentArray));
                arrayList.add(alTransmissionFinalPacket.getCbor());
            }
            i++;
        }
        return arrayList;
    }
}
