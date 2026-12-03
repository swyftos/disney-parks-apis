package M1;

import N0.v;
import java.io.IOException;
import p023e1.I;
import p023e1.InterfaceC1161p;
import p023e1.InterfaceC1162q;
import p023e1.L;
import p023e1.r;

/* JADX INFO: compiled from: WebpExtractor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class a implements InterfaceC1161p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v f2843a = new v(4);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final L f2844b = new L(-1, -1, "image/webp");

    @Override // p023e1.InterfaceC1161p
    public void b(long j5, long j6) {
        this.f2844b.b(j5, j6);
    }

    @Override // p023e1.InterfaceC1161p
    public boolean c(InterfaceC1162q interfaceC1162q) throws IOException {
        this.f2843a.Q(4);
        interfaceC1162q.o(this.f2843a.e(), 0, 4);
        if (this.f2843a.J() != 1380533830) {
            return false;
        }
        interfaceC1162q.k(4);
        this.f2843a.Q(4);
        interfaceC1162q.o(this.f2843a.e(), 0, 4);
        return this.f2843a.J() == 1464156752;
    }

    @Override // p023e1.InterfaceC1161p
    public int e(InterfaceC1162q interfaceC1162q, I i5) throws IOException {
        return this.f2844b.e(interfaceC1162q, i5);
    }

    @Override // p023e1.InterfaceC1161p
    public void h(r rVar) {
        this.f2844b.h(rVar);
    }

    @Override // p023e1.InterfaceC1161p
    public void a() {
    }
}
