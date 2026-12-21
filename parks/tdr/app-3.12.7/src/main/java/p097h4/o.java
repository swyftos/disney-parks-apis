package p097h4;

import android.util.Base64;
import p071f4.e;

/* JADX INFO: compiled from: TransportContext.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class o {

    /* JADX INFO: compiled from: TransportContext.java */
    public static abstract class a {
        public abstract o a();

        public abstract a b(String str);

        public abstract a c(byte[] bArr);

        public abstract a d(e eVar);
    }

    public static a a() {
        return new d.b().d(e.DEFAULT);
    }

    public abstract String b();

    public abstract byte[] c();

    public abstract e d();

    public boolean e() {
        return c() != null;
    }

    public o f(e eVar) {
        return a().b(b()).d(eVar).c(c()).a();
    }

    public final String toString() {
        return String.format("TransportContext(%s, %s, %s)", b(), d(), c() == null ? "" : Base64.encodeToString(c(), 2));
    }
}
