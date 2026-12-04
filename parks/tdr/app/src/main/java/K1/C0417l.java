package K1;

import N0.C0574a;
import java.util.Collections;
import java.util.List;
import p023e1.O;

/* JADX INFO: renamed from: K1.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DvbSubtitleReader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class C0417l implements InterfaceC0418m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<K.a> f2410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final O[] f2411b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f2412c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f2413d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f2414e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f2415f = -9223372036854775807L;

    public C0417l(List<K.a> list) {
        this.f2410a = list;
        this.f2411b = new O[list.size()];
    }

    private boolean a(N0.v vVar, int i5) {
        if (vVar.a() == 0) {
            return false;
        }
        if (vVar.H() != i5) {
            this.f2412c = false;
        }
        this.f2413d--;
        return this.f2412c;
    }

    @Override // K1.InterfaceC0418m
    public void b() {
        this.f2412c = false;
        this.f2415f = -9223372036854775807L;
    }

    @Override // K1.InterfaceC0418m
    public void c(N0.v vVar) {
        if (this.f2412c) {
            if (this.f2413d != 2 || a(vVar, 32)) {
                if (this.f2413d != 1 || a(vVar, 0)) {
                    int iF = vVar.f();
                    int iA = vVar.a();
                    for (O o5 : this.f2411b) {
                        vVar.U(iF);
                        o5.e(vVar, iA);
                    }
                    this.f2414e += iA;
                }
            }
        }
    }

    @Override // K1.InterfaceC0418m
    public void d(p023e1.r rVar, K.d dVar) {
        for (int i5 = 0; i5 < this.f2411b.length; i5++) {
            K.a aVar = this.f2410a.get(i5);
            dVar.a();
            O oS = rVar.s(dVar.c(), 3);
            oS.a(new K0.r.b().a0(dVar.b()).o0("application/dvbsubs").b0(Collections.singletonList(aVar.f2308c)).e0(aVar.f2306a).K());
            this.f2411b[i5] = oS;
        }
    }

    @Override // K1.InterfaceC0418m
    public void e(boolean z4) {
        if (this.f2412c) {
            C0574a.g(this.f2415f != -9223372036854775807L);
            for (O o5 : this.f2411b) {
                o5.b(this.f2415f, 1, this.f2414e, 0, null);
            }
            this.f2412c = false;
        }
    }

    @Override // K1.InterfaceC0418m
    public void f(long j5, int i5) {
        if ((i5 & 4) == 0) {
            return;
        }
        this.f2412c = true;
        this.f2415f = j5;
        this.f2414e = 0;
        this.f2413d = 2;
    }
}
