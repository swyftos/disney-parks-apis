package org.chromium.net;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.http.X509TrustManagerExtensions;
import android.os.Build;
import android.util.Pair;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateFactory;
import java.security.cert.CertificateNotYetValidException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import javax.security.auth.x500.X500Principal;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class l0 {
    private static CertificateFactory a;
    private static X509TrustManagerExtensions b;
    private static b c;
    private static X509TrustManagerExtensions d;
    private static KeyStore e;
    private static KeyStore f;
    private static File g;
    private static Set<Pair<X500Principal, PublicKey>> h;
    private static boolean i;
    private static X509Certificate j;
    private static final Object k = new Object();
    private static final char[] l = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    interface a {
        void a();

        void b();
    }

    private static final class b extends BroadcastReceiver {
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (!"android.security.action.TRUST_STORE_CHANGED".equals(intent.getAction())) {
                if ("android.security.action.KEYCHAIN_CHANGED".equals(intent.getAction())) {
                    n0.c().a();
                    return;
                } else {
                    if (!"android.security.action.KEY_ACCESS_CHANGED".equals(intent.getAction()) || intent.getBooleanExtra("android.security.extra.KEY_ACCESSIBLE", false)) {
                        return;
                    }
                    n0.c().a();
                    return;
                }
            }
            try {
                l0.m();
            } catch (KeyStoreException e) {
                org.chromium.base.n.e("X509Util", "Unable to reload the default TrustManager", e);
            } catch (NoSuchAlgorithmException e2) {
                org.chromium.base.n.e("X509Util", "Unable to reload the default TrustManager", e2);
            } catch (CertificateException e3) {
                org.chromium.base.n.e("X509Util", "Unable to reload the default TrustManager", e3);
            }
        }

        private b() {
        }
    }

    public static void b(byte[] bArr) throws NoSuchAlgorithmException, CertificateException, KeyStoreException {
        X509Certificate x509CertificateE = e(bArr);
        synchronized (k) {
            i();
            KeyStore keyStore = e;
            keyStore.setCertificateEntry("root_cert_" + Integer.toString(keyStore.size()), x509CertificateE);
            n();
        }
    }

    private static List<X509Certificate> c(X509TrustManagerExtensions x509TrustManagerExtensions, X509Certificate[] x509CertificateArr, String str, String str2, byte[] bArr, byte[] bArr2) throws CertificateException {
        try {
            return (Build.VERSION.SDK_INT < 36 || (bArr == null && bArr2 == null)) ? x509TrustManagerExtensions.checkServerTrusted(x509CertificateArr, str, str2) : x509TrustManagerExtensions.checkServerTrusted(x509CertificateArr, bArr, bArr2, str, str2);
        } catch (RuntimeException e2) {
            org.chromium.base.n.e("X509Util", "checkServerTrusted() unexpectedly threw: %s", e2);
            throw new CertificateException(e2);
        }
    }

    public static void d() throws NoSuchAlgorithmException, CertificateException, KeyStoreException {
        synchronized (k) {
            i();
            try {
                e.load(null);
                n();
            } catch (IOException unused) {
            }
        }
    }

    public static X509Certificate e(byte[] bArr) throws NoSuchAlgorithmException, CertificateException, KeyStoreException {
        g();
        return (X509Certificate) a.generateCertificate(new ByteArrayInputStream(bArr));
    }

    private static X509TrustManagerExtensions f(KeyStore keyStore) throws NoSuchAlgorithmException, KeyStoreException {
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        trustManagerFactory.init(keyStore);
        try {
            for (TrustManager trustManager : trustManagerFactory.getTrustManagers()) {
                if (trustManager instanceof X509TrustManager) {
                    try {
                        return new X509TrustManagerExtensions((X509TrustManager) trustManager);
                    } catch (IllegalArgumentException e2) {
                        org.chromium.base.n.b("X509Util", "Error creating trust manager (" + trustManager.getClass().getName() + "): " + String.valueOf(e2));
                    }
                }
            }
            org.chromium.base.n.b("X509Util", "Could not find suitable trust manager");
            return null;
        } catch (RuntimeException e3) {
            org.chromium.base.n.e("X509Util", "TrustManagerFactory.getTrustManagers() unexpectedly threw: %s", e3);
            throw new KeyStoreException(e3);
        }
    }

    private static void g() throws NoSuchAlgorithmException, CertificateException, KeyStoreException {
        synchronized (k) {
            h();
        }
    }

    private static void h() throws NoSuchAlgorithmException, CertificateException, KeyStoreException {
        if (a == null) {
            a = CertificateFactory.getInstance("X.509");
        }
        if (b == null) {
            b = f(null);
        }
        if (!i) {
            try {
                KeyStore keyStore = KeyStore.getInstance("AndroidCAStore");
                f = keyStore;
                try {
                    keyStore.load(null);
                } catch (IOException unused) {
                }
                g = new File(System.getenv("ANDROID_ROOT") + "/etc/security/cacerts");
            } catch (KeyStoreException unused2) {
            }
            i = true;
        }
        if (h == null) {
            h = new HashSet();
        }
        if (c == null) {
            c = new b();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.security.action.KEYCHAIN_CHANGED");
            intentFilter.addAction("android.security.action.KEY_ACCESS_CHANGED");
            intentFilter.addAction("android.security.action.TRUST_STORE_CHANGED");
            org.chromium.base.g.j(org.chromium.base.g.d(), c, intentFilter);
        }
    }

    private static void i() throws NoSuchAlgorithmException, KeyStoreException, CertificateException {
        if (e == null) {
            KeyStore keyStore = KeyStore.getInstance(KeyStore.getDefaultType());
            e = keyStore;
            try {
                keyStore.load(null);
            } catch (IOException unused) {
            }
        }
        if (d == null) {
            d = f(e);
        }
    }

    public static byte[][] j() {
        ArrayList arrayList = new ArrayList();
        synchronized (k) {
            try {
                try {
                    g();
                    KeyStore keyStore = f;
                    if (keyStore == null) {
                        return new byte[0][];
                    }
                    try {
                        Enumeration<String> enumerationAliases = keyStore.aliases();
                        while (enumerationAliases.hasMoreElements()) {
                            String strNextElement = enumerationAliases.nextElement();
                            if (strNextElement.startsWith("user:")) {
                                try {
                                    Certificate certificate = f.getCertificate(strNextElement);
                                    if (certificate instanceof X509Certificate) {
                                        arrayList.add(((X509Certificate) certificate).getEncoded());
                                    } else {
                                        org.chromium.base.n.o("X509Util", "alias: " + strNextElement + " is not a X509 Cert, skipping");
                                    }
                                } catch (KeyStoreException e2) {
                                    org.chromium.base.n.d("X509Util", "Error reading cert with alias %s, error: %s", strNextElement, e2);
                                } catch (CertificateEncodingException e3) {
                                    org.chromium.base.n.d("X509Util", "Error encoding cert with alias %s, error: %s", strNextElement, e3);
                                }
                            }
                        }
                        X509Certificate x509Certificate = j;
                        if (x509Certificate != null) {
                            try {
                                arrayList.add(x509Certificate.getEncoded());
                            } catch (CertificateEncodingException e4) {
                                org.chromium.base.n.e("X509Util", "Error encoding test root cert, error %s", e4);
                            }
                        }
                        return (byte[][]) arrayList.toArray(new byte[0][]);
                    } catch (KeyStoreException e5) {
                        org.chromium.base.n.e("X509Util", "Error reading cert aliases: %s", e5);
                        return new byte[0][];
                    }
                } catch (KeyStoreException | NoSuchAlgorithmException | CertificateException unused) {
                    return new byte[0][];
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static String k(X500Principal x500Principal) throws NoSuchAlgorithmException {
        byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(x500Principal.getEncoded());
        char[] cArr = new char[8];
        for (int i2 = 0; i2 < 4; i2++) {
            int i3 = i2 * 2;
            char[] cArr2 = l;
            byte b2 = bArrDigest[3 - i2];
            cArr[i3] = cArr2[(b2 >> 4) & 15];
            cArr[i3 + 1] = cArr2[b2 & 15];
        }
        return new String(cArr);
    }

    private static boolean l(X509Certificate x509Certificate) throws NoSuchAlgorithmException, KeyStoreException {
        if (f == null) {
            return false;
        }
        Pair<X500Principal, PublicKey> pair = new Pair<>(x509Certificate.getSubjectX500Principal(), x509Certificate.getPublicKey());
        if (h.contains(pair)) {
            return true;
        }
        String strK = k(x509Certificate.getSubjectX500Principal());
        int i2 = 0;
        while (true) {
            String str = strK + "." + i2;
            if (!new File(g, str).exists()) {
                return false;
            }
            Certificate certificate = f.getCertificate("system:" + str);
            if (certificate != null) {
                if (certificate instanceof X509Certificate) {
                    X509Certificate x509Certificate2 = (X509Certificate) certificate;
                    if (x509Certificate.getSubjectX500Principal().equals(x509Certificate2.getSubjectX500Principal()) && x509Certificate.getPublicKey().equals(x509Certificate2.getPublicKey())) {
                        h.add(pair);
                        return true;
                    }
                } else {
                    org.chromium.base.n.b("X509Util", "Anchor " + str + " not an X509Certificate: " + certificate.getClass().getName());
                }
            }
            i2++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void m() throws NoSuchAlgorithmException, KeyStoreException, CertificateException {
        synchronized (k) {
            b = null;
            h = null;
            h();
        }
        n0.c().b();
    }

    private static void n() throws NoSuchAlgorithmException, KeyStoreException, CertificateException {
        i();
        d = f(e);
    }

    static boolean o(X509Certificate x509Certificate) throws CertificateException {
        try {
            List<String> extendedKeyUsage = x509Certificate.getExtendedKeyUsage();
            if (extendedKeyUsage == null) {
                return true;
            }
            for (String str : extendedKeyUsage) {
                if (str.equals("1.3.6.1.5.5.7.3.1") || str.equals("2.5.29.37.0") || str.equals("2.16.840.1.113730.4.1") || str.equals("1.3.6.1.4.1.311.10.3.3")) {
                    return true;
                }
            }
            return false;
        } catch (NullPointerException unused) {
        }
    }

    public static AndroidCertVerifyResult p(byte[][] bArr, String str, String str2, byte[] bArr2, byte[] bArr3) throws NoSuchAlgorithmException, KeyStoreException {
        List<X509Certificate> listC;
        if (bArr == null || bArr.length == 0 || bArr[0] == null) {
            throw new IllegalArgumentException("Expected non-null and non-empty certificate chain passed as |certChain|. |certChain|=" + Arrays.deepToString(bArr));
        }
        try {
            g();
            ArrayList arrayList = new ArrayList();
            try {
                arrayList.add(e(bArr[0]));
                for (int i2 = 1; i2 < bArr.length; i2++) {
                    try {
                        arrayList.add(e(bArr[i2]));
                    } catch (CertificateException unused) {
                        org.chromium.base.n.o("X509Util", "intermediate " + i2 + " failed parsing");
                    }
                }
                X509Certificate[] x509CertificateArr = (X509Certificate[]) arrayList.toArray(new X509Certificate[arrayList.size()]);
                try {
                    x509CertificateArr[0].checkValidity();
                    if (!o(x509CertificateArr[0])) {
                        return new AndroidCertVerifyResult(-6);
                    }
                    synchronized (k) {
                        X509TrustManagerExtensions x509TrustManagerExtensions = b;
                        if (x509TrustManagerExtensions == null) {
                            return new AndroidCertVerifyResult(-1);
                        }
                        try {
                            listC = c(x509TrustManagerExtensions, x509CertificateArr, str, str2, bArr2, bArr3);
                        } catch (CertificateException e2) {
                            String message = e2.getMessage();
                            X509TrustManagerExtensions x509TrustManagerExtensions2 = d;
                            List<X509Certificate> listC2 = null;
                            if (x509TrustManagerExtensions2 != null) {
                                try {
                                    listC2 = c(x509TrustManagerExtensions2, x509CertificateArr, str, str2, bArr2, bArr3);
                                } catch (CertificateException e3) {
                                    message = "[default trust manager] " + message + "; [test trust manager] " + e3.getMessage();
                                }
                            }
                            List<X509Certificate> list = listC2;
                            String str3 = message;
                            listC = list;
                            if (listC == null) {
                                org.chromium.base.n.i("X509Util", "Failed to validate the certificate chain, error: " + str3);
                                return new AndroidCertVerifyResult(-2);
                            }
                        }
                        return new AndroidCertVerifyResult(0, listC.size() > 0 ? l(listC.get(listC.size() - 1)) : false, listC);
                    }
                } catch (CertificateExpiredException unused2) {
                    return new AndroidCertVerifyResult(-3);
                } catch (CertificateNotYetValidException unused3) {
                    return new AndroidCertVerifyResult(-4);
                } catch (CertificateException unused4) {
                    return new AndroidCertVerifyResult(-1);
                }
            } catch (CertificateException unused5) {
                return new AndroidCertVerifyResult(-5);
            }
        } catch (CertificateException unused6) {
            return new AndroidCertVerifyResult(-1);
        }
    }
}
