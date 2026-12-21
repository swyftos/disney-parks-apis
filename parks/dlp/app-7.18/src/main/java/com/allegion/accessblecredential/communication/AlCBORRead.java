package com.allegion.accessblecredential.communication;

import com.allegion.accessblecredential.ble.CredentialBLEPeripheral;
import com.allegion.accessblecredential.enums.AlProtocolVersion;
import com.allegion.accessblecredential.exception.AlBleComponentException;
import com.allegion.altranslation.AlCborUtility;
import com.allegion.altranslation.utility.AlTranslationComponentException;
import com.allegion.logging.AlLog;
import java.nio.ByteBuffer;
import java.util.HashMap;
import javax.crypto.SecretKey;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.bouncycastle.util.encoders.Hex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0005\n\u0002\b\u0002\b\u0000\u0018\u0000 ,2\u00020\u0001:\u0001,B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001d\u0010\u0017\u001a\u00020\u00182\u000e\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\fH\u0002¢\u0006\u0002\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0018H\u0002J\u000e\u0010!\u001a\u00020\"2\u0006\u0010 \u001a\u00020\u0018J\u000e\u0010#\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0018J\b\u0010$\u001a\u00020\u001fH\u0002J\u000e\u0010%\u001a\u00020\u001f2\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010&\u001a\u00020\u001f2\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010'\u001a\u00020\u001f2\u0006\u0010(\u001a\u00020\u0014J\u0010\u0010)\u001a\u00020\u001f2\u0006\u0010*\u001a\u00020+H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\fX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/allegion/accessblecredential/communication/AlCBORRead;", "", "peripheral", "Lcom/allegion/accessblecredential/ble/CredentialBLEPeripheral;", "(Lcom/allegion/accessblecredential/ble/CredentialBLEPeripheral;)V", "currentCBORMessageLength", "", "currentGroupNumber", "currentPayloadCounter", "listener", "Lcom/allegion/accessblecredential/communication/IAlCBORMessageListener;", "packets", "", "Lcom/allegion/accessblecredential/communication/AlCBORTransmissionMessage;", "[Lcom/allegion/accessblecredential/communication/AlCBORTransmissionMessage;", "protocolVersion", "Lcom/allegion/accessblecredential/enums/AlProtocolVersion;", "serialNumber", "", "sessionKey", "Ljavax/crypto/SecretKey;", "utility", "Lcom/allegion/altranslation/AlCborUtility;", "constructCBORRawMessage", "", "transmissionPackets", "([Lcom/allegion/accessblecredential/communication/AlCBORTransmissionMessage;)[B", "getCBORMessageLength", "newMessage", "Lcom/allegion/accessblecredential/communication/AlTransmissionFinalPacket;", "initPacketsState", "", "rawBytes", "processMessageLayer", "Lcom/allegion/accessblecredential/communication/AlCBORMessage;", "processTransportLayer", "resetPacketStates", "setListener", "setSerialNumber", "setSessionKey", "key", "validateTransmissionGroupNumber", "rawByte", "", "Companion", "AccessBleCredential_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AlCBORRead {
    private static final int ARRAY_PACKET_OFFSET = 1;
    private static final int GROUP_NUMBER_POSITION = 2;
    private static final int LAST_PACKET_NUMBER_POSITION = 4;
    private static final int MESSAGE_TYPE_POSITION = 1;
    private int currentCBORMessageLength;
    private int currentGroupNumber;
    private int currentPayloadCounter;

    @Nullable
    private IAlCBORMessageListener listener;

    @Nullable
    private AlCBORTransmissionMessage[] packets;

    @NotNull
    private AlProtocolVersion protocolVersion;

    @NotNull
    private String serialNumber;

    @Nullable
    private SecretKey sessionKey;

    @NotNull
    private final AlCborUtility utility;

    public AlCBORRead(@NotNull CredentialBLEPeripheral credentialBLEPeripheral) {
        Intrinsics.checkNotNullParameter(credentialBLEPeripheral, "peripheral");
        this.utility = new AlCborUtility();
        this.currentGroupNumber = -1;
        this.currentPayloadCounter = -1;
        this.currentCBORMessageLength = -1;
        this.serialNumber = credentialBLEPeripheral.getSerialNumber();
        this.protocolVersion = credentialBLEPeripheral.getProtocolVersion();
    }

    private final byte[] constructCBORRawMessage(AlCBORTransmissionMessage[] transmissionPackets) {
        byte[] bArrArray = new byte[0];
        int length = transmissionPackets.length;
        for (int i = 0; i < length; i++) {
            AlCBORTransmissionMessage alCBORTransmissionMessage = transmissionPackets[i];
            byte[] cborData = ((alCBORTransmissionMessage instanceof AlTransmissionIntermediatePacket) || (alCBORTransmissionMessage instanceof AlTransmissionFinalPacket)) ? alCBORTransmissionMessage.getCborData() : null;
            if (cborData != null) {
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArrArray.length + cborData.length);
                byteBufferAllocate.put(bArrArray);
                byteBufferAllocate.put(cborData);
                bArrArray = byteBufferAllocate.array();
                Intrinsics.checkNotNullExpressionValue(bArrArray, "array(...)");
            }
        }
        return bArrArray;
    }

    private final int getCBORMessageLength(AlTransmissionFinalPacket newMessage) {
        if (this.currentPayloadCounter != 1 || newMessage.getLastPacketNumber() == 1) {
            return newMessage.getTotalCborLength();
        }
        int totalCborLength = newMessage.getTotalCborLength() * this.currentPayloadCounter;
        byte[] cborData = newMessage.getCborData();
        Intrinsics.checkNotNull(cborData);
        return totalCborLength + cborData.length;
    }

    private final void initPacketsState(byte[] rawBytes) {
        if (this.currentGroupNumber == -1) {
            char c = rawBytes[1];
            if (c == 0 || c == 1) {
                this.currentGroupNumber = rawBytes[2];
                this.currentPayloadCounter = 0;
                this.packets = new AlCBORTransmissionMessage[rawBytes[4]];
            }
        }
    }

    private final void resetPacketStates() {
        this.currentPayloadCounter = -1;
        this.currentGroupNumber = -1;
        this.packets = null;
    }

    private final void validateTransmissionGroupNumber(byte rawByte) throws AlBleComponentException {
        int i = this.currentGroupNumber;
        if (i == -1 || i == rawByte) {
            return;
        }
        resetPacketStates();
        throw new AlBleComponentException("Group numbers mismatch send error");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @NotNull
    public final AlCBORMessage processMessageLayer(@NotNull byte[] rawBytes) throws AlBleComponentException {
        AlCBORMessage alCBORMessage;
        AlCBORMessage alCredentialChallenge;
        Intrinsics.checkNotNullParameter(rawBytes, "rawBytes");
        AlLog.d("processMessageLayer: CBOR Message - " + Hex.toHexString(rawBytes), new Object[0]);
        try {
            try {
                HashMap map = (HashMap) this.utility.fromCbor(rawBytes, HashMap.class);
                Intrinsics.checkNotNull(map);
                Object obj = map.get(AlCBORMessage.GEN_MSG_TYPE);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                String str = (String) obj;
                int i = this.currentCBORMessageLength;
                if (i != 0 && rawBytes.length != i) {
                    AlLog.d("CBOR Calculated Message Length: " + i, new Object[0]);
                    AlLog.d("CBOR Built Message Length: " + rawBytes.length, new Object[0]);
                    throw new AlBleComponentException("CBOR Chunk Size Invalid or Missing");
                }
                AlLog.d("CBOR Built Message Type: " + str, new Object[0]);
                switch (str.hashCode()) {
                    case -697335956:
                        if (str.equals(AlCBORMessage.SESSION_START)) {
                            Object objFromCbor = this.utility.fromCbor(rawBytes, AlStartSession.class);
                            Intrinsics.checkNotNull(objFromCbor, "null cannot be cast to non-null type com.allegion.accessblecredential.communication.AlCBORMessage");
                            alCBORMessage = (AlCBORMessage) objFromCbor;
                            alCredentialChallenge = alCBORMessage;
                            resetPacketStates();
                            return alCredentialChallenge;
                        }
                        throw new AlBleComponentException("Invalid Message Type");
                    case 108401386:
                        if (str.equals(AlCBORMessage.REPLY_MSG)) {
                            Object objFromCbor2 = this.utility.fromCbor(rawBytes, AlReplyCred.class);
                            Intrinsics.checkNotNull(objFromCbor2, "null cannot be cast to non-null type com.allegion.accessblecredential.communication.AlCBORMessage");
                            alCBORMessage = (AlCBORMessage) objFromCbor2;
                            alCredentialChallenge = alCBORMessage;
                            resetPacketStates();
                            return alCredentialChallenge;
                        }
                        throw new AlBleComponentException("Invalid Message Type");
                    case 1076753534:
                        if (str.equals(AlCBORMessage.SIGNED_CMD)) {
                            Object objFromCbor3 = this.utility.fromCbor(rawBytes, AlPlatinumPayload.class);
                            Intrinsics.checkNotNull(objFromCbor3, "null cannot be cast to non-null type com.allegion.accessblecredential.communication.AlCBORMessage");
                            alCBORMessage = (AlCBORMessage) objFromCbor3;
                            alCredentialChallenge = alCBORMessage;
                            resetPacketStates();
                            return alCredentialChallenge;
                        }
                        throw new AlBleComponentException("Invalid Message Type");
                    case 1402633315:
                        if (str.equals(AlCBORMessage.CHALLENGE_MSG)) {
                            SecretKey secretKey = this.sessionKey;
                            Intrinsics.checkNotNull(secretKey);
                            alCredentialChallenge = new AlCredentialChallenge(rawBytes, secretKey, this.protocolVersion, this.serialNumber);
                            resetPacketStates();
                            return alCredentialChallenge;
                        }
                        throw new AlBleComponentException("Invalid Message Type");
                    case 1661828709:
                        if (str.equals(AlCBORMessage.SESSION_END)) {
                            Object objFromCbor4 = this.utility.fromCbor(rawBytes, AlEndSession.class);
                            Intrinsics.checkNotNull(objFromCbor4, "null cannot be cast to non-null type com.allegion.accessblecredential.communication.AlCBORMessage");
                            alCBORMessage = (AlCBORMessage) objFromCbor4;
                            alCredentialChallenge = alCBORMessage;
                            resetPacketStates();
                            return alCredentialChallenge;
                        }
                        throw new AlBleComponentException("Invalid Message Type");
                    default:
                        throw new AlBleComponentException("Invalid Message Type");
                }
            } catch (AlBleComponentException e) {
                throw new AlBleComponentException(e);
            } catch (AlTranslationComponentException e2) {
                throw new AlBleComponentException(e2);
            }
        } catch (Throwable th) {
            resetPacketStates();
            throw th;
        }
    }

    public final void processTransportLayer(@NotNull byte[] rawBytes) throws AlBleComponentException {
        Intrinsics.checkNotNullParameter(rawBytes, "rawBytes");
        String simpleName = Reflection.getOrCreateKotlinClass(AlCBORTransmissionMessage.class).getSimpleName();
        Intrinsics.checkNotNull(simpleName);
        AlLog.d("%s: Transmission Message: ", simpleName, Hex.toHexString(rawBytes));
        validateTransmissionGroupNumber(rawBytes[2]);
        initPacketsState(rawBytes);
        byte b = rawBytes[1];
        if (b == 0) {
            AlLog.d("%s: Transmission Intermediate: ", Integer.valueOf(this.currentPayloadCounter));
            AlTransmissionIntermediatePacket alTransmissionIntermediatePacket = new AlTransmissionIntermediatePacket(rawBytes);
            AlCBORTransmissionMessage[] alCBORTransmissionMessageArr = this.packets;
            if (alCBORTransmissionMessageArr != null) {
                alCBORTransmissionMessageArr[alTransmissionIntermediatePacket.getPacketNumber() - 1] = alTransmissionIntermediatePacket;
            }
            this.currentPayloadCounter++;
        } else if (b == 1) {
            AlLog.d("%s: Transmission Final: ", Integer.valueOf(this.currentPayloadCounter));
            AlTransmissionFinalPacket alTransmissionFinalPacket = new AlTransmissionFinalPacket(rawBytes);
            AlCBORTransmissionMessage[] alCBORTransmissionMessageArr2 = this.packets;
            if (alCBORTransmissionMessageArr2 != null) {
                alCBORTransmissionMessageArr2[alTransmissionFinalPacket.getPacketNumber() - 1] = alTransmissionFinalPacket;
            }
            this.currentCBORMessageLength = getCBORMessageLength(alTransmissionFinalPacket);
            if (alTransmissionFinalPacket.getLastPacketNumber() != 1 || this.listener == null) {
                this.currentPayloadCounter++;
            } else {
                AlCBORTransmissionMessage[] alCBORTransmissionMessageArr3 = this.packets;
                Intrinsics.checkNotNull(alCBORTransmissionMessageArr3);
                byte[] bArrConstructCBORRawMessage = constructCBORRawMessage(alCBORTransmissionMessageArr3);
                IAlCBORMessageListener iAlCBORMessageListener = this.listener;
                Intrinsics.checkNotNull(iAlCBORMessageListener);
                iAlCBORMessageListener.onCBORMessageReceived(processMessageLayer(bArrConstructCBORRawMessage));
                resetPacketStates();
            }
        } else if (b == 2) {
            IAlCBORMessageListener iAlCBORMessageListener2 = this.listener;
            if (iAlCBORMessageListener2 != null) {
                Intrinsics.checkNotNull(iAlCBORMessageListener2);
                iAlCBORMessageListener2.onTransmissionMessageReceived(new AlTransmissionErrorHandling(rawBytes));
            }
            resetPacketStates();
        } else {
            if (b != 3) {
                throw new AlBleComponentException("Unrecognized message format");
            }
            AlLog.d("%s: Transmission Flow Control: ", Integer.valueOf(this.currentPayloadCounter));
            IAlCBORMessageListener iAlCBORMessageListener3 = this.listener;
            if (iAlCBORMessageListener3 != null) {
                Intrinsics.checkNotNull(iAlCBORMessageListener3);
                iAlCBORMessageListener3.onTransmissionMessageReceived(new AlTransmissionFlowControl(rawBytes));
            }
            resetPacketStates();
        }
        AlCBORTransmissionMessage[] alCBORTransmissionMessageArr4 = this.packets;
        if (alCBORTransmissionMessageArr4 != null) {
            int i = this.currentPayloadCounter;
            Intrinsics.checkNotNull(alCBORTransmissionMessageArr4);
            if (i == alCBORTransmissionMessageArr4.length) {
                IAlCBORMessageListener iAlCBORMessageListener4 = this.listener;
                if (iAlCBORMessageListener4 != null) {
                    Intrinsics.checkNotNull(iAlCBORMessageListener4);
                    AlCBORTransmissionMessage[] alCBORTransmissionMessageArr5 = this.packets;
                    Intrinsics.checkNotNull(alCBORTransmissionMessageArr5);
                    iAlCBORMessageListener4.onCBORMessageReceived(processMessageLayer(constructCBORRawMessage(alCBORTransmissionMessageArr5)));
                }
                resetPacketStates();
            }
        }
    }

    public final void setListener(@NotNull IAlCBORMessageListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }

    public final void setSerialNumber(@NotNull String serialNumber) {
        Intrinsics.checkNotNullParameter(serialNumber, "serialNumber");
        this.serialNumber = serialNumber;
    }

    public final void setSessionKey(@NotNull SecretKey key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.sessionKey = key;
    }
}
