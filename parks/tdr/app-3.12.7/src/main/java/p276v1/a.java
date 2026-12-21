package p276v1;

import M0.C1466a;
import androidx.media3.common.ParserException;
import java.io.IOException;
import java.util.ArrayDeque;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p042d1.InterfaceC3282q;

/* JADX INFO: compiled from: DefaultEbmlReader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f57066a = new byte[8];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayDeque<b> f57067b = new ArrayDeque<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g f57068c = new g();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private p276v1.b f57069d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f57070e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f57071f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f57072g;

    /* JADX INFO: compiled from: DefaultEbmlReader.java */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f57073a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f57074b;

        private b(int i10, long j10) {
            this.f57073a = i10;
            this.f57074b = j10;
        }
    }

    @RequiresNonNull({"processor"})
    private long d(InterfaceC3282q interfaceC3282q) throws IOException {
        interfaceC3282q.f();
        while (true) {
            interfaceC3282q.o(this.f57066a, 0, 4);
            int iC = g.c(this.f57066a[0]);
            if (iC != -1 && iC <= 4) {
                int iA = (int) g.a(this.f57066a, iC, false);
                if (this.f57069d.e(iA)) {
                    interfaceC3282q.m(iC);
                    return iA;
                }
            }
            interfaceC3282q.m(1);
        }
    }

    private double e(InterfaceC3282q interfaceC3282q, int i10) throws IOException {
        long jF = f(interfaceC3282q, i10);
        return i10 == 4 ? Float.intBitsToFloat((int) jF) : Double.longBitsToDouble(jF);
    }

    private long f(InterfaceC3282q interfaceC3282q, int i10) throws IOException {
        interfaceC3282q.readFully(this.f57066a, 0, i10);
        long j10 = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            j10 = (j10 << 8) | ((long) (this.f57066a[i11] & 255));
        }
        return j10;
    }

    private static String g(InterfaceC3282q interfaceC3282q, int i10) throws IOException {
        if (i10 == 0) {
            return "";
        }
        byte[] bArr = new byte[i10];
        interfaceC3282q.readFully(bArr, 0, i10);
        while (i10 > 0 && bArr[i10 - 1] == 0) {
            i10--;
        }
        return new String(bArr, 0, i10);
    }

    @Override // p276v1.c
    public boolean a(InterfaceC3282q interfaceC3282q) throws IOException {
        C1466a.i(this.f57069d);
        while (true) {
            b bVarPeek = this.f57067b.peek();
            if (bVarPeek != null && interfaceC3282q.getPosition() >= bVarPeek.f57074b) {
                this.f57069d.a(this.f57067b.pop().f57073a);
                return true;
            }
            if (this.f57070e == 0) {
                long jD = this.f57068c.d(interfaceC3282q, true, false, 4);
                if (jD == -2) {
                    jD = d(interfaceC3282q);
                }
                if (jD == -1) {
                    return false;
                }
                this.f57071f = (int) jD;
                this.f57070e = 1;
            }
            if (this.f57070e == 1) {
                this.f57072g = this.f57068c.d(interfaceC3282q, false, true, 8);
                this.f57070e = 2;
            }
            int iD = this.f57069d.d(this.f57071f);
            if (iD != 0) {
                if (iD == 1) {
                    long position = interfaceC3282q.getPosition();
                    this.f57067b.push(new b(this.f57071f, this.f57072g + position));
                    this.f57069d.h(this.f57071f, position, this.f57072g);
                    this.f57070e = 0;
                    return true;
                }
                if (iD == 2) {
                    long j10 = this.f57072g;
                    if (j10 <= 8) {
                        this.f57069d.c(this.f57071f, f(interfaceC3282q, (int) j10));
                        this.f57070e = 0;
                        return true;
                    }
                    throw ParserException.a("Invalid integer size: " + this.f57072g, null);
                }
                if (iD == 3) {
                    long j11 = this.f57072g;
                    if (j11 <= 2147483647L) {
                        this.f57069d.f(this.f57071f, g(interfaceC3282q, (int) j11));
                        this.f57070e = 0;
                        return true;
                    }
                    throw ParserException.a("String element size: " + this.f57072g, null);
                }
                if (iD == 4) {
                    this.f57069d.g(this.f57071f, (int) this.f57072g, interfaceC3282q);
                    this.f57070e = 0;
                    return true;
                }
                if (iD != 5) {
                    throw ParserException.a("Invalid element type " + iD, null);
                }
                long j12 = this.f57072g;
                if (j12 == 4 || j12 == 8) {
                    this.f57069d.b(this.f57071f, e(interfaceC3282q, (int) j12));
                    this.f57070e = 0;
                    return true;
                }
                throw ParserException.a("Invalid float size: " + this.f57072g, null);
            }
            interfaceC3282q.m((int) this.f57072g);
            this.f57070e = 0;
        }
    }

    @Override // p276v1.c
    public void b() {
        this.f57070e = 0;
        this.f57067b.clear();
        this.f57068c.e();
    }

    @Override // p276v1.c
    public void c(p276v1.b bVar) {
        this.f57069d = bVar;
    }
}
