package i4;

import android.util.Base64;

/* JADX INFO: compiled from: TransportContext.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class o {

    /* JADX INFO: compiled from: TransportContext.java */
    public static abstract class a {
        public abstract o a();

        public abstract a b(String str);

        public abstract a c(byte[] bArr);

        public abstract a d(g4.e eVar);
    }

    public static a a() {
        return new d.b().d(g4.e.DEFAULT);
    }

    public abstract String b();

    public abstract byte[] c();

    public abstract g4.e d();

    public boolean e() {
        return c() != null;
    }

    public o f(g4.e eVar) {
        return a().b(b()).d(eVar).c(c()).a();
    }

    public final String toString() {
        return String.format("TransportContext(%s, %s, %s)", b(), d(), c() == null ? "" : Base64.encodeToString(c(), 2));
    }
}
