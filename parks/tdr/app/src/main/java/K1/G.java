package K1;

import java.io.IOException;
import p023e1.AbstractC1150e;
import p023e1.InterfaceC1162q;

/* JADX INFO: compiled from: TsBinarySearchSeeker.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class G extends AbstractC1150e {

    /* JADX INFO: compiled from: TsBinarySearchSeeker.java */
    private static final class a implements AbstractC1150e.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final N0.B f2264a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final N0.v f2265b = new N0.v();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f2266c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f2267d;

        public a(int i5, N0.B b5, int i6) {
            this.f2266c = i5;
            this.f2264a = b5;
            this.f2267d = i6;
        }

        private AbstractC1150e.C0171e c(N0.v vVar, long j5, long j6) {
            int iA;
            int iA2;
            int iG = vVar.g();
            long j7 = -1;
            long j8 = -1;
            long j9 = -9223372036854775807L;
            while (vVar.a() >= 188 && (iA2 = (iA = L.a(vVar.e(), vVar.f(), iG)) + 188) <= iG) {
                long jC = L.c(vVar, iA, this.f2266c);
                if (jC != -9223372036854775807L) {
                    long jB = this.f2264a.b(jC);
                    if (jB > j5) {
                        return j9 == -9223372036854775807L ? AbstractC1150e.C0171e.d(jB, j6) : AbstractC1150e.C0171e.e(j6 + j8);
                    }
                    if (100000 + jB > j5) {
                        return AbstractC1150e.C0171e.e(((long) iA) + j6);
                    }
                    j8 = iA;
                    j9 = jB;
                }
                vVar.U(iA2);
                j7 = iA2;
            }
            return j9 != -9223372036854775807L ? AbstractC1150e.C0171e.f(j9, j6 + j7) : AbstractC1150e.C0171e.f17098d;
        }

        @Override // p023e1.AbstractC1150e.f
        public AbstractC1150e.C0171e a(InterfaceC1162q interfaceC1162q, long j5) throws IOException {
            long position = interfaceC1162q.getPosition();
            int iMin = (int) Math.min(this.f2267d, interfaceC1162q.b() - position);
            this.f2265b.Q(iMin);
            interfaceC1162q.o(this.f2265b.e(), 0, iMin);
            return c(this.f2265b, j5, position);
        }

        @Override // p023e1.AbstractC1150e.f
        public void b() {
            this.f2265b.R(N0.G.f3057f);
        }
    }

    public G(N0.B b5, long j5, long j6, int i5, int i6) {
        super(new AbstractC1150e.b(), new a(i5, b5, i6), j5, 0L, j5 + 1, 0L, j6, 188L, 940);
    }
}
