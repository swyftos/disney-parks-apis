package com.allegion.accessblecredential.communication;

import com.allegion.accessblecredential.ble.CredentialBLEPeripheral;
import com.allegion.accessblecredential.enums.AlPlatinumState;
import com.allegion.accessblecredential.enums.AlProtocolVersion;
import com.allegion.accessblecredential.enums.AlReply;
import com.allegion.accessblecredential.exception.AlBleComponentException;
import com.allegion.accessblecredential.listeners.IAlBlePeripheralTransportListener;
import com.allegion.accessblecredential.listeners.IOnPeripheralInteractionListener;
import com.allegion.alsecurity.AlEcc;
import com.allegion.alsecurity.exceptions.AlSecurityException;
import com.allegion.logging.AlLog;
import java.security.KeyPair;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.interfaces.ECPublicKey;
import java.util.ArrayList;
import javax.crypto.SecretKey;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.util.encoders.Hex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0093\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0017\u0018\u0000 E2\u00020\u00012\u00020\u0002:\u0001EB\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0006\u0010$\u001a\u00020%J\u0010\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020(H\u0016J\b\u0010)\u001a\u00020%H\u0016J\b\u0010*\u001a\u00020%H\u0016J\u0010\u0010+\u001a\u00020%2\u0006\u0010,\u001a\u00020\u001aH\u0016J\b\u0010-\u001a\u00020%H\u0016J\u0014\u0010.\u001a\u00020%2\n\u0010/\u001a\u000600j\u0002`1H\u0016J\u0010\u00102\u001a\u00020%2\u0006\u0010'\u001a\u000203H\u0016J'\u00104\u001a\u0004\u0018\u00010%2\u0006\u0010'\u001a\u0002052\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u00106\u001a\u00020\u000fH\u0002¢\u0006\u0002\u00107J\b\u00108\u001a\u00020%H\u0002J\b\u00109\u001a\u00020%H\u0002J\b\u0010:\u001a\u00020%H\u0002J\b\u0010;\u001a\u00020%H\u0002J\u0010\u0010<\u001a\u00020%2\u0006\u0010=\u001a\u00020\u0015H\u0002J\u000e\u0010>\u001a\u00020%2\u0006\u0010\u0019\u001a\u00020\u001aJ\u0012\u0010?\u001a\u00020%2\b\u0010@\u001a\u0004\u0018\u00010\u001aH\u0002J\b\u0010A\u001a\u00020%H\u0002J\u0010\u0010B\u001a\u00020%2\b\u0010\u0007\u001a\u0004\u0018\u00010\bJ\u0010\u0010C\u001a\u00020%2\u0006\u0010'\u001a\u00020DH\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0018R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006F"}, d2 = {"Lcom/allegion/accessblecredential/communication/AlPlatinumMediator;", "Lcom/allegion/accessblecredential/listeners/IAlBlePeripheralTransportListener;", "Lcom/allegion/accessblecredential/communication/IAlCBORMessageListener;", "peripheral", "Lcom/allegion/accessblecredential/ble/CredentialBLEPeripheral;", "config", "Lcom/allegion/accessblecredential/communication/IAlBLEConfig;", "listener", "Lcom/allegion/accessblecredential/listeners/IOnPeripheralInteractionListener;", "(Lcom/allegion/accessblecredential/ble/CredentialBLEPeripheral;Lcom/allegion/accessblecredential/communication/IAlBLEConfig;Lcom/allegion/accessblecredential/listeners/IOnPeripheralInteractionListener;)V", "cborRead", "Lcom/allegion/accessblecredential/communication/AlCBORRead;", "cborWrite", "Lcom/allegion/accessblecredential/communication/AlCBORWrite;", "connectionTime", "", "credentialTime", "eccSessionKeyPair", "Ljava/security/KeyPair;", "interactionListener", "messageCount", "", "noOpListener", "com/allegion/accessblecredential/communication/AlPlatinumMediator$noOpListener$1", "Lcom/allegion/accessblecredential/communication/AlPlatinumMediator$noOpListener$1;", "payloadValue", "", "receiveMessageErrorCount", "sentMessageErrorCount", "sessionKey", "Ljavax/crypto/SecretKey;", "sessionNonce", "startTime", "state", "Lcom/allegion/accessblecredential/enums/AlPlatinumState;", "stopTime", "clearDeviceCache", "", "onCBORMessageReceived", "message", "Lcom/allegion/accessblecredential/communication/AlCBORMessage;", "onConnection", "onConnectionFailed", "onDataReceived", "data", "onDisconnection", "onException", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "onTransmissionMessageReceived", "Lcom/allegion/accessblecredential/communication/AlCBORTransmissionMessage;", "processMessage", "Lcom/allegion/accessblecredential/communication/AlReplyCred;", "unlockTime", "(Lcom/allegion/accessblecredential/communication/AlReplyCred;JJ)Lkotlin/Unit;", "resetMediatorState", "sendAck", "sendEndSession", "sendMessage", "sendNak", "packetNumberError", "sendPayload", "sendPlatinumPayload", AlCBORMessage.NONCE, "sendStartSession", "setPeripheralDeviceListener", "setSession", "Lcom/allegion/accessblecredential/communication/AlStartSession;", "Companion", "AccessBleCredential_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AlPlatinumMediator implements IAlBlePeripheralTransportListener, IAlCBORMessageListener {

    @NotNull
    private static final String BLE_CREDENTIAL_DATA = "BleCredentialData";
    private static final int NUMBER_RETRY = 3;

    @NotNull
    private final AlCBORRead cborRead;

    @NotNull
    private AlCBORWrite cborWrite;
    private long connectionTime;
    private long credentialTime;

    @Nullable
    private KeyPair eccSessionKeyPair;

    @Nullable
    private IOnPeripheralInteractionListener interactionListener;
    private int messageCount;

    @NotNull
    private final AlPlatinumMediator$noOpListener$1 noOpListener;

    @Nullable
    private byte[] payloadValue;

    @NotNull
    private final CredentialBLEPeripheral peripheral;
    private int receiveMessageErrorCount;
    private int sentMessageErrorCount;

    @Nullable
    private SecretKey sessionKey;

    @Nullable
    private byte[] sessionNonce;
    private long startTime;

    @NotNull
    private AlPlatinumState state;
    private long stopTime;

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[AlPlatinumState.values().length];
            try {
                iArr[AlPlatinumState.IDLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AlPlatinumState.END_SESSION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AlPlatinumState.START_SESSION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AlPlatinumState.PLATINUM_PAYLOAD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[AlReply.values().length];
            try {
                iArr2[AlReply.DATA_SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[AlReply.DATA_FAILURE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[AlReply.FAIL.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[AlReply.UNKNOWN.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[AlReply.SUCCESS.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [com.allegion.accessblecredential.communication.AlPlatinumMediator$noOpListener$1] */
    public AlPlatinumMediator(@NotNull CredentialBLEPeripheral credentialBLEPeripheral, @NotNull IAlBLEConfig iAlBLEConfig, @NotNull IOnPeripheralInteractionListener iOnPeripheralInteractionListener) throws AlBleComponentException {
        Intrinsics.checkNotNullParameter(credentialBLEPeripheral, "peripheral");
        Intrinsics.checkNotNullParameter(iAlBLEConfig, "config");
        Intrinsics.checkNotNullParameter(iOnPeripheralInteractionListener, "listener");
        this.peripheral = credentialBLEPeripheral;
        this.state = AlPlatinumState.IDLE;
        this.noOpListener = new IOnPeripheralInteractionListener() { // from class: com.allegion.accessblecredential.communication.AlPlatinumMediator$noOpListener$1
            @Override // com.allegion.accessblecredential.listeners.IOnPeripheralInteractionListener
            public void onConnectPeripheral() {
            }

            @Override // com.allegion.accessblecredential.listeners.IOnPeripheralInteractionListener
            public void onDataFailure() {
            }

            @Override // com.allegion.accessblecredential.listeners.IOnPeripheralInteractionListener
            public void onDataSuccess() {
            }

            @Override // com.allegion.accessblecredential.listeners.IOnPeripheralInteractionListener
            public void onDisconnectPeripheral() {
            }

            @Override // com.allegion.accessblecredential.listeners.IOnPeripheralInteractionListener
            public void onDoorUnlockFailed() {
            }

            @Override // com.allegion.accessblecredential.listeners.IOnPeripheralInteractionListener
            public void onDoorUnlocked(long connectionTime, long unlockTime) {
            }

            @Override // com.allegion.accessblecredential.listeners.IOnPeripheralInteractionListener
            public void onError(@NotNull Exception exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
            }

            @Override // com.allegion.accessblecredential.listeners.IOnPeripheralInteractionListener
            public void onSendingCredential() {
            }
        };
        AlBLEConfigUtility.INSTANCE.setConfig(iAlBLEConfig);
        setPeripheralDeviceListener(iOnPeripheralInteractionListener);
        this.messageCount = 0;
        this.sentMessageErrorCount = 0;
        this.receiveMessageErrorCount = 0;
        credentialBLEPeripheral.setPeripheralTransportListener(this);
        this.cborWrite = new AlCBORWrite(credentialBLEPeripheral.getMtuSize());
        AlCBORRead alCBORRead = new AlCBORRead(credentialBLEPeripheral);
        this.cborRead = alCBORRead;
        alCBORRead.setListener(this);
        this.startTime = System.currentTimeMillis();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final Unit processMessage(AlReplyCred message, long connectionTime, long unlockTime) throws AlBleComponentException, NoWhenBranchMatchedException {
        SecretKey secretKey = this.sessionKey;
        Intrinsics.checkNotNull(secretKey, "null cannot be cast to non-null type javax.crypto.SecretKey");
        int i = WhenMappings.$EnumSwitchMapping$1[message.getResult(secretKey).ordinal()];
        if (i == 1) {
            IOnPeripheralInteractionListener iOnPeripheralInteractionListener = this.interactionListener;
            if (iOnPeripheralInteractionListener != null) {
                iOnPeripheralInteractionListener.onDataSuccess();
                return Unit.INSTANCE;
            }
        } else if (i == 2) {
            IOnPeripheralInteractionListener iOnPeripheralInteractionListener2 = this.interactionListener;
            if (iOnPeripheralInteractionListener2 != null) {
                iOnPeripheralInteractionListener2.onDataFailure();
                return Unit.INSTANCE;
            }
        } else if (i == 3) {
            sendEndSession();
            IOnPeripheralInteractionListener iOnPeripheralInteractionListener3 = this.interactionListener;
            if (iOnPeripheralInteractionListener3 != null) {
                iOnPeripheralInteractionListener3.onDoorUnlockFailed();
                return Unit.INSTANCE;
            }
        } else {
            if (i != 4 && i != 5) {
                throw new NoWhenBranchMatchedException();
            }
            sendEndSession();
            IOnPeripheralInteractionListener iOnPeripheralInteractionListener4 = this.interactionListener;
            if (iOnPeripheralInteractionListener4 != null) {
                iOnPeripheralInteractionListener4.onDoorUnlocked(connectionTime, unlockTime);
                return Unit.INSTANCE;
            }
        }
        return null;
    }

    private final void resetMediatorState() {
        this.state = AlPlatinumState.IDLE;
        this.sessionNonce = null;
        this.messageCount = 0;
        this.sentMessageErrorCount = 0;
        this.receiveMessageErrorCount = 0;
        this.eccSessionKeyPair = null;
        this.sessionKey = null;
    }

    private final void sendAck() throws AlBleComponentException {
        AlLog.d("Sending ACK", new Object[0]);
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.cborWrite.buildFlowControl(this.messageCount));
        this.peripheral.writeCharacteristic$AccessBleCredential_release(BLE_CREDENTIAL_DATA, arrayList);
    }

    private final void sendEndSession() throws AlBleComponentException {
        AlLog.d("Sending End Session", new Object[0]);
        this.peripheral.writeCharacteristic$AccessBleCredential_release(BLE_CREDENTIAL_DATA, this.cborWrite.buildTransportPackets(new AlEndSession().getCbor(), this.messageCount));
        this.state = AlPlatinumState.END_SESSION;
    }

    private final void sendMessage() throws AlBleComponentException {
        AlLog.d("Current state is " + this.state.name(), new Object[0]);
        int i = WhenMappings.$EnumSwitchMapping$0[this.state.ordinal()];
        if (i == 2) {
            sendEndSession();
        } else if (i == 3) {
            sendStartSession();
        } else {
            if (i != 4) {
                throw new AlBleComponentException("Invalid state");
            }
            sendPlatinumPayload(this.sessionNonce);
        }
    }

    private final void sendNak(int packetNumberError) throws AlBleComponentException {
        AlLog.d("Sending NAK", new Object[0]);
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.cborWrite.buildTransportError(this.messageCount, packetNumberError));
        this.peripheral.writeCharacteristic$AccessBleCredential_release(BLE_CREDENTIAL_DATA, arrayList);
    }

    private final void sendPlatinumPayload(byte[] nonce) throws AlBleComponentException {
        if (nonce != null) {
            AlLog.d("Sending Payload", new Object[0]);
            byte[] bArr = this.payloadValue;
            Intrinsics.checkNotNull(bArr);
            SecretKey secretKey = this.sessionKey;
            Intrinsics.checkNotNull(secretKey);
            this.peripheral.writeCharacteristic$AccessBleCredential_release(BLE_CREDENTIAL_DATA, this.cborWrite.buildTransportPackets(new AlPlatinumPayload(bArr, nonce, secretKey).getCbor(), this.messageCount));
            this.state = AlPlatinumState.PLATINUM_PAYLOAD;
        }
    }

    private final void sendStartSession() throws AlBleComponentException {
        AlLog.d("Sending Start Session", new Object[0]);
        IOnPeripheralInteractionListener iOnPeripheralInteractionListener = this.interactionListener;
        Intrinsics.checkNotNull(iOnPeripheralInteractionListener);
        iOnPeripheralInteractionListener.onSendingCredential();
        try {
            AlBLEConfigUtility alBLEConfigUtility = AlBLEConfigUtility.INSTANCE;
            KeyPair keyPair = this.eccSessionKeyPair;
            Intrinsics.checkNotNull(keyPair);
            PublicKey publicKey = keyPair.getPublic();
            Intrinsics.checkNotNull(publicKey, "null cannot be cast to non-null type java.security.interfaces.ECPublicKey");
            this.peripheral.writeCharacteristic$AccessBleCredential_release(BLE_CREDENTIAL_DATA, this.cborWrite.buildTransportPackets(new AlStartSession(alBLEConfigUtility.exportEccPublicKey((ECPublicKey) publicKey)).getCbor(), this.messageCount));
            this.state = AlPlatinumState.START_SESSION;
        } catch (AlBleComponentException e) {
            throw new AlBleComponentException("Unable to export ECC Key", e);
        }
    }

    private final void setSession(AlStartSession message) throws AlBleComponentException, AlSecurityException {
        AlEcc alEcc = new AlEcc();
        byte[] tmpKey = message.getTmpKey();
        Intrinsics.checkNotNull(tmpKey);
        ECPublicKey eCPublicKeyEncodeEccPublicKey = alEcc.encodeEccPublicKey(tmpKey);
        AlEcc alEcc2 = new AlEcc();
        KeyPair keyPair = this.eccSessionKeyPair;
        Intrinsics.checkNotNull(keyPair);
        PrivateKey privateKey = keyPair.getPrivate();
        Intrinsics.checkNotNullExpressionValue(privateKey, "getPrivate(...)");
        SecretKey secretKeyGenerateAesKeyFromEcdh = alEcc2.generateAesKeyFromEcdh(eCPublicKeyEncodeEccPublicKey, privateKey);
        this.sessionKey = secretKeyGenerateAesKeyFromEcdh;
        AlCBORRead alCBORRead = this.cborRead;
        Intrinsics.checkNotNull(secretKeyGenerateAesKeyFromEcdh);
        alCBORRead.setSessionKey(secretKeyGenerateAesKeyFromEcdh);
    }

    public final void clearDeviceCache() {
        AlBLEConfigUtility.INSTANCE.getDeviceStorage().clearAllDevicePins();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.allegion.accessblecredential.communication.IAlCBORMessageListener
    public void onCBORMessageReceived(@NotNull AlCBORMessage message) throws AlBleComponentException, AlSecurityException, NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(message, "message");
        AlProtocolVersion protocolVersion = message.getProtocolVersion();
        AlLog.d("Method called using protocol version %s", protocolVersion != null ? protocolVersion.name() : null);
        if (message instanceof AlStartSession) {
            setSession((AlStartSession) message);
            sendAck();
            return;
        }
        if (message instanceof AlCredentialChallenge) {
            sendAck();
            byte[] nonce$AccessBleCredential_release = ((AlCredentialChallenge) message).getNonce$AccessBleCredential_release();
            this.sessionNonce = nonce$AccessBleCredential_release;
            sendPlatinumPayload(nonce$AccessBleCredential_release);
            return;
        }
        if (message instanceof AlPlatinumPayload) {
            resetMediatorState();
            throw new AlBleComponentException("Invalid message received");
        }
        if (message instanceof AlReplyCred) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.stopTime = jCurrentTimeMillis;
            this.credentialTime = jCurrentTimeMillis - this.startTime;
            sendAck();
            processMessage((AlReplyCred) message, this.connectionTime, this.credentialTime);
        }
    }

    @Override // com.allegion.accessblecredential.listeners.IAlBlePeripheralTransportListener
    public void onConnection() {
        this.cborWrite = new AlCBORWrite(this.peripheral.getMtuSize());
        IOnPeripheralInteractionListener iOnPeripheralInteractionListener = this.interactionListener;
        Intrinsics.checkNotNull(iOnPeripheralInteractionListener);
        iOnPeripheralInteractionListener.onConnectPeripheral();
    }

    @Override // com.allegion.accessblecredential.listeners.IAlBlePeripheralTransportListener
    public void onConnectionFailed() {
        IOnPeripheralInteractionListener iOnPeripheralInteractionListener = this.interactionListener;
        Intrinsics.checkNotNull(iOnPeripheralInteractionListener);
        iOnPeripheralInteractionListener.onDoorUnlockFailed();
    }

    @Override // com.allegion.accessblecredential.listeners.IAlBlePeripheralTransportListener
    public void onDataReceived(@NotNull byte[] data) throws AlBleComponentException {
        Intrinsics.checkNotNullParameter(data, "data");
        AlLog.d("onDataReceived: %s", Hex.toHexString(data));
        if (data.length == 2) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.stopTime = jCurrentTimeMillis;
            this.connectionTime = jCurrentTimeMillis - this.startTime;
            this.startTime = System.currentTimeMillis();
            this.cborWrite = new AlCBORWrite(this.peripheral.getMtuSize());
            this.eccSessionKeyPair = AlBLEConfigUtility.INSTANCE.getSessionKey();
            sendStartSession();
            return;
        }
        try {
            this.cborRead.processTransportLayer(data);
        } catch (AlBleComponentException e) {
            AlLog.e(e);
            AlLog.d("onDataReceived: Message Error Count - %s", Integer.valueOf(this.receiveMessageErrorCount));
            if (this.receiveMessageErrorCount < 3) {
                AlLog.d("onDataReceived: Sending NAK", new Object[0]);
                sendNak(data[2]);
                this.receiveMessageErrorCount++;
                return;
            }
            AlLog.d("onDataReceived: Ending Session", new Object[0]);
            IOnPeripheralInteractionListener iOnPeripheralInteractionListener = this.interactionListener;
            Intrinsics.checkNotNull(iOnPeripheralInteractionListener);
            iOnPeripheralInteractionListener.onDoorUnlockFailed();
            IOnPeripheralInteractionListener iOnPeripheralInteractionListener2 = this.interactionListener;
            Intrinsics.checkNotNull(iOnPeripheralInteractionListener2);
            iOnPeripheralInteractionListener2.onError(e);
            resetMediatorState();
            this.peripheral.disconnect(false);
        }
    }

    @Override // com.allegion.accessblecredential.listeners.IAlBlePeripheralTransportListener
    public void onDisconnection() {
        IOnPeripheralInteractionListener iOnPeripheralInteractionListener = this.interactionListener;
        Intrinsics.checkNotNull(iOnPeripheralInteractionListener);
        iOnPeripheralInteractionListener.onDisconnectPeripheral();
        resetMediatorState();
    }

    @Override // com.allegion.accessblecredential.listeners.IAlBlePeripheralTransportListener
    public void onException(@NotNull Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        IOnPeripheralInteractionListener iOnPeripheralInteractionListener = this.interactionListener;
        Intrinsics.checkNotNull(iOnPeripheralInteractionListener);
        iOnPeripheralInteractionListener.onDoorUnlockFailed();
        IOnPeripheralInteractionListener iOnPeripheralInteractionListener2 = this.interactionListener;
        Intrinsics.checkNotNull(iOnPeripheralInteractionListener2);
        iOnPeripheralInteractionListener2.onError(e);
        resetMediatorState();
    }

    @Override // com.allegion.accessblecredential.communication.IAlCBORMessageListener
    public void onTransmissionMessageReceived(@NotNull AlCBORTransmissionMessage message) throws AlBleComponentException {
        Intrinsics.checkNotNullParameter(message, "message");
        AlLog.d("Method called with data %s", message.getCborData());
        if (message instanceof AlTransmissionErrorHandling) {
            AlLog.d("Error message received.", new Object[0]);
            int i = this.sentMessageErrorCount + 1;
            this.sentMessageErrorCount = i;
            if (i < 3) {
                sendMessage();
                return;
            }
            IOnPeripheralInteractionListener iOnPeripheralInteractionListener = this.interactionListener;
            Intrinsics.checkNotNull(iOnPeripheralInteractionListener);
            iOnPeripheralInteractionListener.onDoorUnlockFailed();
            resetMediatorState();
            this.peripheral.disconnect(false);
            return;
        }
        if (message instanceof AlTransmissionFlowControl) {
            this.messageCount++;
            this.sentMessageErrorCount = 0;
            AlLog.d("Flow control message received. Current state is " + this.state.name(), new Object[0]);
            int i2 = WhenMappings.$EnumSwitchMapping$0[this.state.ordinal()];
            if (i2 == 1) {
                throw new AlBleComponentException("Ack should not be received");
            }
            if (i2 != 2) {
                return;
            }
            resetMediatorState();
            this.peripheral.disconnect(false);
        }
    }

    public final void sendPayload(@NotNull byte[] payloadValue) throws AlBleComponentException {
        Intrinsics.checkNotNullParameter(payloadValue, "payloadValue");
        if (!this.peripheral.isConnected()) {
            throw new AlBleComponentException("Device is not connected");
        }
        this.payloadValue = payloadValue;
        if (this.state == AlPlatinumState.IDLE) {
            this.peripheral.writeNotificationDescriptorToLock$AccessBleCredential_release(BLE_CREDENTIAL_DATA);
        } else {
            sendMessage();
        }
    }

    public final void setPeripheralDeviceListener(@Nullable IOnPeripheralInteractionListener listener) {
        if (listener == null) {
            this.interactionListener = this.noOpListener;
        } else {
            this.interactionListener = listener;
        }
    }
}
