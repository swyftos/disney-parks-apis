package com.assaabloy.seos.access.domain;

import com.assaabloy.seos.access.crypto.EccPrivateKey;
import com.assaabloy.seos.access.crypto.EccPrivateKeyBc;
import com.assaabloy.seos.access.crypto.EccPublicKey;
import com.assaabloy.seos.access.crypto.EccPublicKeyBc;
import com.assaabloy.seos.access.internal.util.DataValidator;
import com.assaabloy.seos.access.internal.util.FluentOutputStream;
import com.assaabloy.seos.access.internal.util.HexUtils;
import com.assaabloy.seos.access.util.SeosException;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class AkeKeysetObject extends KeysetObject<AuthenticationKeysetFlags> {
    private AkeCertificate certificate;
    private EccPublicKey ifdRootKey;
    private EccPrivateKey privateKey;
    private SeosTag rootPublicKeyTag;
    private SeosTag x509CertificateTag;
    private static final byte[] EMPTY_BYTE_ARRAY = new byte[0];
    public static final byte[] PUBLIC_KEY_TAG = HexUtils.toBytes("82");
    public static final byte[] CERTIFICATE_TAG = HexUtils.toBytes("A1");
    public static final byte[] X509_PUBLIC_KEY_TAG = HexUtils.toBytes("92");
    public static final byte[] X509_CERTIFICATE_TAG = HexUtils.toBytes("91");
    public static final byte[] PRIVATE_KEY_TAG = HexUtils.toBytes("80");
    public static final byte[] AKE_STRUCTURE_TAG = HexUtils.toBytes("A0");

    static class Parser implements Parsable<AkeKeysetObject> {
        Parser() {
        }

        @Override // com.assaabloy.seos.access.domain.Parsable
        public boolean canParse(SeosTag seosTag, SeosTag seosTag2, byte[] bArr) {
            return KeyNumber.isKeysetTag(seosTag) && KeysetFlags.getKeyType(bArr) == KeysetFlags.KeyType.AUTHENTICATION_KEY_AKE;
        }

        @Override // com.assaabloy.seos.access.domain.Parsable
        public AkeKeysetObject parse(SeosTag seosTag, SeosTag seosTag2, byte[] bArr) {
            KeyNumber keyNumberFromSeosTag = KeyNumber.fromSeosTag(seosTag);
            AuthenticationKeysetFlags authenticationKeysetFlagsFromKeysetData = AuthenticationKeysetFlags.fromKeysetData(bArr);
            try {
                SeosInputStream seosInputStream = new SeosInputStream(new SeosInputStream(Arrays.copyOfRange(bArr, authenticationKeysetFlagsFromKeysetData.getFlagSize(), bArr.length)).readObject().seosData());
                SeosObject object = seosInputStream.readObject();
                SeosObject object2 = seosInputStream.readObject();
                SeosObject object3 = seosInputStream.readObject();
                if (Arrays.equals(object2.seosTag().toBytes(), AkeKeysetObject.CERTIFICATE_TAG)) {
                    return new AkeKeysetObject(keyNumberFromSeosTag, authenticationKeysetFlagsFromKeysetData, new EccPrivateKeyBc(object.seosData()), AkeCertificate.parse(object2.seosData()), new EccPublicKeyBc(object3.seosData()));
                }
                if (Arrays.equals(object2.seosTag().toBytes(), AkeKeysetObject.X509_CERTIFICATE_TAG)) {
                    return Arrays.equals(object.seosData(), AkeKeysetObject.EMPTY_BYTE_ARRAY) ? new AkeKeysetObject(keyNumberFromSeosTag, authenticationKeysetFlagsFromKeysetData, new SeosTag(Integer.parseInt(HexUtils.toHex(object2.seosData()), 16)), new SeosTag(Integer.parseInt(HexUtils.toHex(object3.seosData()), 16))) : new AkeKeysetObject(keyNumberFromSeosTag, authenticationKeysetFlagsFromKeysetData, new EccPrivateKeyBc(object.seosData()), new SeosTag(Integer.parseInt(HexUtils.toHex(object2.seosData()), 16)), new SeosTag(Integer.parseInt(HexUtils.toHex(object3.seosData()), 16)));
                }
                throw new IOException();
            } catch (IOException unused) {
                throw new SeosException("Failed to parse AKE keyset object");
            }
        }
    }

    public AkeKeysetObject(KeyNumber keyNumber, AuthenticationKeysetFlags authenticationKeysetFlags, EccPrivateKey eccPrivateKey, AkeCertificate akeCertificate, EccPublicKey eccPublicKey) {
        super(keyNumber, authenticationKeysetFlags);
        DataValidator.notNull(eccPrivateKey, "privateKeyFlags");
        DataValidator.notNull(akeCertificate, "certificate");
        DataValidator.notNull(eccPublicKey, "ifdRootKey");
        this.privateKey = eccPrivateKey;
        this.certificate = akeCertificate;
        this.ifdRootKey = eccPublicKey;
    }

    public AkeCertificate certificate() {
        return this.certificate;
    }

    public EccPublicKey ifdRootKey() {
        return this.ifdRootKey;
    }

    public boolean isX509() {
        return this.x509CertificateTag != null;
    }

    public EccPrivateKey privateKey() {
        return this.privateKey;
    }

    public SeosTag rootPublicKeyTag() {
        return this.rootPublicKeyTag;
    }

    @Override // com.assaabloy.seos.access.domain.KeysetObject, com.assaabloy.seos.access.domain.SeosObjectBase, com.assaabloy.seos.access.domain.SeosObject
    public byte[] seosData() {
        byte[] byteArray;
        if (this.certificate != null) {
            byte[] bytes = this.privateKey.getBytes();
            byte[] bArrEncoded = this.certificate.encoded();
            byte[] bArrUncompressedPoint = this.ifdRootKey.uncompressedPoint();
            byteArray = new FluentOutputStream().write(PRIVATE_KEY_TAG).writeLength(bytes.length).write(bytes).write(CERTIFICATE_TAG).writeLength(bArrEncoded.length).write(bArrEncoded).write(PUBLIC_KEY_TAG).writeLength(bArrUncompressedPoint.length).write(bArrUncompressedPoint).toByteArray();
        } else {
            EccPrivateKey eccPrivateKey = this.privateKey;
            byte[] bytes2 = eccPrivateKey != null ? eccPrivateKey.getBytes() : EMPTY_BYTE_ARRAY;
            byte[] bytes3 = this.x509CertificateTag.toBytes();
            byte[] bytes4 = this.rootPublicKeyTag.toBytes();
            byteArray = new FluentOutputStream().write(PRIVATE_KEY_TAG).writeLength(bytes2.length).write(bytes2).write(X509_CERTIFICATE_TAG).writeLength(bytes3.length).write(bytes3).write(X509_PUBLIC_KEY_TAG).writeLength(bytes4.length).write(bytes4).toByteArray();
        }
        return new FluentOutputStream().write(getKeyFlags().encode()).write(new FluentOutputStream().write(AKE_STRUCTURE_TAG).writeLength(byteArray.length).write(byteArray).toByteArray()).toByteArray();
    }

    public SeosTag x509CertificateTag() {
        return this.x509CertificateTag;
    }

    public AkeKeysetObject(KeyNumber keyNumber, AuthenticationKeysetFlags authenticationKeysetFlags, EccPrivateKey eccPrivateKey, SeosTag seosTag, SeosTag seosTag2) {
        super(keyNumber, authenticationKeysetFlags);
        DataValidator.notNull(eccPrivateKey, "privateKeyFlags");
        DataValidator.notNull(seosTag, "x509CertificateTag");
        DataValidator.notNull(seosTag2, "rootPublicKeyTag");
        this.privateKey = eccPrivateKey;
        this.x509CertificateTag = seosTag;
        this.rootPublicKeyTag = seosTag2;
    }

    public AkeKeysetObject(KeyNumber keyNumber, AuthenticationKeysetFlags authenticationKeysetFlags, SeosTag seosTag, SeosTag seosTag2) {
        super(keyNumber, authenticationKeysetFlags);
        DataValidator.notNull(seosTag, "x509CertificateTag");
        DataValidator.notNull(seosTag2, "rootPublicKeyTag");
        this.x509CertificateTag = seosTag;
        this.rootPublicKeyTag = seosTag2;
    }
}
