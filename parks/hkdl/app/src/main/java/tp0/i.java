package tp0;

import java.io.ByteArrayInputStream;
import java.security.NoSuchProviderException;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class i {
    private CertificateFactory a;

    public i() {
        try {
            this.a = CertificateFactory.getInstance("X.509");
        } catch (CertificateException e) {
            throw new IllegalStateException("Couldn't find X.509 CertificateFactory!?!", e);
        }
    }

    public static i b(String str) throws vp0.g {
        if (str == null) {
            return new i();
        }
        try {
            return new i(str);
        } catch (NoSuchProviderException e) {
            throw new vp0.g("Provider " + str + " not found when creating X509Util.", e);
        }
    }

    public X509Certificate a(String str) throws vp0.g {
        try {
            return (X509Certificate) this.a.generateCertificate(new ByteArrayInputStream(fp0.a.a(str)));
        } catch (CertificateException e) {
            throw new vp0.g("Unable to convert " + str + " value to X509Certificate: " + e, e);
        }
    }

    public String c(X509Certificate x509Certificate) {
        try {
            return fp0.a.b(x509Certificate.getEncoded());
        } catch (CertificateEncodingException e) {
            throw new IllegalStateException("Unexpected problem getting encoded certificate.", e);
        }
    }

    public i(String str) throws NoSuchProviderException {
        try {
            this.a = CertificateFactory.getInstance("X.509", str);
        } catch (CertificateException e) {
            throw new IllegalStateException("Couldn't find X.509 CertificateFactory!?!", e);
        }
    }
}
