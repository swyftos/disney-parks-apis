package B1;

import java.io.IOException;
import p023e1.I;
import p023e1.InterfaceC1161p;
import p023e1.InterfaceC1162q;

/* JADX INFO: compiled from: SubtitleTranscodingExtractor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class s implements InterfaceC1161p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC1161p f191a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final r.a f192b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private t f193c;

    public s(InterfaceC1161p interfaceC1161p, r.a aVar) {
        this.f191a = interfaceC1161p;
        this.f192b = aVar;
    }

    @Override // p023e1.InterfaceC1161p
    public void a() {
        this.f191a.a();
    }

    @Override // p023e1.InterfaceC1161p
    public void b(long j5, long j6) {
        t tVar = this.f193c;
        if (tVar != null) {
            tVar.a();
        }
        this.f191a.b(j5, j6);
    }

    @Override // p023e1.InterfaceC1161p
    public boolean c(InterfaceC1162q interfaceC1162q) throws IOException {
        return this.f191a.c(interfaceC1162q);
    }

    @Override // p023e1.InterfaceC1161p
    public int e(InterfaceC1162q interfaceC1162q, I i5) throws IOException {
        return this.f191a.e(interfaceC1162q, i5);
    }

    @Override // p023e1.InterfaceC1161p
    public InterfaceC1161p f() {
        return this.f191a;
    }

    @Override // p023e1.InterfaceC1161p
    public void h(p023e1.r rVar) {
        t tVar = new t(rVar, this.f192b);
        this.f193c = tVar;
        this.f191a.h(tVar);
    }
}
