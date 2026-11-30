package org.bouncycastle.jcajce.provider.keystore.pkcs12;

import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.KeyStoreSpi;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Principal;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.UnrecoverableKeyException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.util.Collections;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.Map;
import java.util.Set;
import java.util.Vector;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.PBEParameterSpec;
import org.apache.tika.parser.external.ExternalParsersConfigReaderMetKeys;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Encoding;
import org.bouncycastle.asn1.ASN1InputStream;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1Set;
import org.bouncycastle.asn1.BEROctetString;
import org.bouncycastle.asn1.BEROutputStream;
import org.bouncycastle.asn1.DERBMPString;
import org.bouncycastle.asn1.DERNull;
import org.bouncycastle.asn1.DEROctetString;
import org.bouncycastle.asn1.DEROutputStream;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.asn1.DERSet;
import org.bouncycastle.asn1.cryptopro.CryptoProObjectIdentifiers;
import org.bouncycastle.asn1.cryptopro.GOST28147Parameters;
import org.bouncycastle.asn1.nist.NISTObjectIdentifiers;
import org.bouncycastle.asn1.ntt.NTTObjectIdentifiers;
import org.bouncycastle.asn1.oiw.OIWObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.AuthenticatedSafe;
import org.bouncycastle.asn1.pkcs.CertBag;
import org.bouncycastle.asn1.pkcs.ContentInfo;
import org.bouncycastle.asn1.pkcs.EncryptedData;
import org.bouncycastle.asn1.pkcs.EncryptedPrivateKeyInfo;
import org.bouncycastle.asn1.pkcs.MacData;
import org.bouncycastle.asn1.pkcs.PBES2Parameters;
import org.bouncycastle.asn1.pkcs.PBKDF2Params;
import org.bouncycastle.asn1.pkcs.PKCS12PBEParams;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.Pfx;
import org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import org.bouncycastle.asn1.pkcs.SafeBag;
import org.bouncycastle.asn1.util.ASN1Dump;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.AuthorityKeyIdentifier;
import org.bouncycastle.asn1.x509.DigestInfo;
import org.bouncycastle.asn1.x509.Extension;
import org.bouncycastle.asn1.x509.SubjectKeyIdentifier;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.asn1.x509.X509ObjectIdentifiers;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.util.DigestFactory;
import org.bouncycastle.jcajce.PKCS12Key;
import org.bouncycastle.jcajce.PKCS12StoreParameter;
import org.bouncycastle.jcajce.spec.GOST28147ParameterSpec;
import org.bouncycastle.jcajce.spec.PBKDF2KeySpec;
import org.bouncycastle.jcajce.util.BCJcaJceHelper;
import org.bouncycastle.jcajce.util.JcaJceHelper;
import org.bouncycastle.jce.interfaces.BCKeyStore;
import org.bouncycastle.jce.interfaces.PKCS12BagAttributeCarrier;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.jce.provider.JDKPKCS12StoreParameter;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.Integers;
import org.bouncycastle.util.Properties;
import org.bouncycastle.util.Strings;
import org.bouncycastle.util.encoders.Hex;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public class PKCS12KeyStoreSpi extends KeyStoreSpi implements PKCSObjectIdentifiers, X509ObjectIdentifiers, BCKeyStore {
    static final int CERTIFICATE = 1;
    static final int KEY = 2;
    static final int KEY_PRIVATE = 0;
    static final int KEY_PUBLIC = 1;
    static final int KEY_SECRET = 2;
    private static final int MIN_ITERATIONS = 1024;
    static final int NULL = 0;
    static final String PKCS12_MAX_IT_COUNT_PROPERTY = "org.bouncycastle.pkcs12.max_it_count";
    private static final int SALT_SIZE = 20;
    static final int SEALED = 4;
    static final int SECRET = 3;
    private static final DefaultSecretKeyProvider keySizeProvider = new DefaultSecretKeyProvider();
    private ASN1ObjectIdentifier certAlgorithm;
    private CertificateFactory certFact;
    private IgnoresCaseHashtable certs;
    private ASN1ObjectIdentifier keyAlgorithm;
    private IgnoresCaseHashtable keys;
    private final JcaJceHelper helper = new BCJcaJceHelper();
    private Hashtable localIds = new Hashtable();
    private Hashtable chainCerts = new Hashtable();
    private Hashtable keyCerts = new Hashtable();
    protected SecureRandom random = new SecureRandom();
    private AlgorithmIdentifier macAlgorithm = new AlgorithmIdentifier(OIWObjectIdentifiers.idSHA1, DERNull.INSTANCE);
    private int itCount = 1024;
    private int saltLength = 20;

    public static class BCPKCS12KeyStore extends PKCS12KeyStoreSpi {
        public BCPKCS12KeyStore() {
            super(new BouncyCastleProvider(), pbeWithSHAAnd3_KeyTripleDES_CBC, pbeWithSHAAnd40BitRC2_CBC);
        }
    }

    public static class BCPKCS12KeyStore3DES extends PKCS12KeyStoreSpi {
        public BCPKCS12KeyStore3DES() {
            super(new BouncyCastleProvider(), pbeWithSHAAnd3_KeyTripleDES_CBC, pbeWithSHAAnd3_KeyTripleDES_CBC);
        }
    }

    private class CertId {
        byte[] id;

        CertId(PublicKey publicKey) {
            this.id = PKCS12KeyStoreSpi.this.createSubjectKeyId(publicKey).getKeyIdentifier();
        }

        CertId(byte[] bArr) {
            this.id = bArr;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj instanceof CertId) {
                return Arrays.areEqual(this.id, ((CertId) obj).id);
            }
            return false;
        }

        public int hashCode() {
            return Arrays.hashCode(this.id);
        }
    }

    public static class DefPKCS12KeyStore extends PKCS12KeyStoreSpi {
        public DefPKCS12KeyStore() {
            super(null, pbeWithSHAAnd3_KeyTripleDES_CBC, pbeWithSHAAnd40BitRC2_CBC);
        }
    }

    public static class DefPKCS12KeyStore3DES extends PKCS12KeyStoreSpi {
        public DefPKCS12KeyStore3DES() {
            super(null, pbeWithSHAAnd3_KeyTripleDES_CBC, pbeWithSHAAnd3_KeyTripleDES_CBC);
        }
    }

    private static class DefaultSecretKeyProvider {
        private final Map KEY_SIZES;

        DefaultSecretKeyProvider() {
            HashMap map = new HashMap();
            map.put(new ASN1ObjectIdentifier("1.2.840.113533.7.66.10"), Integers.valueOf(128));
            map.put(PKCSObjectIdentifiers.des_EDE3_CBC, Integers.valueOf(192));
            map.put(NISTObjectIdentifiers.id_aes128_CBC, Integers.valueOf(128));
            map.put(NISTObjectIdentifiers.id_aes192_CBC, Integers.valueOf(192));
            map.put(NISTObjectIdentifiers.id_aes256_CBC, Integers.valueOf(256));
            map.put(NTTObjectIdentifiers.id_camellia128_cbc, Integers.valueOf(128));
            map.put(NTTObjectIdentifiers.id_camellia192_cbc, Integers.valueOf(192));
            map.put(NTTObjectIdentifiers.id_camellia256_cbc, Integers.valueOf(256));
            map.put(CryptoProObjectIdentifiers.gostR28147_gcfb, Integers.valueOf(256));
            this.KEY_SIZES = Collections.unmodifiableMap(map);
        }

        public int getKeySize(AlgorithmIdentifier algorithmIdentifier) {
            Integer num = (Integer) this.KEY_SIZES.get(algorithmIdentifier.getAlgorithm());
            if (num != null) {
                return num.intValue();
            }
            return -1;
        }
    }

    private static class IgnoresCaseHashtable {
        private Hashtable keys;
        private Hashtable orig;

        private IgnoresCaseHashtable() {
            this.orig = new Hashtable();
            this.keys = new Hashtable();
        }

        public Enumeration elements() {
            return this.orig.elements();
        }

        public Object get(String str) {
            String str2 = (String) this.keys.get(str == null ? null : Strings.toLowerCase(str));
            if (str2 == null) {
                return null;
            }
            return this.orig.get(str2);
        }

        public Enumeration keys() {
            return this.orig.keys();
        }

        public void put(String str, Object obj) {
            String lowerCase = str == null ? null : Strings.toLowerCase(str);
            String str2 = (String) this.keys.get(lowerCase);
            if (str2 != null) {
                this.orig.remove(str2);
            }
            this.keys.put(lowerCase, str);
            this.orig.put(str, obj);
        }

        public Object remove(String str) {
            String str2 = (String) this.keys.remove(str == null ? null : Strings.toLowerCase(str));
            if (str2 == null) {
                return null;
            }
            return this.orig.remove(str2);
        }
    }

    public PKCS12KeyStoreSpi(Provider provider, ASN1ObjectIdentifier aSN1ObjectIdentifier, ASN1ObjectIdentifier aSN1ObjectIdentifier2) {
        this.keys = new IgnoresCaseHashtable();
        this.certs = new IgnoresCaseHashtable();
        this.keyAlgorithm = aSN1ObjectIdentifier;
        this.certAlgorithm = aSN1ObjectIdentifier2;
        try {
            this.certFact = provider != null ? CertificateFactory.getInstance("X.509", provider) : CertificateFactory.getInstance("X.509");
        } catch (Exception e) {
            throw new IllegalArgumentException("can't create cert factory - " + e.toString());
        }
    }

    private byte[] calculatePbeMac(ASN1ObjectIdentifier aSN1ObjectIdentifier, byte[] bArr, int i, char[] cArr, boolean z, byte[] bArr2) throws Exception {
        PBEParameterSpec pBEParameterSpec = new PBEParameterSpec(bArr, i);
        Mac macCreateMac = this.helper.createMac(aSN1ObjectIdentifier.getId());
        macCreateMac.init(new PKCS12Key(cArr, z), pBEParameterSpec);
        macCreateMac.update(bArr2);
        return macCreateMac.doFinal();
    }

    private Cipher createCipher(int i, char[] cArr, AlgorithmIdentifier algorithmIdentifier) throws InvalidKeySpecException, NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException, InvalidAlgorithmParameterException {
        AlgorithmParameterSpec gOST28147ParameterSpec;
        PBES2Parameters pBES2Parameters = PBES2Parameters.getInstance(algorithmIdentifier.getParameters());
        PBKDF2Params pBKDF2Params = PBKDF2Params.getInstance(pBES2Parameters.getKeyDerivationFunc().getParameters());
        AlgorithmIdentifier algorithmIdentifier2 = AlgorithmIdentifier.getInstance(pBES2Parameters.getEncryptionScheme());
        SecretKey secretKeyGenerateSecret = this.helper.createSecretKeyFactory(pBES2Parameters.getKeyDerivationFunc().getAlgorithm().getId()).generateSecret(pBKDF2Params.isDefaultPrf() ? new PBEKeySpec(cArr, pBKDF2Params.getSalt(), validateIterationCount(pBKDF2Params.getIterationCount()), keySizeProvider.getKeySize(algorithmIdentifier2)) : new PBKDF2KeySpec(cArr, pBKDF2Params.getSalt(), validateIterationCount(pBKDF2Params.getIterationCount()), keySizeProvider.getKeySize(algorithmIdentifier2), pBKDF2Params.getPrf()));
        Cipher cipher = Cipher.getInstance(pBES2Parameters.getEncryptionScheme().getAlgorithm().getId());
        ASN1Encodable parameters = pBES2Parameters.getEncryptionScheme().getParameters();
        if (parameters instanceof ASN1OctetString) {
            gOST28147ParameterSpec = new IvParameterSpec(ASN1OctetString.getInstance(parameters).getOctets());
        } else {
            GOST28147Parameters gOST28147Parameters = GOST28147Parameters.getInstance(parameters);
            gOST28147ParameterSpec = new GOST28147ParameterSpec(gOST28147Parameters.getEncryptionParamSet(), gOST28147Parameters.getIV());
        }
        cipher.init(i, secretKeyGenerateSecret, gOST28147ParameterSpec);
        return cipher;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public SubjectKeyIdentifier createSubjectKeyId(PublicKey publicKey) {
        try {
            return new SubjectKeyIdentifier(getDigest(SubjectPublicKeyInfo.getInstance(publicKey.getEncoded())));
        } catch (Exception unused) {
            throw new RuntimeException("error creating key");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void doStore(OutputStream outputStream, char[] cArr, boolean z) throws IOException {
        boolean z2;
        boolean z3;
        boolean z4;
        if (cArr == null) {
            throw new NullPointerException("No password supplied for PKCS#12 KeyStore.");
        }
        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector();
        Enumeration enumerationKeys = this.keys.keys();
        while (enumerationKeys.hasMoreElements()) {
            byte[] bArr = new byte[20];
            this.random.nextBytes(bArr);
            String str = (String) enumerationKeys.nextElement();
            PrivateKey privateKey = (PrivateKey) this.keys.get(str);
            PKCS12PBEParams pKCS12PBEParams = new PKCS12PBEParams(bArr, 1024);
            EncryptedPrivateKeyInfo encryptedPrivateKeyInfo = new EncryptedPrivateKeyInfo(new AlgorithmIdentifier(this.keyAlgorithm, pKCS12PBEParams.toASN1Primitive()), wrapKey(this.keyAlgorithm.getId(), privateKey, pKCS12PBEParams, cArr));
            ASN1EncodableVector aSN1EncodableVector2 = new ASN1EncodableVector();
            if (privateKey instanceof PKCS12BagAttributeCarrier) {
                PKCS12BagAttributeCarrier pKCS12BagAttributeCarrier = (PKCS12BagAttributeCarrier) privateKey;
                DERBMPString dERBMPString = (DERBMPString) pKCS12BagAttributeCarrier.getBagAttribute(pkcs_9_at_friendlyName);
                if (dERBMPString == null || !dERBMPString.getString().equals(str)) {
                    pKCS12BagAttributeCarrier.setBagAttribute(pkcs_9_at_friendlyName, new DERBMPString(str));
                }
                if (pKCS12BagAttributeCarrier.getBagAttribute(pkcs_9_at_localKeyId) == null) {
                    pKCS12BagAttributeCarrier.setBagAttribute(pkcs_9_at_localKeyId, createSubjectKeyId(engineGetCertificate(str).getPublicKey()));
                }
                Enumeration bagAttributeKeys = pKCS12BagAttributeCarrier.getBagAttributeKeys();
                z4 = false;
                while (bagAttributeKeys.hasMoreElements()) {
                    ASN1ObjectIdentifier aSN1ObjectIdentifier = (ASN1ObjectIdentifier) bagAttributeKeys.nextElement();
                    ASN1EncodableVector aSN1EncodableVector3 = new ASN1EncodableVector();
                    aSN1EncodableVector3.add(aSN1ObjectIdentifier);
                    aSN1EncodableVector3.add(new DERSet(pKCS12BagAttributeCarrier.getBagAttribute(aSN1ObjectIdentifier)));
                    aSN1EncodableVector2.add(new DERSequence(aSN1EncodableVector3));
                    z4 = true;
                }
            } else {
                z4 = false;
            }
            if (!z4) {
                ASN1EncodableVector aSN1EncodableVector4 = new ASN1EncodableVector();
                Certificate certificateEngineGetCertificate = engineGetCertificate(str);
                aSN1EncodableVector4.add(pkcs_9_at_localKeyId);
                aSN1EncodableVector4.add(new DERSet(createSubjectKeyId(certificateEngineGetCertificate.getPublicKey())));
                aSN1EncodableVector2.add(new DERSequence(aSN1EncodableVector4));
                ASN1EncodableVector aSN1EncodableVector5 = new ASN1EncodableVector();
                aSN1EncodableVector5.add(pkcs_9_at_friendlyName);
                aSN1EncodableVector5.add(new DERSet(new DERBMPString(str)));
                aSN1EncodableVector2.add(new DERSequence(aSN1EncodableVector5));
            }
            aSN1EncodableVector.add(new SafeBag(pkcs8ShroudedKeyBag, encryptedPrivateKeyInfo.toASN1Primitive(), new DERSet(aSN1EncodableVector2)));
        }
        BEROctetString bEROctetString = new BEROctetString(new DERSequence(aSN1EncodableVector).getEncoded(ASN1Encoding.DER));
        byte[] bArr2 = new byte[20];
        this.random.nextBytes(bArr2);
        ASN1EncodableVector aSN1EncodableVector6 = new ASN1EncodableVector();
        AlgorithmIdentifier algorithmIdentifier = new AlgorithmIdentifier(this.certAlgorithm, new PKCS12PBEParams(bArr2, 1024).toASN1Primitive());
        Hashtable hashtable = new Hashtable();
        Enumeration enumerationKeys2 = this.keys.keys();
        while (enumerationKeys2.hasMoreElements()) {
            try {
                String str2 = (String) enumerationKeys2.nextElement();
                Certificate certificateEngineGetCertificate2 = engineGetCertificate(str2);
                CertBag certBag = new CertBag(x509Certificate, new DEROctetString(certificateEngineGetCertificate2.getEncoded()));
                ASN1EncodableVector aSN1EncodableVector7 = new ASN1EncodableVector();
                if (certificateEngineGetCertificate2 instanceof PKCS12BagAttributeCarrier) {
                    PKCS12BagAttributeCarrier pKCS12BagAttributeCarrier2 = (PKCS12BagAttributeCarrier) certificateEngineGetCertificate2;
                    DERBMPString dERBMPString2 = (DERBMPString) pKCS12BagAttributeCarrier2.getBagAttribute(pkcs_9_at_friendlyName);
                    if (dERBMPString2 == null || !dERBMPString2.getString().equals(str2)) {
                        pKCS12BagAttributeCarrier2.setBagAttribute(pkcs_9_at_friendlyName, new DERBMPString(str2));
                    }
                    if (pKCS12BagAttributeCarrier2.getBagAttribute(pkcs_9_at_localKeyId) == null) {
                        pKCS12BagAttributeCarrier2.setBagAttribute(pkcs_9_at_localKeyId, createSubjectKeyId(certificateEngineGetCertificate2.getPublicKey()));
                    }
                    Enumeration bagAttributeKeys2 = pKCS12BagAttributeCarrier2.getBagAttributeKeys();
                    z3 = false;
                    while (bagAttributeKeys2.hasMoreElements()) {
                        ASN1ObjectIdentifier aSN1ObjectIdentifier2 = (ASN1ObjectIdentifier) bagAttributeKeys2.nextElement();
                        Enumeration enumeration = bagAttributeKeys2;
                        ASN1EncodableVector aSN1EncodableVector8 = new ASN1EncodableVector();
                        aSN1EncodableVector8.add(aSN1ObjectIdentifier2);
                        aSN1EncodableVector8.add(new DERSet(pKCS12BagAttributeCarrier2.getBagAttribute(aSN1ObjectIdentifier2)));
                        aSN1EncodableVector7.add(new DERSequence(aSN1EncodableVector8));
                        z3 = true;
                        bagAttributeKeys2 = enumeration;
                    }
                } else {
                    algorithmIdentifier = algorithmIdentifier;
                    z3 = false;
                }
                if (!z3) {
                    ASN1EncodableVector aSN1EncodableVector9 = new ASN1EncodableVector();
                    aSN1EncodableVector9.add(pkcs_9_at_localKeyId);
                    aSN1EncodableVector9.add(new DERSet(createSubjectKeyId(certificateEngineGetCertificate2.getPublicKey())));
                    aSN1EncodableVector7.add(new DERSequence(aSN1EncodableVector9));
                    ASN1EncodableVector aSN1EncodableVector10 = new ASN1EncodableVector();
                    aSN1EncodableVector10.add(pkcs_9_at_friendlyName);
                    aSN1EncodableVector10.add(new DERSet(new DERBMPString(str2)));
                    aSN1EncodableVector7.add(new DERSequence(aSN1EncodableVector10));
                }
                aSN1EncodableVector6.add(new SafeBag(certBag, certBag.toASN1Primitive(), new DERSet(aSN1EncodableVector7)));
                hashtable.put(certificateEngineGetCertificate2, certificateEngineGetCertificate2);
                algorithmIdentifier = algorithmIdentifier;
            } catch (CertificateEncodingException e) {
                throw new IOException("Error encoding certificate: " + e.toString());
            }
        }
        AlgorithmIdentifier algorithmIdentifier2 = algorithmIdentifier;
        Enumeration enumerationKeys3 = this.certs.keys();
        while (enumerationKeys3.hasMoreElements()) {
            try {
                String str3 = (String) enumerationKeys3.nextElement();
                Certificate certificate = (Certificate) this.certs.get(str3);
                if (this.keys.get(str3) == null) {
                    CertBag certBag2 = new CertBag(x509Certificate, new DEROctetString(certificate.getEncoded()));
                    ASN1EncodableVector aSN1EncodableVector11 = new ASN1EncodableVector();
                    if (certificate instanceof PKCS12BagAttributeCarrier) {
                        PKCS12BagAttributeCarrier pKCS12BagAttributeCarrier3 = (PKCS12BagAttributeCarrier) certificate;
                        DERBMPString dERBMPString3 = (DERBMPString) pKCS12BagAttributeCarrier3.getBagAttribute(pkcs_9_at_friendlyName);
                        if (dERBMPString3 == null || !dERBMPString3.getString().equals(str3)) {
                            pKCS12BagAttributeCarrier3.setBagAttribute(pkcs_9_at_friendlyName, new DERBMPString(str3));
                        }
                        Enumeration bagAttributeKeys3 = pKCS12BagAttributeCarrier3.getBagAttributeKeys();
                        z2 = false;
                        while (bagAttributeKeys3.hasMoreElements()) {
                            ASN1ObjectIdentifier aSN1ObjectIdentifier3 = (ASN1ObjectIdentifier) bagAttributeKeys3.nextElement();
                            Enumeration enumeration2 = enumerationKeys3;
                            if (!aSN1ObjectIdentifier3.equals(PKCSObjectIdentifiers.pkcs_9_at_localKeyId)) {
                                ASN1EncodableVector aSN1EncodableVector12 = new ASN1EncodableVector();
                                aSN1EncodableVector12.add(aSN1ObjectIdentifier3);
                                aSN1EncodableVector12.add(new DERSet(pKCS12BagAttributeCarrier3.getBagAttribute(aSN1ObjectIdentifier3)));
                                aSN1EncodableVector11.add(new DERSequence(aSN1EncodableVector12));
                                z2 = true;
                            }
                            enumerationKeys3 = enumeration2;
                        }
                    } else {
                        z2 = false;
                    }
                    Enumeration enumeration3 = enumerationKeys3;
                    if (!z2) {
                        ASN1EncodableVector aSN1EncodableVector13 = new ASN1EncodableVector();
                        aSN1EncodableVector13.add(pkcs_9_at_friendlyName);
                        aSN1EncodableVector13.add(new DERSet(new DERBMPString(str3)));
                        aSN1EncodableVector11.add(new DERSequence(aSN1EncodableVector13));
                    }
                    aSN1EncodableVector6.add(new SafeBag(certBag, certBag2.toASN1Primitive(), new DERSet(aSN1EncodableVector11)));
                    hashtable.put(certificate, certificate);
                    enumerationKeys3 = enumeration3;
                }
            } catch (CertificateEncodingException e2) {
                throw new IOException("Error encoding certificate: " + e2.toString());
            }
        }
        Set usedCertificateSet = getUsedCertificateSet();
        Enumeration enumerationKeys4 = this.chainCerts.keys();
        while (enumerationKeys4.hasMoreElements()) {
            try {
                Certificate certificate2 = (Certificate) this.chainCerts.get((CertId) enumerationKeys4.nextElement());
                if (usedCertificateSet.contains(certificate2) && hashtable.get(certificate2) == null) {
                    CertBag certBag3 = new CertBag(x509Certificate, new DEROctetString(certificate2.getEncoded()));
                    ASN1EncodableVector aSN1EncodableVector14 = new ASN1EncodableVector();
                    if (certificate2 instanceof PKCS12BagAttributeCarrier) {
                        PKCS12BagAttributeCarrier pKCS12BagAttributeCarrier4 = (PKCS12BagAttributeCarrier) certificate2;
                        Enumeration bagAttributeKeys4 = pKCS12BagAttributeCarrier4.getBagAttributeKeys();
                        while (bagAttributeKeys4.hasMoreElements()) {
                            ASN1ObjectIdentifier aSN1ObjectIdentifier4 = (ASN1ObjectIdentifier) bagAttributeKeys4.nextElement();
                            if (!aSN1ObjectIdentifier4.equals(PKCSObjectIdentifiers.pkcs_9_at_localKeyId)) {
                                ASN1EncodableVector aSN1EncodableVector15 = new ASN1EncodableVector();
                                aSN1EncodableVector15.add(aSN1ObjectIdentifier4);
                                aSN1EncodableVector15.add(new DERSet(pKCS12BagAttributeCarrier4.getBagAttribute(aSN1ObjectIdentifier4)));
                                aSN1EncodableVector14.add(new DERSequence(aSN1EncodableVector15));
                            }
                        }
                    }
                    aSN1EncodableVector6.add(new SafeBag(certBag, certBag3.toASN1Primitive(), new DERSet(aSN1EncodableVector14)));
                }
            } catch (CertificateEncodingException e3) {
                throw new IOException("Error encoding certificate: " + e3.toString());
            }
        }
        AuthenticatedSafe authenticatedSafe = new AuthenticatedSafe(new ContentInfo[]{new ContentInfo(data, bEROctetString), new ContentInfo(encryptedData, new EncryptedData(data, algorithmIdentifier2, new BEROctetString(cryptData(true, algorithmIdentifier2, cArr, false, new DERSequence(aSN1EncodableVector6).getEncoded(ASN1Encoding.DER)))).toASN1Primitive())});
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        (z ? new DEROutputStream(byteArrayOutputStream) : new BEROutputStream(byteArrayOutputStream)).writeObject(authenticatedSafe);
        ContentInfo contentInfo = new ContentInfo(data, new BEROctetString(byteArrayOutputStream.toByteArray()));
        byte[] bArr3 = new byte[this.saltLength];
        this.random.nextBytes(bArr3);
        try {
            (z ? new DEROutputStream(outputStream) : new BEROutputStream(outputStream)).writeObject(new Pfx(contentInfo, new MacData(new DigestInfo(this.macAlgorithm, calculatePbeMac(this.macAlgorithm.getAlgorithm(), bArr3, this.itCount, cArr, false, ((ASN1OctetString) contentInfo.getContent()).getOctets())), bArr3, this.itCount)));
        } catch (Exception e4) {
            throw new IOException("error constructing MAC: " + e4.toString());
        }
    }

    private static byte[] getDigest(SubjectPublicKeyInfo subjectPublicKeyInfo) {
        Digest digestCreateSHA1 = DigestFactory.createSHA1();
        byte[] bArr = new byte[digestCreateSHA1.getDigestSize()];
        byte[] bytes = subjectPublicKeyInfo.getPublicKeyData().getBytes();
        digestCreateSHA1.update(bytes, 0, bytes.length);
        digestCreateSHA1.doFinal(bArr, 0);
        return bArr;
    }

    private Set getUsedCertificateSet() {
        HashSet hashSet = new HashSet();
        Enumeration enumerationKeys = this.keys.keys();
        while (enumerationKeys.hasMoreElements()) {
            Certificate[] certificateArrEngineGetCertificateChain = engineGetCertificateChain((String) enumerationKeys.nextElement());
            for (int i = 0; i != certificateArrEngineGetCertificateChain.length; i++) {
                hashSet.add(certificateArrEngineGetCertificateChain[i]);
            }
        }
        Enumeration enumerationKeys2 = this.certs.keys();
        while (enumerationKeys2.hasMoreElements()) {
            hashSet.add(engineGetCertificate((String) enumerationKeys2.nextElement()));
        }
        return hashSet;
    }

    private int validateIterationCount(BigInteger bigInteger) {
        int iIntValue = bigInteger.intValue();
        if (iIntValue < 0) {
            throw new IllegalStateException("negative iteration count found");
        }
        BigInteger bigIntegerAsBigInteger = Properties.asBigInteger(PKCS12_MAX_IT_COUNT_PROPERTY);
        if (bigIntegerAsBigInteger == null || bigIntegerAsBigInteger.intValue() >= iIntValue) {
            return iIntValue;
        }
        throw new IllegalStateException("iteration count " + iIntValue + " greater than " + bigIntegerAsBigInteger.intValue());
    }

    protected byte[] cryptData(boolean z, AlgorithmIdentifier algorithmIdentifier, char[] cArr, boolean z2, byte[] bArr) throws IOException {
        ASN1ObjectIdentifier algorithm = algorithmIdentifier.getAlgorithm();
        int i = z ? 1 : 2;
        if (!algorithm.on(PKCSObjectIdentifiers.pkcs_12PbeIds)) {
            if (!algorithm.equals(PKCSObjectIdentifiers.id_PBES2)) {
                throw new IOException("unknown PBE algorithm: " + algorithm);
            }
            try {
                return createCipher(i, cArr, algorithmIdentifier).doFinal(bArr);
            } catch (Exception e) {
                throw new IOException("exception decrypting data - " + e.toString());
            }
        }
        PKCS12PBEParams pKCS12PBEParams = PKCS12PBEParams.getInstance(algorithmIdentifier.getParameters());
        try {
            PBEParameterSpec pBEParameterSpec = new PBEParameterSpec(pKCS12PBEParams.getIV(), pKCS12PBEParams.getIterations().intValue());
            PKCS12Key pKCS12Key = new PKCS12Key(cArr, z2);
            Cipher cipherCreateCipher = this.helper.createCipher(algorithm.getId());
            cipherCreateCipher.init(i, pKCS12Key, pBEParameterSpec);
            return cipherCreateCipher.doFinal(bArr);
        } catch (Exception e2) {
            throw new IOException("exception decrypting data - " + e2.toString());
        }
    }

    @Override // java.security.KeyStoreSpi
    public Enumeration engineAliases() {
        Hashtable hashtable = new Hashtable();
        Enumeration enumerationKeys = this.certs.keys();
        while (enumerationKeys.hasMoreElements()) {
            hashtable.put(enumerationKeys.nextElement(), "cert");
        }
        Enumeration enumerationKeys2 = this.keys.keys();
        while (enumerationKeys2.hasMoreElements()) {
            String str = (String) enumerationKeys2.nextElement();
            if (hashtable.get(str) == null) {
                hashtable.put(str, ExternalParsersConfigReaderMetKeys.METADATA_KEY_ATTR);
            }
        }
        return hashtable.keys();
    }

    @Override // java.security.KeyStoreSpi
    public boolean engineContainsAlias(String str) {
        return (this.certs.get(str) == null && this.keys.get(str) == null) ? false : true;
    }

    @Override // java.security.KeyStoreSpi
    public void engineDeleteEntry(String str) throws KeyStoreException {
        Key key = (Key) this.keys.remove(str);
        Certificate certificate = (Certificate) this.certs.remove(str);
        if (certificate != null) {
            this.chainCerts.remove(new CertId(certificate.getPublicKey()));
        }
        if (key != null) {
            String str2 = (String) this.localIds.remove(str);
            if (str2 != null) {
                certificate = (Certificate) this.keyCerts.remove(str2);
            }
            if (certificate != null) {
                this.chainCerts.remove(new CertId(certificate.getPublicKey()));
            }
        }
    }

    @Override // java.security.KeyStoreSpi
    public Certificate engineGetCertificate(String str) {
        if (str == null) {
            throw new IllegalArgumentException("null alias passed to getCertificate.");
        }
        Certificate certificate = (Certificate) this.certs.get(str);
        if (certificate != null) {
            return certificate;
        }
        String str2 = (String) this.localIds.get(str);
        Hashtable hashtable = this.keyCerts;
        return (Certificate) (str2 != null ? hashtable.get(str2) : hashtable.get(str));
    }

    @Override // java.security.KeyStoreSpi
    public String engineGetCertificateAlias(Certificate certificate) {
        Enumeration enumerationElements = this.certs.elements();
        Enumeration enumerationKeys = this.certs.keys();
        while (enumerationElements.hasMoreElements()) {
            Certificate certificate2 = (Certificate) enumerationElements.nextElement();
            String str = (String) enumerationKeys.nextElement();
            if (certificate2.equals(certificate)) {
                return str;
            }
        }
        Enumeration enumerationElements2 = this.keyCerts.elements();
        Enumeration enumerationKeys2 = this.keyCerts.keys();
        while (enumerationElements2.hasMoreElements()) {
            Certificate certificate3 = (Certificate) enumerationElements2.nextElement();
            String str2 = (String) enumerationKeys2.nextElement();
            if (certificate3.equals(certificate)) {
                return str2;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0065  */
    @Override // java.security.KeyStoreSpi
    public Certificate[] engineGetCertificateChain(String str) {
        Certificate certificateEngineGetCertificate;
        Certificate certificate;
        if (str == null) {
            throw new IllegalArgumentException("null alias passed to getCertificateChain.");
        }
        if (!engineIsKeyEntry(str) || (certificateEngineGetCertificate = engineGetCertificate(str)) == null) {
            return null;
        }
        Vector vector = new Vector();
        while (certificateEngineGetCertificate != null) {
            X509Certificate x509Certificate = (X509Certificate) certificateEngineGetCertificate;
            byte[] extensionValue = x509Certificate.getExtensionValue(Extension.authorityKeyIdentifier.getId());
            if (extensionValue != null) {
                try {
                    AuthorityKeyIdentifier authorityKeyIdentifier = AuthorityKeyIdentifier.getInstance(new ASN1InputStream(((ASN1OctetString) new ASN1InputStream(extensionValue).readObject()).getOctets()).readObject());
                    if (authorityKeyIdentifier.getKeyIdentifier() != null) {
                        certificate = (Certificate) this.chainCerts.get(new CertId(authorityKeyIdentifier.getKeyIdentifier()));
                    } else {
                        certificate = null;
                    }
                } catch (IOException e) {
                    throw new RuntimeException(e.toString());
                }
            } else {
                certificate = null;
            }
            if (certificate == null) {
                Principal issuerDN = x509Certificate.getIssuerDN();
                if (!issuerDN.equals(x509Certificate.getSubjectDN())) {
                    Enumeration enumerationKeys = this.chainCerts.keys();
                    while (enumerationKeys.hasMoreElements()) {
                        X509Certificate x509Certificate2 = (X509Certificate) this.chainCerts.get(enumerationKeys.nextElement());
                        if (x509Certificate2.getSubjectDN().equals(issuerDN)) {
                            try {
                                x509Certificate.verify(x509Certificate2.getPublicKey());
                                certificate = x509Certificate2;
                                break;
                            } catch (Exception unused) {
                                continue;
                            }
                        }
                    }
                }
            }
            if (!vector.contains(certificateEngineGetCertificate)) {
                vector.addElement(certificateEngineGetCertificate);
                if (certificate != certificateEngineGetCertificate) {
                    certificateEngineGetCertificate = certificate;
                }
            }
            certificateEngineGetCertificate = null;
        }
        int size = vector.size();
        Certificate[] certificateArr = new Certificate[size];
        for (int i = 0; i != size; i++) {
            certificateArr[i] = (Certificate) vector.elementAt(i);
        }
        return certificateArr;
    }

    @Override // java.security.KeyStoreSpi
    public Date engineGetCreationDate(String str) {
        if (str == null) {
            throw new NullPointerException("alias == null");
        }
        if (this.keys.get(str) == null && this.certs.get(str) == null) {
            return null;
        }
        return new Date();
    }

    @Override // java.security.KeyStoreSpi
    public Key engineGetKey(String str, char[] cArr) throws NoSuchAlgorithmException, UnrecoverableKeyException {
        if (str != null) {
            return (Key) this.keys.get(str);
        }
        throw new IllegalArgumentException("null alias passed to getKey.");
    }

    @Override // java.security.KeyStoreSpi
    public boolean engineIsCertificateEntry(String str) {
        return this.certs.get(str) != null && this.keys.get(str) == null;
    }

    @Override // java.security.KeyStoreSpi
    public boolean engineIsKeyEntry(String str) {
        return this.keys.get(str) != null;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0316  */
    /* JADX WARN: Code duplicated, block: B:102:0x031a  */
    /* JADX WARN: Code duplicated, block: B:105:0x0323  */
    /* JADX WARN: Code duplicated, block: B:106:0x032f  */
    /* JADX WARN: Code duplicated, block: B:108:0x0337  */
    /* JADX WARN: Code duplicated, block: B:112:0x0354  */
    /* JADX WARN: Code duplicated, block: B:113:0x035b  */
    /* JADX WARN: Code duplicated, block: B:114:0x0362  */
    /* JADX WARN: Code duplicated, block: B:116:0x0372  */
    /* JADX WARN: Code duplicated, block: B:119:0x0391  */
    /* JADX WARN: Code duplicated, block: B:121:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:123:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:128:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:131:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:132:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:134:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:138:0x0405  */
    /* JADX WARN: Code duplicated, block: B:139:0x040b  */
    /* JADX WARN: Code duplicated, block: B:140:0x0411  */
    /* JADX WARN: Code duplicated, block: B:142:0x0438  */
    /* JADX WARN: Code duplicated, block: B:144:0x047b  */
    /* JADX WARN: Code duplicated, block: B:148:0x0499  */
    /* JADX WARN: Code duplicated, block: B:153:0x04ce  */
    /* JADX WARN: Code duplicated, block: B:156:0x04de  */
    /* JADX WARN: Code duplicated, block: B:160:0x0508  */
    /* JADX WARN: Code duplicated, block: B:162:0x0511  */
    /* JADX WARN: Code duplicated, block: B:167:0x0522  */
    /* JADX WARN: Code duplicated, block: B:174:0x0540  */
    /* JADX WARN: Code duplicated, block: B:177:0x0554  */
    /* JADX WARN: Code duplicated, block: B:179:0x055c  */
    /* JADX WARN: Code duplicated, block: B:180:0x0580 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:181:0x0582  */
    /* JADX WARN: Code duplicated, block: B:183:0x0596  */
    /* JADX WARN: Code duplicated, block: B:195:0x04b3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:199:0x01aa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:200:0x0310 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:201:0x03cb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:214:0x01d7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:224:0x033a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:227:0x03f3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:229:0x03f3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:231:0x05aa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:232:0x051c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:234:0x059b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:236:0x059b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:238:0x04fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:239:0x0534 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:240:0x052d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:241:0x053c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:243:0x04d8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:244:0x04d8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:35:0x0104  */
    /* JADX WARN: Code duplicated, block: B:37:0x0112  */
    /* JADX WARN: Code duplicated, block: B:40:0x0130  */
    /* JADX WARN: Code duplicated, block: B:42:0x0144  */
    /* JADX WARN: Code duplicated, block: B:44:0x0161  */
    /* JADX WARN: Code duplicated, block: B:47:0x0173  */
    /* JADX WARN: Code duplicated, block: B:49:0x0192  */
    /* JADX WARN: Code duplicated, block: B:51:0x019f  */
    /* JADX WARN: Code duplicated, block: B:56:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:57:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:60:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:61:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:63:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:66:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:68:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:70:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:71:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:72:0x0202  */
    /* JADX WARN: Code duplicated, block: B:73:0x0209  */
    /* JADX WARN: Code duplicated, block: B:75:0x0217  */
    /* JADX WARN: Code duplicated, block: B:76:0x021b  */
    /* JADX WARN: Code duplicated, block: B:79:0x0247  */
    /* JADX WARN: Code duplicated, block: B:81:0x0257  */
    /* JADX WARN: Code duplicated, block: B:84:0x0284  */
    /* JADX WARN: Code duplicated, block: B:86:0x0298  */
    /* JADX WARN: Code duplicated, block: B:87:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:89:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:92:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:94:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:96:0x0305  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.security.KeyStoreSpi
    public void engineLoad(InputStream inputStream, char[] cArr) throws IOException {
        char[] cArr2;
        boolean z;
        boolean z2;
        int i;
        SafeBag safeBag;
        CertBag certBag;
        Certificate certificateGenerateCertificate;
        ASN1OctetString aSN1OctetString;
        String string;
        Enumeration objects;
        ASN1ObjectIdentifier aSN1ObjectIdentifier;
        ASN1Set aSN1Set;
        ASN1Primitive aSN1Primitive;
        PKCS12BagAttributeCarrier pKCS12BagAttributeCarrier;
        ASN1Encodable bagAttribute;
        ContentInfo[] contentInfo;
        int i2;
        boolean z3;
        boolean z4;
        ASN1Sequence aSN1Sequence;
        int i3;
        SafeBag safeBag2;
        ASN1Sequence aSN1Sequence2;
        int i4;
        PrivateKey privateKey;
        PKCS12BagAttributeCarrier pKCS12BagAttributeCarrier2;
        Enumeration objects2;
        ASN1OctetString aSN1OctetString2;
        String string2;
        String str;
        ASN1ObjectIdentifier aSN1ObjectIdentifier2;
        ASN1Set aSN1Set2;
        ASN1Primitive aSN1Primitive2;
        ASN1Encodable bagAttribute2;
        PrivateKey privateKeyUnwrapKey;
        PKCS12BagAttributeCarrier pKCS12BagAttributeCarrier3;
        Enumeration objects3;
        ASN1OctetString aSN1OctetString3;
        String string3;
        String str2;
        ASN1ObjectIdentifier aSN1ObjectIdentifier3;
        ASN1Set aSN1Set3;
        ASN1Primitive aSN1Primitive3;
        ASN1Encodable bagAttribute3;
        ASN1Sequence aSN1Sequence3;
        int i5;
        SafeBag safeBag3;
        boolean z5;
        PrivateKey privateKeyUnwrapKey2;
        PKCS12BagAttributeCarrier pKCS12BagAttributeCarrier4;
        String str3;
        ASN1OctetString aSN1OctetString4;
        String str4;
        Enumeration objects4;
        String str5;
        ASN1ObjectIdentifier aSN1ObjectIdentifier4;
        ASN1Set aSN1Set4;
        ASN1Primitive aSN1Primitive4;
        ASN1Encodable bagAttribute4;
        if (inputStream == null) {
            return;
        }
        if (cArr == null) {
            throw new NullPointerException("No password supplied for PKCS#12 KeyStore.");
        }
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
        bufferedInputStream.mark(10);
        if (bufferedInputStream.read() != 48) {
            throw new IOException("stream does not represent a PKCS12 key store");
        }
        bufferedInputStream.reset();
        Pfx pfx = Pfx.getInstance((ASN1Sequence) new ASN1InputStream(bufferedInputStream).readObject());
        ContentInfo authSafe = pfx.getAuthSafe();
        Vector vector = new Vector();
        int i6 = 0;
        if (pfx.getMacData() != null) {
            MacData macData = pfx.getMacData();
            DigestInfo mac = macData.getMac();
            this.macAlgorithm = mac.getAlgorithmId();
            byte[] salt = macData.getSalt();
            this.itCount = validateIterationCount(macData.getIterationCount());
            this.saltLength = salt.length;
            byte[] octets = ((ASN1OctetString) authSafe.getContent()).getOctets();
            try {
                cArr2 = cArr;
                byte[] bArrCalculatePbeMac = calculatePbeMac(this.macAlgorithm.getAlgorithm(), salt, this.itCount, cArr2, false, octets);
                byte[] digest = mac.getDigest();
                if (!Arrays.constantTimeAreEqual(bArrCalculatePbeMac, digest)) {
                    if (cArr2.length > 0) {
                        throw new IOException("PKCS12 key store mac invalid - wrong password or corrupted file.");
                    }
                    if (!Arrays.constantTimeAreEqual(calculatePbeMac(this.macAlgorithm.getAlgorithm(), salt, this.itCount, cArr2, true, octets), digest)) {
                        throw new IOException("PKCS12 key store mac invalid - wrong password or corrupted file.");
                    }
                    z = true;
                }
                this.keys = new IgnoresCaseHashtable();
                this.localIds = new Hashtable();
                if (authSafe.getContentType().equals(data)) {
                    contentInfo = AuthenticatedSafe.getInstance(new ASN1InputStream(((ASN1OctetString) authSafe.getContent()).getOctets()).readObject()).getContentInfo();
                    i2 = 0;
                    z2 = false;
                    while (i2 != contentInfo.length) {
                        if (contentInfo[i2].getContentType().equals(data)) {
                            aSN1Sequence3 = (ASN1Sequence) new ASN1InputStream(((ASN1OctetString) contentInfo[i2].getContent()).getOctets()).readObject();
                            i5 = i6;
                            while (i5 != aSN1Sequence3.size()) {
                                safeBag3 = SafeBag.getInstance(aSN1Sequence3.getObjectAt(i5));
                                if (safeBag3.getBagId().equals(pkcs8ShroudedKeyBag)) {
                                    EncryptedPrivateKeyInfo encryptedPrivateKeyInfo = EncryptedPrivateKeyInfo.getInstance(safeBag3.getBagValue());
                                    privateKeyUnwrapKey2 = unwrapKey(encryptedPrivateKeyInfo.getEncryptionAlgorithm(), encryptedPrivateKeyInfo.getEncryptedData(), cArr2, z);
                                    pKCS12BagAttributeCarrier4 = (PKCS12BagAttributeCarrier) privateKeyUnwrapKey2;
                                    if (safeBag3.getBagAttributes() != null) {
                                        objects4 = safeBag3.getBagAttributes().getObjects();
                                        str5 = null;
                                        aSN1OctetString4 = null;
                                        while (objects4.hasMoreElements()) {
                                            ASN1Sequence aSN1Sequence4 = (ASN1Sequence) objects4.nextElement();
                                            aSN1ObjectIdentifier4 = (ASN1ObjectIdentifier) aSN1Sequence4.getObjectAt(i6);
                                            boolean z6 = z;
                                            aSN1Set4 = (ASN1Set) aSN1Sequence4.getObjectAt(1);
                                            if (aSN1Set4.size() > 0) {
                                                aSN1Primitive4 = (ASN1Primitive) aSN1Set4.getObjectAt(0);
                                                bagAttribute4 = pKCS12BagAttributeCarrier4.getBagAttribute(aSN1ObjectIdentifier4);
                                                if (bagAttribute4 != null) {
                                                    pKCS12BagAttributeCarrier4.setBagAttribute(aSN1ObjectIdentifier4, aSN1Primitive4);
                                                } else if (!bagAttribute4.toASN1Primitive().equals(aSN1Primitive4)) {
                                                    throw new IOException("attempt to add existing attribute with different value");
                                                }
                                            } else {
                                                aSN1Primitive4 = null;
                                            }
                                            if (aSN1ObjectIdentifier4.equals(pkcs_9_at_friendlyName)) {
                                                String string4 = ((DERBMPString) aSN1Primitive4).getString();
                                                this.keys.put(string4, privateKeyUnwrapKey2);
                                                str5 = string4;
                                            } else if (aSN1ObjectIdentifier4.equals(pkcs_9_at_localKeyId)) {
                                                aSN1OctetString4 = (ASN1OctetString) aSN1Primitive4;
                                            }
                                            z = z6;
                                            i6 = 0;
                                        }
                                        z5 = z;
                                        str3 = str5;
                                    } else {
                                        z5 = z;
                                        str3 = null;
                                        aSN1OctetString4 = null;
                                    }
                                    if (aSN1OctetString4 != null) {
                                        str4 = new String(Hex.encode(aSN1OctetString4.getOctets()));
                                        if (str3 == null) {
                                            this.keys.put(str4, privateKeyUnwrapKey2);
                                        } else {
                                            this.localIds.put(str3, str4);
                                        }
                                    } else {
                                        this.keys.put("unmarked", privateKeyUnwrapKey2);
                                        z2 = true;
                                    }
                                } else {
                                    z5 = z;
                                    if (safeBag3.getBagId().equals(certBag)) {
                                        vector.addElement(safeBag3);
                                    } else {
                                        System.out.println("extra in data " + safeBag3.getBagId());
                                        System.out.println(ASN1Dump.dumpAsString(safeBag3));
                                    }
                                }
                                i5++;
                                z = z5;
                                i6 = 0;
                            }
                            z4 = z;
                        } else {
                            z3 = z;
                            if (contentInfo[i2].getContentType().equals(encryptedData)) {
                                EncryptedData encryptedData = EncryptedData.getInstance(contentInfo[i2].getContent());
                                char[] cArr3 = cArr2;
                                z4 = z3;
                                cArr2 = cArr3;
                                aSN1Sequence = (ASN1Sequence) ASN1Primitive.fromByteArray(cryptData(false, encryptedData.getEncryptionAlgorithm(), cArr3, z3, encryptedData.getContent().getOctets()));
                                i3 = 0;
                                while (i3 != aSN1Sequence.size()) {
                                    safeBag2 = SafeBag.getInstance(aSN1Sequence.getObjectAt(i3));
                                    if (safeBag2.getBagId().equals(certBag)) {
                                        vector.addElement(safeBag2);
                                        aSN1Sequence2 = aSN1Sequence;
                                        i4 = i3;
                                    } else if (safeBag2.getBagId().equals(pkcs8ShroudedKeyBag)) {
                                        EncryptedPrivateKeyInfo encryptedPrivateKeyInfo2 = EncryptedPrivateKeyInfo.getInstance(safeBag2.getBagValue());
                                        privateKeyUnwrapKey = unwrapKey(encryptedPrivateKeyInfo2.getEncryptionAlgorithm(), encryptedPrivateKeyInfo2.getEncryptedData(), cArr2, z4);
                                        pKCS12BagAttributeCarrier3 = (PKCS12BagAttributeCarrier) privateKeyUnwrapKey;
                                        objects3 = safeBag2.getBagAttributes().getObjects();
                                        aSN1OctetString3 = null;
                                        string3 = null;
                                        while (objects3.hasMoreElements()) {
                                            ASN1Sequence aSN1Sequence5 = aSN1Sequence;
                                            ASN1Sequence aSN1Sequence6 = (ASN1Sequence) objects3.nextElement();
                                            int i7 = i3;
                                            aSN1ObjectIdentifier3 = (ASN1ObjectIdentifier) aSN1Sequence6.getObjectAt(0);
                                            Enumeration enumeration = objects3;
                                            aSN1Set3 = (ASN1Set) aSN1Sequence6.getObjectAt(1);
                                            if (aSN1Set3.size() > 0) {
                                                aSN1Primitive3 = (ASN1Primitive) aSN1Set3.getObjectAt(0);
                                                bagAttribute3 = pKCS12BagAttributeCarrier3.getBagAttribute(aSN1ObjectIdentifier3);
                                                if (bagAttribute3 != null) {
                                                    pKCS12BagAttributeCarrier3.setBagAttribute(aSN1ObjectIdentifier3, aSN1Primitive3);
                                                } else if (!bagAttribute3.toASN1Primitive().equals(aSN1Primitive3)) {
                                                    throw new IOException("attempt to add existing attribute with different value");
                                                }
                                            } else {
                                                aSN1Primitive3 = null;
                                            }
                                            if (aSN1ObjectIdentifier3.equals(pkcs_9_at_friendlyName)) {
                                                string3 = ((DERBMPString) aSN1Primitive3).getString();
                                                this.keys.put(string3, privateKeyUnwrapKey);
                                            } else if (aSN1ObjectIdentifier3.equals(pkcs_9_at_localKeyId)) {
                                                aSN1OctetString3 = (ASN1OctetString) aSN1Primitive3;
                                            }
                                            i3 = i7;
                                            aSN1Sequence = aSN1Sequence5;
                                            objects3 = enumeration;
                                        }
                                        aSN1Sequence2 = aSN1Sequence;
                                        i4 = i3;
                                        str2 = new String(Hex.encode(aSN1OctetString3.getOctets()));
                                        if (string3 == null) {
                                            this.keys.put(str2, privateKeyUnwrapKey);
                                        } else {
                                            this.localIds.put(string3, str2);
                                        }
                                    } else {
                                        aSN1Sequence2 = aSN1Sequence;
                                        i4 = i3;
                                        if (safeBag2.getBagId().equals(keyBag)) {
                                            privateKey = BouncyCastleProvider.getPrivateKey(PrivateKeyInfo.getInstance(safeBag2.getBagValue()));
                                            pKCS12BagAttributeCarrier2 = (PKCS12BagAttributeCarrier) privateKey;
                                            objects2 = safeBag2.getBagAttributes().getObjects();
                                            aSN1OctetString2 = null;
                                            string2 = null;
                                            while (objects2.hasMoreElements()) {
                                                ASN1Sequence aSN1Sequence7 = ASN1Sequence.getInstance(objects2.nextElement());
                                                aSN1ObjectIdentifier2 = ASN1ObjectIdentifier.getInstance(aSN1Sequence7.getObjectAt(0));
                                                Enumeration enumeration2 = objects2;
                                                aSN1Set2 = ASN1Set.getInstance(aSN1Sequence7.getObjectAt(1));
                                                if (aSN1Set2.size() > 0) {
                                                    aSN1Primitive2 = (ASN1Primitive) aSN1Set2.getObjectAt(0);
                                                    bagAttribute2 = pKCS12BagAttributeCarrier2.getBagAttribute(aSN1ObjectIdentifier2);
                                                    if (bagAttribute2 != null) {
                                                        pKCS12BagAttributeCarrier2.setBagAttribute(aSN1ObjectIdentifier2, aSN1Primitive2);
                                                    } else if (!bagAttribute2.toASN1Primitive().equals(aSN1Primitive2)) {
                                                        throw new IOException("attempt to add existing attribute with different value");
                                                    }
                                                    if (aSN1ObjectIdentifier2.equals(pkcs_9_at_friendlyName)) {
                                                        string2 = ((DERBMPString) aSN1Primitive2).getString();
                                                        this.keys.put(string2, privateKey);
                                                    } else if (aSN1ObjectIdentifier2.equals(pkcs_9_at_localKeyId)) {
                                                        aSN1OctetString2 = (ASN1OctetString) aSN1Primitive2;
                                                    }
                                                }
                                                objects2 = enumeration2;
                                            }
                                            str = new String(Hex.encode(aSN1OctetString2.getOctets()));
                                            if (string2 == null) {
                                                this.keys.put(str, privateKey);
                                            } else {
                                                this.localIds.put(string2, str);
                                            }
                                        } else {
                                            System.out.println("extra in encryptedData " + safeBag2.getBagId());
                                            System.out.println(ASN1Dump.dumpAsString(safeBag2));
                                        }
                                    }
                                    i3 = i4 + 1;
                                    aSN1Sequence = aSN1Sequence2;
                                }
                            } else {
                                z4 = z3;
                                System.out.println("extra " + contentInfo[i2].getContentType().getId());
                                System.out.println("extra " + ASN1Dump.dumpAsString(contentInfo[i2].getContent()));
                            }
                        }
                        i2++;
                        z = z4;
                        i6 = 0;
                    }
                } else {
                    z2 = false;
                }
                this.certs = new IgnoresCaseHashtable();
                this.chainCerts = new Hashtable();
                this.keyCerts = new Hashtable();
                for (i = 0; i != vector.size(); i++) {
                    safeBag = (SafeBag) vector.elementAt(i);
                    certBag = CertBag.getInstance(safeBag.getBagValue());
                    if (certBag.getCertId().equals(x509Certificate)) {
                        throw new RuntimeException("Unsupported certificate type: " + certBag.getCertId());
                    }
                    try {
                        certificateGenerateCertificate = this.certFact.generateCertificate(new ByteArrayInputStream(((ASN1OctetString) certBag.getCertValue()).getOctets()));
                        if (safeBag.getBagAttributes() != null) {
                            objects = safeBag.getBagAttributes().getObjects();
                            aSN1OctetString = null;
                            string = null;
                            while (objects.hasMoreElements()) {
                                ASN1Sequence aSN1Sequence8 = ASN1Sequence.getInstance(objects.nextElement());
                                aSN1ObjectIdentifier = ASN1ObjectIdentifier.getInstance(aSN1Sequence8.getObjectAt(0));
                                aSN1Set = ASN1Set.getInstance(aSN1Sequence8.getObjectAt(1));
                                if (aSN1Set.size() > 0) {
                                    aSN1Primitive = (ASN1Primitive) aSN1Set.getObjectAt(0);
                                    if (certificateGenerateCertificate instanceof PKCS12BagAttributeCarrier) {
                                        pKCS12BagAttributeCarrier = (PKCS12BagAttributeCarrier) certificateGenerateCertificate;
                                        bagAttribute = pKCS12BagAttributeCarrier.getBagAttribute(aSN1ObjectIdentifier);
                                        if (bagAttribute != null) {
                                            pKCS12BagAttributeCarrier.setBagAttribute(aSN1ObjectIdentifier, aSN1Primitive);
                                        } else if (!bagAttribute.toASN1Primitive().equals(aSN1Primitive)) {
                                            throw new IOException("attempt to add existing attribute with different value");
                                        }
                                    }
                                    if (aSN1ObjectIdentifier.equals(pkcs_9_at_friendlyName)) {
                                        string = ((DERBMPString) aSN1Primitive).getString();
                                    } else if (aSN1ObjectIdentifier.equals(pkcs_9_at_localKeyId)) {
                                        aSN1OctetString = (ASN1OctetString) aSN1Primitive;
                                    }
                                }
                            }
                        } else {
                            aSN1OctetString = null;
                            string = null;
                        }
                        this.chainCerts.put(new CertId(certificateGenerateCertificate.getPublicKey()), certificateGenerateCertificate);
                        if (z2) {
                            if (aSN1OctetString != null) {
                                this.keyCerts.put(new String(Hex.encode(aSN1OctetString.getOctets())), certificateGenerateCertificate);
                            }
                            if (string != null) {
                                this.certs.put(string, certificateGenerateCertificate);
                            }
                        } else if (this.keyCerts.isEmpty()) {
                            String str6 = new String(Hex.encode(createSubjectKeyId(certificateGenerateCertificate.getPublicKey()).getKeyIdentifier()));
                            this.keyCerts.put(str6, certificateGenerateCertificate);
                            IgnoresCaseHashtable ignoresCaseHashtable = this.keys;
                            ignoresCaseHashtable.put(str6, ignoresCaseHashtable.remove("unmarked"));
                        }
                    } catch (Exception e) {
                        throw new RuntimeException(e.toString());
                    }
                }
            } catch (IOException e2) {
                throw e2;
            } catch (Exception e3) {
                throw new IOException("error constructing MAC: " + e3.toString());
            }
        }
        cArr2 = cArr;
        z = false;
        this.keys = new IgnoresCaseHashtable();
        this.localIds = new Hashtable();
        if (authSafe.getContentType().equals(data)) {
            contentInfo = AuthenticatedSafe.getInstance(new ASN1InputStream(((ASN1OctetString) authSafe.getContent()).getOctets()).readObject()).getContentInfo();
            i2 = 0;
            z2 = false;
            while (i2 != contentInfo.length) {
                if (contentInfo[i2].getContentType().equals(data)) {
                    aSN1Sequence3 = (ASN1Sequence) new ASN1InputStream(((ASN1OctetString) contentInfo[i2].getContent()).getOctets()).readObject();
                    i5 = i6;
                    while (i5 != aSN1Sequence3.size()) {
                        safeBag3 = SafeBag.getInstance(aSN1Sequence3.getObjectAt(i5));
                        if (safeBag3.getBagId().equals(pkcs8ShroudedKeyBag)) {
                            EncryptedPrivateKeyInfo encryptedPrivateKeyInfo3 = EncryptedPrivateKeyInfo.getInstance(safeBag3.getBagValue());
                            privateKeyUnwrapKey2 = unwrapKey(encryptedPrivateKeyInfo3.getEncryptionAlgorithm(), encryptedPrivateKeyInfo3.getEncryptedData(), cArr2, z);
                            pKCS12BagAttributeCarrier4 = (PKCS12BagAttributeCarrier) privateKeyUnwrapKey2;
                            if (safeBag3.getBagAttributes() != null) {
                                objects4 = safeBag3.getBagAttributes().getObjects();
                                str5 = null;
                                aSN1OctetString4 = null;
                                while (objects4.hasMoreElements()) {
                                    ASN1Sequence aSN1Sequence9 = (ASN1Sequence) objects4.nextElement();
                                    aSN1ObjectIdentifier4 = (ASN1ObjectIdentifier) aSN1Sequence9.getObjectAt(i6);
                                    boolean z7 = z;
                                    aSN1Set4 = (ASN1Set) aSN1Sequence9.getObjectAt(1);
                                    if (aSN1Set4.size() > 0) {
                                        aSN1Primitive4 = (ASN1Primitive) aSN1Set4.getObjectAt(0);
                                        bagAttribute4 = pKCS12BagAttributeCarrier4.getBagAttribute(aSN1ObjectIdentifier4);
                                        if (bagAttribute4 != null) {
                                            pKCS12BagAttributeCarrier4.setBagAttribute(aSN1ObjectIdentifier4, aSN1Primitive4);
                                        } else if (!bagAttribute4.toASN1Primitive().equals(aSN1Primitive4)) {
                                            throw new IOException("attempt to add existing attribute with different value");
                                        }
                                    } else {
                                        aSN1Primitive4 = null;
                                    }
                                    if (aSN1ObjectIdentifier4.equals(pkcs_9_at_friendlyName)) {
                                        String string5 = ((DERBMPString) aSN1Primitive4).getString();
                                        this.keys.put(string5, privateKeyUnwrapKey2);
                                        str5 = string5;
                                    } else if (aSN1ObjectIdentifier4.equals(pkcs_9_at_localKeyId)) {
                                        aSN1OctetString4 = (ASN1OctetString) aSN1Primitive4;
                                    }
                                    z = z7;
                                    i6 = 0;
                                }
                                z5 = z;
                                str3 = str5;
                            } else {
                                z5 = z;
                                str3 = null;
                                aSN1OctetString4 = null;
                            }
                            if (aSN1OctetString4 != null) {
                                str4 = new String(Hex.encode(aSN1OctetString4.getOctets()));
                                if (str3 == null) {
                                    this.keys.put(str4, privateKeyUnwrapKey2);
                                } else {
                                    this.localIds.put(str3, str4);
                                }
                            } else {
                                this.keys.put("unmarked", privateKeyUnwrapKey2);
                                z2 = true;
                            }
                        } else {
                            z5 = z;
                            if (safeBag3.getBagId().equals(certBag)) {
                                vector.addElement(safeBag3);
                            } else {
                                System.out.println("extra in data " + safeBag3.getBagId());
                                System.out.println(ASN1Dump.dumpAsString(safeBag3));
                            }
                        }
                        i5++;
                        z = z5;
                        i6 = 0;
                    }
                    z4 = z;
                } else {
                    z3 = z;
                    if (contentInfo[i2].getContentType().equals(encryptedData)) {
                        EncryptedData encryptedData2 = EncryptedData.getInstance(contentInfo[i2].getContent());
                        char[] cArr4 = cArr2;
                        z4 = z3;
                        cArr2 = cArr4;
                        aSN1Sequence = (ASN1Sequence) ASN1Primitive.fromByteArray(cryptData(false, encryptedData2.getEncryptionAlgorithm(), cArr4, z3, encryptedData2.getContent().getOctets()));
                        i3 = 0;
                        while (i3 != aSN1Sequence.size()) {
                            safeBag2 = SafeBag.getInstance(aSN1Sequence.getObjectAt(i3));
                            if (safeBag2.getBagId().equals(certBag)) {
                                vector.addElement(safeBag2);
                                aSN1Sequence2 = aSN1Sequence;
                                i4 = i3;
                            } else if (safeBag2.getBagId().equals(pkcs8ShroudedKeyBag)) {
                                EncryptedPrivateKeyInfo encryptedPrivateKeyInfo4 = EncryptedPrivateKeyInfo.getInstance(safeBag2.getBagValue());
                                privateKeyUnwrapKey = unwrapKey(encryptedPrivateKeyInfo4.getEncryptionAlgorithm(), encryptedPrivateKeyInfo4.getEncryptedData(), cArr2, z4);
                                pKCS12BagAttributeCarrier3 = (PKCS12BagAttributeCarrier) privateKeyUnwrapKey;
                                objects3 = safeBag2.getBagAttributes().getObjects();
                                aSN1OctetString3 = null;
                                string3 = null;
                                while (objects3.hasMoreElements()) {
                                    ASN1Sequence aSN1Sequence10 = aSN1Sequence;
                                    ASN1Sequence aSN1Sequence11 = (ASN1Sequence) objects3.nextElement();
                                    int i8 = i3;
                                    aSN1ObjectIdentifier3 = (ASN1ObjectIdentifier) aSN1Sequence11.getObjectAt(0);
                                    Enumeration enumeration3 = objects3;
                                    aSN1Set3 = (ASN1Set) aSN1Sequence11.getObjectAt(1);
                                    if (aSN1Set3.size() > 0) {
                                        aSN1Primitive3 = (ASN1Primitive) aSN1Set3.getObjectAt(0);
                                        bagAttribute3 = pKCS12BagAttributeCarrier3.getBagAttribute(aSN1ObjectIdentifier3);
                                        if (bagAttribute3 != null) {
                                            pKCS12BagAttributeCarrier3.setBagAttribute(aSN1ObjectIdentifier3, aSN1Primitive3);
                                        } else if (!bagAttribute3.toASN1Primitive().equals(aSN1Primitive3)) {
                                            throw new IOException("attempt to add existing attribute with different value");
                                        }
                                    } else {
                                        aSN1Primitive3 = null;
                                    }
                                    if (aSN1ObjectIdentifier3.equals(pkcs_9_at_friendlyName)) {
                                        string3 = ((DERBMPString) aSN1Primitive3).getString();
                                        this.keys.put(string3, privateKeyUnwrapKey);
                                    } else if (aSN1ObjectIdentifier3.equals(pkcs_9_at_localKeyId)) {
                                        aSN1OctetString3 = (ASN1OctetString) aSN1Primitive3;
                                    }
                                    i3 = i8;
                                    aSN1Sequence = aSN1Sequence10;
                                    objects3 = enumeration3;
                                }
                                aSN1Sequence2 = aSN1Sequence;
                                i4 = i3;
                                str2 = new String(Hex.encode(aSN1OctetString3.getOctets()));
                                if (string3 == null) {
                                    this.keys.put(str2, privateKeyUnwrapKey);
                                } else {
                                    this.localIds.put(string3, str2);
                                }
                            } else {
                                aSN1Sequence2 = aSN1Sequence;
                                i4 = i3;
                                if (safeBag2.getBagId().equals(keyBag)) {
                                    privateKey = BouncyCastleProvider.getPrivateKey(PrivateKeyInfo.getInstance(safeBag2.getBagValue()));
                                    pKCS12BagAttributeCarrier2 = (PKCS12BagAttributeCarrier) privateKey;
                                    objects2 = safeBag2.getBagAttributes().getObjects();
                                    aSN1OctetString2 = null;
                                    string2 = null;
                                    while (objects2.hasMoreElements()) {
                                        ASN1Sequence aSN1Sequence12 = ASN1Sequence.getInstance(objects2.nextElement());
                                        aSN1ObjectIdentifier2 = ASN1ObjectIdentifier.getInstance(aSN1Sequence12.getObjectAt(0));
                                        Enumeration enumeration4 = objects2;
                                        aSN1Set2 = ASN1Set.getInstance(aSN1Sequence12.getObjectAt(1));
                                        if (aSN1Set2.size() > 0) {
                                            aSN1Primitive2 = (ASN1Primitive) aSN1Set2.getObjectAt(0);
                                            bagAttribute2 = pKCS12BagAttributeCarrier2.getBagAttribute(aSN1ObjectIdentifier2);
                                            if (bagAttribute2 != null) {
                                                pKCS12BagAttributeCarrier2.setBagAttribute(aSN1ObjectIdentifier2, aSN1Primitive2);
                                            } else if (!bagAttribute2.toASN1Primitive().equals(aSN1Primitive2)) {
                                                throw new IOException("attempt to add existing attribute with different value");
                                            }
                                            if (aSN1ObjectIdentifier2.equals(pkcs_9_at_friendlyName)) {
                                                string2 = ((DERBMPString) aSN1Primitive2).getString();
                                                this.keys.put(string2, privateKey);
                                            } else if (aSN1ObjectIdentifier2.equals(pkcs_9_at_localKeyId)) {
                                                aSN1OctetString2 = (ASN1OctetString) aSN1Primitive2;
                                            }
                                        }
                                        objects2 = enumeration4;
                                    }
                                    str = new String(Hex.encode(aSN1OctetString2.getOctets()));
                                    if (string2 == null) {
                                        this.keys.put(str, privateKey);
                                    } else {
                                        this.localIds.put(string2, str);
                                    }
                                } else {
                                    System.out.println("extra in encryptedData " + safeBag2.getBagId());
                                    System.out.println(ASN1Dump.dumpAsString(safeBag2));
                                }
                            }
                            i3 = i4 + 1;
                            aSN1Sequence = aSN1Sequence2;
                        }
                    } else {
                        z4 = z3;
                        System.out.println("extra " + contentInfo[i2].getContentType().getId());
                        System.out.println("extra " + ASN1Dump.dumpAsString(contentInfo[i2].getContent()));
                    }
                }
                i2++;
                z = z4;
                i6 = 0;
            }
        } else {
            z2 = false;
        }
        this.certs = new IgnoresCaseHashtable();
        this.chainCerts = new Hashtable();
        this.keyCerts = new Hashtable();
        while (i != vector.size()) {
            safeBag = (SafeBag) vector.elementAt(i);
            certBag = CertBag.getInstance(safeBag.getBagValue());
            if (certBag.getCertId().equals(x509Certificate)) {
                throw new RuntimeException("Unsupported certificate type: " + certBag.getCertId());
            }
            certificateGenerateCertificate = this.certFact.generateCertificate(new ByteArrayInputStream(((ASN1OctetString) certBag.getCertValue()).getOctets()));
            if (safeBag.getBagAttributes() != null) {
                objects = safeBag.getBagAttributes().getObjects();
                aSN1OctetString = null;
                string = null;
                while (objects.hasMoreElements()) {
                    ASN1Sequence aSN1Sequence13 = ASN1Sequence.getInstance(objects.nextElement());
                    aSN1ObjectIdentifier = ASN1ObjectIdentifier.getInstance(aSN1Sequence13.getObjectAt(0));
                    aSN1Set = ASN1Set.getInstance(aSN1Sequence13.getObjectAt(1));
                    if (aSN1Set.size() > 0) {
                        aSN1Primitive = (ASN1Primitive) aSN1Set.getObjectAt(0);
                        if (certificateGenerateCertificate instanceof PKCS12BagAttributeCarrier) {
                            pKCS12BagAttributeCarrier = (PKCS12BagAttributeCarrier) certificateGenerateCertificate;
                            bagAttribute = pKCS12BagAttributeCarrier.getBagAttribute(aSN1ObjectIdentifier);
                            if (bagAttribute != null) {
                                pKCS12BagAttributeCarrier.setBagAttribute(aSN1ObjectIdentifier, aSN1Primitive);
                            } else if (!bagAttribute.toASN1Primitive().equals(aSN1Primitive)) {
                                throw new IOException("attempt to add existing attribute with different value");
                            }
                        }
                        if (aSN1ObjectIdentifier.equals(pkcs_9_at_friendlyName)) {
                            string = ((DERBMPString) aSN1Primitive).getString();
                        } else if (aSN1ObjectIdentifier.equals(pkcs_9_at_localKeyId)) {
                            aSN1OctetString = (ASN1OctetString) aSN1Primitive;
                        }
                    }
                }
            } else {
                aSN1OctetString = null;
                string = null;
            }
            this.chainCerts.put(new CertId(certificateGenerateCertificate.getPublicKey()), certificateGenerateCertificate);
            if (z2) {
                if (aSN1OctetString != null) {
                    this.keyCerts.put(new String(Hex.encode(aSN1OctetString.getOctets())), certificateGenerateCertificate);
                }
                if (string != null) {
                    this.certs.put(string, certificateGenerateCertificate);
                }
            } else if (this.keyCerts.isEmpty()) {
                String str7 = new String(Hex.encode(createSubjectKeyId(certificateGenerateCertificate.getPublicKey()).getKeyIdentifier()));
                this.keyCerts.put(str7, certificateGenerateCertificate);
                IgnoresCaseHashtable ignoresCaseHashtable2 = this.keys;
                ignoresCaseHashtable2.put(str7, ignoresCaseHashtable2.remove("unmarked"));
            }
        }
    }

    @Override // java.security.KeyStoreSpi
    public void engineSetCertificateEntry(String str, Certificate certificate) throws KeyStoreException {
        if (this.keys.get(str) != null) {
            throw new KeyStoreException("There is a key entry with the name " + str + ".");
        }
        this.certs.put(str, certificate);
        this.chainCerts.put(new CertId(certificate.getPublicKey()), certificate);
    }

    @Override // java.security.KeyStoreSpi
    public void engineSetKeyEntry(String str, Key key, char[] cArr, Certificate[] certificateArr) throws KeyStoreException {
        boolean z = key instanceof PrivateKey;
        if (!z) {
            throw new KeyStoreException("PKCS12 does not support non-PrivateKeys");
        }
        if (z && certificateArr == null) {
            throw new KeyStoreException("no certificate chain for private key");
        }
        if (this.keys.get(str) != null) {
            engineDeleteEntry(str);
        }
        this.keys.put(str, key);
        if (certificateArr != null) {
            this.certs.put(str, certificateArr[0]);
            for (int i = 0; i != certificateArr.length; i++) {
                this.chainCerts.put(new CertId(certificateArr[i].getPublicKey()), certificateArr[i]);
            }
        }
    }

    @Override // java.security.KeyStoreSpi
    public void engineSetKeyEntry(String str, byte[] bArr, Certificate[] certificateArr) throws KeyStoreException {
        throw new RuntimeException("operation not supported");
    }

    @Override // java.security.KeyStoreSpi
    public int engineSize() {
        Hashtable hashtable = new Hashtable();
        Enumeration enumerationKeys = this.certs.keys();
        while (enumerationKeys.hasMoreElements()) {
            hashtable.put(enumerationKeys.nextElement(), "cert");
        }
        Enumeration enumerationKeys2 = this.keys.keys();
        while (enumerationKeys2.hasMoreElements()) {
            String str = (String) enumerationKeys2.nextElement();
            if (hashtable.get(str) == null) {
                hashtable.put(str, ExternalParsersConfigReaderMetKeys.METADATA_KEY_ATTR);
            }
        }
        return hashtable.size();
    }

    @Override // java.security.KeyStoreSpi
    public void engineStore(OutputStream outputStream, char[] cArr) throws IOException {
        doStore(outputStream, cArr, false);
    }

    @Override // java.security.KeyStoreSpi
    public void engineStore(KeyStore.LoadStoreParameter loadStoreParameter) throws NoSuchAlgorithmException, IOException, CertificateException {
        PKCS12StoreParameter pKCS12StoreParameter;
        char[] password;
        if (loadStoreParameter == null) {
            throw new IllegalArgumentException("'param' arg cannot be null");
        }
        boolean z = loadStoreParameter instanceof PKCS12StoreParameter;
        if (!z && !(loadStoreParameter instanceof JDKPKCS12StoreParameter)) {
            throw new IllegalArgumentException("No support for 'param' of type " + loadStoreParameter.getClass().getName());
        }
        if (z) {
            pKCS12StoreParameter = (PKCS12StoreParameter) loadStoreParameter;
        } else {
            JDKPKCS12StoreParameter jDKPKCS12StoreParameter = (JDKPKCS12StoreParameter) loadStoreParameter;
            pKCS12StoreParameter = new PKCS12StoreParameter(jDKPKCS12StoreParameter.getOutputStream(), loadStoreParameter.getProtectionParameter(), jDKPKCS12StoreParameter.isUseDEREncoding());
        }
        KeyStore.ProtectionParameter protectionParameter = loadStoreParameter.getProtectionParameter();
        if (protectionParameter == null) {
            password = null;
        } else {
            if (!(protectionParameter instanceof KeyStore.PasswordProtection)) {
                throw new IllegalArgumentException("No support for protection parameter of type " + protectionParameter.getClass().getName());
            }
            password = ((KeyStore.PasswordProtection) protectionParameter).getPassword();
        }
        doStore(pKCS12StoreParameter.getOutputStream(), password, pKCS12StoreParameter.isForDEREncoding());
    }

    @Override // org.bouncycastle.jce.interfaces.BCKeyStore
    public void setRandom(SecureRandom secureRandom) {
        this.random = secureRandom;
    }

    protected PrivateKey unwrapKey(AlgorithmIdentifier algorithmIdentifier, byte[] bArr, char[] cArr, boolean z) throws IOException {
        Cipher cipherCreateCipher;
        ASN1ObjectIdentifier algorithm = algorithmIdentifier.getAlgorithm();
        try {
            if (algorithm.on(PKCSObjectIdentifiers.pkcs_12PbeIds)) {
                PKCS12PBEParams pKCS12PBEParams = PKCS12PBEParams.getInstance(algorithmIdentifier.getParameters());
                PBEParameterSpec pBEParameterSpec = new PBEParameterSpec(pKCS12PBEParams.getIV(), validateIterationCount(pKCS12PBEParams.getIterations()));
                cipherCreateCipher = this.helper.createCipher(algorithm.getId());
                cipherCreateCipher.init(4, new PKCS12Key(cArr, z), pBEParameterSpec);
            } else {
                if (!algorithm.equals(PKCSObjectIdentifiers.id_PBES2)) {
                    throw new IOException("exception unwrapping private key - cannot recognise: " + algorithm);
                }
                cipherCreateCipher = createCipher(4, cArr, algorithmIdentifier);
            }
            return (PrivateKey) cipherCreateCipher.unwrap(bArr, "", 2);
        } catch (Exception e) {
            throw new IOException("exception unwrapping private key - " + e.toString());
        }
    }

    protected byte[] wrapKey(String str, Key key, PKCS12PBEParams pKCS12PBEParams, char[] cArr) throws IOException {
        PBEKeySpec pBEKeySpec = new PBEKeySpec(cArr);
        try {
            SecretKeyFactory secretKeyFactoryCreateSecretKeyFactory = this.helper.createSecretKeyFactory(str);
            PBEParameterSpec pBEParameterSpec = new PBEParameterSpec(pKCS12PBEParams.getIV(), pKCS12PBEParams.getIterations().intValue());
            Cipher cipherCreateCipher = this.helper.createCipher(str);
            cipherCreateCipher.init(3, secretKeyFactoryCreateSecretKeyFactory.generateSecret(pBEKeySpec), pBEParameterSpec);
            return cipherCreateCipher.wrap(key);
        } catch (Exception e) {
            throw new IOException("exception encrypting data - " + e.toString());
        }
    }
}
