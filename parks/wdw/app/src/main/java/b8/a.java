package b8;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.google.common.base.s;
import e6.w;
import j7.r;
import java.io.IOException;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes13.dex */
final class a implements c {
    private final byte[] a = new byte[8];
    private final ArrayDeque<b> b = new ArrayDeque<>();
    private final g c = new g();
    private b8.b d;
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
        rVar.resetPeekPosition();
        while (true) {
            rVar.peekFully(this.a, 0, 4);
            int iC = g.c(this.a[0]);
            if (iC != -1 && iC <= 4) {
                int iA = (int) g.a(this.a, iC, false);
                if (this.d.isLevel1Element(iA)) {
                    rVar.skipFully(iC);
                    return iA;
                }
            }
            rVar.skipFully(1);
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
            return ResidentOffersDataFactory.EMPTY_STRING;
        }
        byte[] bArr = new byte[i];
        rVar.readFully(bArr, 0, i);
        while (i > 0 && bArr[i - 1] == 0) {
            i--;
        }
        return new String(bArr, 0, i);
    }

    @Override // b8.c
    public boolean a(r rVar) throws IOException {
        s.s(this.d);
        while (true) {
            b bVarPeek = this.b.peek();
            if (bVarPeek != null && rVar.getPosition() >= bVarPeek.b) {
                this.d.endMasterElement(this.b.pop().a);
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
            int elementType = this.d.getElementType(this.f);
            if (elementType != 0) {
                if (elementType == 1) {
                    long position = rVar.getPosition();
                    this.b.push(new b(this.f, this.g + position));
                    this.d.startMasterElement(this.f, position, this.g);
                    this.e = 0;
                    return true;
                }
                if (elementType == 2) {
                    long j = this.g;
                    if (j <= 8) {
                        this.d.integerElement(this.f, e(rVar, (int) j));
                        this.e = 0;
                        return true;
                    }
                    throw w.a("Invalid integer size: " + this.g, null);
                }
                if (elementType == 3) {
                    long j2 = this.g;
                    if (j2 <= 2147483647L) {
                        this.d.stringElement(this.f, f(rVar, (int) j2));
                        this.e = 0;
                        return true;
                    }
                    throw w.a("String element size: " + this.g, null);
                }
                if (elementType == 4) {
                    this.d.a(this.f, (int) this.g, rVar);
                    this.e = 0;
                    return true;
                }
                if (elementType != 5) {
                    throw w.a("Invalid element type " + elementType, null);
                }
                long j3 = this.g;
                if (j3 == 4 || j3 == 8) {
                    this.d.floatElement(this.f, d(rVar, (int) j3));
                    this.e = 0;
                    return true;
                }
                throw w.a("Invalid float size: " + this.g, null);
            }
            rVar.skipFully((int) this.g);
            this.e = 0;
        }
    }

    @Override // b8.c
    public void b(b8.b bVar) {
        this.d = bVar;
    }

    @Override // b8.c
    public void reset() {
        this.e = 0;
        this.b.clear();
        this.c.e();
    }
}
