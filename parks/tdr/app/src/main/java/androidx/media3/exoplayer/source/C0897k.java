package androidx.media3.exoplayer.source;

import android.net.Uri;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.T;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: androidx.media3.exoplayer.source.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExternallyLoadedMediaPeriod.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class C0897k implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Uri f11269a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC0896j f11270b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Y0.v f11271c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f11272d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AtomicBoolean f11273e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AtomicReference<Throwable> f11274f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.google.common.util.concurrent.f<?> f11275g;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.source.k$a */
    /* JADX INFO: compiled from: ExternallyLoadedMediaPeriod.java */
    class a implements com.google.common.util.concurrent.b<Object> {
        a() {
        }

        public void a(Throwable th) {
            C0897k.this.f11274f.set(th);
        }

        public void onSuccess(Object obj) {
            C0897k.this.f11273e.set(true);
        }
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.source.k$b */
    /* JADX INFO: compiled from: ExternallyLoadedMediaPeriod.java */
    private final class b implements Y0.q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f11277a = 0;

        public b() {
        }

        @Override // Y0.q
        public boolean e() {
            return C0897k.this.f11273e.get();
        }

        @Override // Y0.q
        public int f(R0.m mVar, DecoderInputBuffer decoderInputBuffer, int i5) {
            int i6 = this.f11277a;
            if (i6 == 2) {
                decoderInputBuffer.j(4);
                return -4;
            }
            if ((i5 & 2) != 0 || i6 == 0) {
                mVar.f3814b = C0897k.this.f11271c.b(0).a(0);
                this.f11277a = 1;
                return -5;
            }
            if (!C0897k.this.f11273e.get()) {
                return -3;
            }
            int length = C0897k.this.f11272d.length;
            decoderInputBuffer.j(1);
            decoderInputBuffer.f9968f = 0L;
            if ((i5 & 4) == 0) {
                decoderInputBuffer.t(length);
                decoderInputBuffer.f9966d.put(C0897k.this.f11272d, 0, length);
            }
            if ((i5 & 1) == 0) {
                this.f11277a = 2;
            }
            return -4;
        }

        @Override // Y0.q
        public void g() throws IOException {
            Throwable th = (Throwable) C0897k.this.f11274f.get();
            if (th != null) {
                throw new IOException(th);
            }
        }

        @Override // Y0.q
        public int h(long j5) {
            return 0;
        }
    }

    public C0897k(Uri uri, String str, InterfaceC0896j interfaceC0896j) {
        this.f11269a = uri;
        K0.r rVarK = new K0.r.b().o0(str).K();
        this.f11270b = interfaceC0896j;
        this.f11271c = new Y0.v(new K0.F(rVarK));
        this.f11272d = uri.toString().getBytes(u5.d.c);
        this.f11273e = new AtomicBoolean();
        this.f11274f = new AtomicReference<>();
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.G
    public boolean a(T t5) {
        return !this.f11273e.get();
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.G
    public long b() {
        return this.f11273e.get() ? Long.MIN_VALUE : 0L;
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.G
    public boolean c() {
        return !this.f11273e.get();
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.G
    public long d() {
        return this.f11273e.get() ? Long.MIN_VALUE : 0L;
    }

    @Override // androidx.media3.exoplayer.source.q
    public long h() {
        return -9223372036854775807L;
    }

    @Override // androidx.media3.exoplayer.source.q
    public long l(p002a1.x[] xVarArr, boolean[] zArr, Y0.q[] qVarArr, boolean[] zArr2, long j5) {
        for (int i5 = 0; i5 < xVarArr.length; i5++) {
            if (qVarArr[i5] != null && (xVarArr[i5] == null || !zArr[i5])) {
                qVarArr[i5] = null;
            }
            if (qVarArr[i5] == null && xVarArr[i5] != null) {
                qVarArr[i5] = new b();
                zArr2[i5] = true;
            }
        }
        return j5;
    }

    @Override // androidx.media3.exoplayer.source.q
    public void o(q.a aVar, long j5) {
        aVar.f(this);
        com.google.common.util.concurrent.f<?> fVarA = this.f11270b.a(new InterfaceC0896j.a(this.f11269a));
        this.f11275g = fVarA;
        com.google.common.util.concurrent.c.a(fVarA, new a(), com.google.common.util.concurrent.g.a());
    }

    @Override // androidx.media3.exoplayer.source.q
    public Y0.v p() {
        return this.f11271c;
    }

    public void q() {
        com.google.common.util.concurrent.f<?> fVar = this.f11275g;
        if (fVar != null) {
            fVar.cancel(false);
        }
    }

    @Override // androidx.media3.exoplayer.source.q
    public void m() {
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.G
    public void e(long j5) {
    }

    @Override // androidx.media3.exoplayer.source.q
    public long g(long j5) {
        return j5;
    }

    @Override // androidx.media3.exoplayer.source.q
    public long k(long j5, R0.r rVar) {
        return j5;
    }

    @Override // androidx.media3.exoplayer.source.q
    public void t(long j5, boolean z4) {
    }
}
