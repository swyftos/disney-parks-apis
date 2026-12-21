package J1;

import M0.C1466a;
import java.util.Collections;
import java.util.List;
import p042d1.O;

/* JADX INFO: renamed from: J1.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DvbSubtitleReader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class C0905l implements InterfaceC0906m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<K.a> f3965a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final O[] f3966b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f3967c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f3968d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f3969e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f3970f = -9223372036854775807L;

    public C0905l(List<K.a> list) {
        this.f3965a = list;
        this.f3966b = new O[list.size()];
    }

    private boolean b(M0.v vVar, int i10) {
        if (vVar.a() == 0) {
            return false;
        }
        if (vVar.H() != i10) {
            this.f3967c = false;
        }
        this.f3968d--;
        return this.f3967c;
    }

    @Override // J1.InterfaceC0906m
    public void a(M0.v vVar) {
        if (this.f3967c) {
            if (this.f3968d != 2 || b(vVar, 32)) {
                if (this.f3968d != 1 || b(vVar, 0)) {
                    int iF = vVar.f();
                    int iA = vVar.a();
                    for (O o10 : this.f3966b) {
                        vVar.U(iF);
                        o10.d(vVar, iA);
                    }
                    this.f3969e += iA;
                }
            }
        }
    }

    @Override // J1.InterfaceC0906m
    public void c() {
        this.f3967c = false;
        this.f3970f = -9223372036854775807L;
    }

    @Override // J1.InterfaceC0906m
    public void d(boolean z10) {
        if (this.f3967c) {
            C1466a.g(this.f3970f != -9223372036854775807L);
            for (O o10 : this.f3966b) {
                o10.c(this.f3970f, 1, this.f3969e, 0, null);
            }
            this.f3967c = false;
        }
    }

    @Override // J1.InterfaceC0906m
    public void e(p042d1.r rVar, K.d dVar) {
        for (int i10 = 0; i10 < this.f3966b.length; i10++) {
            K.a aVar = this.f3965a.get(i10);
            dVar.a();
            O oS = rVar.s(dVar.c(), 3);
            oS.f(new J0.r.b().a0(dVar.b()).o0("application/dvbsubs").b0(Collections.singletonList(aVar.f3863c)).e0(aVar.f3861a).K());
            this.f3966b[i10] = oS;
        }
    }

    @Override // J1.InterfaceC0906m
    public void f(long j10, int i10) {
        if ((i10 & 4) == 0) {
            return;
        }
        this.f3967c = true;
        this.f3970f = j10;
        this.f3969e = 0;
        this.f3968d = 2;
    }
}
