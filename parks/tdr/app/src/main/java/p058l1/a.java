package p058l1;

import N0.v;
import java.io.IOException;
import p023e1.I;
import p023e1.InterfaceC1161p;
import p023e1.InterfaceC1162q;
import p023e1.L;
import p023e1.r;

/* JADX INFO: compiled from: HeifExtractor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class a implements InterfaceC1161p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v f18040a = new v(4);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final L f18041b = new L(-1, -1, "image/heif");

    private boolean d(InterfaceC1162q interfaceC1162q, int i5) throws IOException {
        this.f18040a.Q(4);
        interfaceC1162q.o(this.f18040a.e(), 0, 4);
        return this.f18040a.J() == ((long) i5);
    }

    @Override // p023e1.InterfaceC1161p
    public void b(long j5, long j6) {
        this.f18041b.b(j5, j6);
    }

    @Override // p023e1.InterfaceC1161p
    public boolean c(InterfaceC1162q interfaceC1162q) throws IOException {
        interfaceC1162q.k(4);
        return d(interfaceC1162q, 1718909296) && d(interfaceC1162q, 1751476579);
    }

    @Override // p023e1.InterfaceC1161p
    public int e(InterfaceC1162q interfaceC1162q, I i5) throws IOException {
        return this.f18041b.e(interfaceC1162q, i5);
    }

    @Override // p023e1.InterfaceC1161p
    public void h(r rVar) {
        this.f18041b.h(rVar);
    }

    @Override // p023e1.InterfaceC1161p
    public void a() {
    }
}
