package yg;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import ph.k;
import ph.l;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class j {
    private final ph.h<ug.f, String> a = new ph.h<>(1000);
    private final t4.g<b> b = qh.a.d(10, new a());

    class a implements qh.a.d<b> {
        a() {
        }

        @Override // qh.a.d
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public b create() {
            try {
                return new b(MessageDigest.getInstance("SHA-256"));
            } catch (NoSuchAlgorithmException e) {
                throw new RuntimeException(e);
            }
        }
    }

    private static final class b implements qh.a.f {
        final MessageDigest a;
        private final qh.c b = qh.c.a();

        b(MessageDigest messageDigest) {
            this.a = messageDigest;
        }

        @Override // qh.a.f
        public qh.c e() {
            return this.b;
        }
    }

    private String a(ug.f fVar) {
        b bVar = (b) k.e((b) this.b.a());
        try {
            fVar.a(bVar.a);
            return l.x(bVar.a.digest());
        } finally {
            this.b.b(bVar);
        }
    }

    public String b(ug.f fVar) {
        String strG;
        synchronized (this.a) {
            strG = this.a.g(fVar);
        }
        if (strG == null) {
            strG = a(fVar);
        }
        synchronized (this.a) {
            this.a.k(fVar, strG);
        }
        return strG;
    }
}
