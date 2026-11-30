package f7;

import android.net.Uri;
import b7.y;
import com.google.common.base.s;
import h6.q0;
import j6.w;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes13.dex */
public final class o<T> implements m.e {
    public final long a;
    public final j6.j b;
    public final int c;
    private final w d;
    private final a<? extends T> e;
    private volatile T f;

    public interface a<T> {
        T parse(Uri uri, InputStream inputStream) throws IOException;
    }

    public o(j6.f fVar, Uri uri, int i, a<? extends T> aVar) {
        this(fVar, new j6.j.b().i(uri).b(1).a(), i, aVar);
    }

    public long a() {
        return this.d.d();
    }

    public Map<String, List<String>> b() {
        return this.d.g();
    }

    public final T c() {
        return this.f;
    }

    @Override // f7.m.e
    public final void cancelLoad() {
    }

    public Uri d() {
        return this.d.f();
    }

    @Override // f7.m.e
    public final void load() throws IOException {
        this.d.h();
        j6.h hVar = new j6.h(this.d, this.b);
        try {
            hVar.open();
            this.f = this.e.parse((Uri) s.s(this.d.getUri()), hVar);
        } finally {
            q0.m(hVar);
        }
    }

    public o(j6.f fVar, j6.j jVar, int i, a<? extends T> aVar) {
        this.d = new w(fVar);
        this.b = jVar;
        this.c = i;
        this.e = aVar;
        this.a = y.b();
    }
}
