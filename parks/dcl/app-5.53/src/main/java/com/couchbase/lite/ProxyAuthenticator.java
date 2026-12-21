package com.couchbase.lite;

import com.couchbase.lite.internal.BaseAuthenticator;
import com.couchbase.lite.internal.core.C4Replicator;
import com.couchbase.lite.internal.utils.Preconditions;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class ProxyAuthenticator extends BaseAuthenticator {
    private final char[] password;
    private final String username;

    public ProxyAuthenticator(String str, char[] cArr) {
        this.username = Preconditions.assertNotEmpty(str, "user name");
        int length = cArr == null ? 0 : cArr.length;
        if (length <= 0) {
            throw new IllegalArgumentException("empty password");
        }
        char[] cArr2 = new char[length];
        System.arraycopy(cArr, 0, cArr2, 0, length);
        this.password = cArr2;
    }

    public String getUsername() {
        return this.username;
    }

    public char[] getPassword() {
        char[] cArr = this.password;
        int length = cArr.length;
        char[] cArr2 = new char[length];
        System.arraycopy(cArr, 0, cArr2, 0, length);
        return cArr2;
    }

    public int hashCode() {
        return this.username.hashCode();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProxyAuthenticator)) {
            return false;
        }
        ProxyAuthenticator proxyAuthenticator = (ProxyAuthenticator) obj;
        if (this.username.equals(proxyAuthenticator.username)) {
            String str = new String(this.password);
            Charset charset = StandardCharsets.UTF_8;
            if (MessageDigest.isEqual(str.getBytes(charset), new String(proxyAuthenticator.password).getBytes(charset))) {
                return true;
            }
        }
        return false;
    }

    protected void finalize() throws Throwable {
        try {
            Arrays.fill(this.password, (char) 0);
        } finally {
            super.finalize();
        }
    }

    @Override // com.couchbase.lite.internal.BaseAuthenticator
    protected void authenticate(Map<String, Object> map) {
        Map map2 = (Map) map.get(C4Replicator.REPLICATOR_OPTION_AUTHENTICATION);
        if (map2 == null) {
            map2 = new HashMap();
            map.put(C4Replicator.REPLICATOR_OPTION_AUTHENTICATION, map2);
        }
        map2.put(C4Replicator.REPLICATOR_OPTION_PROXY_USER, this.username);
        map2.put(C4Replicator.REPLICATOR_OPTION_PROXY_PASS, this.password);
    }
}
