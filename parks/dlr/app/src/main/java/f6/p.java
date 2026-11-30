package f6;

import com.google.common.base.s;
import h6.q0;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes13.dex */
public final class p implements l {
    private final boolean b;
    private int c;
    private float d;
    private float e;
    private l.a f;
    private l.a g;
    private l.a h;
    private l.a i;
    private boolean j;
    private o k;
    private ByteBuffer l;
    private ByteBuffer m;
    private long n;
    private long o;
    private boolean p;

    public p() {
        this(false);
    }

    private boolean d() {
        return Math.abs(this.d - 1.0f) < 1.0E-4f && Math.abs(this.e - 1.0f) < 1.0E-4f && this.g.a == this.f.a;
    }

    @Override // f6.l
    public l.a a(l.a aVar) throws l.c {
        int i = aVar.c;
        if (i != 2 && i != 4) {
            throw new l.c(aVar);
        }
        int i2 = this.c;
        if (i2 == -1) {
            i2 = aVar.a;
        }
        this.f = aVar;
        l.a aVar2 = new l.a(i2, aVar.b, aVar.c);
        this.g = aVar2;
        this.j = true;
        return aVar2;
    }

    @Override // f6.l
    public void b(l.b bVar) {
        if (isActive()) {
            l.a aVar = this.f;
            this.h = aVar;
            l.a aVar2 = this.g;
            this.i = aVar2;
            if (this.j) {
                this.k = new o(aVar.a, aVar.b, this.d, this.e, aVar2.a, aVar.c == 4);
            } else {
                o oVar = this.k;
                if (oVar != null) {
                    oVar.n();
                }
            }
        }
        this.m = l.a;
        this.n = 0L;
        this.o = 0L;
        this.p = false;
    }

    @Override // f6.l
    public long c(long j) {
        return f(j);
    }

    public long e(long j) {
        if (this.o < 1024) {
            return (long) (((double) this.d) * j);
        }
        long jQ = this.n - ((long) ((o) s.s(this.k)).q());
        int i = this.i.a;
        int i2 = this.h.a;
        return i == i2 ? q0.j1(j, jQ, this.o) : q0.j1(j, jQ * ((long) i), this.o * ((long) i2));
    }

    public long f(long j) {
        if (this.o < 1024) {
            return (long) (j / ((double) this.d));
        }
        long jQ = this.n - ((long) ((o) s.s(this.k)).q());
        int i = this.i.a;
        int i2 = this.h.a;
        return i == i2 ? q0.j1(j, this.o, jQ) : q0.j1(j, this.o * ((long) i2), jQ * ((long) i));
    }

    public void g(float f) {
        s.d(f > 0.0f);
        if (this.e != f) {
            this.e = f;
            this.j = true;
        }
    }

    @Override // f6.l
    public ByteBuffer getOutput() {
        int iP;
        o oVar = this.k;
        if (oVar != null && (iP = oVar.p()) > 0) {
            if (this.l.capacity() < iP) {
                this.l = ByteBuffer.allocateDirect(iP).order(ByteOrder.nativeOrder());
            } else {
                this.l.clear();
            }
            oVar.o(this.l);
            this.l.flip();
            this.o += (long) iP;
            this.m = this.l;
        }
        ByteBuffer byteBuffer = this.m;
        this.m = l.a;
        return byteBuffer;
    }

    public void h(float f) {
        s.d(f > 0.0f);
        if (this.d != f) {
            this.d = f;
            this.j = true;
        }
    }

    @Override // f6.l
    public boolean isActive() {
        if (this.g.a != -1) {
            return this.b || !d();
        }
        return false;
    }

    @Override // f6.l
    public boolean isEnded() {
        if (!this.p) {
            return false;
        }
        o oVar = this.k;
        return oVar == null || oVar.p() == 0;
    }

    @Override // f6.l
    public void queueEndOfStream() {
        o oVar = this.k;
        if (oVar != null) {
            oVar.u();
        }
        this.p = true;
    }

    @Override // f6.l
    public void queueInput(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            o oVar = (o) s.s(this.k);
            this.n += (long) byteBuffer.remaining();
            oVar.v(byteBuffer);
        }
    }

    @Override // f6.l
    public void reset() {
        this.d = 1.0f;
        this.e = 1.0f;
        l.a aVar = l.a.e;
        this.f = aVar;
        this.g = aVar;
        this.h = aVar;
        this.i = aVar;
        ByteBuffer byteBuffer = l.a;
        this.l = byteBuffer;
        this.m = byteBuffer;
        this.c = -1;
        this.j = false;
        this.k = null;
        this.n = 0L;
        this.o = 0L;
        this.p = false;
    }

    p(boolean z) {
        this.d = 1.0f;
        this.e = 1.0f;
        l.a aVar = l.a.e;
        this.f = aVar;
        this.g = aVar;
        this.h = aVar;
        this.i = aVar;
        ByteBuffer byteBuffer = l.a;
        this.l = byteBuffer;
        this.m = byteBuffer;
        this.c = -1;
        this.b = z;
    }
}
