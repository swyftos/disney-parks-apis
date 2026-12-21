package J1;

import java.io.IOException;
import p042d1.AbstractC3270e;
import p042d1.InterfaceC3282q;

/* JADX INFO: compiled from: TsBinarySearchSeeker.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class G extends AbstractC3270e {

    /* JADX INFO: compiled from: TsBinarySearchSeeker.java */
    private static final class a implements AbstractC3270e.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final M0.B f3819a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final M0.v f3820b = new M0.v();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f3821c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f3822d;

        public a(int i10, M0.B b10, int i11) {
            this.f3821c = i10;
            this.f3819a = b10;
            this.f3822d = i11;
        }

        private AbstractC3270e.C0317e c(M0.v vVar, long j10, long j11) {
            int iA;
            int iA2;
            int iG = vVar.g();
            long j12 = -1;
            long j13 = -1;
            long j14 = -9223372036854775807L;
            while (vVar.a() >= 188 && (iA2 = (iA = L.a(vVar.e(), vVar.f(), iG)) + 188) <= iG) {
                long jC = L.c(vVar, iA, this.f3821c);
                if (jC != -9223372036854775807L) {
                    long jB = this.f3819a.b(jC);
                    if (jB > j10) {
                        return j14 == -9223372036854775807L ? AbstractC3270e.C0317e.d(jB, j11) : AbstractC3270e.C0317e.e(j11 + j13);
                    }
                    if (100000 + jB > j10) {
                        return AbstractC3270e.C0317e.e(((long) iA) + j11);
                    }
                    j13 = iA;
                    j14 = jB;
                }
                vVar.U(iA2);
                j12 = iA2;
            }
            return j14 != -9223372036854775807L ? AbstractC3270e.C0317e.f(j14, j11 + j12) : AbstractC3270e.C0317e.f32605d;
        }

        @Override // p042d1.AbstractC3270e.f
        public AbstractC3270e.C0317e a(InterfaceC3282q interfaceC3282q, long j10) throws IOException {
            long position = interfaceC3282q.getPosition();
            int iMin = (int) Math.min(this.f3822d, interfaceC3282q.b() - position);
            this.f3820b.Q(iMin);
            interfaceC3282q.o(this.f3820b.e(), 0, iMin);
            return c(this.f3820b, j10, position);
        }

        @Override // p042d1.AbstractC3270e.f
        public void b() {
            this.f3820b.R(M0.G.f7404f);
        }
    }

    public G(M0.B b10, long j10, long j11, int i10, int i11) {
        super(new AbstractC3270e.b(), new a(i10, b10, i11), j10, 0L, j10 + 1, 0L, j11, 188L, 940);
    }
}
