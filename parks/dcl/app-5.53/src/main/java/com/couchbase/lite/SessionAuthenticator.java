package com.couchbase.lite;

import com.couchbase.lite.internal.BaseAuthenticator;
import com.couchbase.lite.internal.core.C4Replicator;
import com.couchbase.lite.internal.utils.Preconditions;
import com.couchbase.lite.internal.utils.StringUtils;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class SessionAuthenticator extends BaseAuthenticator implements Authenticator {
    private static final String DEFAULT_SYNC_GATEWAY_SESSION_ID_NAME = "SyncGatewaySession";
    private final String cookieName;
    private final String sessionID;

    public SessionAuthenticator(String str) {
        this(str, DEFAULT_SYNC_GATEWAY_SESSION_ID_NAME);
    }

    public SessionAuthenticator(String str, String str2) {
        this.sessionID = (String) Preconditions.assertNotNull(str, "sessionID");
        this.cookieName = str2 == null ? DEFAULT_SYNC_GATEWAY_SESSION_ID_NAME : str2;
    }

    public String getSessionID() {
        return this.sessionID;
    }

    public String getCookieName() {
        return this.cookieName;
    }

    @Override // com.couchbase.lite.internal.BaseAuthenticator
    protected void authenticate(Map<String, Object> map) {
        StringBuilder sb = new StringBuilder(this.cookieName);
        sb.append('=');
        sb.append(this.sessionID);
        String str = (String) map.get(C4Replicator.REPLICATOR_OPTION_COOKIES);
        if (!StringUtils.isEmpty(str)) {
            sb.append("; ");
            sb.append(str);
        }
        map.put(C4Replicator.REPLICATOR_OPTION_COOKIES, sb.toString());
    }
}
