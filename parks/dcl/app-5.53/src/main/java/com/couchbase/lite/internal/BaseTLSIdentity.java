package com.couchbase.lite.internal;

import com.couchbase.lite.internal.core.C4KeyPair;
import com.couchbase.lite.internal.utils.Preconditions;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class BaseTLSIdentity implements AutoCloseable {
    public static final String CERT_ATTRIBUTE_COMMON_NAME = "CN";
    public static final String CERT_ATTRIBUTE_COUNTRY = "C";
    public static final String CERT_ATTRIBUTE_EMAIL_ADDRESS = "rfc822Name";
    public static final String CERT_ATTRIBUTE_GIVEN_NAME = "GN";
    public static final String CERT_ATTRIBUTE_HOSTNAME = "dNSName";
    public static final String CERT_ATTRIBUTE_IP_ADDRESS = "iPAddress";
    public static final String CERT_ATTRIBUTE_LOCALITY = "L";
    public static final String CERT_ATTRIBUTE_ORGANIZATION = "O";
    public static final String CERT_ATTRIBUTE_ORGANIZATION_UNIT = "OU";
    public static final String CERT_ATTRIBUTE_POSTAL_ADDRESS = "postalAddress";
    public static final String CERT_ATTRIBUTE_POSTAL_CODE = "postalCode";
    public static final String CERT_ATTRIBUTE_PSEUDONYM = "pseudonym";
    public static final String CERT_ATTRIBUTE_REGISTERED_ID = "registeredID";
    public static final String CERT_ATTRIBUTE_STATE_OR_PROVINCE = "ST";
    public static final String CERT_ATTRIBUTE_SURNAME = "SN";
    public static final String CERT_ATTRIBUTE_URL = "uniformResourceIdentifier";
    private final List<Certificate> certificates;
    private final String keyAlias;
    private final C4KeyPair keyPair;

    public static String getAlias(BaseTLSIdentity baseTLSIdentity) {
        if (baseTLSIdentity == null) {
            return null;
        }
        return baseTLSIdentity.getAlias();
    }

    public static Certificate getCert(BaseTLSIdentity baseTLSIdentity) {
        if (baseTLSIdentity == null) {
            return null;
        }
        return baseTLSIdentity.getCert();
    }

    protected static KeyStoreManager getManager() {
        return KeyStoreManager.getInstance();
    }

    protected BaseTLSIdentity(String str, C4KeyPair c4KeyPair, List<Certificate> list) {
        this.keyAlias = (String) Preconditions.assertNotNull(str, "key alias");
        this.keyPair = (C4KeyPair) Preconditions.assertNotNull(c4KeyPair, "key pair");
        this.certificates = (List) Preconditions.assertNotEmpty(list, "cert chain");
    }

    @Override // java.lang.AutoCloseable
    public void close() throws Exception {
        this.keyPair.close();
    }

    public List<Certificate> getCerts() {
        return this.certificates;
    }

    public Date getExpiration() {
        return ((X509Certificate) getCert()).getNotAfter();
    }

    public C4KeyPair getKeyPair() {
        return this.keyPair;
    }

    String getAlias() {
        return this.keyAlias;
    }

    Certificate getCert() {
        return this.certificates.get(0);
    }
}
