package androidx.media3.exoplayer.upstream;

import android.net.Uri;
import c6.b0;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import z5.t0;
import z6.y;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class o<T> implements m.e {
    public final long a;
    public final c6.k b;
    public final int c;
    private final b0 d;
    private final a<? extends T> e;
    private volatile T f;

    public interface a<T> {
        T parse(Uri uri, InputStream inputStream) throws IOException;
    }

    public o(c6.g gVar, Uri uri, int i, a<? extends T> aVar) {
        this(gVar, new c6.k.b().i(uri).b(1).a(), i, aVar);
    }

    public static <T> T g(c6.g gVar, a<? extends T> aVar, c6.k kVar, int i) throws IOException {
        o oVar = new o(gVar, kVar, i, aVar);
        oVar.a();
        return (T) com.google.common.base.p.s(oVar.e());
    }

    @Override // androidx.media3.exoplayer.upstream.m.e
    public final void a() throws IOException {
        this.d.s();
        c6.i iVar = new c6.i(this.d, this.b);
        try {
            iVar.b();
            this.f = this.e.parse((Uri) com.google.common.base.p.s(this.d.getUri()), iVar);
        } finally {
            t0.m(iVar);
        }
    }

    public long b() {
        return this.d.k();
    }

    @Override // androidx.media3.exoplayer.upstream.m.e
    public final void c() {
    }

    public Map<String, List<String>> d() {
        return this.d.r();
    }

    public final T e() {
        return this.f;
    }

    public Uri f() {
        return this.d.q();
    }

    public o(c6.g gVar, c6.k kVar, int i, a<? extends T> aVar) {
        this.d = new b0(gVar);
        this.b = kVar;
        this.c = i;
        this.e = aVar;
        this.a = y.b();
    }
}
