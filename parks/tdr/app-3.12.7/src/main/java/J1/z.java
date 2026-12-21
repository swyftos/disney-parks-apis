package J1;

import java.io.IOException;
import p042d1.AbstractC3270e;
import p042d1.InterfaceC3282q;

/* JADX INFO: compiled from: PsBinarySearchSeeker.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class z extends AbstractC3270e {

    /* JADX INFO: compiled from: PsBinarySearchSeeker.java */
    private static final class b implements AbstractC3270e.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final M0.B f4185a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final M0.v f4186b;

        private AbstractC3270e.C0317e c(M0.v vVar, long j10, long j11) {
            int iF = -1;
            int iF2 = -1;
            long j12 = -9223372036854775807L;
            while (vVar.a() >= 4) {
                if (z.k(vVar.e(), vVar.f()) != 442) {
                    vVar.V(1);
                } else {
                    vVar.V(4);
                    long jL = A.l(vVar);
                    if (jL != -9223372036854775807L) {
                        long jB = this.f4185a.b(jL);
                        if (jB > j10) {
                            return j12 == -9223372036854775807L ? AbstractC3270e.C0317e.d(jB, j11) : AbstractC3270e.C0317e.e(j11 + ((long) iF2));
                        }
                        if (100000 + jB > j10) {
                            return AbstractC3270e.C0317e.e(j11 + ((long) vVar.f()));
                        }
                        iF2 = vVar.f();
                        j12 = jB;
                    }
                    d(vVar);
                    iF = vVar.f();
                }
            }
            return j12 != -9223372036854775807L ? AbstractC3270e.C0317e.f(j12, j11 + ((long) iF)) : AbstractC3270e.C0317e.f32605d;
        }

        private static void d(M0.v vVar) {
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

        @Override // p042d1.AbstractC3270e.f
        public AbstractC3270e.C0317e a(InterfaceC3282q interfaceC3282q, long j10) throws IOException {
            long position = interfaceC3282q.getPosition();
            int iMin = (int) Math.min(20000L, interfaceC3282q.b() - position);
            this.f4186b.Q(iMin);
            interfaceC3282q.o(this.f4186b.e(), 0, iMin);
            return c(this.f4186b, j10, position);
        }

        @Override // p042d1.AbstractC3270e.f
        public void b() {
            this.f4186b.R(M0.G.f7404f);
        }

        private b(M0.B b10) {
            this.f4185a = b10;
            this.f4186b = new M0.v();
        }
    }

    public z(M0.B b10, long j10, long j11) {
        super(new AbstractC3270e.b(), new b(b10), j10, 0L, j10 + 1, 0L, j11, 188L, 1000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int k(byte[] bArr, int i10) {
        return (bArr[i10 + 3] & 255) | ((bArr[i10] & 255) << 24) | ((bArr[i10 + 1] & 255) << 16) | ((bArr[i10 + 2] & 255) << 8);
    }
}
