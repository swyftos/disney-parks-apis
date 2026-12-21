package com.couchbase.lite;

import com.couchbase.lite.internal.BaseAuthenticator;
import com.couchbase.lite.internal.core.C4Replicator;
import com.couchbase.lite.internal.utils.Preconditions;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class BasicAuthenticator extends BaseAuthenticator implements Authenticator {
    private final char[] password;
    private final String username;

    public BasicAuthenticator(String str, char[] cArr) {
        this.username = (String) Preconditions.assertNotNull(str, C4Replicator.REPLICATOR_AUTH_USER_NAME);
        Preconditions.assertNotNull(cArr, C4Replicator.REPLICATOR_AUTH_PASSWORD);
        char[] cArr2 = new char[cArr.length];
        this.password = cArr2;
        System.arraycopy(cArr, 0, cArr2, 0, cArr2.length);
    }

    public String getUsername() {
        return this.username;
    }

    @Deprecated
    public String getPassword() {
        return new String(this.password);
    }

    public char[] getPasswordChars() {
        char[] cArr = this.password;
        int length = cArr.length;
        char[] cArr2 = new char[length];
        System.arraycopy(cArr, 0, cArr2, 0, length);
        return cArr2;
    }

    protected void finalize() throws Throwable {
        try {
            char[] cArr = this.password;
            if (cArr != null) {
                Arrays.fill(cArr, (char) 0);
            }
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
        map2.put("type", "Basic");
        map2.put(C4Replicator.REPLICATOR_AUTH_USER_NAME, this.username);
        map2.put(C4Replicator.REPLICATOR_AUTH_PASSWORD, this.password);
    }
}
