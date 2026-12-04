package A1;

import java.io.IOException;
import p023e1.I;
import p023e1.InterfaceC1161p;
import p023e1.InterfaceC1162q;
import p023e1.L;
import p023e1.r;

/* JADX INFO: compiled from: PngExtractor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class a implements InterfaceC1161p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final L f69a = new L(35152, 2, "image/png");

    @Override // p023e1.InterfaceC1161p
    public void b(long j5, long j6) {
        this.f69a.b(j5, j6);
    }

    @Override // p023e1.InterfaceC1161p
    public boolean c(InterfaceC1162q interfaceC1162q) throws IOException {
        return this.f69a.c(interfaceC1162q);
    }

    @Override // p023e1.InterfaceC1161p
    public int e(InterfaceC1162q interfaceC1162q, I i5) throws IOException {
        return this.f69a.e(interfaceC1162q, i5);
    }

    @Override // p023e1.InterfaceC1161p
    public void h(r rVar) {
        this.f69a.h(rVar);
    }

    @Override // p023e1.InterfaceC1161p
    public void a() {
    }
}
