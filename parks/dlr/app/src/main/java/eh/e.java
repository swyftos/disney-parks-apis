package eh;

import dh.g;
import dh.n;
import dh.o;
import dh.r;
import java.io.InputStream;
import java.net.URL;
import xg.h;

/* JADX INFO: loaded from: classes13.dex */
public class e implements n<URL, InputStream> {
    private final n<g, InputStream> a;

    public static class a implements o<URL, InputStream> {
        @Override // dh.o
        public void b() {
        }

        @Override // dh.o
        public n<URL, InputStream> c(r rVar) {
            return new e(rVar.d(g.class, InputStream.class));
        }
    }

    public e(n<g, InputStream> nVar) {
        this.a = nVar;
    }

    @Override // dh.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a<InputStream> a(URL url, int i, int i2, h hVar) {
        return this.a.a(new g(url), i, i2, hVar);
    }

    @Override // dh.n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(URL url) {
        return true;
    }
}
