package K1;

import java.io.IOException;
import p023e1.AbstractC1150e;
import p023e1.InterfaceC1162q;

/* JADX INFO: compiled from: PsBinarySearchSeeker.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class z extends AbstractC1150e {

    /* JADX INFO: compiled from: PsBinarySearchSeeker.java */
    private static final class b implements AbstractC1150e.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final N0.B f2630a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final N0.v f2631b;

        private AbstractC1150e.C0171e c(N0.v vVar, long j5, long j6) {
            int iF = -1;
            int iF2 = -1;
            long j7 = -9223372036854775807L;
            while (vVar.a() >= 4) {
                if (z.k(vVar.e(), vVar.f()) != 442) {
                    vVar.V(1);
                } else {
                    vVar.V(4);
                    long jL = A.l(vVar);
                    if (jL != -9223372036854775807L) {
                        long jB = this.f2630a.b(jL);
                        if (jB > j5) {
                            return j7 == -9223372036854775807L ? AbstractC1150e.C0171e.d(jB, j6) : AbstractC1150e.C0171e.e(j6 + ((long) iF2));
                        }
                        if (100000 + jB > j5) {
                            return AbstractC1150e.C0171e.e(j6 + ((long) vVar.f()));
                        }
                        iF2 = vVar.f();
                        j7 = jB;
                    }
                    d(vVar);
                    iF = vVar.f();
                }
            }
            return j7 != -9223372036854775807L ? AbstractC1150e.C0171e.f(j7, j6 + ((long) iF)) : AbstractC1150e.C0171e.f17098d;
        }

        private static void d(N0.v vVar) {
            int iK;
            int iG = vVar.g();
            if (vVar.a() < 10) {
                vVar.U(iG);
                return;
            }
            vVar.V(9);
            int iH = vVar.H() & 7;
            if (vVar.a() < iH) {
                vVar.U(iG);
                return;
            }
            vVar.V(iH);
            if (vVar.a() < 4) {
                vVar.U(iG);
                return;
            }
            if (z.k(vVar.e(), vVar.f()) == 443) {
                vVar.V(4);
                int iN = vVar.N();
                if (vVar.a() < iN) {
                    vVar.U(iG);
                    return;
                }
                vVar.V(iN);
            }
            while (vVar.a() >= 4 && (iK = z.k(vVar.e(), vVar.f())) != 442 && iK != 441 && (iK >>> 8) == 1) {
                vVar.V(4);
                if (vVar.a() < 2) {
                    vVar.U(iG);
                    return;
                }
                vVar.U(Math.min(vVar.g(), vVar.f() + vVar.N()));
            }
        }

        @Override // p023e1.AbstractC1150e.f
        public AbstractC1150e.C0171e a(InterfaceC1162q interfaceC1162q, long j5) throws IOException {
            long position = interfaceC1162q.getPosition();
            int iMin = (int) Math.min(20000L, interfaceC1162q.b() - position);
            this.f2631b.Q(iMin);
            interfaceC1162q.o(this.f2631b.e(), 0, iMin);
            return c(this.f2631b, j5, position);
        }

        @Override // p023e1.AbstractC1150e.f
        public void b() {
            this.f2631b.R(N0.G.f3057f);
        }

        private b(N0.B b5) {
            this.f2630a = b5;
            this.f2631b = new N0.v();
        }
    }

    public z(N0.B b5, long j5, long j6) {
        super(new AbstractC1150e.b(), new b(b5), j5, 0L, j5 + 1, 0L, j6, 188L, 1000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int k(byte[] bArr, int i5) {
        return (bArr[i5 + 3] & 255) | ((bArr[i5] & 255) << 24) | ((bArr[i5 + 1] & 255) << 16) | ((bArr[i5 + 2] & 255) << 8);
    }
}
