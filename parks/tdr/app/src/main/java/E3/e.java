package E3;

import D3.h;
import D3.o;
import D3.p;
import D3.s;
import java.io.InputStream;
import java.net.URL;

/* JADX INFO: compiled from: UrlLoader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class e implements o<URL, InputStream> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o<h, InputStream> f861a;

    /* JADX INFO: compiled from: UrlLoader.java */
    public static class a implements p<URL, InputStream> {
        @Override // D3.p
        public o<URL, InputStream> d(s sVar) {
            return new e(sVar.d(h.class, InputStream.class));
        }
    }

    public e(o<h, InputStream> oVar) {
        this.f861a = oVar;
    }

    @Override // D3.o
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public o.a<InputStream> a(URL url, int i5, int i6, p116x3.h hVar) {
        return this.f861a.a(new h(url), i5, i6, hVar);
    }

    @Override // D3.o
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(URL url) {
        return true;
    }
}
