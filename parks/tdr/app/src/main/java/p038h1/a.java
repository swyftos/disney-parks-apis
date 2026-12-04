package p038h1;

import N0.v;
import java.io.IOException;
import p023e1.I;
import p023e1.InterfaceC1161p;
import p023e1.InterfaceC1162q;
import p023e1.L;
import p023e1.r;

/* JADX INFO: compiled from: AvifExtractor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class a implements InterfaceC1161p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v f17484a = new v(4);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final L f17485b = new L(-1, -1, "image/avif");

    private boolean d(InterfaceC1162q interfaceC1162q, int i5) throws IOException {
        this.f17484a.Q(4);
        interfaceC1162q.o(this.f17484a.e(), 0, 4);
        return this.f17484a.J() == ((long) i5);
    }

    @Override // p023e1.InterfaceC1161p
    public void b(long j5, long j6) {
        this.f17485b.b(j5, j6);
    }

    @Override // p023e1.InterfaceC1161p
    public boolean c(InterfaceC1162q interfaceC1162q) throws IOException {
        interfaceC1162q.k(4);
        return d(interfaceC1162q, 1718909296) && d(interfaceC1162q, 1635150182);
    }

    @Override // p023e1.InterfaceC1161p
    public int e(InterfaceC1162q interfaceC1162q, I i5) throws IOException {
        return this.f17485b.e(interfaceC1162q, i5);
    }

    @Override // p023e1.InterfaceC1161p
    public void h(r rVar) {
        this.f17485b.h(rVar);
    }

    @Override // p023e1.InterfaceC1161p
    public void a() {
    }
}
