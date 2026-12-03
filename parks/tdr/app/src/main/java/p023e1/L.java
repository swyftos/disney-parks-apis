package p023e1;

import K0.r;
import N0.C0574a;
import N0.v;
import java.io.IOException;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: compiled from: SingleSampleExtractor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class L implements InterfaceC1161p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f17002a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f17003b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f17004c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f17005d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f17006e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private r f17007f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private O f17008g;

    public L(int i5, int i6, String str) {
        this.f17002a = i5;
        this.f17003b = i6;
        this.f17004c = str;
    }

    @RequiresNonNull({"this.extractorOutput"})
    private void d(String str) {
        O oS = this.f17007f.s(1024, 4);
        this.f17008g = oS;
        oS.a(new r.b().o0(str).K());
        this.f17007f.n();
        this.f17007f.q(new M(-9223372036854775807L));
        this.f17006e = 1;
    }

    private void g(InterfaceC1162q interfaceC1162q) throws IOException {
        int iF = ((O) C0574a.e(this.f17008g)).f(interfaceC1162q, 1024, true);
        if (iF != -1) {
            this.f17005d += iF;
            return;
        }
        this.f17006e = 2;
        this.f17008g.b(0L, 1, this.f17005d, 0, null);
        this.f17005d = 0;
    }

    @Override // p023e1.InterfaceC1161p
    public void b(long j5, long j6) {
        if (j5 == 0 || this.f17006e == 1) {
            this.f17006e = 1;
            this.f17005d = 0;
        }
    }

    @Override // p023e1.InterfaceC1161p
    public boolean c(InterfaceC1162q interfaceC1162q) throws IOException {
        C0574a.g((this.f17002a == -1 || this.f17003b == -1) ? false : true);
        v vVar = new v(this.f17003b);
        interfaceC1162q.o(vVar.e(), 0, this.f17003b);
        return vVar.N() == this.f17002a;
    }

    @Override // p023e1.InterfaceC1161p
    public int e(InterfaceC1162q interfaceC1162q, I i5) throws IOException {
        int i6 = this.f17006e;
        if (i6 == 1) {
            g(interfaceC1162q);
            return 0;
        }
        if (i6 == 2) {
            return -1;
        }
        throw new IllegalStateException();
    }

    @Override // p023e1.InterfaceC1161p
    public void h(r rVar) {
        this.f17007f = rVar;
        d(this.f17004c);
    }

    @Override // p023e1.InterfaceC1161p
    public void a() {
    }
}
