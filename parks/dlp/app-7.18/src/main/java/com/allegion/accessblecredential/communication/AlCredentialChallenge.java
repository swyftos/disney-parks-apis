package com.allegion.accessblecredential.communication;

import com.allegion.accessblecredential.enums.AlProtocolVersion;
import com.allegion.accessblecredential.exception.AlBleComponentException;
import com.allegion.accessblecredential.utility.AlDeviceStorage;
import com.allegion.alsecurity.AlAes;
import com.allegion.alsecurity.AlEcc;
import com.allegion.alsecurity.enums.AlPaddingType;
import com.allegion.alsecurity.exceptions.AlSecurityException;
import com.allegion.altranslation.AlCborUtility;
import com.allegion.altranslation.utility.AlTranslationComponentException;
import com.amplitude.core.events.Plan;
import com.fasterxml.jackson.dataformat.cbor.CBORGenerator;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.interfaces.ECPublicKey;
import javax.crypto.SecretKey;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.bouncycastle.util.encoders.Hex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0007\b\u0016¢\u0006\u0002\u0010\u0002B'\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bB\u000f\b\u0016\u0012\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0002\u0010\rB\u0017\b\u0016\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\u0006\u0010\u000e\u001a\u00020\u0004¢\u0006\u0002\u0010\u000fJ\"\u0010%\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\u000e\u0010&\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u0010\u0010'\u001a\u00020(2\u0006\u0010\u000e\u001a\u00020\u0004H\u0002J'\u0010)\u001a\u00020(2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00042\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001eH\u0002¢\u0006\u0002\u0010*J/\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020-0,2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0002\u0010.R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0004X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\rR\"\u0010\u0014\u001a\u0004\u0018\u00010\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0004@BX\u0082\u000e¢\u0006\b\n\u0000\"\u0004\b\u0015\u0010\rR\u001a\u0010\u0016\u001a\u00020\nX\u0080.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\f\u001a\u00020\u0004X\u0080.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0011\"\u0004\b\u001c\u0010\rR\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R$\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001eX\u0080\u000e¢\u0006\u0010\n\u0002\u0010$\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006/"}, d2 = {"Lcom/allegion/accessblecredential/communication/AlCredentialChallenge;", "Lcom/allegion/accessblecredential/communication/AlCBORMessage;", "()V", "cbor", "", "sessionKey", "Ljavax/crypto/SecretKey;", Plan.AMP_PLAN_VERSION, "Lcom/allegion/accessblecredential/enums/AlProtocolVersion;", "serialNumber", "", "([BLjavax/crypto/SecretKey;Lcom/allegion/accessblecredential/enums/AlProtocolVersion;Ljava/lang/String;)V", AlCBORMessage.NONCE, "([B)V", AlCBORMessage.DEVICE_AUTH_KEY, "([B[B)V", "getDevAuthKey$AccessBleCredential_release", "()[B", "setDevAuthKey$AccessBleCredential_release", "value", AlCBORMessage.ENC_PAYLOAD, "setEncPayload", AlCBORMessage.GEN_MSG_TYPE, "getGenMsgType$AccessBleCredential_release", "()Ljava/lang/String;", "setGenMsgType$AccessBleCredential_release", "(Ljava/lang/String;)V", "getNonce$AccessBleCredential_release", "setNonce$AccessBleCredential_release", AlCBORMessage.SIGNATURES, "", "Lcom/allegion/accessblecredential/communication/AlSignatures;", "getSignatures$AccessBleCredential_release", "()[Lcom/allegion/accessblecredential/communication/AlSignatures;", "setSignatures$AccessBleCredential_release", "([Lcom/allegion/accessblecredential/communication/AlSignatures;)V", "[Lcom/allegion/accessblecredential/communication/AlSignatures;", "encryptedPayload", "getCbor", "validateDevicePinAndStorage", "", "validatePinnedDevices", "([B[Lcom/allegion/accessblecredential/communication/AlSignatures;)Z", "validateV2InputData", "Lkotlin/Pair;", "Ljava/security/interfaces/ECPublicKey;", "([Lcom/allegion/accessblecredential/communication/AlSignatures;[B)Lkotlin/Pair;", "AccessBleCredential_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAlCredentialChallenge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlCredentialChallenge.kt\ncom/allegion/accessblecredential/communication/AlCredentialChallenge\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,277:1\n1#2:278\n*E\n"})
public final class AlCredentialChallenge extends AlCBORMessage {

    @Nullable
    private byte[] devAuthKey;

    @Nullable
    private byte[] encPayload;
    public String genMsgType;
    public byte[] nonce;
    private String serialNumber;
    private SecretKey sessionKey;

    @Nullable
    private AlSignatures[] signatures;

    public AlCredentialChallenge() throws AlBleComponentException {
        super(null, 1, null);
    }

    private final byte[] encryptedPayload(byte[] nonce, byte[] devAuthKey, SecretKey sessionKey) throws AlBleComponentException {
        AlCborUtility alCborUtility = new AlCborUtility();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            CBORGenerator cborGenerator = alCborUtility.getCborGenerator(byteArrayOutputStream);
            if (devAuthKey != null) {
                cborGenerator.writeStartObject(3);
                cborGenerator.writeBinaryField(AlCBORMessage.SESSION_NONCE, nonce);
                cborGenerator.writeBinaryField(AlCBORMessage.DEVICE_AUTH_KEY, devAuthKey);
            } else {
                cborGenerator.writeStartObject(2);
                cborGenerator.writeBinaryField(AlCBORMessage.SESSION_NONCE, nonce);
            }
            cborGenerator.writeFieldName(AlCBORMessage.MAX_SIZE);
            cborGenerator.writeNumber(1024);
            cborGenerator.writeEndObject();
            cborGenerator.close();
            try {
                return new AlAes().encrypt(sessionKey, byteArrayOutputStream.toByteArray(), AlPaddingType.PKCS7_PADDING, null);
            } catch (AlSecurityException e) {
                throw new AlBleComponentException(e);
            }
        } catch (AlTranslationComponentException e2) {
            throw new AlBleComponentException(e2);
        } catch (IOException e3) {
            throw new AlBleComponentException(e3);
        }
    }

    private final void setEncPayload(byte[] bArr) throws AlBleComponentException {
        byte[] bArrDecrypt;
        if (bArr != null) {
            try {
                AlAes alAes = new AlAes();
                SecretKey secretKey = this.sessionKey;
                if (secretKey == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sessionKey");
                    secretKey = null;
                }
                bArrDecrypt = alAes.decrypt(secretKey, bArr, AlPaddingType.PKCS7_PADDING, null);
            } catch (AlSecurityException e) {
                throw new AlBleComponentException(e);
            } catch (AlTranslationComponentException e2) {
                throw new AlBleComponentException(e2);
            }
        } else {
            bArrDecrypt = null;
        }
        AlCredentialChallengeResultPayload alCredentialChallengeResultPayload = (AlCredentialChallengeResultPayload) (bArrDecrypt != null ? getCborUtility().fromCbor(bArrDecrypt, AlCredentialChallengeResultPayload.class) : null);
        Intrinsics.checkNotNull(alCredentialChallengeResultPayload);
        byte[] bArr2 = alCredentialChallengeResultPayload.sNonce;
        Intrinsics.checkNotNullExpressionValue(bArr2, AlCBORMessage.SESSION_NONCE);
        setNonce$AccessBleCredential_release(bArr2);
        this.devAuthKey = alCredentialChallengeResultPayload.devAuthKey;
        this.encPayload = bArr;
    }

    private final boolean validateDevicePinAndStorage(byte[] devAuthKey) {
        AlBLEConfigUtility alBLEConfigUtility = AlBLEConfigUtility.INSTANCE;
        if (alBLEConfigUtility.getDeviceStorage().retrieveDeviceByPin(devAuthKey) != null) {
            return false;
        }
        AlDeviceStorage deviceStorage = alBLEConfigUtility.getDeviceStorage();
        String str = this.serialNumber;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("serialNumber");
            str = null;
        }
        return deviceStorage.storeDevicePin(str, devAuthKey);
    }

    private final boolean validatePinnedDevices(byte[] devAuthKey, AlSignatures[] signatures) throws AlBleComponentException, AlSecurityException {
        if (getProtocolVersion() == AlProtocolVersion.PLATINUM_V1) {
            return true;
        }
        if (devAuthKey == null || signatures == null || signatures.length == 0) {
            return false;
        }
        Pair<byte[], ECPublicKey> pairValidateV2InputData = validateV2InputData(signatures, devAuthKey);
        byte[] bArr = this.encPayload;
        if (bArr == null) {
            return false;
        }
        AlDeviceStorage deviceStorage = AlBLEConfigUtility.INSTANCE.getDeviceStorage();
        String str = this.serialNumber;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("serialNumber");
            str = null;
        }
        Pair<String, String> pairRetrieveDeviceBySerial = deviceStorage.retrieveDeviceBySerial(str);
        if (new AlEcc().verify((PublicKey) pairValidateV2InputData.getSecond(), bArr, (byte[]) pairValidateV2InputData.getFirst())) {
            return pairRetrieveDeviceBySerial == null ? validateDevicePinAndStorage(devAuthKey) : Intrinsics.areEqual(Hex.toHexString(devAuthKey), pairRetrieveDeviceBySerial.getSecond());
        }
        return false;
    }

    private final Pair<byte[], ECPublicKey> validateV2InputData(AlSignatures[] signatures, byte[] devAuthKey) throws AlBleComponentException, AlSecurityException {
        byte[] signature = null;
        for (AlSignatures alSignatures : signatures) {
            if (Intrinsics.areEqual(alSignatures.getKeyId(), AlCBORMessage.DEVICE_AUTH_SIG)) {
                signature = alSignatures.getSignature();
            }
        }
        ECPublicKey eCPublicKeyEncodeEccPublicKey = new AlEcc().encodeEccPublicKey(devAuthKey);
        if (signature == null || eCPublicKeyEncodeEccPublicKey == null) {
            throw new AlBleComponentException("Invalid data for protocol version");
        }
        return new Pair<>(signature, eCPublicKeyEncodeEccPublicKey);
    }

    @NotNull
    public final byte[] getCbor(@NotNull SecretKey sessionKey) throws AlBleComponentException, AlSecurityException {
        Intrinsics.checkNotNullParameter(sessionKey, "sessionKey");
        try {
            byte[] bArrSign = null;
            if (this.devAuthKey != null) {
                getGenerator().writeStartObject(3);
                getGenerator().writeStringField(AlCBORMessage.GEN_MSG_TYPE, AlCBORMessage.CHALLENGE_MSG);
                byte[] nonce$AccessBleCredential_release = getNonce$AccessBleCredential_release();
                byte[] bArrEncryptedPayload = nonce$AccessBleCredential_release != null ? encryptedPayload(nonce$AccessBleCredential_release, this.devAuthKey, sessionKey) : null;
                getGenerator().writeBinaryField(AlCBORMessage.ENC_PAYLOAD, bArrEncryptedPayload);
                getGenerator().writeFieldName(AlCBORMessage.SIGNATURES);
                getGenerator().writeStartArray(1);
                getGenerator().writeStartObject(2);
                getGenerator().writeStringField(AlCBORMessage.KEY_ID, AlCBORMessage.DEVICE_AUTH_SIG);
                if (bArrEncryptedPayload != null) {
                    AlEcc alEcc = new AlEcc();
                    PrivateKey privateKey = AlBLEConfigUtility.INSTANCE.getDeviceKey().getPrivate();
                    Intrinsics.checkNotNullExpressionValue(privateKey, "getPrivate(...)");
                    bArrSign = alEcc.sign(privateKey, bArrEncryptedPayload);
                }
                getGenerator().writeBinaryField(AlCBORMessage.SIGNATURE, bArrSign);
                getGenerator().writeEndObject();
                getGenerator().writeEndArray();
            } else {
                getGenerator().writeStartObject(2);
                getGenerator().writeStringField(AlCBORMessage.GEN_MSG_TYPE, AlCBORMessage.CHALLENGE_MSG);
                byte[] nonce$AccessBleCredential_release2 = getNonce$AccessBleCredential_release();
                getGenerator().writeBinaryField(AlCBORMessage.ENC_PAYLOAD, nonce$AccessBleCredential_release2 != null ? encryptedPayload(nonce$AccessBleCredential_release2, this.devAuthKey, sessionKey) : null);
            }
            getGenerator().writeEndObject();
            getGenerator().close();
            byte[] byteArray = getStream().toByteArray();
            Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
            return byteArray;
        } catch (IOException e) {
            throw new AlBleComponentException(e);
        }
    }

    @Nullable
    /* JADX INFO: renamed from: getDevAuthKey$AccessBleCredential_release, reason: from getter */
    public final byte[] getDevAuthKey() {
        return this.devAuthKey;
    }

    @NotNull
    public final String getGenMsgType$AccessBleCredential_release() {
        String str = this.genMsgType;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException(AlCBORMessage.GEN_MSG_TYPE);
        return null;
    }

    @NotNull
    public final byte[] getNonce$AccessBleCredential_release() {
        byte[] bArr = this.nonce;
        if (bArr != null) {
            return bArr;
        }
        Intrinsics.throwUninitializedPropertyAccessException(AlCBORMessage.NONCE);
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: getSignatures$AccessBleCredential_release, reason: from getter */
    public final AlSignatures[] getSignatures() {
        return this.signatures;
    }

    public final void setDevAuthKey$AccessBleCredential_release(@Nullable byte[] bArr) {
        this.devAuthKey = bArr;
    }

    public final void setGenMsgType$AccessBleCredential_release(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.genMsgType = str;
    }

    public final void setNonce$AccessBleCredential_release(@NotNull byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<set-?>");
        this.nonce = bArr;
    }

    public final void setSignatures$AccessBleCredential_release(@Nullable AlSignatures[] alSignaturesArr) {
        this.signatures = alSignaturesArr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlCredentialChallenge(@NotNull byte[] bArr, @NotNull SecretKey secretKey, @NotNull AlProtocolVersion alProtocolVersion, @NotNull String str) throws AlBleComponentException, AlTranslationComponentException {
        super(null, 1, null);
        Intrinsics.checkNotNullParameter(bArr, "cbor");
        Intrinsics.checkNotNullParameter(secretKey, "sessionKey");
        Intrinsics.checkNotNullParameter(alProtocolVersion, Plan.AMP_PLAN_VERSION);
        Intrinsics.checkNotNullParameter(str, "serialNumber");
        this.sessionKey = secretKey;
        this.serialNumber = str;
        Object objFromCbor = getCborUtility().fromCbor(bArr, AlCredentialChallengeResult.class);
        Intrinsics.checkNotNull(objFromCbor, "null cannot be cast to non-null type com.allegion.accessblecredential.communication.AlCredentialChallengeResult");
        AlCredentialChallengeResult alCredentialChallengeResult = (AlCredentialChallengeResult) objFromCbor;
        String str2 = alCredentialChallengeResult.genMsgType;
        Intrinsics.checkNotNullExpressionValue(str2, AlCBORMessage.GEN_MSG_TYPE);
        setGenMsgType$AccessBleCredential_release(str2);
        setEncPayload(alCredentialChallengeResult.encPayload);
        this.signatures = alCredentialChallengeResult.signatures;
        setProtocolVersion$AccessBleCredential_release(alProtocolVersion);
        if (!validatePinnedDevices(this.devAuthKey, this.signatures)) {
            throw new AlBleComponentException("Validation failed");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlCredentialChallenge(@NotNull byte[] bArr) throws AlBleComponentException {
        super(null, 1, null);
        Intrinsics.checkNotNullParameter(bArr, AlCBORMessage.NONCE);
        if (bArr.length == 12) {
            setNonce$AccessBleCredential_release(bArr);
            return;
        }
        throw new IllegalArgumentException("Null session key or invalid nonce length of should be 12.");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlCredentialChallenge(@NotNull byte[] bArr, @NotNull byte[] bArr2) throws AlBleComponentException {
        super(null, 1, null);
        Intrinsics.checkNotNullParameter(bArr, AlCBORMessage.NONCE);
        Intrinsics.checkNotNullParameter(bArr2, AlCBORMessage.DEVICE_AUTH_KEY);
        if (bArr.length == 12) {
            setNonce$AccessBleCredential_release(bArr);
            this.devAuthKey = bArr2;
            return;
        }
        throw new IllegalArgumentException("Null session key or invalid nonce length of should be 12.");
    }
}
