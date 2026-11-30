package com.couchbase.lite;

import com.couchbase.lite.internal.BaseAuthenticator;
import com.couchbase.lite.internal.core.C4Replicator;
import com.couchbase.lite.internal.replicator.AbstractCBLWebSocket;
import com.couchbase.lite.internal.replicator.CBLKeyManager;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class ClientCertificateAuthenticator extends BaseAuthenticator implements Authenticator {
    private final TLSIdentity identity;
    private CBLKeyManager keyManager;

    public ClientCertificateAuthenticator(TLSIdentity tLSIdentity) {
        this.identity = tLSIdentity;
    }

    public TLSIdentity getIdentity() {
        return this.identity;
    }

    CBLKeyManager getKeyManager() {
        return this.keyManager;
    }

    @Override // com.couchbase.lite.internal.BaseAuthenticator
    protected void authenticate(Map<String, Object> map) {
        this.keyManager = new CBLKeyManager(this.identity);
        Map map2 = (Map) map.get("auth");
        if (map2 == null) {
            map2 = new HashMap();
            map.put("auth", map2);
        }
        map2.put("type", C4Replicator.AUTH_TYPE_CLIENT_CERT);
        map2.put(C4Replicator.REPLICATOR_AUTH_CLIENT_CERT_KEY, Long.valueOf(AbstractCBLWebSocket.addKeyManager(this.keyManager)));
    }
}
