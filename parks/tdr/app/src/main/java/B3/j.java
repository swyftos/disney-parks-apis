package B3;

import R3.k;
import R3.l;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: compiled from: SafeKeyGenerator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final R3.h<p116x3.e, String> f266a = new R3.h<>(1000);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p062m0.e<b> f267b = S3.a.d(10, new a());

    /* JADX INFO: compiled from: SafeKeyGenerator.java */
    class a implements S3.a.d<b> {
        a() {
        }

        @Override // S3.a.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public b a() {
            try {
                return new b(MessageDigest.getInstance("SHA-256"));
            } catch (NoSuchAlgorithmException e5) {
                throw new RuntimeException(e5);
            }
        }
    }

    /* JADX INFO: compiled from: SafeKeyGenerator.java */
    private static final class b implements S3.a.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final MessageDigest f269a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final S3.c f270b = S3.c.a();

        b(MessageDigest messageDigest) {
            this.f269a = messageDigest;
        }

        @Override // S3.a.f
        public S3.c g() {
            return this.f270b;
        }
    }

    private String a(p116x3.e eVar) {
        b bVar = (b) k.d(this.f267b.b());
        try {
            eVar.b(bVar.f269a);
            return l.y(bVar.f269a.digest());
        } finally {
            this.f267b.a(bVar);
        }
    }

    public String b(p116x3.e eVar) {
        String strG;
        synchronized (this.f266a) {
            strG = this.f266a.g(eVar);
        }
        if (strG == null) {
            strG = a(eVar);
        }
        synchronized (this.f266a) {
            this.f266a.k(eVar, strG);
        }
        return strG;
    }
}
