package J1;

import M0.C1466a;
import androidx.media3.common.ParserException;
import java.io.EOFException;
import java.io.IOException;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p042d1.C3273h;
import p042d1.InterfaceC3281p;
import p042d1.InterfaceC3282q;

/* JADX INFO: renamed from: J1.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AdtsExtractor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class C0901h implements InterfaceC3281p {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final p042d1.u f3911m = new p042d1.u() { // from class: J1.g
        @Override // p042d1.u
        public final InterfaceC3281p[] e() {
            return C0901h.d();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f3912a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C0902i f3913b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final M0.v f3914c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final M0.v f3915d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final M0.u f3916e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private p042d1.r f3917f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f3918g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f3919h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f3920i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f3921j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f3922k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f3923l;

    public C0901h() {
        this(0);
    }

    public static /* synthetic */ InterfaceC3281p[] d() {
        return new InterfaceC3281p[]{new C0901h()};
    }

    private void f(InterfaceC3282q interfaceC3282q) throws IOException {
        if (this.f3921j) {
            return;
        }
        this.f3920i = -1;
        interfaceC3282q.f();
        long j10 = 0;
        if (interfaceC3282q.getPosition() == 0) {
            m(interfaceC3282q);
        }
        int i10 = 0;
        int i11 = 0;
        while (true) {
            try {
                if (interfaceC3282q.d(this.f3915d.e(), 0, 2, true)) {
                    this.f3915d.U(0);
                    if (!C0902i.m(this.f3915d.N())) {
                        break;
                    }
                    if (interfaceC3282q.d(this.f3915d.e(), 0, 4, true)) {
                        this.f3916e.p(14);
                        int iH = this.f3916e.h(13);
                        if (iH <= 6) {
                            this.f3921j = true;
                            throw ParserException.a("Malformed ADTS stream", null);
                        }
                        j10 += (long) iH;
                        i11++;
                        if (i11 != 1000 && interfaceC3282q.n(iH - 6, true)) {
                        }
                    }
                }
            } catch (EOFException unused) {
            }
            i10 = i11;
            break;
        }
        interfaceC3282q.f();
        if (i10 > 0) {
            this.f3920i = (int) (j10 / ((long) i10));
        } else {
            this.f3920i = -1;
        }
        this.f3921j = true;
    }

    private static int g(int i10, long j10) {
        return (int) ((((long) i10) * 8000000) / j10);
    }

    private p042d1.J h(long j10, boolean z10) {
        return new C3273h(j10, this.f3919h, g(this.f3920i, this.f3913b.k()), this.f3920i, z10);
    }

    @RequiresNonNull({"extractorOutput"})
    private void l(long j10, boolean z10) {
        if (this.f3923l) {
            return;
        }
        boolean z11 = (this.f3912a & 1) != 0 && this.f3920i > 0;
        if (z11 && this.f3913b.k() == -9223372036854775807L && !z10) {
            return;
        }
        if (!z11 || this.f3913b.k() == -9223372036854775807L) {
            this.f3917f.k(new d1.J.b(-9223372036854775807L));
        } else {
            this.f3917f.k(h(j10, (this.f3912a & 2) != 0));
        }
        this.f3923l = true;
    }

    private int m(InterfaceC3282q interfaceC3282q) throws IOException {
        int i10 = 0;
        while (true) {
            interfaceC3282q.o(this.f3915d.e(), 0, 10);
            this.f3915d.U(0);
            if (this.f3915d.K() != 4801587) {
                break;
            }
            this.f3915d.V(3);
            int iG = this.f3915d.G();
            i10 += iG + 10;
            interfaceC3282q.k(iG);
        }
        interfaceC3282q.f();
        interfaceC3282q.k(i10);
        if (this.f3919h == -1) {
            this.f3919h = i10;
        }
        return i10;
    }

    @Override // p042d1.InterfaceC3281p
    public void b(long j10, long j11) {
        this.f3922k = false;
        this.f3913b.c();
        this.f3918g = j11;
    }

    @Override // p042d1.InterfaceC3281p
    public void c(p042d1.r rVar) {
        this.f3917f = rVar;
        this.f3913b.e(rVar, new K.d(0, 1));
        rVar.n();
    }

    @Override // p042d1.InterfaceC3281p
    public int i(InterfaceC3282q interfaceC3282q, p042d1.I i10) throws IOException {
        C1466a.i(this.f3917f);
        long jB = interfaceC3282q.b();
        int i11 = this.f3912a;
        if ((i11 & 2) != 0 || ((i11 & 1) != 0 && jB != -1)) {
            f(interfaceC3282q);
        }
        int iC = interfaceC3282q.c(this.f3914c.e(), 0, 2048);
        boolean z10 = iC == -1;
        l(jB, z10);
        if (z10) {
            return -1;
        }
        this.f3914c.U(0);
        this.f3914c.T(iC);
        if (!this.f3922k) {
            this.f3913b.f(this.f3918g, 4);
            this.f3922k = true;
        }
        this.f3913b.a(this.f3914c);
        return 0;
    }

    @Override // p042d1.InterfaceC3281p
    public boolean k(InterfaceC3282q interfaceC3282q) throws IOException {
        int iM = m(interfaceC3282q);
        int i10 = iM;
        int i11 = 0;
        int i12 = 0;
        do {
            interfaceC3282q.o(this.f3915d.e(), 0, 2);
            this.f3915d.U(0);
            if (C0902i.m(this.f3915d.N())) {
                i11++;
                if (i11 >= 4 && i12 > 188) {
                    return true;
                }
                interfaceC3282q.o(this.f3915d.e(), 0, 4);
                this.f3916e.p(14);
                int iH = this.f3916e.h(13);
                if (iH <= 6) {
                    i10++;
                    interfaceC3282q.f();
                    interfaceC3282q.k(i10);
                } else {
                    interfaceC3282q.k(iH - 6);
                    i12 += iH;
                }
            } else {
                i10++;
                interfaceC3282q.f();
                interfaceC3282q.k(i10);
            }
            i11 = 0;
            i12 = 0;
        } while (i10 - iM < 8192);
        return false;
    }

    public C0901h(int i10) {
        this.f3912a = (i10 & 2) != 0 ? i10 | 1 : i10;
        this.f3913b = new C0902i(true);
        this.f3914c = new M0.v(2048);
        this.f3920i = -1;
        this.f3919h = -1L;
        M0.v vVar = new M0.v(10);
        this.f3915d = vVar;
        this.f3916e = new M0.u(vVar.e());
    }

    @Override // p042d1.InterfaceC3281p
    public void a() {
    }
}
