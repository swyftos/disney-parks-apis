package b7;

import android.net.Uri;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes13.dex */
final class u implements c0 {
    private final Uri a;
    private final t b;
    private final l1 c;
    private final byte[] d;
    private final AtomicBoolean e;
    private final AtomicReference<Throwable> f;
    private final ArrayList<b> g;
    private com.google.common.util.concurrent.p<?> h;

    class a implements com.google.common.util.concurrent.h<Object> {
        a() {
        }

        public void onFailure(Throwable th2) {
            u.this.f.set(th2);
        }

        public void onSuccess(Object obj) {
            u.this.e.set(true);
        }
    }

    private final class b implements b1 {
        private int a = 0;

        public b() {
        }

        public void a() {
            if (this.a == 2) {
                this.a = 1;
            }
        }

        @Override // b7.b1
        public int e(l6.y yVar, k6.f fVar, int i) {
            int i2 = this.a;
            if (i2 == 2) {
                fVar.a(4);
                return -4;
            }
            if ((i & 2) != 0 || i2 == 0) {
                yVar.b = u.this.c.b(0).a(0);
                this.a = 1;
                return -5;
            }
            if (!u.this.e.get()) {
                return -3;
            }
            int length = u.this.d.length;
            fVar.a(1);
            fVar.f = 0L;
            if ((i & 4) == 0) {
                fVar.o(length);
                fVar.d.put(u.this.d, 0, length);
            }
            if ((i & 1) == 0) {
                this.a = 2;
            }
            return -4;
        }

        @Override // b7.b1
        public boolean isReady() {
            return u.this.e.get();
        }

        @Override // b7.b1
        public void maybeThrowError() throws IOException {
            Throwable th2 = (Throwable) u.this.f.get();
            if (th2 != null) {
                throw new IOException(th2);
            }
        }

        @Override // b7.b1
        public int skipData(long j) {
            return 0;
        }
    }

    public u(Uri uri, String str, t tVar) {
        this.a = uri;
        androidx.media3.common.a aVarP = new androidx.media3.common.a.b().y0(str).P();
        this.b = tVar;
        this.c = new l1(new e6.e0(aVarP));
        this.d = uri.toString().getBytes(StandardCharsets.UTF_8);
        this.e = new AtomicBoolean();
        this.f = new AtomicReference<>();
        this.g = new ArrayList<>();
    }

    @Override // b7.c0
    public long a(long j, l6.f0 f0Var) {
        return j;
    }

    @Override // b7.c0, b7.c1
    public boolean b(androidx.media3.exoplayer.k1 k1Var) {
        return !this.e.get();
    }

    @Override // b7.c0
    public void c(c0.a aVar, long j) {
        aVar.f(this);
        com.google.common.util.concurrent.p<?> pVarA = this.b.a(new t.a(this.a));
        this.h = pVarA;
        com.google.common.util.concurrent.i.a(pVarA, new a(), com.google.common.util.concurrent.r.a());
    }

    @Override // b7.c0
    public void discardBuffer(long j, boolean z) {
    }

    @Override // b7.c0
    public long g(e7.r[] rVarArr, boolean[] zArr, b1[] b1VarArr, boolean[] zArr2, long j) {
        for (int i = 0; i < rVarArr.length; i++) {
            b1 b1Var = b1VarArr[i];
            if (b1Var != null && (rVarArr[i] == null || !zArr[i])) {
                this.g.remove(b1Var);
                b1VarArr[i] = null;
            }
            if (b1VarArr[i] == null && rVarArr[i] != null) {
                b bVar = new b();
                this.g.add(bVar);
                b1VarArr[i] = bVar;
                zArr2[i] = true;
            }
        }
        return j;
    }

    @Override // b7.c0, b7.c1
    public long getBufferedPositionUs() {
        return this.e.get() ? Long.MIN_VALUE : 0L;
    }

    @Override // b7.c0, b7.c1
    public long getNextLoadPositionUs() {
        return this.e.get() ? Long.MIN_VALUE : 0L;
    }

    @Override // b7.c0
    public l1 getTrackGroups() {
        return this.c;
    }

    public void i() {
        com.google.common.util.concurrent.p<?> pVar = this.h;
        if (pVar != null) {
            pVar.cancel(false);
        }
    }

    @Override // b7.c0, b7.c1
    public boolean isLoading() {
        return !this.e.get();
    }

    @Override // b7.c0
    public void maybeThrowPrepareError() {
    }

    @Override // b7.c0
    public long readDiscontinuity() {
        return -9223372036854775807L;
    }

    @Override // b7.c0, b7.c1
    public void reevaluateBuffer(long j) {
    }

    @Override // b7.c0
    public long seekToUs(long j) {
        for (int i = 0; i < this.g.size(); i++) {
            this.g.get(i).a();
        }
        return j;
    }
}
