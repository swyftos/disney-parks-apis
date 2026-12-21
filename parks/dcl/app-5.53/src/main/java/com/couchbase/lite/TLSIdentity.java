package com.couchbase.lite;

import com.couchbase.lite.internal.BaseTLSIdentity;
import com.couchbase.lite.internal.KeyStoreManager;
import com.couchbase.lite.internal.core.C4KeyPair;
import com.couchbase.lite.internal.utils.Fn;
import com.couchbase.lite.internal.utils.Preconditions;
import java.security.PrivateKey;
import java.security.cert.Certificate;
import java.security.interfaces.RSAKey;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class TLSIdentity extends BaseTLSIdentity {
    public static TLSIdentity getIdentity(String str) throws CouchbaseLiteException {
        Preconditions.assertNotNull(str, "alias");
        List<Certificate> certificateChain = BaseTLSIdentity.getManager().getCertificateChain(null, str);
        if (certificateChain == null) {
            com.couchbase.lite.internal.logging.Log.i(LogDomain.LISTENER, "No cert chain for: " + str);
            return null;
        }
        PrivateKey key = BaseTLSIdentity.getManager().getKey(null, str, null);
        if (key == null) {
            com.couchbase.lite.internal.logging.Log.i(LogDomain.LISTENER, "No private key for: " + str);
            return null;
        }
        return new TLSIdentity(str, C4KeyPair.createKeyPair(null, str, null, KeyStoreManager.KeyAlgorithm.RSA, KeyStoreManager.KeySize.getKeySize(((RSAKey) key).getModulus().bitLength()), null), certificateChain);
    }

    public static TLSIdentity createIdentity(boolean z, Map<String, String> map, Date date, String str) throws CouchbaseLiteException {
        Preconditions.assertNotNull(map, "attributes");
        Preconditions.assertNotNull(str, "alias");
        KeyStoreManager.checkAlias(str);
        BaseTLSIdentity.getManager().createSelfSignedCertEntry(null, str, null, z, map, date);
        TLSIdentity identity = getIdentity(str);
        if (identity != null) {
            return identity;
        }
        throw new CouchbaseLiteException("Could not find new identity in the KeyStore", CBLError.Domain.CBLITE, 22);
    }

    static TLSIdentity getAnonymousIdentity(String str) throws CouchbaseLiteException {
        String str2 = KeyStoreManager.ANON_IDENTITY_ALIAS + str;
        KeyStoreManager keyStoreManager = KeyStoreManager.getInstance();
        if (keyStoreManager.findAlias(null, str2)) {
            return getIdentity(str2);
        }
        HashMap map = new HashMap();
        map.put(BaseTLSIdentity.CERT_ATTRIBUTE_COMMON_NAME, KeyStoreManager.ANON_COMMON_NAME);
        keyStoreManager.createSelfSignedCertEntry(null, str2, null, true, map, null);
        return getIdentity(str2);
    }

    static void deleteIdentity(final String str) throws CouchbaseLiteException {
        KeyStoreManager manager = BaseTLSIdentity.getManager();
        Objects.requireNonNull(str);
        manager.deleteEntries(null, new Fn.Predicate() { // from class: com.couchbase.lite.TLSIdentity$$ExternalSyntheticLambda0
            @Override // com.couchbase.lite.internal.utils.Fn.Predicate
            public final boolean test(Object obj) {
                return str.equals((String) obj);
            }
        });
    }

    private TLSIdentity(String str, C4KeyPair c4KeyPair, List<Certificate> list) {
        super(str, c4KeyPair, list);
    }
}
