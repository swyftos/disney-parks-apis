package O0;

import M0.C1466a;
import M0.G;
import java.util.ArrayList;

/* JADX INFO: compiled from: BaseDataSource.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class a implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f9362a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList<o> f9363b = new ArrayList<>(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9364c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private g f9365d;

    protected a(boolean z10) {
        this.f9362a = z10;
    }

    @Override // O0.d
    public final void h(o oVar) {
        C1466a.e(oVar);
        if (this.f9363b.contains(oVar)) {
            return;
        }
        this.f9363b.add(oVar);
        this.f9364c++;
    }

    protected final void p(int i10) {
        g gVar = (g) G.h(this.f9365d);
        for (int i11 = 0; i11 < this.f9364c; i11++) {
            this.f9363b.get(i11).e(this, gVar, this.f9362a, i10);
        }
    }

    protected final void q() {
        g gVar = (g) G.h(this.f9365d);
        for (int i10 = 0; i10 < this.f9364c; i10++) {
            this.f9363b.get(i10).f(this, gVar, this.f9362a);
        }
        this.f9365d = null;
    }

    protected final void r(g gVar) {
        for (int i10 = 0; i10 < this.f9364c; i10++) {
            this.f9363b.get(i10).g(this, gVar, this.f9362a);
        }
    }

    protected final void s(g gVar) {
        this.f9365d = gVar;
        for (int i10 = 0; i10 < this.f9364c; i10++) {
            this.f9363b.get(i10).b(this, gVar, this.f9362a);
        }
    }
}
