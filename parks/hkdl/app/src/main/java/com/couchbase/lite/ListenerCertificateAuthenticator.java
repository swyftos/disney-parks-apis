package com.couchbase.lite;

import com.couchbase.lite.internal.core.InternalCertAuthenticator;
import java.security.cert.Certificate;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public class ListenerCertificateAuthenticator extends InternalCertAuthenticator {
    public ListenerCertificateAuthenticator(List<Certificate> list) {
        super(list, null);
    }

    public ListenerCertificateAuthenticator(ListenerCertificateAuthenticatorDelegate listenerCertificateAuthenticatorDelegate) {
        super(null, listenerCertificateAuthenticatorDelegate);
    }
}
