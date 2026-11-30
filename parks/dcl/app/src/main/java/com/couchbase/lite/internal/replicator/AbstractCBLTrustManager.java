package com.couchbase.lite.internal.replicator;

import androidx.compose.animation.core.MutatorMutex$$ExternalSyntheticBackportWithForwarding0;
import com.couchbase.lite.LogDomain;
import com.couchbase.lite.internal.logging.Log;
import com.couchbase.lite.internal.utils.Fn;
import com.couchbase.lite.internal.utils.StringUtils;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractCBLTrustManager implements X509TrustManager {
    private final boolean acceptOnlySelfSignedServerCertificate;
    private final AtomicReference<X509TrustManager> defaultTrustManager = new AtomicReference<>();
    private final X509Certificate pinnedServerCertificate;
    private final Fn.Consumer<List<Certificate>> serverCertsListener;

    public AbstractCBLTrustManager(X509Certificate x509Certificate, boolean z, Fn.Consumer<List<Certificate>> consumer) {
        this.pinnedServerCertificate = x509Certificate;
        this.acceptOnlySelfSignedServerCertificate = z;
        this.serverCertsListener = consumer;
    }

    @Override // javax.net.ssl.X509TrustManager
    public X509Certificate[] getAcceptedIssuers() {
        return useCBLTrustManagement() ? new X509Certificate[0] : getDefaultTrustManager().getAcceptedIssuers();
    }

    @Override // javax.net.ssl.X509TrustManager
    public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) {
        throw new UnsupportedOperationException("checkClientTrusted(X509Certificate[], String) not supported for client");
    }

    @Override // javax.net.ssl.X509TrustManager
    public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        List<X509Certificate> listAsList = asList(x509CertificateArr);
        notifyListener(listAsList);
        if (useCBLTrustManagement()) {
            cBLServerTrustCheck(listAsList, str);
        } else {
            Log.d(LogDomain.NETWORK, "Default trust check: %d, %s", Integer.valueOf(x509CertificateArr == null ? 0 : x509CertificateArr.length), str);
            getDefaultTrustManager().checkServerTrusted(x509CertificateArr, str);
        }
    }

    protected final void cBLServerTrustCheck(List<X509Certificate> list, String str) throws CertificateException {
        int i = 0;
        Log.d(LogDomain.NETWORK, "CBL trust check: %d, %s", Integer.valueOf(list == null ? 0 : list.size()), str);
        if (list == null || list.isEmpty()) {
            throw new IllegalArgumentException("No server certificates");
        }
        if (StringUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Empty auth type");
        }
        X509Certificate x509Certificate = list.get(0);
        x509Certificate.checkValidity();
        if (this.pinnedServerCertificate == null) {
            if (list.size() != 1 || !isSelfSignedCertificate(x509Certificate)) {
                throw new CertificateException("Server did not present the expected single, self-signed certificate");
            }
        } else {
            while (!this.pinnedServerCertificate.equals(x509Certificate)) {
                i++;
                if (i < list.size()) {
                    x509Certificate = list.get(i);
                    x509Certificate.checkValidity();
                } else {
                    throw new CertificateException("The pinned certificate did not match any certificate in the server chain");
                }
            }
        }
    }

    protected final void notifyListener(List<X509Certificate> list) {
        this.serverCertsListener.accept(Collections.unmodifiableList(list));
    }

    protected final boolean useCBLTrustManagement() {
        return this.acceptOnlySelfSignedServerCertificate || this.pinnedServerCertificate != null;
    }

    protected final List<X509Certificate> asList(X509Certificate[] x509CertificateArr) {
        return x509CertificateArr == null ? Collections.EMPTY_LIST : Arrays.asList(x509CertificateArr);
    }

    protected final X509TrustManager getDefaultTrustManager() {
        X509TrustManager x509TrustManager = this.defaultTrustManager.get();
        if (x509TrustManager != null) {
            return x509TrustManager;
        }
        try {
            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            trustManagerFactory.init((KeyStore) null);
            for (TrustManager trustManager : trustManagerFactory.getTrustManagers()) {
                if (trustManager instanceof X509TrustManager) {
                    x509TrustManager = (X509TrustManager) trustManager;
                    break;
                }
            }
            if (x509TrustManager == null) {
                throw new UnsupportedOperationException("Cannot find an X509TrustManager");
            }
            MutatorMutex$$ExternalSyntheticBackportWithForwarding0.m(this.defaultTrustManager, null, x509TrustManager);
            return this.defaultTrustManager.get();
        } catch (KeyStoreException | NoSuchAlgorithmException e) {
            throw new UnsupportedOperationException("Cannot find the default trust manager", e);
        }
    }

    private boolean isSelfSignedCertificate(X509Certificate x509Certificate) {
        try {
            x509Certificate.verify(x509Certificate.getPublicKey());
            return x509Certificate.getSubjectDN().equals(x509Certificate.getIssuerDN());
        } catch (GeneralSecurityException unused) {
            return false;
        }
    }
}
