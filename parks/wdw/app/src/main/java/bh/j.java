package bh;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import sh.k;
import sh.l;

/* JADX INFO: loaded from: classes13.dex */
public class j {
    private final sh.h<xg.f, String> a = new sh.h<>(1000);
    private final x4.g<b> b = th.a.d(10, new a());

    class a implements th.a.d<b> {
        a() {
        }

        @Override // th.a.d
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public b create() {
            try {
                return new b(MessageDigest.getInstance("SHA-256"));
            } catch (NoSuchAlgorithmException e) {
                throw new RuntimeException(e);
            }
        }
    }

    private static final class b implements th.a.f {
        final MessageDigest a;
        private final th.c b = th.c.a();

        b(MessageDigest messageDigest) {
            this.a = messageDigest;
        }

        @Override // th.a.f
        public th.c e() {
            return this.b;
        }
    }

    private String a(xg.f fVar) {
        b bVar = (b) k.d(this.b.acquire());
        try {
            fVar.a(bVar.a);
            return l.w(bVar.a.digest());
        } finally {
            this.b.a(bVar);
        }
    }

    public String b(xg.f fVar) {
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
