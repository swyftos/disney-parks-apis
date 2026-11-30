package com.couchbase.lite;

import java.security.cert.Certificate;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@FunctionalInterface
public interface ListenerCertificateAuthenticatorDelegate {
    boolean authenticate(List<Certificate> list);
}
