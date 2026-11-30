package yb0;

import java.security.GeneralSecurityException;
import javax.crypto.Cipher;
import jc0.k;
import wb0.w;
import xb0.q;

/* JADX INFO: loaded from: classes34.dex */
public final class b implements vb0.a {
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

    public static vb0.a e(w wVar) throws GeneralSecurityException {
        return q.c(wVar, new q.a() { // from class: yb0.a
            @Override // xb0.q.a
            public final Object get() {
                return b.d();
            }
        });
    }
}
