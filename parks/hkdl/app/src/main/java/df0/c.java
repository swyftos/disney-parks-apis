package df0;

import java.io.Closeable;
import java.io.InputStream;
import java.net.URI;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public abstract class c {

    public static abstract class a implements Closeable {

        /* JADX INFO: renamed from: df0.c$a$a, reason: collision with other inner class name */
        public static class C0060a {
            private final InputStream a;
            private final URI b;
            private final Closeable c;
            private final n d;

            public C0060a(InputStream inputStream, URI uri, Closeable closeable, n nVar) {
                this.a = inputStream;
                this.b = uri;
                this.c = closeable;
                this.d = nVar;
            }

            public Closeable a() {
                return this.c;
            }

            public n b() {
                return this.d;
            }

            public InputStream c() {
                return this.a;
            }

            public URI d() {
                return this.b;
            }
        }

        public abstract C0060a a(String str) throws w;

        public abstract URI b();
    }

    public static j b(URI uri) {
        return new j(uri);
    }

    public abstract a a(ff0.c cVar);
}
