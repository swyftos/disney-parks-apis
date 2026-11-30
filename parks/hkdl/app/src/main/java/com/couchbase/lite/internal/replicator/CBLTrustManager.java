package com.couchbase.lite.internal.replicator;

import android.net.http.X509TrustManagerExtensions;
import com.couchbase.lite.LogDomain;
import com.couchbase.lite.internal.logging.Log;
import com.couchbase.lite.internal.utils.Fn;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class CBLTrustManager extends AbstractCBLTrustManager {
    public CBLTrustManager(X509Certificate x509Certificate, boolean z, Fn.Consumer<List<Certificate>> consumer) {
        super(x509Certificate, z, consumer);
    }

    public List<X509Certificate> checkServerTrusted(X509Certificate[] x509CertificateArr, String str, String str2) throws CertificateException {
        List<X509Certificate> listAsList = asList(x509CertificateArr);
        notifyListener(listAsList);
        if (useCBLTrustManagement()) {
            cBLServerTrustCheck(listAsList, str);
            return listAsList;
        }
        Log.d(LogDomain.NETWORK, "Extended trust check: %d, %s, %s", Integer.valueOf(listAsList.size()), str, str2);
        return new X509TrustManagerExtensions(getDefaultTrustManager()).checkServerTrusted(x509CertificateArr, str, str2);
    }
}
