package androidx.media3.common.audio;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class p implements l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f8849b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8850c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f8851d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f8852e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private l.a f8853f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private l.a f8854g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private l.a f8855h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private l.a f8856i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f8857j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private o f8858k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ByteBuffer f8859l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ByteBuffer f8860m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f8861n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f8862o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f8863p;

    public p() {
        this(false);
    }

    private boolean a() {
        return Math.abs(this.f8851d - 1.0f) < 1.0E-4f && Math.abs(this.f8852e - 1.0f) < 1.0E-4f && this.f8854g.f8809a == this.f8853f.f8809a;
    }

    public long b(long j6) {
        if (this.f8862o < 1024) {
            return (long) (((double) this.f8851d) * j6);
        }
        long jQ = this.f8861n - ((long) ((o) com.google.common.base.p.s(this.f8858k)).q());
        int i6 = this.f8856i.f8809a;
        int i7 = this.f8855h.f8809a;
        return i6 == i7 ? t0.k1(j6, jQ, this.f8862o) : t0.k1(j6, jQ * ((long) i6), this.f8862o * ((long) i7));
    }

    public long c(long j6) {
        if (this.f8862o < 1024) {
            return (long) (j6 / ((double) this.f8851d));
        }
        long jQ = this.f8861n - ((long) ((o) com.google.common.base.p.s(this.f8858k)).q());
        int i6 = this.f8856i.f8809a;
        int i7 = this.f8855h.f8809a;
        return i6 == i7 ? t0.k1(j6, this.f8862o, jQ) : t0.k1(j6, this.f8862o * ((long) i7), jQ * ((long) i6));
    }

    @Override // androidx.media3.common.audio.l
    public l.a configure(l.a aVar) throws l.c {
        int i6 = aVar.f8811c;
        if (i6 != 2 && i6 != 4) {
            throw new l.c(aVar);
        }
        int i7 = this.f8850c;
        if (i7 == -1) {
            i7 = aVar.f8809a;
        }
        this.f8853f = aVar;
        l.a aVar2 = new l.a(i7, aVar.f8810b, aVar.f8811c);
        this.f8854g = aVar2;
        this.f8857j = true;
        return aVar2;
    }

    public void d(float f6) {
        com.google.common.base.p.d(f6 > 0.0f);
        if (this.f8852e != f6) {
            this.f8852e = f6;
            this.f8857j = true;
        }
    }

    public void e(float f6) {
        com.google.common.base.p.d(f6 > 0.0f);
        if (this.f8851d != f6) {
            this.f8851d = f6;
            this.f8857j = true;
        }
    }

    @Override // androidx.media3.common.audio.l
    public void flush(l.b bVar) {
        if (isActive()) {
            l.a aVar = this.f8853f;
            this.f8855h = aVar;
            l.a aVar2 = this.f8854g;
            this.f8856i = aVar2;
            if (this.f8857j) {
                this.f8858k = new o(aVar.f8809a, aVar.f8810b, this.f8851d, this.f8852e, aVar2.f8809a, aVar.f8811c == 4);
            } else {
                o oVar = this.f8858k;
                if (oVar != null) {
                    oVar.n();
                }
            }
        }
        this.f8860m = l.f8807a;
        this.f8861n = 0L;
        this.f8862o = 0L;
        this.f8863p = false;
    }

    @Override // androidx.media3.common.audio.l
    public long getDurationAfterProcessorApplied(long j6) {
        return c(j6);
    }

    @Override // androidx.media3.common.audio.l
    public ByteBuffer getOutput() {
        int iP;
        o oVar = this.f8858k;
        if (oVar != null && (iP = oVar.p()) > 0) {
            if (this.f8859l.capacity() < iP) {
                this.f8859l = ByteBuffer.allocateDirect(iP).order(ByteOrder.nativeOrder());
            } else {
                this.f8859l.clear();
            }
            oVar.o(this.f8859l);
            this.f8859l.flip();
            this.f8862o += (long) iP;
            this.f8860m = this.f8859l;
        }
        ByteBuffer byteBuffer = this.f8860m;
        this.f8860m = l.f8807a;
        return byteBuffer;
    }

    @Override // androidx.media3.common.audio.l
    public boolean isActive() {
        if (this.f8854g.f8809a != -1) {
            return this.f8849b || !a();
        }
        return false;
    }

    @Override // androidx.media3.common.audio.l
    public boolean isEnded() {
        if (!this.f8863p) {
            return false;
        }
        o oVar = this.f8858k;
        return oVar == null || oVar.p() == 0;
    }

    @Override // androidx.media3.common.audio.l
    public void queueEndOfStream() {
        o oVar = this.f8858k;
        if (oVar != null) {
            oVar.u();
        }
        this.f8863p = true;
    }

    @Override // androidx.media3.common.audio.l
    public void queueInput(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            o oVar = (o) com.google.common.base.p.s(this.f8858k);
            this.f8861n += (long) byteBuffer.remaining();
            oVar.v(byteBuffer);
        }
    }

    @Override // androidx.media3.common.audio.l
    public void reset() {
        this.f8851d = 1.0f;
        this.f8852e = 1.0f;
        l.a aVar = l.a.f8808e;
        this.f8853f = aVar;
        this.f8854g = aVar;
        this.f8855h = aVar;
        this.f8856i = aVar;
        ByteBuffer byteBuffer = l.f8807a;
        this.f8859l = byteBuffer;
        this.f8860m = byteBuffer;
        this.f8850c = -1;
        this.f8857j = false;
        this.f8858k = null;
        this.f8861n = 0L;
        this.f8862o = 0L;
        this.f8863p = false;
    }

    p(boolean z6) {
        this.f8851d = 1.0f;
        this.f8852e = 1.0f;
        l.a aVar = l.a.f8808e;
        this.f8853f = aVar;
        this.f8854g = aVar;
        this.f8855h = aVar;
        this.f8856i = aVar;
        ByteBuffer byteBuffer = l.f8807a;
        this.f8859l = byteBuffer;
        this.f8860m = byteBuffer;
        this.f8850c = -1;
        this.f8849b = z6;
    }
}
