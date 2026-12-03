package p048j1;

import java.io.IOException;
import java.util.Objects;
import p023e1.AbstractC1150e;
import p023e1.InterfaceC1162q;
import p023e1.v;
import p023e1.y;

/* JADX INFO: compiled from: FlacBinarySearchSeeker.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class b extends AbstractC1150e {

    /* JADX INFO: renamed from: j1.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FlacBinarySearchSeeker.java */
    private static final class C0184b implements AbstractC1150e.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final y f17852a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f17853b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final v.a f17854c;

        private long c(InterfaceC1162q interfaceC1162q) throws IOException {
            while (interfaceC1162q.j() < interfaceC1162q.b() - 6 && !v.h(interfaceC1162q, this.f17852a, this.f17853b, this.f17854c)) {
                interfaceC1162q.k(1);
            }
            if (interfaceC1162q.j() < interfaceC1162q.b() - 6) {
                return this.f17854c.f17165a;
            }
            interfaceC1162q.k((int) (interfaceC1162q.b() - interfaceC1162q.j()));
            return this.f17852a.f17178j;
        }

        @Override // p023e1.AbstractC1150e.f
        public AbstractC1150e.C0171e a(InterfaceC1162q interfaceC1162q, long j5) throws IOException {
            long position = interfaceC1162q.getPosition();
            long jC = c(interfaceC1162q);
            long j6 = interfaceC1162q.j();
            interfaceC1162q.k(Math.max(6, this.f17852a.f17171c));
            long jC2 = c(interfaceC1162q);
            long j7 = interfaceC1162q.j();
            if (jC > j5 || jC2 <= j5) {
                return jC2 <= j5 ? AbstractC1150e.C0171e.f(jC2, j7) : AbstractC1150e.C0171e.d(jC, position);
            }
            return AbstractC1150e.C0171e.e(j6);
        }

        private C0184b(y yVar, int i5) {
            this.f17852a = yVar;
            this.f17853b = i5;
            this.f17854c = new v.a();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(final y yVar, int i5, long j5, long j6) {
        super(new AbstractC1150e.d() { // from class: j1.a
            @Override // p023e1.AbstractC1150e.d
            public final long a(long j7) {
                return yVar.i(j7);
            }
        }, new C0184b(yVar, i5), yVar.f(), 0L, yVar.f17178j, j5, j6, yVar.d(), Math.max(6, yVar.f17171c));
        Objects.requireNonNull(yVar);
    }
}
