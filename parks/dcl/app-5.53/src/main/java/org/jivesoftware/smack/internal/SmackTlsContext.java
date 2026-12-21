package org.jivesoftware.smack.internal;

import javax.net.ssl.SSLContext;
import org.jivesoftware.smack.util.dns.SmackDaneVerifier;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public final class SmackTlsContext {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public final SmackDaneVerifier daneVerifier;
    public final SSLContext sslContext;

    public SmackTlsContext(SSLContext sSLContext, SmackDaneVerifier smackDaneVerifier) {
        this.sslContext = sSLContext;
        this.daneVerifier = smackDaneVerifier;
    }
}
