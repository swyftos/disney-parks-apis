package c7;

import android.net.Uri;
import b7.y;
import com.google.common.base.s;
import j6.w;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes13.dex */
public abstract class f implements f7.m.e {
    public final long a = y.b();
    public final j6.j b;
    public final int c;
    public final androidx.media3.common.a d;
    public final int e;
    public final Object f;
    public final long g;
    public final long h;
    protected final w i;

    public f(j6.f fVar, j6.j jVar, int i, androidx.media3.common.a aVar, int i2, Object obj, long j, long j2) {
        this.i = new w(fVar);
        this.b = (j6.j) s.s(jVar);
        this.c = i;
        this.d = aVar;
        this.e = i2;
        this.f = obj;
        this.g = j;
        this.h = j2;
    }

    public final long a() {
        return this.i.d();
    }

    public final long b() {
        return this.h - this.g;
    }

    public final Map<String, List<String>> c() {
        return this.i.g();
    }

    public final Uri d() {
        return this.i.f();
    }
}
