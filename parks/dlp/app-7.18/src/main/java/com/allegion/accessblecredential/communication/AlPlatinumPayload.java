package com.allegion.accessblecredential.communication;

import com.allegion.accessblecredential.exception.AlBleComponentException;
import com.allegion.alsecurity.AlAes;
import com.allegion.alsecurity.AlEcc;
import com.allegion.alsecurity.enums.AlPaddingType;
import com.allegion.alsecurity.exceptions.AlSecurityException;
import com.allegion.altranslation.utility.AlTranslationComponentException;
import com.fasterxml.jackson.dataformat.cbor.CBORGenerator;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.PrivateKey;
import javax.crypto.SecretKey;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0018\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0003H\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/allegion/accessblecredential/communication/AlPlatinumPayload;", "Lcom/allegion/accessblecredential/communication/AlCBORMessage;", "credPayload", "", AlCBORMessage.SESSION_NONCE, "sessionKey", "Ljavax/crypto/SecretKey;", "([B[BLjavax/crypto/SecretKey;)V", "alEcc", "Lcom/allegion/alsecurity/AlEcc;", "cbor", "getCbor", "()[B", "generateEncryptedCredPayload", "cloudBlob", AlCBORMessage.NONCE, "AccessBleCredential_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AlPlatinumPayload extends AlCBORMessage {

    @NotNull
    private final AlEcc alEcc;

    @NotNull
    private final byte[] credPayload;

    @NotNull
    private final byte[] sNonce;

    @NotNull
    private final SecretKey sessionKey;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlPlatinumPayload(@NotNull byte[] bArr, @NotNull byte[] bArr2, @NotNull SecretKey secretKey) throws AlBleComponentException {
        super(null, 1, null);
        Intrinsics.checkNotNullParameter(bArr, "credPayload");
        Intrinsics.checkNotNullParameter(bArr2, AlCBORMessage.SESSION_NONCE);
        Intrinsics.checkNotNullParameter(secretKey, "sessionKey");
        this.credPayload = bArr;
        this.sNonce = bArr2;
        this.sessionKey = secretKey;
        this.alEcc = new AlEcc();
    }

    private final byte[] generateEncryptedCredPayload(byte[] cloudBlob, byte[] nonce) throws AlTranslationComponentException, AlSecurityException, IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        CBORGenerator cborGenerator = getCborUtility().getCborGenerator(byteArrayOutputStream);
        cborGenerator.writeStartObject(2);
        cborGenerator.writeBinaryField(AlCBORMessage.SESSION_NONCE, nonce);
        cborGenerator.writeBinaryField(AlCBORMessage.CRED_BLOB, cloudBlob);
        cborGenerator.writeEndObject();
        cborGenerator.close();
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        AlAes alAes = new AlAes();
        SecretKey secretKey = this.sessionKey;
        Intrinsics.checkNotNull(byteArray);
        return alAes.encrypt(secretKey, byteArray, AlPaddingType.PKCS7_PADDING, null);
    }

    @NotNull
    public final byte[] getCbor() throws AlBleComponentException {
        try {
            getGenerator().writeStartObject(3);
            getGenerator().writeStringField(AlCBORMessage.GEN_MSG_TYPE, AlCBORMessage.SIGNED_CMD);
            byte[] bArrGenerateEncryptedCredPayload = generateEncryptedCredPayload(this.credPayload, this.sNonce);
            getGenerator().writeBinaryField(AlCBORMessage.ENC_PAYLOAD, bArrGenerateEncryptedCredPayload);
            getGenerator().writeFieldName(AlCBORMessage.SIGNATURES);
            getGenerator().writeStartArray(1);
            getGenerator().writeStartObject(2);
            getGenerator().writeStringField(AlCBORMessage.KEY_ID, AlCBORMessage.MOBILE_SIG);
            AlEcc alEcc = this.alEcc;
            PrivateKey privateKey = AlBLEConfigUtility.INSTANCE.getDeviceKey().getPrivate();
            Intrinsics.checkNotNullExpressionValue(privateKey, "getPrivate(...)");
            getGenerator().writeBinaryField(AlCBORMessage.SIGNATURE, alEcc.sign(privateKey, bArrGenerateEncryptedCredPayload));
            getGenerator().writeEndObject();
            getGenerator().writeEndArray();
            getGenerator().writeEndObject();
            getGenerator().close();
            byte[] byteArray = getStream().toByteArray();
            Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
            return byteArray;
        } catch (AlSecurityException e) {
            throw new AlBleComponentException(e);
        } catch (AlTranslationComponentException e2) {
            throw new AlBleComponentException(e2);
        } catch (IOException e3) {
            throw new AlBleComponentException(e3);
        }
    }
}
