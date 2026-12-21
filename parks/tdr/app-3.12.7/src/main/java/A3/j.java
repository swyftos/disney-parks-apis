package A3;

import Q3.k;
import Q3.l;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: compiled from: SafeKeyGenerator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Q3.h<p291w3.e, String> f160a = new Q3.h<>(1000);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p146l0.e<b> f161b = R3.a.d(10, new a());

    /* JADX INFO: compiled from: SafeKeyGenerator.java */
    class a implements R3.a.d<b> {
        a() {
        }

        @Override // R3.a.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public b a() {
            try {
                return new b(MessageDigest.getInstance("SHA-256"));
            } catch (NoSuchAlgorithmException e10) {
                throw new RuntimeException(e10);
            }
        }
    }

    /* JADX INFO: compiled from: SafeKeyGenerator.java */
    private static final class b implements R3.a.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final MessageDigest f163a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final R3.c f164b = R3.c.a();

        b(MessageDigest messageDigest) {
            this.f163a = messageDigest;
        }

        @Override // R3.a.f
        public R3.c g() {
            return this.f164b;
        }
    }

    private String a(p291w3.e eVar) {
        b bVar = (b) k.d(this.f161b.b());
        try {
            eVar.a(bVar.f163a);
            return l.y(bVar.f163a.digest());
        } finally {
            this.f161b.a(bVar);
        }
    }

    public String b(p291w3.e eVar) {
        String strG;
        synchronized (this.f160a) {
            strG = this.f160a.g(eVar);
        }
        if (strG == null) {
            strG = a(eVar);
        }
        synchronized (this.f160a) {
            this.f160a.k(eVar, strG);
        }
        return strG;
    }
}
