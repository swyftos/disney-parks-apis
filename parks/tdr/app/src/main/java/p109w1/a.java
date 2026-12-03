package p109w1;

import N0.C0574a;
import androidx.media3.common.ParserException;
import java.io.IOException;
import java.util.ArrayDeque;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p023e1.InterfaceC1162q;

/* JADX INFO: compiled from: DefaultEbmlReader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f20836a = new byte[8];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayDeque<b> f20837b = new ArrayDeque<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g f20838c = new g();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private p109w1.b f20839d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f20840e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f20841f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f20842g;

    /* JADX INFO: compiled from: DefaultEbmlReader.java */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f20843a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f20844b;

        private b(int i5, long j5) {
            this.f20843a = i5;
            this.f20844b = j5;
        }
    }

    @RequiresNonNull({"processor"})
    private long d(InterfaceC1162q interfaceC1162q) throws IOException {
        interfaceC1162q.g();
        while (true) {
            interfaceC1162q.o(this.f20836a, 0, 4);
            int iC = g.c(this.f20836a[0]);
            if (iC != -1 && iC <= 4) {
                int iA = (int) g.a(this.f20836a, iC, false);
                if (this.f20839d.e(iA)) {
                    interfaceC1162q.m(iC);
                    return iA;
                }
            }
            interfaceC1162q.m(1);
        }
    }

    private double e(InterfaceC1162q interfaceC1162q, int i5) throws IOException {
        long jF = f(interfaceC1162q, i5);
        return i5 == 4 ? Float.intBitsToFloat((int) jF) : Double.longBitsToDouble(jF);
    }

    private long f(InterfaceC1162q interfaceC1162q, int i5) throws IOException {
        interfaceC1162q.readFully(this.f20836a, 0, i5);
        long j5 = 0;
        for (int i6 = 0; i6 < i5; i6++) {
            j5 = (j5 << 8) | ((long) (this.f20836a[i6] & 255));
        }
        return j5;
    }

    private static String g(InterfaceC1162q interfaceC1162q, int i5) throws IOException {
        if (i5 == 0) {
            return "";
        }
        byte[] bArr = new byte[i5];
        interfaceC1162q.readFully(bArr, 0, i5);
        while (i5 > 0 && bArr[i5 - 1] == 0) {
            i5--;
        }
        return new String(bArr, 0, i5);
    }

    @Override // p109w1.c
    public boolean a(InterfaceC1162q interfaceC1162q) throws IOException {
        C0574a.i(this.f20839d);
        while (true) {
            b bVarPeek = this.f20837b.peek();
            if (bVarPeek != null && interfaceC1162q.getPosition() >= bVarPeek.f20844b) {
                this.f20839d.a(this.f20837b.pop().f20843a);
                return true;
            }
            if (this.f20840e == 0) {
                long jD = this.f20838c.d(interfaceC1162q, true, false, 4);
                if (jD == -2) {
                    jD = d(interfaceC1162q);
                }
                if (jD == -1) {
                    return false;
                }
                this.f20841f = (int) jD;
                this.f20840e = 1;
            }
            if (this.f20840e == 1) {
                this.f20842g = this.f20838c.d(interfaceC1162q, false, true, 8);
                this.f20840e = 2;
            }
            int iD = this.f20839d.d(this.f20841f);
            if (iD != 0) {
                if (iD == 1) {
                    long position = interfaceC1162q.getPosition();
                    this.f20837b.push(new b(this.f20841f, this.f20842g + position));
                    this.f20839d.h(this.f20841f, position, this.f20842g);
                    this.f20840e = 0;
                    return true;
                }
                if (iD == 2) {
                    long j5 = this.f20842g;
                    if (j5 <= 8) {
                        this.f20839d.c(this.f20841f, f(interfaceC1162q, (int) j5));
                        this.f20840e = 0;
                        return true;
                    }
                    throw ParserException.a("Invalid integer size: " + this.f20842g, null);
                }
                if (iD == 3) {
                    long j6 = this.f20842g;
                    if (j6 <= 2147483647L) {
                        this.f20839d.f(this.f20841f, g(interfaceC1162q, (int) j6));
                        this.f20840e = 0;
                        return true;
                    }
                    throw ParserException.a("String element size: " + this.f20842g, null);
                }
                if (iD == 4) {
                    this.f20839d.g(this.f20841f, (int) this.f20842g, interfaceC1162q);
                    this.f20840e = 0;
                    return true;
                }
                if (iD != 5) {
                    throw ParserException.a("Invalid element type " + iD, null);
                }
                long j7 = this.f20842g;
                if (j7 == 4 || j7 == 8) {
                    this.f20839d.b(this.f20841f, e(interfaceC1162q, (int) j7));
                    this.f20840e = 0;
                    return true;
                }
                throw ParserException.a("Invalid float size: " + this.f20842g, null);
            }
            interfaceC1162q.m((int) this.f20842g);
            this.f20840e = 0;
        }
    }

    @Override // p109w1.c
    public void b(p109w1.b bVar) {
        this.f20839d = bVar;
    }

    @Override // p109w1.c
    public void c() {
        this.f20840e = 0;
        this.f20837b.clear();
        this.f20838c.e();
    }
}
