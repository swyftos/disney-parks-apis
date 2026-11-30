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

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class AkeKeysetObject extends KeysetObject<AuthenticationKeysetFlags> {
    private AkeCertificate certificate;
    private EccPublicKey ifdRootKey;
    private final EccPrivateKey privateKey;
    private SeosTag rootPublicKeyTag;
    private SeosTag x509CertificateTag;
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
                return Arrays.equals(object2.seosTag().toBytes(), AkeKeysetObject.CERTIFICATE_TAG) ? new AkeKeysetObject(keyNumberFromSeosTag, authenticationKeysetFlagsFromKeysetData, new EccPrivateKeyBc(object.seosData()), AkeCertificate.parse(object2.seosData()), new EccPublicKeyBc(object3.seosData())) : new AkeKeysetObject(keyNumberFromSeosTag, authenticationKeysetFlagsFromKeysetData, new EccPrivateKeyBc(object.seosData()), new SeosTag(Integer.parseInt(HexUtils.toHex(object2.seosData()), 16)), new SeosTag(Integer.parseInt(HexUtils.toHex(object3.seosData()), 16)));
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

    public AkeKeysetObject(KeyNumber keyNumber, AuthenticationKeysetFlags authenticationKeysetFlags, EccPrivateKey eccPrivateKey, SeosTag seosTag, SeosTag seosTag2) {
        super(keyNumber, authenticationKeysetFlags);
        DataValidator.notNull(eccPrivateKey, "privateKeyFlags");
        DataValidator.notNull(seosTag, "x509CertificateTag");
        DataValidator.notNull(seosTag2, "rootPublicKeyTag");
        this.privateKey = eccPrivateKey;
        this.x509CertificateTag = seosTag;
        this.rootPublicKeyTag = seosTag2;
    }

    AkeCertificate certificate() {
        return this.certificate;
    }

    EccPublicKey ifdRootKey() {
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
        FluentOutputStream fluentOutputStreamWrite;
        byte[] bytes = this.privateKey.getBytes();
        AkeCertificate akeCertificate = this.certificate;
        if (akeCertificate != null) {
            byte[] bArrEncoded = akeCertificate.encoded();
            byte[] bArrUncompressedPoint = this.ifdRootKey.uncompressedPoint();
            fluentOutputStreamWrite = new FluentOutputStream().write(PRIVATE_KEY_TAG).writeLength(bytes.length).write(bytes).write(CERTIFICATE_TAG).writeLength(bArrEncoded.length).write(bArrEncoded).write(PUBLIC_KEY_TAG).writeLength(bArrUncompressedPoint.length).write(bArrUncompressedPoint);
        } else {
            byte[] bytes2 = this.x509CertificateTag.toBytes();
            byte[] bytes3 = this.rootPublicKeyTag.toBytes();
            fluentOutputStreamWrite = new FluentOutputStream().write(PRIVATE_KEY_TAG).writeLength(bytes.length).write(bytes).write(X509_CERTIFICATE_TAG).writeLength(bytes2.length).write(bytes2).write(X509_PUBLIC_KEY_TAG).writeLength(bytes3.length).write(bytes3);
        }
        byte[] byteArray = fluentOutputStreamWrite.toByteArray();
        return new FluentOutputStream().write(getKeyFlags().encode()).write(new FluentOutputStream().write(AKE_STRUCTURE_TAG).writeLength(byteArray.length).write(byteArray).toByteArray()).toByteArray();
    }

    public SeosTag x509CertificateTag() {
        return this.x509CertificateTag;
    }
}
