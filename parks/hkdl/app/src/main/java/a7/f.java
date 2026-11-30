package a7;

import android.net.Uri;
import c6.b0;
import java.util.List;
import java.util.Map;
import z6.y;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public abstract class f implements androidx.media3.exoplayer.upstream.m.e {
    public final long a = y.b();
    public final c6.k b;
    public final int c;
    public final androidx.media3.common.a d;
    public final int e;
    public final Object f;
    public final long g;
    public final long h;
    protected final b0 i;

    public f(c6.g gVar, c6.k kVar, int i, androidx.media3.common.a aVar, int i2, Object obj, long j, long j2) {
        this.i = new b0(gVar);
        this.b = (c6.k) com.google.common.base.p.s(kVar);
        this.c = i;
        this.d = aVar;
        this.e = i2;
        this.f = obj;
        this.g = j;
        this.h = j2;
    }

    public final long b() {
        return this.i.k();
    }

    public final long d() {
        return this.h - this.g;
    }

    public final Map<String, List<String>> e() {
        return this.i.r();
    }

    public final Uri f() {
        return this.i.q();
    }
}
