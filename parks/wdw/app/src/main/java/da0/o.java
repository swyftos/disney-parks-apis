package da0;

import android.util.Base64;

/* JADX INFO: loaded from: classes30.dex */
public abstract class o {

    public static abstract class a {
        public abstract o a();

        public abstract a b(String str);

        public abstract a c(byte[] bArr);

        public abstract a d(ba0.e eVar);
    }

    public static a a() {
        return new d.b().d(ba0.e.DEFAULT);
    }

    public abstract String b();

    public abstract byte[] c();

    public abstract ba0.e d();

    public boolean e() {
        return c() != null;
    }

    public o f(ba0.e eVar) {
        return a().b(b()).d(eVar).c(c()).a();
    }

    public final String toString() {
        return String.format("TransportContext(%s, %s, %s)", b(), d(), c() == null ? "" : Base64.encodeToString(c(), 2));
    }
}
