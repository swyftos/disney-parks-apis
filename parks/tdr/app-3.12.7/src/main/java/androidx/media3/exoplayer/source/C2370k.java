package androidx.media3.exoplayer.source;

import android.net.Uri;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.T;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: androidx.media3.exoplayer.source.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExternallyLoadedMediaPeriod.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class C2370k implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Uri f20621a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC2369j f20622b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final X0.v f20623c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f20624d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AtomicBoolean f20625e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AtomicReference<Throwable> f20626f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.google.common.util.concurrent.f<?> f20627g;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.source.k$a */
    /* JADX INFO: compiled from: ExternallyLoadedMediaPeriod.java */
    class a implements com.google.common.util.concurrent.b<Object> {
        a() {
        }

        @Override // com.google.common.util.concurrent.b
        public void a(Throwable th) {
            C2370k.this.f20626f.set(th);
        }

        @Override // com.google.common.util.concurrent.b
        public void onSuccess(Object obj) {
            C2370k.this.f20625e.set(true);
        }
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.source.k$b */
    /* JADX INFO: compiled from: ExternallyLoadedMediaPeriod.java */
    private final class b implements X0.q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f20629a = 0;

        public b() {
        }

        @Override // X0.q
        public boolean e() {
            return C2370k.this.f20625e.get();
        }

        @Override // X0.q
        public void f() throws IOException {
            Throwable th = (Throwable) C2370k.this.f20626f.get();
            if (th != null) {
                throw new IOException(th);
            }
        }

        @Override // X0.q
        public int g(long j10) {
            return 0;
        }

        @Override // X0.q
        public int h(Q0.m mVar, DecoderInputBuffer decoderInputBuffer, int i10) {
            int i11 = this.f20629a;
            if (i11 == 2) {
                decoderInputBuffer.j(4);
                return -4;
            }
            if ((i10 & 2) != 0 || i11 == 0) {
                mVar.f10027b = C2370k.this.f20623c.b(0).a(0);
                this.f20629a = 1;
                return -5;
            }
            if (!C2370k.this.f20625e.get()) {
                return -3;
            }
            int length = C2370k.this.f20624d.length;
            decoderInputBuffer.j(1);
            decoderInputBuffer.f19320f = 0L;
            if ((i10 & 4) == 0) {
                decoderInputBuffer.t(length);
                decoderInputBuffer.f19318d.put(C2370k.this.f20624d, 0, length);
            }
            if ((i10 & 1) == 0) {
                this.f20629a = 2;
            }
            return -4;
        }
    }

    public C2370k(Uri uri, String str, InterfaceC2369j interfaceC2369j) {
        this.f20621a = uri;
        J0.r rVarK = new J0.r.b().o0(str).K();
        this.f20622b = interfaceC2369j;
        this.f20623c = new X0.v(new J0.F(rVarK));
        this.f20624d = uri.toString().getBytes(p254t5.d.f51847c);
        this.f20625e = new AtomicBoolean();
        this.f20626f = new AtomicReference<>();
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.G
    public boolean a(T t10) {
        return !this.f20625e.get();
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.G
    public long b() {
        return this.f20625e.get() ? Long.MIN_VALUE : 0L;
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.G
    public boolean c() {
        return !this.f20625e.get();
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.G
    public long d() {
        return this.f20625e.get() ? Long.MIN_VALUE : 0L;
    }

    @Override // androidx.media3.exoplayer.source.q
    public long j() {
        return -9223372036854775807L;
    }

    public void n() {
        com.google.common.util.concurrent.f<?> fVar = this.f20627g;
        if (fVar != null) {
            fVar.cancel(false);
        }
    }

    @Override // androidx.media3.exoplayer.source.q
    public long o(Z0.x[] xVarArr, boolean[] zArr, X0.q[] qVarArr, boolean[] zArr2, long j10) {
        for (int i10 = 0; i10 < xVarArr.length; i10++) {
            if (qVarArr[i10] != null && (xVarArr[i10] == null || !zArr[i10])) {
                qVarArr[i10] = null;
            }
            if (qVarArr[i10] == null && xVarArr[i10] != null) {
                qVarArr[i10] = new b();
                zArr2[i10] = true;
            }
        }
        return j10;
    }

    @Override // androidx.media3.exoplayer.source.q
    public void p(q.a aVar, long j10) {
        aVar.f(this);
        com.google.common.util.concurrent.f<?> fVarA = this.f20622b.a(new InterfaceC2369j.a(this.f20621a));
        this.f20627g = fVarA;
        com.google.common.util.concurrent.c.a(fVarA, new a(), com.google.common.util.concurrent.g.a());
    }

    @Override // androidx.media3.exoplayer.source.q
    public X0.v q() {
        return this.f20623c;
    }

    @Override // androidx.media3.exoplayer.source.q
    public void m() {
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.G
    public void e(long j10) {
    }

    @Override // androidx.media3.exoplayer.source.q
    public long h(long j10) {
        return j10;
    }

    @Override // androidx.media3.exoplayer.source.q
    public long i(long j10, Q0.r rVar) {
        return j10;
    }

    @Override // androidx.media3.exoplayer.source.q
    public void t(long j10, boolean z10) {
    }
}
