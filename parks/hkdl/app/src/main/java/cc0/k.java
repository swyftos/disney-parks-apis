package cc0;

import cc0.l;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.KeyPairGenerator;
import java.security.MessageDigest;
import java.security.Provider;
import java.security.Security;
import java.security.Signature;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.KeyAgreement;
import javax.crypto.Mac;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class k<T_WRAPPER extends l<JcePrimitiveT>, JcePrimitiveT> {
    public static final k<l.a, Cipher> b = new k<>(new l.a());
    public static final k<l.e, Mac> c = new k<>(new l.e());
    public static final k<l.g, Signature> d = new k<>(new l.g());
    public static final k<l.f, MessageDigest> e = new k<>(new l.f());
    public static final k<l.b, KeyAgreement> f = new k<>(new l.b());
    public static final k<l.d, KeyPairGenerator> g = new k<>(new l.d());
    public static final k<l.c, KeyFactory> h = new k<>(new l.c());
    private final e<JcePrimitiveT> a;

    private static class b<JcePrimitiveT> implements e<JcePrimitiveT> {
        private final l<JcePrimitiveT> a;

        @Override // cc0.k.e
        public JcePrimitiveT a(String str) throws GeneralSecurityException {
            Iterator<Provider> it = k.b("GmsCore_OpenSSL", "AndroidOpenSSL").iterator();
            Exception exc = null;
            while (it.hasNext()) {
                try {
                    return this.a.a(str, it.next());
                } catch (Exception e) {
                    if (exc == null) {
                        exc = e;
                    }
                }
            }
            return this.a.a(str, null);
        }

        private b(l<JcePrimitiveT> lVar) {
            this.a = lVar;
        }
    }

    private static class c<JcePrimitiveT> implements e<JcePrimitiveT> {
        private final l<JcePrimitiveT> a;

        @Override // cc0.k.e
        public JcePrimitiveT a(String str) throws GeneralSecurityException {
            return this.a.a(str, null);
        }

        private c(l<JcePrimitiveT> lVar) {
            this.a = lVar;
        }
    }

    private static class d<JcePrimitiveT> implements e<JcePrimitiveT> {
        private final l<JcePrimitiveT> a;

        @Override // cc0.k.e
        public JcePrimitiveT a(String str) throws GeneralSecurityException {
            Iterator<Provider> it = k.b("GmsCore_OpenSSL", "AndroidOpenSSL", "Conscrypt").iterator();
            Exception exc = null;
            while (it.hasNext()) {
                try {
                    return this.a.a(str, it.next());
                } catch (Exception e) {
                    if (exc == null) {
                        exc = e;
                    }
                }
            }
            throw new GeneralSecurityException("No good Provider found.", exc);
        }

        private d(l<JcePrimitiveT> lVar) {
            this.a = lVar;
        }
    }

    private interface e<JcePrimitiveT> {
        JcePrimitiveT a(String str) throws GeneralSecurityException;
    }

    public k(T_WRAPPER t_wrapper) {
        if (com.google.crypto.tink.config.internal.b.c()) {
            this.a = new d(t_wrapper);
        } else if (y.a()) {
            this.a = new b(t_wrapper);
        } else {
            this.a = new c(t_wrapper);
        }
    }

    public static List<Provider> b(String... strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            Provider provider = Security.getProvider(str);
            if (provider != null) {
                arrayList.add(provider);
            }
        }
        return arrayList;
    }

    public JcePrimitiveT a(String str) throws GeneralSecurityException {
        return this.a.a(str);
    }
}
