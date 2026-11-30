package w7;

import com.google.common.base.p;
import e7.r;
import java.io.IOException;
import java.util.ArrayDeque;
import x5.w;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class a implements c {
    private final byte[] a = new byte[8];
    private final ArrayDeque<b> b = new ArrayDeque<>();
    private final g c = new g();
    private w7.b d;
    private int e;
    private int f;
    private long g;

    private static final class b {
        private final int a;
        private final long b;

        private b(int i, long j) {
            this.a = i;
            this.b = j;
        }
    }

    private long c(r rVar) throws IOException {
        rVar.i();
        while (true) {
            rVar.f(this.a, 0, 4);
            int iC = g.c(this.a[0]);
            if (iC != -1 && iC <= 4) {
                int iA = (int) g.a(this.a, iC, false);
                if (this.d.h(iA)) {
                    rVar.o(iC);
                    return iA;
                }
            }
            rVar.o(1);
        }
    }

    private double d(r rVar, int i) throws IOException {
        long jE = e(rVar, i);
        return i == 4 ? Float.intBitsToFloat((int) jE) : Double.longBitsToDouble(jE);
    }

    private long e(r rVar, int i) throws IOException {
        rVar.readFully(this.a, 0, i);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j = (j << 8) | ((long) (this.a[i2] & 255));
        }
        return j;
    }

    private static String f(r rVar, int i) throws IOException {
        if (i == 0) {
            return "";
        }
        byte[] bArr = new byte[i];
        rVar.readFully(bArr, 0, i);
        while (i > 0 && bArr[i - 1] == 0) {
            i--;
        }
        return new String(bArr, 0, i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    @Override // w7.c
    public boolean a(r rVar) throws w, IOException {
        p.s(this.d);
        while (true) {
            b bVarPeek = this.b.peek();
            if (bVarPeek != null && rVar.getPosition() >= bVarPeek.b) {
                this.d.a(this.b.pop().a);
                return true;
            }
            if (this.e == 0) {
                long jD = this.c.d(rVar, true, false, 4);
                if (jD == -2) {
                    jD = c(rVar);
                }
                if (jD == -1) {
                    return false;
                }
                this.f = (int) jD;
                this.e = 1;
            }
            if (this.e == 1) {
                this.g = this.c.d(rVar, false, true, 8);
                this.e = 2;
            }
            int iG = this.d.g(this.f);
            if (iG != 0) {
                if (iG == 1) {
                    long position = rVar.getPosition();
                    this.b.push(new b(this.f, this.g + position));
                    this.d.e(this.f, position, this.g);
                    this.e = 0;
                    return true;
                }
                if (iG == 2) {
                    long j = this.g;
                    if (j <= 8) {
                        this.d.c(this.f, e(rVar, (int) j));
                        this.e = 0;
                        return true;
                    }
                    throw w.a("Invalid integer size: " + this.g, (Throwable) null);
                }
                if (iG == 3) {
                    long j2 = this.g;
                    if (j2 <= 2147483647L) {
                        this.d.d(this.f, f(rVar, (int) j2));
                        this.e = 0;
                        return true;
                    }
                    throw w.a("String element size: " + this.g, (Throwable) null);
                }
                if (iG == 4) {
                    this.d.f(this.f, (int) this.g, rVar);
                    this.e = 0;
                    return true;
                }
                if (iG != 5) {
                    throw w.a("Invalid element type " + iG, (Throwable) null);
                }
                long j3 = this.g;
                if (j3 == 4 || j3 == 8) {
                    this.d.b(this.f, d(rVar, (int) j3));
                    this.e = 0;
                    return true;
                }
                throw w.a("Invalid float size: " + this.g, (Throwable) null);
            }
            rVar.o((int) this.g);
            this.e = 0;
        }
    }

    @Override // w7.c
    public void b(w7.b bVar) {
        this.d = bVar;
    }

    @Override // w7.c
    public void reset() {
        this.e = 0;
        this.b.clear();
        this.c.e();
    }
}
