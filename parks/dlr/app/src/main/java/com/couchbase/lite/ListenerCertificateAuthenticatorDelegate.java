package com.couchbase.lite;

import java.security.cert.Certificate;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@FunctionalInterface
public interface ListenerCertificateAuthenticatorDelegate {
    boolean authenticate(List<Certificate> list);
}
