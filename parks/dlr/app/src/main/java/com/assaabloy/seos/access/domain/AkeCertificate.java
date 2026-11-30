package com.assaabloy.seos.access.domain;

import com.assaabloy.seos.access.crypto.EccPrivateKey;
import com.assaabloy.seos.access.crypto.EccPublicKey;
import com.assaabloy.seos.access.crypto.EcdsaSignature;
import com.assaabloy.seos.access.crypto.InvalidSignatureException;
import com.assaabloy.seos.access.internal.util.ArrayUtils;
import com.assaabloy.seos.access.internal.util.FluentOutputStream;
import com.assaabloy.seos.access.internal.util.HexUtils;
import com.assaabloy.seos.access.util.SeosException;
import java.io.IOException;
import org.bouncycastle.util.BigIntegers;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class AkeCertificate {
    private final byte[] encoded;
    private final byte[] publicPoint;
    private static final SeosTag CERTIFICATE_TAG = new SeosTag(32545);
    private static final SeosTag CERTIFICATE_BODY_TAG = new SeosTag(32590);
    private static final SeosTag CERTIFICATE_SIGNATURE_TAG = new SeosTag(24375);
    private static final SeosTag ISSUER_ID_TAG = new SeosTag(66);
    private static final SeosTag PUBLIC_KEY_TAG = new SeosTag(32585);
    private static final SeosTag PUBLIC_POINT_TAG = new SeosTag(134);
    private static final SeosTag CURVE_OID_TAG = new SeosTag(6);
    private static final byte[] CURVE_OID = HexUtils.toBytes("2a8648ce3d030107");
    private static final byte[] HID_ISSUER_ID = HexUtils.toBytes("1122");

    interface AkeCertificateVerifier {
        void verify(SeosObject seosObject, SeosObject seosObject2) throws InvalidSignatureException;
    }

    private AkeCertificate(byte[] bArr, byte[] bArr2) {
        this.publicPoint = ArrayUtils.copy(bArr);
        this.encoded = ArrayUtils.copy(bArr2);
    }

    private static FluentOutputStream composeSignedCertificate(byte[] bArr, EcdsaSignature ecdsaSignature) throws IOException {
        FluentOutputStream fluentOutputStreamWrite = new FluentOutputStream().write(CERTIFICATE_SIGNATURE_TAG.toBytes()).writeLength(64).write(BigIntegers.asUnsignedByteArray(32, ecdsaSignature.getR())).write(BigIntegers.asUnsignedByteArray(32, ecdsaSignature.getS()));
        return new FluentOutputStream().write(CERTIFICATE_TAG.toBytes()).writeLength(bArr.length + fluentOutputStreamWrite.size()).write(bArr).write(fluentOutputStreamWrite.toByteArray());
    }

    public static AkeCertificate create(EccPublicKey eccPublicKey, EccPrivateKey eccPrivateKey, byte[] bArr) throws IOException {
        byte[] bArrCreateCertificateBody = createCertificateBody(eccPublicKey.uncompressedPoint(), bArr);
        return new AkeCertificate(eccPublicKey.uncompressedPoint(), composeSignedCertificate(bArrCreateCertificateBody, eccPrivateKey.sign(bArrCreateCertificateBody)).toByteArray());
    }

    public static byte[] createCertificateBody(byte[] bArr) {
        return createCertificateBody(bArr, HID_ISSUER_ID);
    }

    public static AkeCertificate createFromCertificateBody(byte[] bArr, EccPublicKey eccPublicKey, EcdsaSignature ecdsaSignature) throws InvalidSignatureException {
        eccPublicKey.verify(bArr, ecdsaSignature);
        return new AkeCertificate(eccPublicKey.uncompressedPoint(), composeSignedCertificate(bArr, ecdsaSignature).toByteArray());
    }

    public static AkeCertificate parse(byte[] bArr, final EccPublicKey eccPublicKey) throws InvalidSignatureException {
        return parseData(bArr, new AkeCertificateVerifier() { // from class: com.assaabloy.seos.access.domain.AkeCertificate.1
            @Override // com.assaabloy.seos.access.domain.AkeCertificate.AkeCertificateVerifier
            public void verify(SeosObject seosObject, SeosObject seosObject2) throws InvalidSignatureException {
                EcdsaSignature ecdsaSignatureDecodeRaw = EcdsaSignature.decodeRaw(seosObject.seosData());
                byte[] bArrSeosData = seosObject2.seosData();
                eccPublicKey.verify(new FluentOutputStream().write(seosObject2.seosTag().toBytes()).writeLength(bArrSeosData.length).write(bArrSeosData).toByteArray(), ecdsaSignatureDecodeRaw);
            }
        });
    }

    private static AkeCertificate parseData(byte[] bArr, AkeCertificateVerifier akeCertificateVerifier) throws InvalidSignatureException {
        try {
            SeosObject object = new SeosInputStream(bArr).readObject();
            verifyTag(object, CERTIFICATE_TAG);
            SeosInputStream seosInputStream = new SeosInputStream(object.seosData());
            SeosObject object2 = seosInputStream.readObject();
            verifyTag(object2, CERTIFICATE_BODY_TAG);
            SeosObject object3 = seosInputStream.readObject();
            verifyTag(object3, CERTIFICATE_SIGNATURE_TAG);
            akeCertificateVerifier.verify(object3, object2);
            SeosInputStream seosInputStream2 = new SeosInputStream(object2.seosData());
            verifyTag(seosInputStream2.readObject(), ISSUER_ID_TAG);
            SeosObject object4 = seosInputStream2.readObject();
            verifyTag(object4, PUBLIC_KEY_TAG);
            SeosInputStream seosInputStream3 = new SeosInputStream(object4.seosData());
            verifyTag(seosInputStream3.readObject(), CURVE_OID_TAG);
            SeosObject object5 = seosInputStream3.readObject();
            verifyTag(object5, PUBLIC_POINT_TAG);
            return new AkeCertificate(object5.seosData(), bArr);
        } catch (InvalidSignatureException e) {
            throw e;
        } catch (Exception e2) {
            throw new SeosException("Failed to parse AKE certificate", e2);
        }
    }

    private static void verifyTag(SeosObject seosObject, SeosTag seosTag) {
        if (seosObject.seosTag().equals(seosTag)) {
            return;
        }
        StringBuilder sb = new StringBuilder("Unexpected tag in AKE certificate: ");
        sb.append(seosObject.seosTag());
        throw new SeosException(sb.toString());
    }

    public byte[] encoded() {
        return ArrayUtils.copy(this.encoded);
    }

    public byte[] publicPoint() {
        return ArrayUtils.copy(this.publicPoint);
    }

    public static byte[] createCertificateBody(byte[] bArr, byte[] bArr2) throws IOException {
        FluentOutputStream fluentOutputStreamWrite = new FluentOutputStream().write(CURVE_OID_TAG.toBytes());
        byte[] bArr3 = CURVE_OID;
        FluentOutputStream fluentOutputStreamWrite2 = fluentOutputStreamWrite.writeLength(bArr3.length).write(bArr3);
        FluentOutputStream fluentOutputStreamWrite3 = new FluentOutputStream().write(PUBLIC_POINT_TAG.toBytes()).writeLength(bArr.length).write(bArr);
        FluentOutputStream fluentOutputStreamWrite4 = new FluentOutputStream().write(PUBLIC_KEY_TAG.toBytes()).writeLength(fluentOutputStreamWrite2.size() + fluentOutputStreamWrite3.size()).write(fluentOutputStreamWrite2.toByteArray()).write(fluentOutputStreamWrite3.toByteArray());
        FluentOutputStream fluentOutputStreamWrite5 = new FluentOutputStream().write(ISSUER_ID_TAG.toBytes()).writeLength(bArr2.length).write(bArr2);
        return new FluentOutputStream().write(CERTIFICATE_BODY_TAG.toBytes()).writeLength(fluentOutputStreamWrite4.size() + fluentOutputStreamWrite5.size()).write(fluentOutputStreamWrite5.toByteArray()).write(fluentOutputStreamWrite4.toByteArray()).toByteArray();
    }

    public static AkeCertificate parse(byte[] bArr) {
        try {
            return parseData(bArr, new AkeCertificateVerifier() { // from class: com.assaabloy.seos.access.domain.AkeCertificate.2
                @Override // com.assaabloy.seos.access.domain.AkeCertificate.AkeCertificateVerifier
                public void verify(SeosObject seosObject, SeosObject seosObject2) throws InvalidSignatureException {
                }
            });
        } catch (InvalidSignatureException e) {
            throw new IllegalStateException("Signature should not be verified by this method", e);
        }
    }

    public static AkeCertificate create(EccPublicKey eccPublicKey, EccPrivateKey eccPrivateKey) {
        return create(eccPublicKey, eccPrivateKey, HID_ISSUER_ID);
    }
}
