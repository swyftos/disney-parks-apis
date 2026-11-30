package qa0;

import bb0.k;
import java.security.GeneralSecurityException;
import javax.crypto.Cipher;
import oa0.w;
import pa0.q;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class b implements na0.a {
    private static final ThreadLocal<Cipher> a = new a();

    class a extends ThreadLocal<Cipher> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Cipher initialValue() {
            try {
                Cipher cipher = (Cipher) k.b.a("AES/GCM-SIV/NoPadding");
                if (q.f(cipher)) {
                    return cipher;
                }
                return null;
            } catch (GeneralSecurityException e) {
                throw new IllegalStateException(e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Cipher d() throws GeneralSecurityException {
        try {
            Cipher cipher = a.get();
            if (cipher != null) {
                return cipher;
            }
            throw new GeneralSecurityException("AES GCM SIV cipher is invalid.");
        } catch (IllegalStateException e) {
            throw new GeneralSecurityException("AES GCM SIV cipher is not available or is invalid.", e);
        }
    }

    public static na0.a e(w wVar) throws GeneralSecurityException {
        return q.c(wVar, new q.a() { // from class: qa0.a
            @Override // pa0.q.a
            public final Object get() {
                return b.d();
            }
        });
    }
}
