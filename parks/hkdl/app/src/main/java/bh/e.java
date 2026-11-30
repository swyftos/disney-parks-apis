package bh;

import ah.h;
import ah.o;
import ah.p;
import ah.s;
import java.io.InputStream;
import java.net.URL;
import ug.i;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class e implements o<URL, InputStream> {
    private final o<h, InputStream> a;

    public static class a implements p<URL, InputStream> {
        @Override // ah.p
        public void d() {
        }

        @Override // ah.p
        public o<URL, InputStream> e(s sVar) {
            return new e(sVar.d(h.class, InputStream.class));
        }
    }

    public e(o<h, InputStream> oVar) {
        this.a = oVar;
    }

    @Override // ah.o
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public o.a<InputStream> a(URL url, int i, int i2, i iVar) {
        return this.a.a(new h(url), i, i2, iVar);
    }

    @Override // ah.o
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(URL url) {
        return true;
    }
}
