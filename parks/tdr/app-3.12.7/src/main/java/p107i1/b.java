package p107i1;

import java.io.IOException;
import java.util.Objects;
import p042d1.AbstractC3270e;
import p042d1.InterfaceC3282q;
import p042d1.v;
import p042d1.y;

/* JADX INFO: compiled from: FlacBinarySearchSeeker.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class b extends AbstractC3270e {

    /* JADX INFO: renamed from: i1.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FlacBinarySearchSeeker.java */
    private static final class C0342b implements AbstractC3270e.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final y f34350a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f34351b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final v.a f34352c;

        private long c(InterfaceC3282q interfaceC3282q) throws IOException {
            while (interfaceC3282q.j() < interfaceC3282q.b() - 6 && !v.h(interfaceC3282q, this.f34350a, this.f34351b, this.f34352c)) {
                interfaceC3282q.k(1);
            }
            if (interfaceC3282q.j() < interfaceC3282q.b() - 6) {
                return this.f34352c.f32672a;
            }
            interfaceC3282q.k((int) (interfaceC3282q.b() - interfaceC3282q.j()));
            return this.f34350a.f32685j;
        }

        @Override // p042d1.AbstractC3270e.f
        public AbstractC3270e.C0317e a(InterfaceC3282q interfaceC3282q, long j10) throws IOException {
            long position = interfaceC3282q.getPosition();
            long jC = c(interfaceC3282q);
            long j11 = interfaceC3282q.j();
            interfaceC3282q.k(Math.max(6, this.f34350a.f32678c));
            long jC2 = c(interfaceC3282q);
            long j12 = interfaceC3282q.j();
            if (jC > j10 || jC2 <= j10) {
                return jC2 <= j10 ? AbstractC3270e.C0317e.f(jC2, j12) : AbstractC3270e.C0317e.d(jC, position);
            }
            return AbstractC3270e.C0317e.e(j11);
        }

        private C0342b(y yVar, int i10) {
            this.f34350a = yVar;
            this.f34351b = i10;
            this.f34352c = new v.a();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(final y yVar, int i10, long j10, long j11) {
        super(new AbstractC3270e.d() { // from class: i1.a
            @Override // p042d1.AbstractC3270e.d
            public final long a(long j12) {
                return yVar.i(j12);
            }
        }, new C0342b(yVar, i10), yVar.f(), 0L, yVar.f32685j, j10, j11, yVar.d(), Math.max(6, yVar.f32678c));
        Objects.requireNonNull(yVar);
    }
}
